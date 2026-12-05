# 🐾 Clínica Veterinária

Sistema de console desenvolvido em **Java** para o gerenciamento de pacientes de uma clínica veterinária, aplicando conceitos de **Programação Orientada a Objetos (POO)** e persistência de dados em arquivo de texto.

---

## 📋 Funcionalidades do Menu

O sistema conta com um menu interativo no terminal com as seguintes opções:

1. **Cadastrar Cachorro:** Registra um novo cão no sistema com suas informações específicas.
2. **Cadastrar Gato:** Registra um novo gato no sistema com suas informações específicas.
3. **Listar todos os animais:** Exibe todos os pacientes cadastrados na clínica.
4. **Buscar animal pelo nome:** Localiza e mostra os dados de um paciente específico.
5. **Remover animal pelo nome:** Exclui o cadastro de um paciente a partir do nome informado.
6. **Sair:** Encerra a execução do programa.

---

## 🗂️ Estrutura do Projeto

```text
ClinicaVeterinaria/
├── Src/
│   ├── ClinicaVeterinaria.java          # Classe principal com o menu e fluxo de execução
│   └── brcomclinicaveterinaria/
│       ├── AnimalBase.java              # Classe mãe com atributos e métodos comuns
│       ├── Cachorro.java                # Subclasse específica para cães
│       └── Gato.java                    # Subclasse específica para gatos
├── .gitignore                           # Arquivos e pastas ignorados pelo Git
└── README.md                            # Documentação do projeto
```

---

## 🛠️ Tecnologias e Conceitos Aplicados

* **Java (JDK)** — Linguagem principal do projeto
* **Programação Orientada a Objetos (POO)** — Herança (`AnimalBase` -> `Cachorro` e `Gato`), encapsulamento e polimorfismo
* **Manipulação de Arquivos (`java.io`)** — Persistência automática dos cadastros no arquivo local `Paciente.txt`

---

## 🚀 Como Executar o Projeto

### Pré-requisitos
* Ter o **Java JDK** (versão 8 ou superior) instalado na máquina.
* Git instalado para clonar o repositório.

### Passo a passo

1. **Clone o repositório:**
   ```bash
   git clone https://github.com
   ```

2. **Acesse a pasta do código-fonte:**
   ```bash
   cd ClinicaVeterinaria/Src
   ```

3. **Compile os arquivos Java:**
   ```bash
   javac ClinicaVeterinaria.java brcomclinicaveterinaria/*.java
   ```

4. **Execute o programa:**
   ```bash
   java ClinicaVeterinaria
   ```

*(Nota: Ao utilizar o sistema, o arquivo `Paciente.txt` é gerado automaticamente na raiz do projeto para armazenar os registros localmente).*

---

## 👤 Autor

Desenvolvido por **Augusto Barbosa** — [GitHub](https://github.com)
