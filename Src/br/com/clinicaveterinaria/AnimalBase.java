package br.com.clinicaveterinaria;

// A palavra 'abstract' impede que criem objetos diretos de AnimalBase
public abstract class AnimalBase {
    private String nome;
    private String raca;
    private int idade;
    public AnimalBase() {
    }
    public AnimalBase(String nome, String raca, int idade) {
        this.nome = nome;
        this.raca = raca;
        // Chama o setter para garantir que a validação rode também no construtor
        this.setIdade(idade);
    }
    // Método abstrato: obriga toda classe filha a criar sua própria versão
    public abstract void emitirSom();
    @Override
    public String toString() {
        return "Nome: " + this.nome + " | Raça: " + this.raca + " | Idade: " + this.idade + " anos";
    }
    public String getNome() {
        return this.nome;
    }
    public void setNome(String nome) {
        if (nome != null && !nome.trim().isEmpty()) {
            this.nome = nome;
        } else {
            System.out.println("Erro: O nome não pode ficar em branco.");
        }
    }
    public String getRaca() {
        return this.raca;
    }
    public void setRaca(String raca) {
        this.raca = raca;
    }
    public int getIdade() {
        return this.idade;
    }
    // Validação: impede idades negativas
    public void setIdade(int idade) {
        if (idade >= 0) {
            this.idade = idade;
        } else {
            System.out.println("Aviso: Idade inválida (" + idade + "). Definida como 0.");
            this.idade = 0;
        }
    }

}
