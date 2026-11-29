# Automação de Testes Web com Selenium e Java

## 1. Visão geral do projeto

Projeto de automação de testes Web com Selenium e Java, aplicando práticas de organização e reutilização de componentes, além de validação funcional em diferentes navegadores.

## 2. Objetivos

Desenvolver uma solução de automação de testes Web, priorizando:

- Automação de fluxos funcionais de autenticação.
- Validação de comportamentos positivos e negativos.
- Reutilização e manutenibilidade dos componentes.
- Organização dos cenários e rastreabilidade por identificadores.
- Execução em diferentes navegadores.
- Integração com pipeline de CI/CD.

## 3. Aplicação sob teste

[SauceDemo](https://www.saucedemo.com/), aplicação de demonstração de comércio eletrônico.

## 4. Tecnologias utilizadas

- **Selenium 4.54.0:** framework de automação de testes Web.
- **Java 25:** linguagem utilizada no desenvolvimento dos testes.
- **TestNG 7.12.0:** framework para organização e execução dos testes.
- **Hamcrest 3.0:** biblioteca utilizada nas verificações e assertions.
- **Gradle 8.3:** ferramenta de gerenciamento de dependências e build.
- **Git:** controle de versão.
- **GitHub Actions:** ferramenta de CI/CD.

## 5. Estratégia de testes

A estratégia contempla a automação dos fluxos de autenticação da aplicação SauceDemo, considerando cenários positivos e negativos.

Na implementação, são adotadas práticas que favorecem a organização e a manutenibilidade:

- Utilização do padrão Page Object Model.
- Separação entre configuração do ambiente, páginas e implementação dos testes.
- Utilização de esperas explícitas para sincronização com a interface.
- Preferência por seletores baseados em atributos `data-test`.
- Validação dos resultados utilizando Hamcrest.
- Identificação dos cenários por meio de IDs, como CT-001 e CT-002.
- Execução independente dos testes, com inicialização e encerramento do WebDriver por método de teste.

## 6. Escopo de testes

O escopo atualmente implementado contempla os seguintes cenários de autenticação:

| ID | Cenário | Tipo |
|---|---|---|
| CT-001 | Realizar login com sucesso | Positivo |
| CT-002 | Realizar login com senha incorreta | Negativo |
| CT-003 | Realizar login com usuário inexistente | Negativo |
| CT-004 | Realizar login com usuário e senha vazios | Negativo |
| CT-005 | Realizar login com usuário vazio | Negativo |
| CT-006 | Realizar login com senha vazia | Negativo |
| CT-007 | Realizar login com usuário bloqueado | Negativo |

## 7. Arquitetura do projeto

A automação utiliza o padrão **Page Object Model (POM)** para separar os elementos e as interações da interface da implementação dos testes.

A arquitetura está organizada em componentes com responsabilidades específicas:

- **Tests:** implementação dos cenários automatizados e respectivas validações.
- **Pages:** encapsulamento dos elementos e das interações com as páginas da aplicação.
- **BasePage:** disponibilização de métodos compartilhados para interação com elementos e sincronização.
- **BaseTest:** estrutura compartilhada para configuração e encerramento do WebDriver.
- **TestNG XML:** configurações de execução por navegador e execução paralela.

## 8. Estrutura do projeto

```text
selenium-web-test/
│
├── src/
│   └── test/
│       ├── java/
│       │   └── br/com/selenium/
│       │       ├── pages/
│       │       │   ├── BasePage.java
│       │       │   ├── LoginPage.java
│       │       │   └── InventoryPage.java
│       │       │
│       │       └── tests/
│       │           ├── BaseTest.java
│       │           └── LoginTest.java
│       │
│       └── resources/
│           ├── chrome_test.xml
│           ├── firefox_test.xml
│           ├── edge_test.xml
│           ├── headless_test.xml
│           └── multi_browser_test.xml
│
├── .github/
│   └── workflows/
│       └── ci.yml
│
├── .gitignore
├── build.gradle
├── settings.gradle
└── README.md
```

## 9. Pré-requisitos

A execução dos testes requer a configuração do ambiente e a disponibilidade dos navegadores utilizados.

**Ferramentas e dependências:**

Para executar os testes localmente, são necessários:

- Java Development Kit (JDK) 25.
- Gradle 8.3 ou superior.
- Git.
- Google Chrome para execução no Chrome.
- Mozilla Firefox para execução no Firefox.
- Microsoft Edge para execução no Edge.

O gerenciamento dos drivers dos navegadores é realizado pelo Selenium Manager, integrado ao Selenium, não sendo necessária a instalação manual de ferramentas adicionais para essa finalidade.

## 10. Instalação e configuração

**Clonar o repositório:**

```bash
git clone https://github.com/LevyMarcelo/selenium-web-test
```

**Acessar o diretório:**

```bash
cd selenium-web-test
```

**Preparar o projeto:**

Importar o projeto na IDE e aguardar a resolução das dependências do Gradle.

## 11. Execução dos testes

O projeto utiliza arquivos XML do TestNG para configurar a execução dos testes por navegador.

As configurações estão disponíveis em `src/test/resources/`:

| Suíte | Configuração |
|---|---|
| `chrome_test.xml` | Execução no Google Chrome |
| `firefox_test.xml` | Execução no Mozilla Firefox |
| `edge_test.xml` | Execução no Edge |
| `headless_test.xml` | Execução do Chrome em modo headless |
| `multi_browser_test.xml` | Execução paralela em diferentes navegadores |

**Execução pelo Gradle:**

```bash
# Google Chrome
gradle test -Psuite=chrome_test

# Mozilla Firefox
gradle test -Psuite=firefox_test

# Edge
gradle test -Psuite=edge_test

# Chrome Headless
gradle test -Psuite=headless_test -Dheadless=true

# Execução paralela em múltiplos navegadores
gradle test -Psuite=multi_browser_test
```

A suíte `multi_browser_test.xml` configura a execução paralela em três threads, contemplando os navegadores Chrome, Firefox e Microsoft Edge.

**Execução pela IDE IntelliJ IDEA:**

Também é possível executar as suítes diretamente pela IDE:

1. Abrir o projeto na IDE.
2. Acessar `src/test/resources/`.
3. Selecionar o arquivo XML desejado.
4. Executar a suíte utilizando o TestNG.

## 12. Integração contínua (CI/CD)

O projeto utiliza GitHub Actions para automatizar a execução dos testes em um ambiente de integração contínua.

A execução na pipeline utiliza o Chrome em modo Headless, permitindo a validação automatizada dos cenários sem necessidade de interface gráfica.

Os relatórios de execução são disponibilizados como artefatos da pipeline, permitindo consultar os resultados após cada execução.

## 13. Resultados e relatórios

Os resultados dos testes são disponibilizados nos relatórios gerados durante a execução pelo Gradle:

- **Relatório HTML:** `build/reports/tests/test/`
- **Resultados XML:** `build/test-results/test/`
