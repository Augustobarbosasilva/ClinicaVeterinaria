package br.com.clinicaveterinaria;

    public class Cachorro extends AnimalBase {
    private String porte;
    public Cachorro(String nome, String raca, int idade, String porte) {
        super(nome, raca, idade);
        this.porte = porte;
    }
    @Override
    public void emitirSom() {
        System.out.println(getNome() + " diz: Au au!");
    }
    @Override
    public String toString() {
        return "[Cachorro] " + super.toString() + " | Porte: " + this.porte;
    }
    public String getPorte() {
        return this.porte;
    }
    public void setPorte(String porte) {
        this.porte = porte;
    }
}

