package services;
import java.sql.ResultSet;

import controller.DBConnect;
import interfaces.EmployeeValidator;

public class EmployeeValidatorImpl implements EmployeeValidator {
	
	@Override
    public boolean isNicExists(String nic) {
        try {
            String query = "SELECT NIC FROM employee WHERE NIC = '" + nic + "'";
            ResultSet rs = DBConnect.getConnection().createStatement().executeQuery(query);
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
	
	 @Override
	    public boolean isEmailExists(String email) {
	        try {
	            String query = "SELECT PrivateEmail FROM employee WHERE PrivateEmail = '" + email + "'";
	            ResultSet rs = DBConnect.getConnection().createStatement().executeQuery(query);
	            return rs.next();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return false;
	    }
	  @Override
	    public boolean isUsernameExists(String username) {
	        try {
	            String query = "SELECT Eusername FROM employee WHERE Eusername = '" + username + "'";
	            ResultSet rs = DBConnect.getConnection().createStatement().executeQuery(query);
	            return rs.next();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return false;
	    }
	  
	  @Override
	  public boolean isAgeValid(int age) {
	      return age >= 20 && age <= 60;
	  }
	  
	  @Override
	  public boolean isNicExists(String nic, String empId) {
	      try {
	          String query = "SELECT NIC FROM employee WHERE NIC = '" + nic + "' AND Emp_ID != '" + empId + "'";
	          ResultSet rs = DBConnect.getConnection().createStatement().executeQuery(query);
	          return rs.next();
	      } catch (Exception e) {
	          e.printStackTrace();
	      }
	      return false;
	  }
	  
	  @Override
	  public boolean isUsernameExists(String username, String empId) {
	      try {
	          String query = "SELECT Eusername FROM employee WHERE Eusername = '" + username + "' AND Emp_ID != '" + empId + "'";
	          ResultSet rs = DBConnect.getConnection().createStatement().executeQuery(query);
	          return rs.next();
	      } catch (Exception e) {
	          e.printStackTrace();
	      }
	      return false;
	  }
	  
	  @Override
	  public boolean isEmailExists(String email, String empId) {
	      try {
	          String query = "SELECT PrivateEmail FROM employee WHERE PrivateEmail = '" + email + "' AND Emp_ID != '" + empId + "'";
	          ResultSet rs = DBConnect.getConnection().createStatement().executeQuery(query);
	          return rs.next(); // if any record found with same email but different employee ID
	      } catch (Exception e) {
	          e.printStackTrace();
	      }
	      return false;
	  }
	  
	  @Override
	  public boolean isProfilePicExists(String base64Pic) {
	      try {
	          String query = "SELECT profile_pic FROM employee WHERE profile_pic = '" + base64Pic + "'";
	          ResultSet rs = DBConnect.getConnection().createStatement().executeQuery(query);
	          return rs.next();  // true if matching image exists
	      } catch (Exception e) {
	          e.printStackTrace();
	      }
	      return false;
	  }





}
