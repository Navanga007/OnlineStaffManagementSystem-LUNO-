<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="CSS/employeeprofile.css">
    <link rel="stylesheet" href="CSS/sideBar.css">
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
    <h2>View Employee</h2>

  <c:set var="emp" value="${employee}"/>
        <div class="form-row">
            <label>Employee ID:</label>
            <input type="text" name="employeeId" value="${emp.employeeId }" readonly>
        </div>
        <div class="form-row">
            <label>NIC / Passport Number:</label>
            <input type="text" name="nic" value="${emp.nic }" readonly>
        </div>
        <div class="form-row">
            <label>First Name:</label>
            <input type="text" name="firstName" value="${emp.firstName }" readonly>
        </div>
        <div class="form-row">
            <label>Last Name:</label>
            <input type="text" name="lastName" value="${emp.lastName }" readonly>
        </div>
        <div class="form-row">
            <label>Date of Birth:</label>
            <input type="date" name="dob" value="${emp.dob }" readonly>
        </div>
        <div class="form-row">
            <label>Age:</label>
            <input type="number" name="age" value="${emp.age }" readonly>
        </div>
        <div class="form-row">
            <label>Gender:</label>
            <input type="text" name="gender" value="${emp.gender }" readonly>
        </div>
        <div class="form-row">
            <label>Private Email:</label>
            <input type="email" name="privateEmail" value="${emp.privateEmail }"readonly>
        </div>
        <div class="form-row">
            <label>Contact Number:</label>
            <input type="text" name="contactNumber" value="${emp.contactNumber }" readonly>
        </div>
         <div class="form-row">
            <label>Department:</label>
            <input type="text" name="department" value="${emp.department }"readonly>
        </div>
        <div class="form-row">
            <label>Job Role:</label>
            <input type="text" name="jobRole" value="${emp.role }"readonly>
        </div>
       
        <div class="form-row">
            <label>Date of Joining:</label>
            <input type="date" name="doj" value="${emp.doj }"readonly>
        </div>
        <div class="form-row">
            <label>Work Email:</label>
            <input type="email" name="workEmail" value="${emp.username }"readonly>
        </div>
        <div class="form-row">
            <label>Work Password:</label>
            <input type="password" name="workPassword" value="${emp.password }"readonly>
        </div>
        
        

      
      
</div>

</body>
</html>




