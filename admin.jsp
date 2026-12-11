<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><meta name="viewport" content="width=device-width,initial-scale=1">
<title>Campus Canteen</title><link rel="stylesheet" href="style.css">
<nav><a href="admin">Admin</a> <a href="logout">Log out</a></nav>
<h1>Manage menu</h1>
<form method="post"><input name="name" placeholder="Item name" maxlength="60" required>
 <input type="number" name="price" min="1" step="0.01" placeholder="Price" required>
 <button name="action" value="add">Add item</button></form>
<form><input name="q" placeholder="Search menu"><button>Search</button></form>
<c:forEach var="m" items="${items}">
 <form method="post"><input type="hidden" name="id" value="${m.id}">
  <input name="name" value="<c:out value='${m.name}'/>" required>
  <input type="number" name="price" value="${m.price}" min="1" step="0.01" required>
  <button name="action" value="update">Save</button>
  <button name="action" value="delete" formnovalidate>Delete</button></form>
</c:forEach>
<h2>Orders</h2>
<c:forEach var="o" items="${orders}">
 <form method="post"><input type="hidden" name="id" value="${o.id}">
  Token ${o.id}: <c:out value="${o.name}"/>, <c:out value="${o.item}"/> × ${o.qty} at ${o.pickup}, ${o.status}
  <button name="action" value="ready">Mark ready</button></form>
</c:forEach>
