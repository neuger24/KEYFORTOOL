<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Registrazione - KeyForTool</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/main.css">
    <script src="${pageContext.request.contextPath}/scripts/register.js" defer></script>
</head>
<body>

    <jsp:include page="/WEB-INF/view/header.jsp" />

    <main class="auth-container">
        <section aria-labelledby="register-heading">
            <h1 id="register-heading">Crea il tuo account</h1>

            <%
                String erroreReg = (String) request.getAttribute("erroreRegistrazione");
                if (erroreReg == null) {
                    erroreReg = (String) request.getAttribute("error");
                }
            %>
            <div id="serverError" class="form-error" role="alert">
                <%= (erroreReg != null) ? erroreReg : "" %>
            </div>

            <form id="registerForm" action="${pageContext.request.contextPath}/RegistrazioneServlet" method="post" novalidate>
                <div class="form-group">
                    <label for="username">Username</label>
                    <input type="text" id="username" name="username" required>
                    <span id="usernameError" class="field-error" aria-live="polite"></span>
                </div>

                <div class="form-group">
                    <label for="email">Email</label>
                    <input type="email" id="email" name="email" autocomplete="email" required>
                    <span id="emailError" class="field-error" aria-live="polite"></span>
                </div>

                <div class="form-group">
                    <label for="nome">Nome</label>
                    <input type="text" id="nome" name="nome" autocomplete="given-name" required>
                    <span id="nomeError" class="field-error" aria-live="polite"></span>
                </div>

                <div class="form-group">
                    <label for="cognome">Cognome</label>
                    <input type="text" id="cognome" name="cognome" autocomplete="family-name" required>
                    <span id="cognomeError" class="field-error" aria-live="polite"></span>
                </div>

                <div class="form-group">
                    <label for="data_di_nascita">Data di nascita</label>
                    <input type="date" id="data_di_nascita" name="data_di_nascita" autocomplete="bday" required>
                    <span id="dataError" class="field-error" aria-live="polite"></span>
                </div>

                <div class="form-group">
                    <label for="password">Password</label>
                    <input type="password" id="password" name="password" autocomplete="new-password" required>
                    <span id="passwordError" class="field-error" aria-live="polite"></span>
                </div>

                <div class="form-group">
                    <label for="confirmPassword">Conferma password</label>
                    <input type="password" id="confirmPassword" name="confirmPassword" autocomplete="new-password" required>
                    <span id="confirmPasswordError" class="field-error" aria-live="polite"></span>
                </div>

                <div class="form-group form-check">
                    <input type="checkbox" id="terms" name="terms" value="accettato" required>
                    <label for="terms">Accetto i termini e le condizioni del servizio</label>
                    <span id="termsError" class="field-error" aria-live="polite"></span>
                </div>

                <button type="submit" id="registerSubmit">Registrati</button>
            </form>

            <p class="auth-switch">
                Hai già un account?
                <a href="${pageContext.request.contextPath}/LoginServlet">Accedi</a>
            </p>
        </section>
    </main>

    <jsp:include page="/WEB-INF/view/footer.jsp" />

</body>
</html>