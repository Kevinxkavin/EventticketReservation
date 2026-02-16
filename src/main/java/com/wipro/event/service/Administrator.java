package com.wipro.event.service;

import java.util.Date;

import com.wipro.event.bean.EventReservationBean;
import com.wipro.event.dao.EventReservationDAO;

public class Administrator {

    public String addRecord(EventReservationBean bean) {

        try {

            if (bean == null ||
                bean.getCustomerName() == null ||
                bean.getEventDate() == null) {

                return "INVALID INPUT";
            }

            if (bean.getCustomerName().length() < 2) {
                return "INVALID CUSTOMER NAME";
            }

            EventReservationDAO dao = new EventReservationDAO();

            if (dao.recordExists(bean.getCustomerName(),
                                 bean.getEventDate())) {

                return "ALREADY EXISTS";
            }

            // 🔥 Generate ID
            String id = dao.generateRecordID(
                    bean.getCustomerName(),
                    bean.getEventDate());

            bean.setRecordId(id);

            // 🔥 Insert record
            return dao.createRecord(bean);

        } catch (Exception e) {
            e.printStackTrace();
            return "FAIL";
        }
    }
}
