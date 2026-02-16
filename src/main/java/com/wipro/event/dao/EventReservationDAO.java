package com.wipro.event.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;
import java.text.SimpleDateFormat;

import com.wipro.event.bean.EventReservationBean;
import com.wipro.event.util.DBUtil;

public class EventReservationDAO {

    // --------------------------------------------------
    // 1️⃣  Insert new reservation into database
    // --------------------------------------------------
    public String createRecord(EventReservationBean bean) {

        String result = "FAIL";

        try {

            Connection con = DBUtil.getDBConnection();

            String query = "INSERT INTO EVENTRES_TB "
                    + "(RECORDID, CUSTOMERNAME, EVENTNAME, EVENT_DATE, CATEGORY, TICKETNO, REMARKS) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, bean.getRecordId());
            ps.setString(2, bean.getCustomerName());
            ps.setString(3, bean.getEventName());

            // Convert util.Date → sql.Date
            Date sqlDate = new Date(bean.getEventDate().getTime());
            ps.setDate(4, sqlDate);

            ps.setString(5, bean.getCategory());
            ps.setString(6, bean.getTicketNo());
            ps.setString(7, bean.getRemarks());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                result = bean.getRecordId();
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }


    // --------------------------------------------------
    // 2️⃣  Generate Record ID
    // Format: yyyyMMdd + first2letters + sequence
    // --------------------------------------------------
    public String generateRecordID(String customerName, java.util.Date eventDate) {

        String recordId = "";

        try {

            // Date part
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
            String datePart = sdf.format(eventDate);

            // First 2 letters of customer name
            String namePart = customerName.substring(0, 2).toUpperCase();

            // Get sequence value from Oracle
            Connection con = DBUtil.getDBConnection();

            PreparedStatement ps =
                    con.prepareStatement("SELECT EVENTRES_SEQ.NEXTVAL FROM DUAL");

            ResultSet rs = ps.executeQuery();

            int sequence = 0;

            if (rs.next()) {
                sequence = rs.getInt(1);
            }

            String seqPart = String.format("%02d", sequence);

            recordId = datePart + namePart + seqPart;

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return recordId;
    }


    // --------------------------------------------------
    // 3️⃣  Check if record already exists
    // --------------------------------------------------
    public boolean recordExists(String customerName, java.util.Date eventDate) {

        boolean exists = false;

        try {

            Connection con = DBUtil.getDBConnection();

            String query = "SELECT * FROM EVENTRES_TB "
                    + "WHERE CUSTOMERNAME = ? AND EVENT_DATE = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, customerName);
            ps.setDate(2, new Date(eventDate.getTime()));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                exists = true;
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return exists;
    }
}
