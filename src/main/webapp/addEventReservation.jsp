<%@ page language="java" %>
<html>
<body>

<h2>Add Event Ticket Reservation</h2>

<form action="MainServlet" method="post">

    <input type="hidden" name="operation" value="newRecord"/>

    Customer Name: <input type="text" name="customerName"/><br><br>
    Event Name: <input type="text" name="eventName"/><br><br>
    Event Date: <input type="date" name="eventDate"/><br><br>
    Category: <input type="text" name="category"/><br><br>
    Ticket No: <input type="text" name="ticketNo"/><br><br>
    Remarks: <input type="text" name="remarks"/><br><br>

    <input type="submit" value="Add Reservation"/>

</form>

</body>
</html>
