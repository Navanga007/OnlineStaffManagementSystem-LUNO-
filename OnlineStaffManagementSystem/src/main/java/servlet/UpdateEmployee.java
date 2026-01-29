package servlet;

import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import model.Employee;
import services.EmployeeService;
import interfaces.EmployeeValidator;
import services.EmployeeValidatorImpl;


@WebServlet("/UpdateEmployee")
public class UpdateEmployee extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public UpdateEmployee() {
        super();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

            // Read dates
            String dobStr = request.getParameter("dob");
            String dojStr = request.getParameter("doj");

            if (dobStr == null || dojStr == null || dobStr.isEmpty() || dojStr.isEmpty()) {
                request.setAttribute("errorMessage", "Date of Birth or Date of Joining is missing!");
                request.getRequestDispatcher("updateEmployee.jsp").forward(request, response);
                return;
            }

            Date dob = sdf.parse(dobStr);
            Date doj = sdf.parse(dojStr);
            
           


            // Get form data
            String empId = request.getParameter("employeeId");
            String nic = request.getParameter("nic");
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String privateEmail = request.getParameter("privateEmail");
            String contactNumber = request.getParameter("contactNumber");
            String department = request.getParameter("department");
            String jobRole = request.getParameter("jobRole");
            String workEmail = request.getParameter("workEmail");
            String password = request.getParameter("workPassword");
            String gender = request.getParameter("gender");
            int age = Integer.parseInt(request.getParameter("age"));

            // Set attributes for form refill in case of error
            request.setAttribute("employeeId", empId);
            request.setAttribute("nic", nic);
            request.setAttribute("firstName", firstName);
            request.setAttribute("lastName", lastName);
            request.setAttribute("dob", dobStr);
            request.setAttribute("doj", dojStr);
            request.setAttribute("age", age);
            request.setAttribute("gender", gender);
            request.setAttribute("privateEmail", privateEmail);
            request.setAttribute("contactNumber", contactNumber);
            request.setAttribute("department", department);
            request.setAttribute("jobRole", jobRole);
            request.setAttribute("workEmail", workEmail);
            request.setAttribute("workPassword", password);

            // Validate using validator
            EmployeeValidator validator = new EmployeeValidatorImpl();
            String empid = request.getParameter("employeeId");
            String loggedInHrId = (String) request.getSession().getAttribute("hrId");

            EmployeeService empService = new EmployeeService();
            Employee originalEmp = empService.singleDataButton(new Employee());

            if (!originalEmp.getAddedByHR().equals(loggedInHrId)) {
                request.setAttribute("errorMessage", "You are not authorized to update this employee.");
                request.getRequestDispatcher("updateEmployee.jsp").forward(request, response);
                return;
            }


     

            if (validator.isNicExists(nic, empId)) {
                request.setAttribute("errorMessage", "NIC already exists!");
                request.getRequestDispatcher("updateEmployee.jsp").forward(request, response);
                return;
            }

        
            if (validator.isEmailExists(privateEmail, empId)) {
                request.setAttribute("errorMessage", "Private email already in use by another employee!");
                request.getRequestDispatcher("updateEmployee.jsp").forward(request, response);
                return;
            }


            if (validator.isUsernameExists(workEmail, empId)) {
                request.setAttribute("errorMessage", "Work email already taken!");
                request.getRequestDispatcher("updateEmployee.jsp").forward(request, response);
                return;
            }

            if (!validator.isAgeValid(age)) {
                request.setAttribute("errorMessage", "Employee must be between 20 and 60 years old!");
                request.getRequestDispatcher("updateEmployee.jsp").forward(request, response);
                return;
            }

            // All validations passed – proceed with update
            Employee emp = new Employee();
            emp.setEmployeeId(empId);
            emp.setNic(nic);
            emp.setFirstName(firstName);
            emp.setLastName(lastName);
            emp.setDob(dob);
            emp.setAge(age);
            emp.setGender(gender);
            emp.setPrivateEmail(privateEmail);
            emp.setContactNumber(contactNumber);
            emp.setDepartment(department);
            emp.setRole(jobRole);
            emp.setDoj(doj);
            emp.setUsername(workEmail);
            emp.setPassword(password);

            
            empService.updateEmployee(emp);

            // Redirect to single employee view page
            RequestDispatcher dispatcher = request.getRequestDispatcher("singleEmployeeView");
            dispatcher.forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Unexpected error occurred!");
            request.getRequestDispatcher("updateEmployee.jsp").forward(request, response);
        }
    }
}
