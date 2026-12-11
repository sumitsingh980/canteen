<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><meta name="viewport" content="width=device-width,initial-scale=1">
<title>Campus Canteen</title><link rel="stylesheet" href="style.css">
<h1>Campus Canteen</h1><p><c:out value="${msg}"/></p>
<h2>Log in</h2>
<form method="post" action="login">
 <input type="email" name="email" placeholder="Email" required>
 <input type="password" name="password" placeholder="Password" required>
 <button>Log in</button></form>
<h2>Register</h2>
<form method="post" action="register">
 <input name="name" placeholder="Name" maxlength="60" required>
 <input type="email" name="email" placeholder="Email" required>
 <input type="password" name="password" placeholder="Password" minlength="6" required>
 <button>Register</button></form>
