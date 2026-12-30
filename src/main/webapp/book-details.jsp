<%@ page contentType="text/html;charset=UTF-8" import="com.overview.DB" %>
<%@ page import="com.overview.dao.entity.Book" %>
<%
    String user = request.getParameter("user");                  // ── auth: COPIED from books.jsp ──
    if (user == null || user.isBlank()) { response.sendError(401, "add ?user=yourname"); return; }

    int id;                                                       // ── parsing, by hand ──
    try { id = Integer.parseInt(request.getParameter("id")); }
    catch (NumberFormatException e) { response.sendError(400, "id must be a number"); return; }

    Book book = DB.BOOKS.get(id);                              // ── data access, in the page ──
    if (book == null) { response.sendError(404, "no book " + id); return; }
%>
<html><body>
<h1><%= book.title() %></h1>
<p>Price: <%= book.price() %></p>
<a href="books.jsp?user=<%= user %>">Back</a>
</body></html>