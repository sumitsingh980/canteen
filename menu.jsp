<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><meta name="viewport" content="width=device-width,initial-scale=1">
<title>Campus Canteen</title><link rel="stylesheet" href="style.css">
<nav><a href="menu">Menu</a> <a href="orders">My orders</a> <a href="logout">Log out</a></nav>
<h1>Pre-order food</h1>
<form><input name="q" placeholder="Search food"><button>Search</button></form>
<c:forEach var="m" items="${rows}">
 <form method="post" action="orders">
  <b><c:out value="${m.name}"/> ₹${m.price}</b>
  <input type="hidden" name="id" value="${m.id}">
  <input type="number" name="qty" value="1" min="1" max="10" required>
  <input type="time" name="pickup" required>
  <button>Place order</button></form>
</c:forEach>
