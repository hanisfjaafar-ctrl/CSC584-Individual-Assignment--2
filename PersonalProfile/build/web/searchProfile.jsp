<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Search Student Profiles</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <main class="result-page">
        <section class="result-intro">
            <h1>Search <em>Profile.</em></h1>
        </section>
        <section class="profile-card">
            <form action="${pageContext.request.contextPath}/search-profile" method="GET">
                <div class="detail-grid">
                    <div class="detail-item full-width">
                        <label for="keyword" class="detail-label">NAME OR STUDENT ID</label>
                        <input type="text" id="keyword" name="keyword" value="<c:out value='${keyword}'/>" placeholder="Enter name or student ID" required>
                    </div>
                   <button type="submit" class="button-primary">Search </button>
                </div>
            </form>
            <c:if test="${not empty keyword}">
                <div class="search-results">
                    <h2>Search Results</h2>
                    <p class="profile-subtitle">Matching profiles: <c:out value="${profiles.size()}" /></p>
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
                                </div>
                            </c:forEach>
                        </c:when>
                        <c:otherwise>
                            <p>No matching student profiles found.</p>
                        </c:otherwise>
                    </c:choose>
                </div>
            </c:if>
            <div class="result-actions">
                <a href="${pageContext.request.contextPath}/index.html" class="button-primary">Back to home ←</a>
                <a href="${pageContext.request.contextPath}/view-profiles" class="button-primary">View all profiles →</a>
            </div>
        </section>
    </main>
</body>
</html>
