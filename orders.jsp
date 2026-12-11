<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><meta name="viewport" content="width=device-width,initial-scale=1">
<title>Campus Canteen</title><link rel="stylesheet" href="style.css">
<nav><a href="menu">Menu</a> <a href="orders">My orders</a> <a href="logout">Log out</a></nav>
<h1>My orders</h1>
<c:forEach var="o" items="${rows}">
 <form method="post">
  <b>Token ${o.id}: <c:out value="${o.item}"/></b> ₹${o.price * o.qty}, pickup ${o.pickup}, ${o.status}
  <c:if test="${o.status == 'Pending'}">
   <input type="hidden" name="id" value="${o.id}">
   <input type="number" name="qty" value="${o.qty}" min="1" max="10">
   <button name="action" value="update">Update</button>
   <button name="action" value="cancel">Cancel order</button>
  </c:if></form>
</c:forEach>
