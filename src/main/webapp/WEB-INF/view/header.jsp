<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="model.Utente" %>
<%
    Utente utenteCorrente = (session != null) ? (Utente) session.getAttribute("utente") : null;
    boolean isAdmin = (utenteCorrente != null && utenteCorrente.getRuolo() == 1);
%>
<header class="site-header">
    <div class="header-logo">
        <a href="${pageContext.request.contextPath}/HomeServlet">
            <img src="${pageContext.request.contextPath}/images/logo.png" alt="KeyForTool Logo">
            <span>KeyForTool</span>
        </a>
    </div>

    <nav class="header-nav" aria-label="Menu di navigazione">
        <ul>
            <li><a href="${pageContext.request.contextPath}/HomeServlet">Home</a></li>
            <li><a href="${pageContext.request.contextPath}/ElencoProdotti">Catalogo</a></li>
            <% if (isAdmin) { %>
                <li><a href="${pageContext.request.contextPath}/AdminDashboard">Area Admin</a></li>
            <% } %>
        </ul>
    </nav>

    <div class="header-actions">
        <a href="${pageContext.request.contextPath}/Carrello" class="icon-link" aria-label="Carrello">
            Carrello
        </a>

        <% if (utenteCorrente == null) { %>
            <a href="${pageContext.request.contextPath}/LoginServlet" class="icon-link">Accedi</a>
            <a href="${pageContext.request.contextPath}/RegistrazioneServlet" class="icon-link">Registrati</a>
        <% } else { %>
            <a href="${pageContext.request.contextPath}/Profilo" class="icon-link">
                Ciao, <%= utenteCorrente.getUsername() %>
            </a>
            <a href="${pageContext.request.contextPath}/Logout" class="icon-link">Esci</a>
        <% } %>
    </div>
</header>
