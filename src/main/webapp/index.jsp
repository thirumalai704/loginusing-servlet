<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>login</title>
</head>
<body>
     <h1>Login</h1>
     <form action="login" method="post">
     <label>UserName : </label>
      <input type="text" name="username" requrired/>
      <br>
      <br>
     <label>Password : </label>
      <input type="text"  name="password" requrired />
      <br>
      <br>
     <button type="submit">login</button>
     </form>
     <a href="Register.jsp">
        <button type="button" >signup</button>
     </a>
</body>
</html>