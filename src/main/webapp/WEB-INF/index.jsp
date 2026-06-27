<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<html>
<head>
    <title>Login y Registro</title>
</head>

<body>

<h1>Registro</h1>

<form:form modelAttribute="usuario" action="/procesa/registro" method="post">

    Usuario:
    <form:input path="nombreUsuario"/>
    <form:errors path="nombreUsuario"/><br><br>

    Contraseña:
    <form:password path="password"/>
    <form:errors path="password"/><br><br>

    Confirmar:
    <form:password path="confirmacionPassword"/>
    <form:errors path="confirmacionPassword"/><br><br>

    Correo:
    <form:input path="correo"/>
    <form:errors path="correo"/><br><br>

    Nombre:
    <form:input path="nombre"/>
    <form:errors path="nombre"/><br><br>

    Apellido:
    <form:input path="apellido"/>
    <form:errors path="apellido"/><br><br>

    Fecha nacimiento:
    <form:input path="fechaDeNacimiento" type="date"/>
    <form:errors path="fechaDeNacimiento"/><br><br>

    <button type="submit">Registrar</button>

</form:form>

<hr>

<h1>Login</h1>

<form:form modelAttribute="loginUsuario" action="/procesa/login" method="post">

    Usuario:
    <form:input path="nombreUsuario"/>
    <form:errors path="nombreUsuario"/><br><br>

    Contraseña:
    <form:password path="password"/>
    <form:errors path="password"/><br><br>

    <button type="submit">Ingresar</button>

</form:form>

</body>
</html>