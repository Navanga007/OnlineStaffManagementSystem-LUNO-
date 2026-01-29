<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add New Employee</title>
    
    <link rel="stylesheet" type="text/css" href="CSS/addEmployee.css">
    <script src="Javascript/AddEmployee.js"></script>

    
</head>
<body>
<div class="sidebar">
    <div class="logo">Employee MS</div>
    <a href="hrDashboard.jsp">Dashboard</a>
    <a href="#">Employees</a>
    <a href="#">Leaves</a>
    <a href="#">Salary</a>
    <a href="#">Settings</a>
</div>
<div class="main-content">
<div class="form-container">
    <h2>Add New Employee</h2>
    <c:if test="${not empty errorMessage}">
    <p style="color: red; font-weight: bold;">${errorMessage}</p>
</c:if>
    <form action="addEmployee" method="post" enctype="multipart/form-data">

        <div class="form-row">
            <div class="form-group">
                <label>Employee ID:</label>
                <input type="text" name="employeeId" readonly value="<%= request.getAttribute("generatedId") != null ? request.getAttribute("generatedId") : "" %>" disabled>

            </div>
            <div class="form-group">
                <label>NIC / Passport Number:</label>
                <input type="text" name="nic" id="nic" required>
            </div>
        </div>

        <div class="form-row">
            <div class="form-group">
                <label>First Name:</label>
                <input type="text" name="firstName" pattern="^[A-Z][a-zA-Z]*$" title="First name must start with a capital letter and contain only letters" required>
            </div>
            <div class="form-group">
                <label>Last Name:</label>
                <input type="text" name="lastName" pattern="^[A-Z][a-zA-Z]*$" title="Last name must start with a capital letter and contain only letters" required>
            </div>
        </div>

        <div class="form-row">
            <div class="form-group">
                <label>Date of Birth:</label>
                <input type="date" name="dob" value="<%= java.time.LocalDate.now().minusYears(20) %>" required>
            </div>
            <div class="form-group">
                <label>Age:</label>
                <input type="text" id="age" name="age" readonly required>
            </div>
        </div>

        <div class="form-row">
            <div class="form-group">
                <label>Gender:</label>
                <select name="gender" required>
                    <option value="">-- Select Gender --</option>
                    <option value="Male">Male</option>
                    <option value="Female">Female</option>
                    <option value="Other">Other</option>
                </select>
            </div>
            <div class="form-group">
                <label>Profile Picture (optional):</label>
                <input type="file" name="profilePic" accept=".jpg,.jpeg,.png">
            </div>
        </div>

        <div class="form-row">
            <div class="form-group">
                <label>Private Email Address:</label>
                <input type="email" name="privateEmail" required>
            </div>
            <div class="form-group">
                <label>Contact Number:</label>
                <input type="text" name="contactNumber" required pattern="^0\d{9}$" title="Enter a valid 10-digit number starting with 0">
            </div>
        </div>

        <div class="form-row">
            <div class="form-group">
            <label>Department:</label>
              <select name="department" id="department" required>
  				  <option value="">-- Select Department --</option>
  				  <option value="Development">Development</option>
  				  <option value="QA">Quality Assurance</option>
   				  <option value="UI/UX">UI/UX Design</option>
    			  <option value="DevOps">DevOps</option>
   			      <option value="IT Support">IT Support</option>
  	 			  <option value="Project Management">Project Management</option>
    			  <option value="Security">Cyber Security</option>
 			      <option value="Database">Database</option>
				</select>
            </div>
            <div class="form-group">
                <label>Job Role:</label>
                <select name="jobRole" id="jobRole" required>
    			<option value="">-- Select Job Role --</option>
				</select>
            </div>
        </div>

        <div class="form-row">
            <div class="form-group">
                <label>Date of Joining:</label>
                <input type="date" name="doj" id="doj" required value="<%= java.time.LocalDate.now() %>" min="<%= java.time.LocalDate.now() %>">
            </div>
        </div>

        <div class="form-row">
            <div class="form-group">
                <label>Username:</label>
               <input type="email" name="workEmail" id="workEmail" required
				pattern="^[a-z]{1}[a-z]+@luno\.lk$"
				title="Email must follow the pattern: first initial + last name. Example: nfernando@luno.lk">
            </div>
           <div id="emailError" style="color: red; display: none;">
   			 Invalid format. Use: first initial + last name @luno.lk (e.g., nfernando@luno.lk)
			</div>
            <div class="form-group">
                <label>Password:</label>
                <input type="password" name="workPassword" required pattern="^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[@$!%*?&])[A-Za-z\d@$!%*?&]{8,}$" title="Must contain at least 8 characters, including uppercase, lowercase, number, and special character">
            </div>
        </div>

        <button type="submit">Add Employee</button>
    </form>
</div>
</div>
</body>
</html>
