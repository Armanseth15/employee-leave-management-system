package com.project.dao;

import com.project.model.LeaveRequest;
import com.project.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class LeaveDao {

    public void saveLeave(LeaveRequest leaveRequest) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(leaveRequest);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public List<LeaveRequest> getLeavesByEmployeeId(int employeeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<LeaveRequest> query = session.createQuery(
                    "from LeaveRequest where employee.id = :id", LeaveRequest.class);
            query.setParameter("id", employeeId);
            return query.list();
        }
    }

    public List<LeaveRequest> getAllLeaves() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from LeaveRequest", LeaveRequest.class).list();
        }
    }

    public LeaveRequest getLeaveById(int leaveId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(LeaveRequest.class, leaveId);
        }
    }

    public void updateLeave(LeaveRequest leaveRequest) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(leaveRequest);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}