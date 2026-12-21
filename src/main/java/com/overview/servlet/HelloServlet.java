package com.overview.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/hello")
public class HelloServlet extends HttpServlet {
    @Override
    public void init() throws ServletException {
        trace("init()   ← called ONCE by Tomcat");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        trace("doGet()  ← called for EVERY request");

        String name = req.getParameter("name");
        if (name == null) name = "World";

        resp.setContentType("text/plain");
        resp.getWriter().printf("Hello, %s!%nthread   = %s%nservlet  = %s%n",
                name,
                Thread.currentThread().getName(),
                Integer.toHexString(System.identityHashCode(this)));
    }

    @Override
    public void destroy() {
        trace("destroy() ← called ONCE at shutdown");
    }

    private void trace(String msg) {
        System.out.printf(">>> [%s] HelloServlet@%s %s%n",
                Thread.currentThread().getName(),
                Integer.toHexString(System.identityHashCode(this)), msg);
    }
}
