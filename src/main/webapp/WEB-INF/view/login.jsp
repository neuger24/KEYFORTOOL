<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Accedi - KeyForTool</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/main.css">
    <script src="${pageContext.request.contextPath}/scripts/login.js" defer></script>
</head>
<body>
    <header>
        <div class="brand">
            <a href="${pageContext.request.contextPath}/HomeServlet">KeyForTool</a>
        </div>
        <nav aria-label="Navigazione principale">
            <ul>
                <li><a href="${pageContext.request.contextPath}/HomeServlet">Home</a></li>
                <li><a href="${pageContext.request.contextPath}/ElencoProdotti">Catalogo</a></li>
                <li><a href="${pageContext.request.contextPath}/Carrello">Carrello</a></li>
            </ul>
        </nav>
    </header>

    <main class="auth-container">
        <section aria-labelledby="login-heading">
            <h1 id="login-heading">Accedi al tuo account</h1>

            <% String erroreServer = (String) request.getAttribute("errore"); %>
            <div id="serverError" class="form-error" role="alert">
                <%= (erroreServer != null) ? erroreServer : "" %>
            </div>

            <form id="loginForm" action="${pageContext.request.contextPath}/LoginServlet" method="post" novalidate>
                <div class="form-group">
                    <label for="email">Email</label>
                    <input type="email" id="email" name="email" autocomplete="email" required>
                    <span id="emailError" class="field-error" aria-live="polite"></span>
                </div>

                <div class="form-group">
                    <label for="password">Password</label>
                    <input type="password" id="password" name="password" autocomplete="current-password" required>
                    <span id="passwordError" class="field-error" aria-live="polite"></span>
                </div>

                <button type="submit" id="loginSubmit">Accedi</button>
            </form>

            <p class="auth-switch">
                Non hai ancora un account?
                <a href="${pageContext.request.contextPath}/RegistrazioneServlet">Registrati</a>
            </p>
        </section>
    </main>

    <footer>
        <p>KeyForTool - Chiavi di attivazione software</p>
    </footer>
</body>
</html>