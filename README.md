<div align="center">

# 🛒 Automação Selenium + Java + Cucumber

**Projeto de treinamento de automação de testes para o EstoqueLab**

<br>

<a href="https://estoquelab.netlify.app/" target="_blank">
  <img src="https://img.shields.io/badge/🌐_Aplicação-EstoqueLab-0F172A?style=for-the-badge" alt="EstoqueLab" />
</a>

<br><br>

<img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java" />
<img src="https://img.shields.io/badge/Selenium-43B02A?style=for-the-badge&logo=selenium&logoColor=white" alt="Selenium" />
<img src="https://img.shields.io/badge/Cucumber-23D96C?style=for-the-badge&logo=cucumber&logoColor=white" alt="Cucumber" />
<img src="https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven" />
<img src="https://img.shields.io/badge/JUnit-25A162?style=for-the-badge&logo=junit5&logoColor=white" alt="JUnit" />

<br><br>

<img src="https://img.shields.io/badge/BDD-Gherkin-38BDF8?style=flat-square" alt="BDD" />
<img src="https://img.shields.io/badge/Padrão-Page_Object_Model-38BDF8?style=flat-square" alt="POM" />
<img src="https://img.shields.io/badge/Testes-E2E_Web-38BDF8?style=flat-square" alt="E2E" />

</div>

---

## 📌 Sobre o projeto

Este projeto tem como objetivo praticar automação de testes web de ponta a ponta no **[EstoqueLab](https://estoquelab.netlify.app/)**, um sistema educacional de estoque criado para treinamento de QA. Os testes usam **Java**, **Selenium WebDriver**, **Cucumber** e a abordagem **BDD (Behavior Driven Development)**.

Os cenários são escritos em **Gherkin** e executados no navegador pelo Selenium. Os Page Objects usam atributos explícitos dos elementos, como `name` e `id`, e compartilham ações e esperas comuns por meio de `BasePage`.

Atualmente, o projeto cobre login, cadastro de produtos e registro de movimentações de estoque. Antes de cada cenário, o hook realiza o login com as credenciais de demonstração (`admin` / `123456`). O cenário de movimentação cadastra um produto de apoio, registra uma saída e valida a mensagem e a presença do produto na grade. O EstoqueLab é um ambiente de simulação: os dados são temporários e devem ser fictícios.

---

## ✨ Destaques

- 🥒 **Cenários em Gherkin** legíveis por qualquer pessoa do time
- 🧱 **Organização em camadas** (features, steps e páginas)
- ⚙️ **Gerenciamento de dependências com Maven**
- ✅ **Execução e asserções com JUnit**
- 🏷️ **Execução por tags**, para rodar só o que for necessário
- 📊 **Relatórios do Cucumber** com o resultado dos cenários

---

## 🛠️ Tecnologias

| Categoria | Ferramenta |
|---|---|
| Linguagem | Java |
| Automação Web | Selenium WebDriver |
| BDD | Cucumber + Gherkin |
| Gerenciador de build | Maven |
| Framework de testes | JUnit |
| Aplicação testada | [EstoqueLab](https://estoquelab.netlify.app/) |

---

## 📁 Estrutura do projeto

```
.
├── src
│   └── test
│       ├── java
│       │   ├── base/         # Ações e esperas comuns dos Page Objects
│       │   ├── login/        # Página, passos e runner do Cucumber
│       │   ├── movimentacoes/# Página, passos e runner de movimentações
│       │   ├── produto/      # Página, passos, factory e runner de produtos
│       │   └── utils/        # Driver do navegador e hooks
│       └── resources
│           ├── login/        # Cenários de login em Gherkin
│           ├── movimentacoes/# Cenários de movimentação em Gherkin
│           └── produto/      # Cenários de produto em Gherkin
└── pom.xml                   # Dependências e configuração do projeto
```

---

## 🥒 Cenários automatizados

```gherkin
# language: pt
@movimentacoes
Funcionalidade: Lancar uma movimentacao de estoque

  Cenario: Realizar uma movimentacao de estoque do tipo saida com sucesso
    Dado que possuo um produto cadastrado
    E que estou na tela de movimentacoes de estoque
    E seleciono o produto
    E seleciono o tipo da movimentacao saida
    E seleciono a quantidade do produto
    E seleciono o motivo da movimentacao
    Quando clico no botao registrar movimentacao
    Entao deve exibir a mensagem "Saída registrada com sucesso!"
    E deve aparecer o registro da movimentacao na grid
```

O produto usado pelo cenário é criado pela `ProdutoFactory`. Os Page Objects de login, produto e movimentações herdam de `BasePage`, que centraliza operações reutilizáveis como cliques, preenchimento de campos, seleção em combos, leitura de toast e espera por texto na grade.

---

## 🚀 Como executar

### Pré-requisitos

Antes de começar, tenha instalado:

- ☕ [JDK](https://adoptium.net/) 21 ou superior
- 📦 [Maven](https://maven.apache.org/)
- 🌐 Google Chrome

Confira as instalações:

```bash
java -version
mvn -version
```

### Instalação

```bash
# Clone o repositório
git clone https://github.com/Alissongdb/selenium-automationpratice-frontend.git

# Entre na pasta do projeto
cd selenium-automationpratice-frontend

# Execute os cenários
mvn test
```

### Rodando os testes

| Objetivo | Comando |
|---|---|
| Executar todos os cenários | `mvn test` |
| Limpar e executar | `mvn clean test` |
| Executar cenário de login | `mvn -Dtest=LoginRunCucumber test` |
| Executar cenário de novo produto | `mvn -Dtest=ProdutoRunCucumber test` |
| Executar cenário de movimentações | `mvn -Dtest=MovimentacoesRunCucumber test` |
| Executar um cenário por nome | `mvn test -Dcucumber.filter.name="Cadastrar um novo produto"` |

---

## 📊 Relatórios

Ao final da execução, o Cucumber gera relatórios HTML na pasta `target/`: `cucumber-login-report.html`, `cucumber-produto-report.html` e `cucumber-movimentacoes-report.html`.

---

## 🔭 Próximos passos

- [ ] Integrar a execução ao **GitHub Actions** (CI/CD)
- [ ] Adicionar **screenshots automáticos** em caso de falha
- [ ] Ampliar a cobertura com novos fluxos de estoque
- [ ] Executar em **modo headless** na pipeline

---

## 👨‍💻 Autor

<div align="center">

**Alisson Gabriel Dal Bosco**
QA Engineer | Automação de Testes

<a href="https://www.linkedin.com/in/Alissongdb" target="_blank">
  <img src="https://img.shields.io/badge/LinkedIn-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white" alt="LinkedIn" />
</a>
<a href="https://github.com/Alissongdb" target="_blank">
  <img src="https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white" alt="GitHub" />
</a>

<br><br>

⭐ Se este projeto te ajudou ou te inspirou, deixe uma estrela no repositório!

</div>
