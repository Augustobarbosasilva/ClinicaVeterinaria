package br.com.clinicaveterinaria;


   public class Gato extends AnimalBase {
    private boolean gostaDeCaixa;
    public Gato(String nome, String raca, int idade, boolean gostaDeCaixa) {
        super(nome, raca, idade);
        this.gostaDeCaixa = gostaDeCaixa;
    }
    @Override
    public void emitirSom() {
        System.out.println(getNome() + " diz: Miau!");
    }
    @Override
    public String toString() {
        String caixa = this.gostaDeCaixa ? "Sim" : "Não";
        return "[Gato] " + super.toString() + " | Gosta de caixa: " + caixa;
    }
    public boolean isGostaDeCaixa() {
        return this.gostaDeCaixa;
     



    }
}
