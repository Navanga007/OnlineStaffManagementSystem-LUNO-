<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="CSS/updateEmployee.css">
<link rel="stylesheet" href="CSS/sideBar.css">
 <script src="Javascript/updateEmployee.js"></script>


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



<div class="form-container">
    <h2>Update Employee</h2>
    <c:if test="${not empty errorMessage}">
    <div style="color:red; font-weight:bold; text-align:center; margin-bottom: 20px;">
        ${errorMessage}
    </div>
</c:if>

<form method="post" action="UpdateEmployee" >
	
			<div class="form-row">
    		<label>Employee ID:</label>
            <input type="text"  value="${param.employeeId }" disabled>
             <input type="hidden" name="employeeId" value="${param.employeeId }" >
        </div>
        <div class="form-row">
            <label>NIC / Passport Number:</label>
            <input type="text" name="nic" id="nic" value="${param.nic }" >
        </div>
        <div class="form-row">
            <label>First Name:</label>
            <input type="text" name="firstName" value="${param.firstName }" pattern="^[A-Z][a-zA-Z]*$" title="First name must start with a capital letter and contain only letters" >
        </div>
        <div class="form-row">
            <label>Last Name:</label>
            <input type="text" name="lastName" value="${param.lastName }" pattern="^[A-Z][a-zA-Z]*$" title="Last name must start with a capital letter and contain only letters" >
        </div>
        <div class="form-row">
            <label>Date of Birth:</label>
       		<input type="date" name="dob" value="${param.dob}">
       	</div>
        <div class="form-row">
            <label>Age:</label>
           <input type="number" name="age" id="age" value="${param.age }" readonly required>
        </div>
        <div class="form-row">
              <label>Gender:</label>
    <select name="gender" id="gender">
        <option value="">-- Select Gender --</option>
        <option value="Male" ${param.gender == 'Male' ? 'selected' : ''}>Male</option>
        <option value="Female" ${param.gender == 'Female' ? 'selected' : ''}>Female</option>
        <option value="Other" ${param.gender == 'Other' ? 'selected' : ''}>Other</option>
    </select>
        </div>
        <div class="form-row">
            <label>Private Email:</label>
            <input type="email" name="privateEmail" value="${param.privateEmail }">
        </div>
        <div class="form-row">
            <label>Contact Number:</label>
            <input type="text" name="contactNumber" value="${param.contactNumber }" pattern="^0\d{9}$" title="Enter a valid 10-digit number starting with 0" >
        </div>
         <div class="form-row">
            <label>Department:</label>
            <select name="department" id="department">
    <option value="">-- Select Department --</option>
    <option value="Development" ${param.department == 'Development' ? 'selected' : ''}>Development</option>
    <option value="QA" ${param.department == 'QA' ? 'selected' : ''}>QA</option>
    <option value="UI/UX" ${param.department == 'UI/UX' ? 'selected' : ''}>UI/UX</option>
    <option value="DevOps" ${param.department == 'DevOps' ? 'selected' : ''}>DevOps</option>
    <option value="IT Support" ${param.department == 'IT Support' ? 'selected' : ''}>IT Support</option>
    <option value="Project Management" ${param.department == 'Project Management' ? 'selected' : ''}>Project Management</option>
    <option value="Security" ${param.department == 'Security' ? 'selected' : ''}>Security</option>
    <option value="Database" ${param.department == 'Database' ? 'selected' : ''}>Database</option>
</select>
        </div>
        <div class="form-row">
            <label>Job Role:</label>
           <select name="jobRole" id="jobRole">
    <option value="">-- Select Job Role --</option>
    <option value="${param.jobRole}" selected>${param.jobRole}</option>
</select>
        </div>
       
        <div class="form-row">
            <label>Date of Joining:</label>
            <input type="date" name="doj" id="doj" value="${param.doj }" >
        </div>
        <div class="form-row">
            <label>Work Email:</label>
            <input type="email" name="workEmail" id="workEmail" value="${param.workEmail}">
        </div>
          <div id="emailError" style="color: red; display: none;">
    Invalid format. Use: first initial + last name @luno.lk (e.g., nfernando@luno.lk)
		</div>
        
        <div class="form-row">
            <label>Work Password:</label>
            <input type="text" name="workPassword" value="${param.workPassword}" pattern="^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[@$!%*?&])[A-Za-z\d@$!%*?&]{8,}$" title="Must contain at least 8 characters, including uppercase, lowercase, number, and special character">
        </div>
      
        <input type="submit" value="Update">
</form>
      
      
</div>
<script >document.addEventListener("DOMContentLoaded", function () {
    var form = document.querySelector("form");
    var workEmailInput = document.getElementById("workEmail");
    var emailError = document.getElementById("emailError");

    // Pattern: first initial + last name + @luno.lk (e.g., nfernando@luno.lk)
    var emailPattern = /^[a-z]{1}[a-z]+@luno\.lk$/;

    form.addEventListener("submit", function (e) {
        var emailValue = workEmailInput.value.trim();

        if (!emailPattern.test(emailValue)) {
            e.preventDefault();
            emailError.style.display = "block";
            workEmailInput.focus();
        } else {
            emailError.style.display = "none";
        }
    });

    // Real-time feedback (optional)
    workEmailInput.addEventListener("input", function () {
        if (emailPattern.test(this.value.trim())) {
            emailError.style.display = "none";
            workEmailInput.setCustomValidity("");
        } else {
            emailError.style.display = "block";
            workEmailInput.setCustomValidity("Invalid email format.");
        }
    });
});
</script>

</body>
</html> 