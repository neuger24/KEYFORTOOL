package model;


import java.io.Serializable;

public class ElementoCarrello implements Serializable {
    private static final long serialVersionUID = 1L;

    private Prodotto prodotto;
    private int quantita;

    public ElementoCarrello() {
    }

    public ElementoCarrello(Prodotto prodotto, int quantita) {
        this.prodotto = prodotto;
        this.quantita = quantita;
    }

    public Prodotto getProdotto() {
        return prodotto;
    }

    public void setProdotto(Prodotto prodotto) {
        this.prodotto = prodotto;
    }

    public int getQuantita() {
        return quantita;
    }

    public void setQuantita(int quantita) {
        this.quantita = quantita;
    }

    public double getSubtotale() {
        if (prodotto == null || quantita <= 0) {
            return 0.0;
        }
        return prodotto.getPrezzo() * quantita;
    }

    public Elementi toElementi(int idOrdine) {
        return new Elementi(
                prodotto.getId_prodotto(),
                idOrdine,
                quantita,
                getSubtotale()
        );
    }

	@Override
	public String toString() {
		return "ElementoCarrello [prodotto=" + prodotto + ", quantita=" + quantita + "]";
	}
    
    
    
}