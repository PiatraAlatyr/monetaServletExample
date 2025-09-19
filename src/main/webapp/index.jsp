<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<head>
    <title>Конвертер валют (JSR 354)</title>
</head>
<body>
<h2>Конвертер валют</h2>

<form method="post" action="convert">
    Сумма: <input type="text" name="amount" required/><br/>
    Из валюты (например, USD): <input type="text" name="from" required/><br/>
    В валюту (например, EUR): <input type="text" name="to" required/><br/>
    <button type="submit">Конвертировать</button>
</form>

<% if (request.getAttribute("result") != null) { %>
<h3>Результат:</h3>
<p><%= request.getAttribute("result") %></p>
<% } %>

<% if (request.getAttribute("error") != null) { %>
<h3 style="color:red;">Ошибка:</h3>
<p><%= request.getAttribute("error") %></p>
<% } %>

</body>
</html>
