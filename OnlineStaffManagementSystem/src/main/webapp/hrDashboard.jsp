<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ page isELIgnored="false" %>
 <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" type="text/css" href="CSS/hrDashboard.css">
<link rel="stylesheet" type="text/css" href="CSS/sideBar.css">

</head>
<body>
<script>
function toggleSubmenu(event) {
    event.preventDefault(); // Stop page reload
    const submenu = document.getElementById("employeeSubmenu");
    submenu.style.display = submenu.style.display === "block" ? "none" : "block";
}
</script>
<div class="sidebar">
    <div class="logo">Employee MS</div>

    <!-- Dashboard link -->
    <a href="hrDashboard.jsp" class="active">Dashboard</a>

    <!-- Employees dropdown -->
    <div class="dropdown">
        <a href="#" class="parent" onclick="toggleSubmenu(event)">Employees </a>
        <div class="submenu" id="employeeSubmenu">
            <a href="addEmployee">Add New Employee</a>

            <!-- Form styled like a link -->
            <form action="ViewEmployee" method="post" style="margin: 0;">
                <button type="submit">All Employees</button>
            </form>
        </div>
    </div>

    <a href="#">Departments</a>
    <a href="#">Leaves</a>
    <a href="#">Salary</a>
    <a href="#">Settings</a>
</div>

<div class="main">
    <div class="header">
  

	<span>Welcome, ${sessionScope.hrName}</span>

        <a href="logout.jsp" class="logout-btn">Logout</a>
    </div>

    <h2>Dashboard Overview</h2>
    <div class="overview-cards">
        <div class="card green">
            <p>Total Employees</p>
            <h3>4</h3>
        </div>
        <div class="card yellow">
            <p>Total Departments</p>
            <h3>3</h3>
        </div>
        <div class="card red">
            <p>Monthly Pay</p>
            <h3>$1900</h3>
        </div>
    </div>

    <h2>Leave Details</h2>
    <div class="leave-cards">
        <div class="card">
            <p>Leave Applied</p>
            <h3>2</h3>
        </div>
        <div class="card approved">
            <p>Leave Approved</p>
            <h3>2</h3>
        </div>
        <div class="card pending">
            <p>Leave Pending</p>
            <h3>1</h3>
        </div>
        <div class="card rejected">
            <p>Leave Rejected</p>
            <h3>1</h3>
        </div>
    </div>
    
    

</div>



</body>
</html>