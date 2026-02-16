<%@ page import="com.wipro.event.bean.EventReservationBean" %>
<html>
<body>

<h2>Event Reservation Details</h2>

<%
EventReservationBean bean =
    (EventReservationBean) request.getAttribute("eventBean");

if(bean == null){
%>
    <h3>No matching records exists! Please try again!</h3>
<%
}else{
%>

Record ID: <%= bean.getRecordId() %><br><br>
Customer Name: <%= bean.getCustomerName() %><br><br>
Event Name: <%= bean.getEventName() %><br><br>
Event Date: <%= bean.getEventDate() %><br><br>
Category: <%= bean.getCategory() %><br><br>
Ticket No: <%= bean.getTicketNo() %><br><br>
Remarks: <%= bean.getRemarks() %><br><br>

<%
}
%>

<a href="menu.html">Back to Menu</a>

</body>
</html>
