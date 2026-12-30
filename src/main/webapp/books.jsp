<%@ page contentType="text/html;charset=UTF-8" import="com.overview.DB, java.util.Locale" %>
<%@ page import="com.overview.dao.entity.Book" %>
<%!
    // DECLARATION : becomes a FIELD of the generated servlet → shared by ALL requests
    private int visits = 0;
%>
<%
    // ── auth: in every page ──
    String user = request.getParameter("user");
    if (user == null || user.isBlank()) {
        response.sendError(401, "add ?user=yourname to the URL");
        return;
    }
    visits++;
%>
<html>
<head><title>Books</title></head>
<body>
<h1>Books for <%= user  %>
</h1>
<table border="1" cellpadding="6">
    <tr>
        <th>ID</th>
        <th>Title</th>
        <th>Price</th>
        <th>You pay the</th>
    </tr>
    <% for (Book b : DB.BOOKS.values()) {
        // ── business rule, inside the page ──
        double pay = b.price() > 10 ? b.price() * 0.9 : b.price();
    %>
    <tr>
        <td><%= b.id() %>
        </td>
        <td><a href="book-details.jsp?id=<%= b.id() %>&user=<%= user %>"><%= b.title() %>
        </a></td>
        <td><%= String.format(Locale.ROOT, "%.2f", b.price()) %>
        </td>
        <td><%= String.format(Locale.ROOT, "%.2f", pay) %>
        </td>
    </tr>
    <% } %>
</table>

<h3>Under the hood</h3>
<pre>
servlet class  : <%= this.getClass().getName() %>
instance       : <%= Integer.toHexString(System.identityHashCode(this)) %>
thread         : <%= Thread.currentThread().getName() %>
visits (field) : <%= visits %>
hierarchy      : <% for (Class<?> c = this.getClass(); c != null; c = c.getSuperclass()) {
    out.print(c.getSimpleName() + " → ");
} %>
is a Servlet?  : <%= (this instanceof jakarta.servlet.Servlet) %>
  </pre>
</table>
</body>
</html>