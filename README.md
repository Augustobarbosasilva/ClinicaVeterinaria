# 🐾 Clínica Veterinária

Sistema desenvolvido em **Java** para o gerenciamento e cadastro de pacientes de uma clínica veterinária, utilizando conceitos de **Programação Orientada a Objetos (POO)** e persistência de dados em arquivo de texto.

---

## 📋 Funcionalidades

* **Cadastro de Animais:** Registro de pacientes com dados específicos para diferentes espécies (Cachorros e Gatos).
* **Herança e Polimorfismo:** Estrutura baseada em uma classe mãe (`AnimalBase`) estendida pelas subclasses (`Cachorro` e `Gato`).
* **Persistência de Dados:** Gravação e leitura automática dos registros em arquivo local (`Paciente.txt`).

---

## 🗂️ Estrutura do Projeto

```text
ClinicaVeterinaria/
├── Src/
│   ├── ClinicaVeterinaria.java          # Classe principal (execução do sistema)
│   └── brcomclinicaveterinaria/
│       ├── AnimalBase.java              # Classe base com atributos e métodos comuns
│       ├── Cachorro.java                # Subclasse específica para cães
│       └── Gato.java                    # Subclasse específica para gatos
├── .gitignore                           # Arquivos e pastas ignorados pelo Git
└── README.md                            # Documentação do projeto
```

---

## 🛠️ Tecnologias Utilizadas

* **Java (JDK)** — Linguagem principal do projeto
* **Programação Orientada a Objetos (POO)** — Herança, encapsulamento e polimorfismo
* **Manipulação de Arquivos (`java.io`)** — Persistência dos dados em `.txt`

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

2. **Acesse a pasta do projeto:**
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

*(Nota: Ao executar o sistema, o arquivo `Paciente.txt` será criado automaticamente na raiz do projeto para armazenar os cadastros).*

---

## 👤 Autor

Desenvolvido por **Augusto Barbosa** — [GitHub](https://github.com)
