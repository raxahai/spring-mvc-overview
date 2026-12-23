package com.overview.servlet;

import com.overview.DB;
import com.overview.dao.entity.Book;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Locale;
import java.util.stream.Collectors;

@WebServlet("/books/*")
public class BookServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        System.out.printf(">>> %s %s by %s%n", req.getMethod(), req.getRequestURI(), req.getHeader("X-USER"));

        String user = req.getHeader("X-USER");
        if (user == null || user.isBlank()) {
            writeError(resp, 401, "missing X-User header");
            return;
        }
        try {
            resp.setContentType("application/json");
            String path = req.getPathInfo();
            if (path == null || path.equals("/")) {
                String json = DB.BOOKS.values().stream()
                        .map(BookServlet::toJson)
                        .collect(Collectors.joining(",", "[", "]"));
                resp.getWriter().write(json);
                return;
            }

            int id;
            try {
                id = Integer.parseInt(path.substring(1));
            } catch (NumberFormatException e) {
                writeError(resp, 400, "id must be a number");
                return;
            }

            Book book = DB.BOOKS.get(id);
            if (book == null) {
                writeError(resp, 404, "book " + id + " not found");
                return;
            }
            resp.getWriter().write(toJson(book));
        } catch (Exception e) {
            writeError(resp, 500, e.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.printf(">>> %s %s by %s%n", req.getMethod(), req.getRequestURI(), req.getHeader("X-USER"));

        String user = req.getHeader("X-USER");
        if (user == null || user.isBlank()) {
            writeError(resp, 401, "missing X-User header");
            return;
        }

        String title = req.getParameter("title");
        String priceText = req.getParameter("price");

        if (title == null) {
            writeError(resp, 400, "Title is required");
            return;
        }
        if (priceText == null) {
            writeError(resp, 400, "Title is required");
            return;
        }
        double price;
        try {
            price = Double.parseDouble(priceText);
        } catch (NumberFormatException e) {
            writeError(resp, 400, "price must be a number");
            return;
        }

        Book book = new Book(DB.nextId(), title, price);
        DB.BOOKS.put(book.id(), book);

        resp.setStatus(201);
        resp.setHeader("Location", req.getContextPath() + "/books/" + book.id());
        resp.setContentType("application/json");
        resp.getWriter().write(toJson(book));
    }

    static String toJson(Book book) {
        return String.format(Locale.ROOT, "{\"id\":%d,\"title\":\"%s\",\"price\":%.2f}", book.id(), book.title(), book.price());
    }

    private static void writeError(HttpServletResponse res, int status, String message) throws IOException {
        res.setStatus(status);
        res.setContentType("application/json");
        res.getWriter().write("{\"error\":\"" + message + "\"}");
    }
}
