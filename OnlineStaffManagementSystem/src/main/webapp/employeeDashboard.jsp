<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" type="text/css" href="CSS/employeeDashboard.css">
</head>
<body>
<div class="sidebar">
    <div class="logo">Employee MS</div>
    <a href="#">Dashboard</a>
    <a href="#" class="active">My Profile</a>
    <a href="#">Leave</a>
    <a href="#">Salary</a>
    <a href="#">Setting</a>
</div>

<div class="main">
    <div class="header">
        <span>Welcome, asif</span>
        <a href="logout.jsp" class="logout-btn">Logout</a>
    </div>

    <div class="profile-container">
        <h2>Employee Details</h2>
        <div class="profile-card">
            <img src="images/profile.jpg" alt="Profile Photo" class="profile-img">
            <div class="profile-info">
                <p><strong>Name:</strong> asif</p>
                <p><strong>Employee ID:</strong> asif113</p>
                <p><strong>Date of Birth:</strong> 6/29/2022</p>
                <p><strong>Gender:</strong> male</p>
                <p><strong>Department:</strong> Database</p>
                <p><strong>Marital Status:</strong> single</p>
            </div>
        </div>
    </div>
</div>
</body>
</html>