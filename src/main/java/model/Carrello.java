package model;


import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class Carrello implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Map<Integer, ElementoCarrello> elementi = new LinkedHashMap<>();

    public void aggiungiProdotto(Prodotto prodotto, int quantita) {
        if (prodotto == null || quantita <= 0) {
            return;
        }
        int id = prodotto.getId_prodotto();
        ElementoCarrello esistente = elementi.get(id);
        if (esistente != null) {
            esistente.setProdotto(prodotto);
            esistente.setQuantita(esistente.getQuantita() + quantita);
        } else {
            elementi.put(id, new ElementoCarrello(prodotto, quantita));
        }
    }

    public void aggiornaQuantita(int idProdotto, int nuovaQuantita) {
        if (!elementi.containsKey(idProdotto)) {
            return;
        }
        if (nuovaQuantita <= 0) {
            elementi.remove(idProdotto);
        } else {
            elementi.get(idProdotto).setQuantita(nuovaQuantita);
        }
    }

    public void rimuoviProdotto(int idProdotto) {
        elementi.remove(idProdotto);
    }

    public void svuota() {
        elementi.clear();
    }

    public boolean isVuoto() {
        return elementi.isEmpty();
    }

    public Collection<ElementoCarrello> getElementi() {
        return Collections.unmodifiableCollection(elementi.values());
    }

    public int getNumeroTotaleArticoli() {
        int totale = 0;
        for (ElementoCarrello item : elementi.values()) {
            totale += item.getQuantita();
        }
        return totale;
    }

    public double getTotale() {
        double totale = 0.0;
        for (ElementoCarrello item : elementi.values()) {
            totale += item.getSubtotale();
        }
        return totale;
    }

	@Override
	public String toString() {
		return "Carrello [elementi=" + elementi + "]";
	}
    
    
}