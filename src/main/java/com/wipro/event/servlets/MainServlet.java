package com.wipro.event.servlets;

import java.io.IOException;
import javax.servlet.annotation.WebServlet;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.wipro.event.bean.EventReservationBean;
import com.wipro.event.service.Administrator;
@WebServlet("/MainServlet") 
public class MainServlet extends HttpServlet {

    Administrator admin = new Administrator();

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String operation = request.getParameter("operation");

        if (operation.equals("newRecord")) {

            try {

                EventReservationBean bean = new EventReservationBean();
                

                bean.setCustomerName(request.getParameter("customerName"));
                bean.setEventName(request.getParameter("eventName"));
                bean.setCategory(request.getParameter("category"));
                bean.setTicketNo(request.getParameter("ticketNo"));
                bean.setRemarks(request.getParameter("remarks"));

                SimpleDateFormat sdf =
                        new SimpleDateFormat("yyyy-MM-dd");

                Date eventDate =
                        sdf.parse(request.getParameter("eventDate"));

                bean.setEventDate(eventDate);

                String result = admin.addRecord(bean);

                if (result.equals("FAIL"))
                    response.sendRedirect("error.html");
                else
                    response.sendRedirect("success.html");

            }
            catch (Exception e) {

                e.printStackTrace();
                response.sendRedirect("error.html");
            }
        }
    }
}
