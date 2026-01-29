package servlet;

import java.io.FileOutputStream;


import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;

import model.Employee;
import services.EmployeeService;
import interfaces.EmployeeValidator;
import services.EmployeeValidatorImpl;
@MultipartConfig

@WebServlet("/addEmployee")
public class addEmployee extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public addEmployee() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	// Generate new Employee ID and send it to the JSP
    		EmployeeService empService = new EmployeeService();
    	    String generatedId = empService.generateNewEmployeeId();
    	    request.setAttribute("generatedId", generatedId);
    	// Forward to Add Employee page    
    	    request.getRequestDispatcher("addEmployee.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Employee emp = new Employee();

        try {
            
        	// Date parsing from form input
        	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String dobStr = request.getParameter("dob");
            String dojStr = request.getParameter("doj");
            
            // Validate required date fields
            if (dobStr == null || dobStr.isEmpty() || dojStr == null || dojStr.isEmpty()) {
                response.getWriter().println("Date of Birth or Date of Joining is missing!");
                return;
            }
            
            // Convert String to Date
            Date dob = sdf.parse(dobStr);
            Date doj = sdf.parse(dojStr);

           
            // Set employee attributes from form input
            emp.setFirstName(request.getParameter("firstName"));
            emp.setLastName(request.getParameter("lastName"));
            emp.setNic(request.getParameter("nic"));
            emp.setDob(dob);
            emp.setAge(Integer.parseInt(request.getParameter("age")));
            emp.setGender(request.getParameter("gender"));
            emp.setPrivateEmail(request.getParameter("privateEmail"));
            emp.setContactNumber(request.getParameter("contactNumber"));
            emp.setRole(request.getParameter("jobRole"));
            emp.setDepartment(request.getParameter("department"));
            emp.setDoj(doj);
            emp.setUsername(request.getParameter("workEmail"));
            emp.setPassword(request.getParameter("workPassword"));
            
           
            // Handle profile picture upload
            Part file =request.getPart("profilePic");
            String imageFileName = file.getSubmittedFileName();
            String uploadPath="C://Users//ASUS//Documents//OnlineStaffManagementSystem//OnlineStaffManagementSystem//profileImages/"+imageFileName;
            
            try {
            	 // Save image to folder and set as byte[] in model
            	FileOutputStream fos = new FileOutputStream(uploadPath);
            	InputStream is =file.getInputStream();
            	byte[] data = new byte[is.available()];
            	is.read(data);
            	emp.setProfilePic(data);
            	fos.write(data);
            	fos.close();}
            
            catch(Exception e) {
            	e.printStackTrace();
            }
            
            // Get HR manager's ID from session and assign to employee
            HttpSession session = request.getSession();
            String hrId = (String) session.getAttribute("hrId");
            emp.setAddedByHR(hrId);
            
        
            EmployeeValidator validator = new EmployeeValidatorImpl();
            if (validator.isNicExists(emp.getNic())) {
               
                request.setAttribute("errorMessage", "NIC already exists!");
                request.setAttribute("generatedId", new EmployeeService().generateNewEmployeeId());
                request.getRequestDispatcher("addEmployee.jsp").forward(request, response);
                return;
            }
         
            if (validator.isEmailExists(emp.getPrivateEmail())) {
                request.setAttribute("errorMessage", "Private email already exists!");
                request.setAttribute("generatedId", new EmployeeService().generateNewEmployeeId());
                request.getRequestDispatcher("addEmployee.jsp").forward(request, response);
                return;
            }
            if (validator.isUsernameExists(emp.getUsername())) {
                request.setAttribute("errorMessage", "Username already exists!");
                request.setAttribute("generatedId", new EmployeeService().generateNewEmployeeId());
                request.getRequestDispatcher("addEmployee.jsp").forward(request, response);
                return;
            }
            if (!validator.isAgeValid(emp.getAge())) {
                request.setAttribute("errorMessage", "Employee must be between 20 and 60 years old!");
                request.setAttribute("generatedId", new EmployeeService().generateNewEmployeeId());
                request.getRequestDispatcher("addEmployee.jsp").forward(request, response);
                return;
            }
          
            if (validator.isProfilePicExists(emp.getBase64Image())) {
                request.setAttribute("errorMessage", "This profile picture is already used. Please upload a different one.");
                request.getRequestDispatcher("addEmployee.jsp").forward(request, response);
                return;
            }

            EmployeeService empService = new EmployeeService();
            String generatedId = empService.generateNewEmployeeId(); 
            
            
            emp.setEmployeeId(generatedId);
            empService.addEmployee(emp);

            // Load updated employee list and forward to view page
    		ArrayList<Employee> employee = empService.getAllEmployee();
    		request.setAttribute("employee", employee);
    		RequestDispatcher dispatcher = request.getRequestDispatcher("viewEmployee.jsp");
            dispatcher.forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error while adding employee: " + e.getMessage());
        }
    }
}
