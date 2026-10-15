package com.gui;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.entity.Customer;
import com.entity.Technician;
import com.entity.Parts;
import com.entity.PartsUsed;
import com.service.Service_Request;
import com.service.Service_Manage;
import com.service.Invoice;
import com.util.DbUtil;
import com.menudrive.Menu;
import com.menudrive.Menu.AuthResult;

/**
 * This class provides integration between the GUI and the existing backend services.
 * It acts as a bridge to maintain compatibility with your existing Menu class methods
 * while providing GUI-friendly data access methods.
 */
public class GUIBackendIntegration {
    
    /**
     * Authenticates a user using the existing Menu.login logic but adapted for GUI
     */
    public static AuthResult authenticateUser(String username, String password, String role) {
        try (Connection connection = DbUtil.getConnection()) {
            
            // Check Admin
            if ("Admin".equals(role)) {
                String adminSql = "SELECT admin_id FROM admin WHERE user_name = ? AND password = ?";
                try (PreparedStatement ps = connection.prepareStatement(adminSql)) {
                    ps.setString(1, username);
                    ps.setString(2, password);
                    ResultSet rs = ps.executeQuery();
                    if (rs.next()) {
                        return new AuthResult("admin", rs.getInt("admin_id"), username);
                    }
                }
            }
            
            // Check Technician
            if ("Technician".equals(role)) {
                String techSql = "SELECT technician_id FROM technician WHERE user_name = ? AND password = ?";
                try (PreparedStatement ps = connection.prepareStatement(techSql)) {
                    ps.setString(1, username);
                    ps.setString(2, password);
                    ResultSet rs = ps.executeQuery();
                    if (rs.next()) {
                        return new AuthResult("technician", rs.getInt("technician_id"), username);
                    }
                }
            }
            
            // Check Customer
            if ("Customer".equals(role)) {
                String custSql = "SELECT customer_id FROM customer WHERE user_name = ? AND password = ?";
                try (PreparedStatement ps = connection.prepareStatement(custSql)) {
                    ps.setString(1, username);
                    ps.setString(2, password);
                    ResultSet rs = ps.executeQuery();
                    if (rs.next()) {
                        return new AuthResult("customer", rs.getInt("customer_id"), username);
                    }
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Database error during authentication: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }
    
    /**
     * Registers a new customer using the existing Menu.addCustomer logic
     */
    public static boolean registerCustomer(Customer customer) {
        String sql = "INSERT INTO customer(user_name, password, name, address, city, email, phone_no) VALUES(?,?,?,?,?,?,?)";
        
        try (Connection connection = DbUtil.getConnection()) {
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ps.setString(1, customer.getUserName());
                ps.setString(2, customer.getPassword());
                ps.setString(3, customer.getName());
                ps.setString(4, customer.getAddress());
                ps.setString(5, customer.getCity());
                ps.setString(6, customer.getEmail());
                ps.setString(7, customer.getPhoneNo());
                
                int rowsAffected = ps.executeUpdate();
                return rowsAffected > 0;
            }
        } catch (SQLException e) {
            System.err.println("Error registering customer: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Gets all customers for the admin dashboard
     */
    public static List<Customer> getAllCustomers() {
        List<Customer> customerList = new ArrayList<>();
        String sql = "SELECT * FROM customer";
        
        try (Connection connection = DbUtil.getConnection()) {
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ResultSet rs = ps.executeQuery();
                
                while (rs.next()) {
                    Customer c = new Customer();
                    c.setId(rs.getInt(1));
                    c.setUserName(rs.getString(2));
                    c.setPassword(rs.getString(3));
                    c.setName(rs.getString(4));
                    c.setAddress(rs.getString(5));
                    c.setCity(rs.getString(6));
                    c.setEmail(rs.getString(7));
                    c.setPhoneNo(rs.getString(8));
                    customerList.add(c);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching customers: " + e.getMessage());
            e.printStackTrace();
        }
        
        return customerList;
    }
    
    /**
     * Gets all technicians for the admin dashboard
     */
    public static List<Technician> getAllTechnicians() {
        List<Technician> technicianList = new ArrayList<>();
        String sql = "SELECT * FROM technician";
        
        try (Connection connection = DbUtil.getConnection()) {
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ResultSet rs = ps.executeQuery();
                
                while (rs.next()) {
                    Technician t = new Technician();
                    t.setId(rs.getInt(1));
                    t.setUserName(rs.getString(2));
                    t.setPassword(rs.getString(3));
                    t.setName(rs.getString(4));
                    t.setPhoneNo(rs.getString(5));
                    t.setSkill(rs.getString(6));
                    t.setAvailable(rs.getBoolean(7));
                    technicianList.add(t);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching technicians: " + e.getMessage());
            e.printStackTrace();
        }
        
        return technicianList;
    }
    
    /**
     * Gets all parts for inventory management
     */
    public static List<Parts> getAllParts() {
        List<Parts> partsList = new ArrayList<>();
        String sql = "SELECT * FROM parts";
        
        try (Connection connection = DbUtil.getConnection()) {
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ResultSet rs = ps.executeQuery();
                
                while (rs.next()) {
                    Parts p = new Parts();
                    p.setPartNo(rs.getInt(1));
                    p.setPartName(rs.getString(2));
                    p.setQuantity(rs.getInt(3));
                    p.setPrice(rs.getDouble(4));
                    partsList.add(p);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching parts: " + e.getMessage());
            e.printStackTrace();
        }
        
        return partsList;
    }
    
    /**
     * Gets all pending service requests
     */
    public static List<Service_Request> getAllPendingRequests() {
        List<Service_Request> requestList = new ArrayList<>();
        String sql = "SELECT * FROM service_request WHERE status = 'Pending'";
        
        try (Connection connection = DbUtil.getConnection()) {
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ResultSet rs = ps.executeQuery();
                
                while (rs.next()) {
                    Service_Request sr = new Service_Request();
                    sr.setRequestId(rs.getInt(1));
                    sr.setCustomerID(rs.getInt(2));
                    sr.setIssueDescription(rs.getString(3));
                    sr.setRequestDate(rs.getDate(4));
                    sr.setStatus(rs.getString(5));
                    requestList.add(sr);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching pending requests: " + e.getMessage());
            e.printStackTrace();
        }
        
        return requestList;
    }
    
    /**
     * Gets service requests for a specific customer
     */
    public static List<Service_Request> getCustomerRequests(int customerId) {
        List<Service_Request> requestList = new ArrayList<>();
        String sql = "SELECT * FROM service_request WHERE customer_id = ?";
        
        try (Connection connection = DbUtil.getConnection()) {
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ps.setInt(1, customerId);
                ResultSet rs = ps.executeQuery();
                
                while (rs.next()) {
                    Service_Request sr = new Service_Request();
                    sr.setRequestId(rs.getInt(1));
                    sr.setCustomerID(rs.getInt(2));
                    sr.setIssueDescription(rs.getString(3));
                    sr.setRequestDate(rs.getDate(4));
                    sr.setStatus(rs.getString(5));
                    requestList.add(sr);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching customer requests: " + e.getMessage());
            e.printStackTrace();
        }
        
        return requestList;
    }
    
    /**
     * Gets accepted service requests for a specific technician
     */
    public static List<Service_Manage> getTechnicianJobs(int technicianId) {
        List<Service_Manage> jobList = new ArrayList<>();
        String sql = "SELECT * FROM service_manage WHERE technician_id = ?";
        
        try (Connection connection = DbUtil.getConnection()) {
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ps.setInt(1, technicianId);
                ResultSet rs = ps.executeQuery();
                
                while (rs.next()) {
                    Service_Manage sm = new Service_Manage();
                    sm.getSr().setRequestId(rs.getInt(1));
                    sm.getSr().setCustomerID(rs.getInt(2));
                    sm.getSr().setIssueDescription(rs.getString(3));
                    sm.setTechnicianID(rs.getInt(4));
                    sm.getSr().setRequestDate(rs.getDate(5));
                    sm.setCompleteDate(rs.getDate(6));
                    sm.getSr().setStatus(rs.getString(7));
                    jobList.add(sm);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching technician jobs: " + e.getMessage());
            e.printStackTrace();
        }
        
        return jobList;
    }
    
    /**
     * Creates a new service request
     */
    public static boolean createServiceRequest(int customerId, String issueDescription) {
        String sql = "INSERT INTO service_request(customer_id, issue, request_date, status) VALUES(?,?,?,?)";
        
        try (Connection connection = DbUtil.getConnection()) {
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ps.setInt(1, customerId);
                ps.setString(2, issueDescription);
                ps.setString(3, new java.sql.Date(System.currentTimeMillis()).toString());
                ps.setString(4, "Pending");
                
                int rowsAffected = ps.executeUpdate();
                return rowsAffected > 0;
            }
        } catch (SQLException e) {
            System.err.println("Error creating service request: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Gets dashboard statistics for admin
     */
    public static DashboardStats getAdminDashboardStats() {
        DashboardStats stats = new DashboardStats();
        
        try (Connection connection = DbUtil.getConnection()) {
            // Total customers
            String customerSql = "SELECT COUNT(*) FROM customer";
            try (PreparedStatement ps = connection.prepareStatement(customerSql)) {
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    stats.totalCustomers = rs.getInt(1);
                }
            }
            
            // Active technicians
            String techSql = "SELECT COUNT(*) FROM technician WHERE availability = true";
            try (PreparedStatement ps = connection.prepareStatement(techSql)) {
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    stats.activeTechnicians = rs.getInt(1);
                }
            }
            
            // Pending requests
            String pendingSql = "SELECT COUNT(*) FROM service_request WHERE status = 'Pending'";
            try (PreparedStatement ps = connection.prepareStatement(pendingSql)) {
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    stats.pendingRequests = rs.getInt(1);
                }
            }
            
            // Completed services
            String completedSql = "SELECT COUNT(*) FROM service_manage WHERE status = 'completed'";
            try (PreparedStatement ps = connection.prepareStatement(completedSql)) {
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    stats.completedServices = rs.getInt(1);
                }
            }
            
            // Total revenue
            String revenueSql = "SELECT SUM(total_amt) FROM invoice";
            try (PreparedStatement ps = connection.prepareStatement(revenueSql)) {
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    stats.totalRevenue = rs.getDouble(1);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error fetching dashboard stats: " + e.getMessage());
            e.printStackTrace();
        }
        
        return stats;
    }
    
    /**
     * Gets dashboard statistics for technician
     */
    public static TechnicianStats getTechnicianDashboardStats(int technicianId) {
        TechnicianStats stats = new TechnicianStats();
        
        try (Connection connection = DbUtil.getConnection()) {
            // Assigned jobs
            String assignedSql = "SELECT COUNT(*) FROM service_manage WHERE technician_id = ? AND status = 'In Progress'";
            try (PreparedStatement ps = connection.prepareStatement(assignedSql)) {
                ps.setInt(1, technicianId);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    stats.assignedJobs = rs.getInt(1);
                }
            }
            
            // Completed jobs
            String completedSql = "SELECT COUNT(*) FROM service_manage WHERE technician_id = ? AND status = 'completed'";
            try (PreparedStatement ps = connection.prepareStatement(completedSql)) {
                ps.setInt(1, technicianId);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    stats.completedJobs = rs.getInt(1);
                }
            }
            
            // Available jobs (pending requests)
            String availableSql = "SELECT COUNT(*) FROM service_request WHERE status = 'Pending'";
            try (PreparedStatement ps = connection.prepareStatement(availableSql)) {
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    stats.availableJobs = rs.getInt(1);
                }
            }
            
            // Get technician skill
            String skillSql = "SELECT skill, availability FROM technician WHERE technician_id = ?";
            try (PreparedStatement ps = connection.prepareStatement(skillSql)) {
                ps.setInt(1, technicianId);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    stats.skill = rs.getString("skill");
                    stats.available = rs.getBoolean("availability");
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error fetching technician stats: " + e.getMessage());
            e.printStackTrace();
        }
        
        return stats;
    }
    
    /**
     * Gets dashboard statistics for customer
     */
    public static CustomerStats getCustomerDashboardStats(int customerId) {
        CustomerStats stats = new CustomerStats();
        
        try (Connection connection = DbUtil.getConnection()) {
            // Total requests
            String totalSql = "SELECT COUNT(*) FROM service_request WHERE customer_id = ?";
            try (PreparedStatement ps = connection.prepareStatement(totalSql)) {
                ps.setInt(1, customerId);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    stats.totalRequests = rs.getInt(1);
                }
            }
            
            // Pending requests
            String pendingSql = "SELECT COUNT(*) FROM service_request WHERE customer_id = ? AND status = 'Pending'";
            try (PreparedStatement ps = connection.prepareStatement(pendingSql)) {
                ps.setInt(1, customerId);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    stats.pendingRequests = rs.getInt(1);
                }
            }
            
            // Completed requests
            String completedSql = "SELECT COUNT(*) FROM service_manage sm JOIN service_request sr ON sm.request_id = sr.request_id WHERE sr.customer_id = ? AND sm.status = 'completed'";
            try (PreparedStatement ps = connection.prepareStatement(completedSql)) {
                ps.setInt(1, customerId);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    stats.completedRequests = rs.getInt(1);
                }
            }
            
            // Total spent
            String spentSql = "SELECT SUM(i.total_amt) FROM invoice i JOIN service_manage sm ON i.request_id = sm.request_id JOIN service_request sr ON sm.request_id = sr.request_id WHERE sr.customer_id = ?";
            try (PreparedStatement ps = connection.prepareStatement(spentSql)) {
                ps.setInt(1, customerId);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    stats.totalSpent = rs.getDouble(1);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error fetching customer stats: " + e.getMessage());
            e.printStackTrace();
        }
        
        return stats;
    }
    
    // Data transfer objects for statistics
    public static class DashboardStats {
        public int totalCustomers = 0;
        public int activeTechnicians = 0;
        public int pendingRequests = 0;
        public int completedServices = 0;
        public double totalRevenue = 0.0;
    }
    
    public static class TechnicianStats {
        public int assignedJobs = 0;
        public int completedJobs = 0;
        public int availableJobs = 0;
        public String skill = "Unknown";
        public boolean available = true;
    }
    
    public static class CustomerStats {
        public int totalRequests = 0;
        public int pendingRequests = 0;
        public int completedRequests = 0;
        public double totalSpent = 0.0;
    }
}
