<%@ page language="java" %>
<html>
<body>

<h2>View Event Reservation</h2>

<form action="MainServlet" method="post">

    <input type="hidden" name="operation" value="viewRecord"/>

    Customer Name: <input type="text" name="customerName"/><br><br>
    Event Date: <input type="date" name="eventDate"/><br><br>

    <input type="submit" value="View Reservation"/>

</form>

</body>
</html>
