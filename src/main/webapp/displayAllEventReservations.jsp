<%@ page import="java.util.List" %>
<%@ page import="com.wipro.event.bean.EventReservationBean" %>

<html>
<body>

<h2>All Event Reservations</h2>

<%
List<EventReservationBean> list =
    (List<EventReservationBean>) request.getAttribute("eventList");

if(list == null || list.isEmpty()){
%>
    <h3>No records available!</h3>
<%
}else{
    for(EventReservationBean bean : list){
%>

<hr>
Record ID: <%= bean.getRecordId() %><br>
Customer Name: <%= bean.getCustomerName() %><br>
Event Name: <%= bean.getEventName() %><br>
Event Date: <%= bean.getEventDate() %><br>
Category: <%= bean.getCategory() %><br>
Ticket No: <%= bean.getTicketNo() %><br>
Remarks: <%= bean.getRemarks() %><br>

<%
    }
}
%>

<a href="menu.html">Back to Menu</a>

</body>
</html>
