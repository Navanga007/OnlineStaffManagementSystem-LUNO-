package services;

import java.sql.Connection;




import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.ArrayList;

import model.Employee;
import controller.DBConnect;

public class EmployeeService {
	
	public String generateNewEmployeeId() {
	    String newId = "EM0001"; // default if no records
	    try {
	        String query = "SELECT Emp_ID FROM employee ORDER BY Emp_ID DESC LIMIT 1";
	        Statement stmt = DBConnect.getConnection().createStatement();
	        ResultSet rs = stmt.executeQuery(query);

	        if (rs.next()) {
	            String lastId = rs.getString("Emp_ID"); // e.g., EM0025
	            int number = Integer.parseInt(lastId.substring(2)); // get 25
	            number++; // 26
	            newId = String.format("EM%04d", number); // EM0026
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return newId;
	}

	
	

    public void addEmployee(Employee emp) {
        try {
            // ✅ Format the dates into yyyy-MM-dd
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String dobFormatted = sdf.format(emp.getDob());
            String dojFormatted = sdf.format(emp.getDoj());
            
            String base64Image = Base64.getEncoder().encodeToString(emp.getProfilePic());

           
            String query = "INSERT INTO employee (Emp_ID, Eusername, Epassword, Role, FirstName, LastName, NIC, DOB, Age, Gender, PrivateEmail, ContactNumber, Department, DateOfJoining,profile_pic,addedByHR) VALUES ('"
                    + emp.getEmployeeId() + "', '"
                    + emp.getUsername() + "', '"
                    + emp.getPassword() + "', '"
                    + emp.getRole() + "', '"
                    + emp.getFirstName() + "', '"
                    + emp.getLastName() + "', '"
                    + emp.getNic() + "', '"
                    + dobFormatted + "', "     
                    + emp.getAge() + ", '"
                    + emp.getGender() + "', '"
                    + emp.getPrivateEmail() + "', '"
                    + emp.getContactNumber() + "', '"
                    + emp.getDepartment() + "', '"
                    + dojFormatted + "','"+base64Image+"','"+emp.getAddedByHR()+"')";     

            System.out.println("Executing SQL: " + query);

            Connection con = DBConnect.getConnection();
            Statement statement = con.createStatement();
            statement.executeUpdate(query);
            
            if (emp.getRole().equalsIgnoreCase("Techlead")) {
                String techLeadQuery = "INSERT INTO tech_lead (Emp_ID) VALUES ('" + emp.getEmployeeId() + "')";
                statement.executeUpdate(techLeadQuery);
                System.out.println("Techlead entry added.");
            }
            
            
            
            
            System.out.println("Employee inserted successfully.");

        } catch (Exception e) {
            System.out.println("Error during DB insert: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public ArrayList<Employee> getAllEmployee(){
		
		try {
			ArrayList<Employee> listEmp = new ArrayList<Employee>();
			
			String query = "select * from employee";
			Statement statement = DBConnect.getConnection().createStatement();
			ResultSet rs = statement.executeQuery(query);
			
			while (rs.next()) {
				Employee emp = new Employee();
				
				emp.setEmployeeId(rs.getString("Emp_ID"));
				emp.setFirstName(rs.getString("FirstName"));
				emp.setLastName(rs.getString("LastName"));
				emp.setDob(rs.getDate("DOB"));
				emp.setAge(rs.getInt("Age"));
				emp.setContactNumber(rs.getString("ContactNumber"));
				emp.setNic(rs.getString("NIC"));
				emp.setGender(rs.getString("Gender"));
				emp.setDepartment(rs.getString("Department"));
				emp.setRole(rs.getString("Role"));
				emp.setPrivateEmail(rs.getString("PrivateEmail"));
				emp.setUsername(rs.getString("Eusername"));
				emp.setPassword(rs.getString("Epassword"));
				emp.setDoj(rs.getDate("DateOfJoining"));
				String base64 = rs.getString("profile_pic");
				emp.setProfilePic(Base64.getDecoder().decode(base64));
				emp.setAddedByHR(rs.getString("addedByHR"));
				
				listEmp.add(emp);
				
				
				
			}
			
			return listEmp;
			
			
		} catch (Exception e) {
			e.printStackTrace();
			return null;
			
		}
    }
		
		public Employee singleDataButton(Employee emp) {
			try {
				
				String query = "select * from employee where Emp_ID = '"+emp.getEmployeeId()+"'";
				
				Statement statement = DBConnect.getConnection().createStatement();
				
				ResultSet rs = statement.executeQuery(query);
				
				if(rs.next()) {
					
					emp.setEmployeeId(rs.getString("Emp_ID"));
					emp.setFirstName(rs.getString("FirstName"));
					emp.setLastName(rs.getString("LastName"));
					emp.setDob(rs.getDate("DOB"));
					emp.setAge(rs.getInt("Age"));
					emp.setDepartment(rs.getString("Department"));
					emp.setRole(rs.getString("Role"));
					emp.setContactNumber(rs.getString("ContactNumber"));
					emp.setGender(rs.getString("Gender"));
					emp.setNic(rs.getString("NIC"));
					emp.setDoj(rs.getDate("DateOfJoining"));
					emp.setUsername(rs.getString("Eusername"));
					emp.setPassword(rs.getString("Epassword"));
					emp.setPrivateEmail(rs.getString("PrivateEmail"));
					
					
					
					
					return emp;
					
				}
				
				
				
			} catch (Exception e) {
				e.printStackTrace();
			}
			return null;
	
		}
		
		
		
		public void deleteEmployee(Employee emp) {
			try {
				
				String query = "DELETE FROM employee WHERE Emp_ID = '" + emp.getEmployeeId() + "'";
				
				Statement statement = DBConnect.getConnection().createStatement();
				statement.executeUpdate(query);
				
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		public void updateEmployee(Employee emp) {
		    try {
		        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		        String dobFormatted = sdf.format(emp.getDob());
		        String dojFormatted = sdf.format(emp.getDoj());
		        
		        


		        String query = "UPDATE employee SET " +
		                "FirstName = '" + emp.getFirstName() + "', " +
		                "LastName = '" + emp.getLastName() + "', " +
		                "NIC = '" + emp.getNic() + "', " +
		                "DOB = '" + dobFormatted + "', " +
		                "Age = " + emp.getAge() + ", " +
		                "PrivateEmail = '" + emp.getPrivateEmail() + "', " +
		                "ContactNumber = '" + emp.getContactNumber() + "', " +
		                "Role = '" + emp.getRole() + "', " +
		                "Department = '" + emp.getDepartment() + "', " +
		                "DateOfJoining = '" + dojFormatted + "', " +
		                "Eusername = '" + emp.getUsername() + "', " +
		                "Epassword = '" + emp.getPassword() + "' " +
		                
		                "WHERE Emp_ID = '" + emp.getEmployeeId() + "'";

		        Statement statement = DBConnect.getConnection().createStatement();
		        statement.executeUpdate(query);

		        // First, check if employee already exists in tech_lead table
		        String checkTechLead = "SELECT * FROM tech_lead WHERE Emp_ID = '" + emp.getEmployeeId() + "'";
		        ResultSet rs = statement.executeQuery(checkTechLead);

		        if (emp.getRole().equalsIgnoreCase("Techlead")) {
		            if (!rs.next()) {
		                // Not already in tech_lead table, insert new
		                String insertTechLead = "INSERT INTO tech_lead (Emp_ID) VALUES ('" + emp.getEmployeeId() + "')";
		                statement.executeUpdate(insertTechLead);
		                System.out.println("Techlead entry added.");
		            }
		        } else {
		            if (rs.next()) {
		                // Was previously Techlead, now not – delete from tech_lead table
		                String deleteTechLead = "DELETE FROM tech_lead WHERE Emp_ID = '" + emp.getEmployeeId() + "'";
		                statement.executeUpdate(deleteTechLead);
		                System.out.println("Techlead entry removed.");
		            }
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		}

		        
}


    

