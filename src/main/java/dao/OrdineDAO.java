package dao;

import model.Elementi;
import model.Ordine;
import model.Prodotto;
import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Carrello;
import model.ElementoCarrello;


//gestiamo anche ElementiDAO
public class OrdineDAO {
    private static final String NOME_TABELLA = "ordine";
    private static final String NOME_S_TABELLA = "elementi";




    public List<Elementi> getEelmentiOrdine(int id_ordine){

        List<Elementi> EOrdinati = new ArrayList<>();
        String query = "SELECT * FROM " + NOME_S_TABELLA +" WHERE id_prodottoK = ? ";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    Elementi model = new Elementi();

                    model.setId_prodottoK(resultSet.getInt("id_prodottoK"));
                    model.setId_ordineK(resultSet.getInt("id_ordineK"));
                    model.setN_elementi(resultSet.getInt("n_elementi"));
                    model.setTot_parziale(resultSet.getDouble("tot_parziale"));
                    EOrdinati.add(model);

                }
            }

        } catch (SQLException e) {
            System.err.println("Errore : " + e.getMessage());
        }
        return EOrdinati;
    }

    public List<Ordine> getOrdiniCliente(int id_clienteKK){

        List<Ordine> LOrdini = new ArrayList<>();
        String query = "SELECT * FROM " + NOME_S_TABELLA +" WHERE id_clienteKK = ? ";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    Ordine model = new Ordine();

                    model.setId_ordine(resultSet.getInt("id_ordine"));
                    model.setId_clienteKK(resultSet.getInt("id_clienteKK"));
                    model.setData(resultSet.getDate("data"));
                    model.setTotale(resultSet.getDouble("totale"));
                    LOrdini.add(model);

                }
            }

        } catch (SQLException e) {
            System.err.println("Errore : " + e.getMessage());
        }
        return LOrdini;
    }

    public int salvaOrdineDaCarrello(int idCliente, Carrello carrello) throws SQLException {
        if (carrello == null || carrello.isVuoto()) {
            throw new IllegalArgumentException("Il carrello è vuoto.");
        }

        String insertOrdineSQL = "INSERT INTO " + NOME_TABELLA + " (id_clienteKK, data, totale) VALUES (?, ?, ?)";
        String insertElementiSQL = "INSERT INTO " + NOME_S_TABELLA + " (id_prodottoK, id_ordineK, n_elementi, tot_parziale) VALUES (?, ?, ?, ?)";

        Connection connection = null;
        try {
            connection = DBConnection.getConnection();
            connection.setAutoCommit(false);

            int idOrdineGenerato = -1;

            // 1. Inserimento della testata dell'ordine
            try (PreparedStatement psOrdine = connection.prepareStatement(insertOrdineSQL, Statement.RETURN_GENERATED_KEYS)) {
                psOrdine.setInt(1, idCliente);
                psOrdine.setDate(2, new java.sql.Date(System.currentTimeMillis()));
                psOrdine.setDouble(3, carrello.getTotale());

                int righeOrdine = psOrdine.executeUpdate();
                if (righeOrdine == 0) {
                    throw new SQLException("Creazione ordine fallita, nessuna riga inserita.");
                }

                try (ResultSet generatedKeys = psOrdine.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        idOrdineGenerato = generatedKeys.getInt(1);
                    } else {
                        throw new SQLException("Creazione ordine fallita, nessun ID generato.");
                    }
                }
            }

            // 2. Inserimento delle righe d'ordine (congela prezzo e quantità)
            try (PreparedStatement psElementi = connection.prepareStatement(insertElementiSQL)) {
                for (ElementoCarrello item : carrello.getElementi()) {
                    psElementi.setInt(1, item.getProdotto().getId_prodotto());
                    psElementi.setInt(2, idOrdineGenerato);
                    psElementi.setInt(3, item.getQuantita());
                    psElementi.setDouble(4, item.getSubtotale());
                    psElementi.addBatch();
                }
                psElementi.executeBatch();
            }

            // 3. Conferma della transazione
            connection.commit();
            return idOrdineGenerato;

        } catch (SQLException e) {
            if (connection != null) {
                try {
                    connection.rollback();
                } catch (SQLException rollbackEx) {
                    rollbackEx.addSuppressed(e);
                    throw rollbackEx;
                }
            }
            throw e;
        } finally {
            if (connection != null) {
                try {
                    connection.setAutoCommit(true);
                    connection.close();
                } catch (SQLException closeEx) {
                    closeEx.printStackTrace();
                }
            }
        }
    }


}
