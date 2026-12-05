<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>All Student Profiles</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <main class="result-page">
        <section class="result-intro">
            <h1>All<em> Students Profiles.</em></h1>
        </section>
        <section class="profile-card">
            <p class="profile-subtitle">Total profiles: <c:out value="${profiles.size()}" /></p>
            <c:choose>
                <c:when test="${not empty profiles}">
                    <c:forEach var="profile" items="${profiles}" varStatus="status">
                        <div class="student-container">
                            <div class="profile-card-top">
                                <span class="profile-label"><c:out value="${profile.programme}" /></span>
                            </div>
                            <h2><c:out value="${profile.name}" /></h2>
                            <p><strong>Student ID:</strong> <c:out value="${profile.studentID}" /></p>
                            <p><strong>Email:</strong> <c:out value="${profile.email}" /></p>
                            <p><strong>Hobbies:</strong> <c:out value="${profile.hobbies}" /></p>
                            <div class="introduction-item">
                                <strong>INTRODUCTION</strong>
                                <p class="introduction-text"><c:out value="${profile.introduction}" /></p>
                            </div>
                            <form action="${pageContext.request.contextPath}/delete-profile" method="POST" onsubmit="return confirm('Are you sure you want to delete this student profile?');">
                                <input type="hidden" name="studentID" value="${profile.studentID}">
                                <button type="submit" class="button-primary">Delete Profile ✕</button>
                            </form>
                        </div>
                    </c:forEach>
                </c:when>
                <c:otherwise>
                    <p>No student profiles found.</p>
                </c:otherwise>
            </c:choose>
            <div class="result-actions">
                <a href="${pageContext.request.contextPath}/index.html" class="button-primary">Back to home ←</a>
                <a href="${pageContext.request.contextPath}/profile-form.html" class="button-primary">Create another profile →</a>
            </div>
        </section>
    </main>
</body>
</html>
