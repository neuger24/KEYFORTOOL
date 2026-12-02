package control;

import model.Utente;
import dao.UtenteDAO;
import util.HashPassword;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Date;


@WebServlet("/RegistrazioneServlet")
public class RegistrazioneServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Recupero dei parametri dalla form-
		String username = request.getParameter("username").trim();
		String email = request.getParameter("email").trim();
        String nome = request.getParameter("nome").trim();
        String cognome = request.getParameter("cognome").trim();
		String dataDiNascita = request.getParameter("data_di_nascita").trim();
        String password = request.getParameter("password").trim();
        String confirmPassword = request.getParameter("confirmPassword").trim();
        String terms = request.getParameter("terms");

        // Validazione lato server-
        if (nome.isEmpty() || cognome.isEmpty() || email.isEmpty() ||
            password.isEmpty() || confirmPassword.isEmpty() || username.isEmpty() || dataDiNascita.isEmpty() ||
			terms == null) {
            request.setAttribute("erroreRegistrazione", "Compila tutti i campi richiesti e accetta i termini.");
            request.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(request, response);
            return;
        }

        if (!password.equals(confirmPassword)) {
            request.setAttribute("erroreRegistrazione", "Le password non coincidono.");
            request.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(request, response);
            return;
        }

        if (password.length() < 8) {
            request.setAttribute("erroreRegistrazione", "La password deve essere di almeno 8 caratteri.");
            request.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(request, response);
            return;
        }

        try {
            	UtenteDAO dao = new UtenteDAO();

            	// Controllo se l'email esiste già-
            	if (dao.emailEsistente(email)) {
                    request.setAttribute("erroreRegistrazione", "Questa email è già registrata. Prova ad accedere.");
                    request.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(request, response);
                    return;
            	}
           

            	// Hash della password-
            	String hashedPassword = HashPassword.hashPassword(password);
            	

            	// Creazione dell'utente-
            	Date data = Date.valueOf(dataDiNascita);
            	
            	Utente u = new Utente();
            	u.setUsername(username);
            	u.setEmail(email);
            	u.setPassword(hashedPassword);
            	u.setNome(nome);
            	u.setCognome(cognome);
            	u.setData_di_nascita(data);
            	
            

            	// Inserimento in DB-
            	
            	boolean salvaUtente = dao.salvaUtente(u);
            

            	// Registrazione avvenuta, redirect a login con messaggio-
            	if (salvaUtente) {
                    request.setAttribute("messaggioSuccesso", "Nuovo account creato! Effettua il login per iniziare.");
                    request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
                } else {
                    request.setAttribute("erroreRegistrazione", "Errore nel salvataggio dei dati. Riprova.");
                    request.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(request, response);
                }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Errore del server. Riprova più tardi.");
            request.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Se l'utente è già loggato, redirect alla home
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("utente") != null) {
            response.sendRedirect(request.getContextPath() + "/HomeServlet");
        } else {
            request.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(request, response);
        }
    }
}
