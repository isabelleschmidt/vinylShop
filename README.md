# Vinyl Shop — Sistema de Locação de Discos

## Sobre o projeto

A Vinyl Shop é um sistema de gerenciamento de uma locadora de discos de vinil, desenvolvido em Java com integração ao banco de dados MySQL.

O projeto tem como objetivo facilitar o gerenciamento de um catálogo de discos, permitindo o cadastro, a listagem, a busca, a locação e a devolução de exemplares comuns e especiais por meio de uma interface interativa em linha de comando (CLI).

A aplicação foi desenvolvida no contexto acadêmico do curso de Sistemas de Informação, com o propósito de aplicar conceitos de Programação Orientada a Objetos, persistência de dados e integração entre aplicações Java e bancos de dados relacionais.

## Funcionalidades

### Cadastro de discos comuns

Permite cadastrar novos discos no catálogo da locadora, informando:

- Título;
- Artista;
- Gênero musical;
- Ano de lançamento;
- Preço da locação.

Cada disco recebe um identificador único gerado automaticamente pelo banco de dados e é inicialmente registrado como disponível para locação.

### Cadastro de discos especiais

Além dos atributos presentes nos discos comuns, o sistema permite cadastrar exemplares especiais com características adicionais:

- Identificação de edição limitada;
- Número da edição;
- Conteúdo extra.

Essa funcionalidade utiliza o conceito de herança, permitindo a especialização da classe Disco por meio da classe DiscoEspecial.

Os atributos comuns e específicos são armazenados em tabelas relacionadas no banco de dados.

### Listagem do catálogo

Permite visualizar todos os discos cadastrados no sistema, incluindo exemplares comuns e especiais.

A listagem recupera os registros diretamente do MySQL, apresentando suas informações, valores de locação e disponibilidade.

Por meio do polimorfismo, discos comuns e especiais podem ser armazenados e manipulados em uma mesma lista, preservando as características de cada tipo de objeto.

### Busca por título

Possibilita localizar discos a partir de seu título completo ou parcial.

A busca não diferencia letras maiúsculas de minúsculas, facilitando a localização de exemplares no catálogo.

### Busca por artista

Permite consultar os discos cadastrados de determinado artista ou grupo musical.

Assim como na busca por título, é possível utilizar apenas uma parte do nome para localizar os registros correspondentes.

### Locação de discos

Apresenta os discos disponíveis para locação, permitindo que o usuário selecione um exemplar por meio de seu identificador.

Após a confirmação da operação, a disponibilidade do disco é atualizada diretamente no banco de dados.

O sistema impede que um disco já alugado seja locado novamente enquanto não for devolvido.

### Devolução de discos

Apresenta os exemplares atualmente alugados e permite realizar sua devolução.

Ao concluir a operação, o disco volta a estar disponível no catálogo, podendo ser selecionado para uma nova locação.

### Persistência de dados

Todas as informações cadastradas e alterações de disponibilidade são armazenadas no MySQL.

Dessa forma, os registros permanecem disponíveis mesmo após o encerramento da aplicação, garantindo a continuidade do gerenciamento do catálogo.

## Interface do sistema

A interação com o sistema ocorre por meio de uma interface em linha de comando, permitindo que o usuário selecione as funcionalidades disponíveis em um menu interativo.

```text
================================
          VINYL SHOP
       Locadora de Discos
================================

1 - Cadastrar disco comum
2 - Cadastrar disco especial
3 - Listar todos os discos
4 - Buscar por título
5 - Buscar por artista
6 - Alugar disco
7 - Devolver disco
0 - Sair

================================
```

## Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java | Desenvolvimento da aplicação e implementação das regras de negócio. |
| MySQL | Armazenamento e gerenciamento dos dados. |
| JDBC | Comunicação entre a aplicação Java e o banco de dados. |
| Spring JdbcTemplate | Execução de comandos e consultas SQL. |
| Maven | Gerenciamento das dependências do projeto. |
| IntelliJ IDEA | Ambiente de desenvolvimento. |
| Git e GitHub | Controle de versionamento e armazenamento do código-fonte. |
| Draw.io | Elaboração do diagrama de classes UML. |

## Arquitetura do projeto

A aplicação foi estruturada a partir da separação de responsabilidades entre suas classes, facilitando a organização, a manutenção e a compreensão do código.

### Main

Classe responsável por iniciar a execução da aplicação e instanciar o menu principal.

### Menu

Responsável pela interação com o usuário, apresentação das opções disponíveis, recebimento das informações digitadas e direcionamento das operações para a classe Locadora.

### Locadora

Responsável por intermediar a comunicação entre a interface e a camada de persistência, organizando as operações de cadastro, listagem, busca, locação e devolução.

Também identifica o tipo de disco recebido durante o cadastro, direcionando a operação de acordo com suas características.

### Disco

Classe que representa um disco de vinil e concentra os atributos comuns aos exemplares cadastrados no sistema.

Possui informações relacionadas à identificação, características musicais, preço de locação e disponibilidade.

### DiscoEspecial

Subclasse de Disco, responsável por representar exemplares com características exclusivas, como edições limitadas, numeração e conteúdos adicionais.

Utiliza a herança para reaproveitar os atributos e comportamentos da superclasse.

### DiscoDAO

Classe responsável pelo acesso ao banco de dados, utilizando o padrão DAO (Data Access Object).

Centraliza as operações de inserção, consulta e atualização dos registros por meio do JdbcTemplate, separando os comandos SQL das demais responsabilidades da aplicação.

### Fluxo de comunicação

```text
          Main
            |
          Menu
            |
         Locadora
            |
         DiscoDAO
            |
       JdbcTemplate
            |
          MySQL
```

## Programação Orientada a Objetos

Durante o desenvolvimento do projeto, foram aplicados os seguintes conceitos:

| Conceito | Aplicação |
|---|---|
| Encapsulamento | Utilização de atributos privados e métodos getters e setters para acesso e alteração das informações. |
| Herança | Especialização da classe Disco por meio da classe DiscoEspecial. |
| Polimorfismo | Manipulação de discos comuns e especiais em uma mesma lista de objetos do tipo Disco. |
| Sobrescrita | Personalização do método toString() na classe DiscoEspecial. |
| Sobrecarga | Utilização de construtores vazios e parametrizados. |
| Associação | Relacionamento entre as classes Menu, Locadora e DiscoDAO. |
| Abstração | Representação das características e operações relevantes para o contexto de uma locadora de discos. |

## Banco de dados

O sistema utiliza um banco de dados relacional denominado `vinyl_shop`, composto pelas tabelas `disco` e `disco_especial`.

### Tabela disco

Responsável pelo armazenamento dos atributos comuns a todos os discos.

| Campo | Tipo | Descrição |
|---|---|---|
| id | INT | Identificador único do disco. |
| titulo | VARCHAR | Título do álbum. |
| artista | VARCHAR | Artista ou grupo musical. |
| genero | VARCHAR | Gênero musical. |
| ano | INT | Ano de lançamento. |
| preco_locacao | DOUBLE | Valor da locação. |
| disponivel | BOOLEAN | Estado de disponibilidade do disco. |

### Tabela disco_especial

Responsável pelo armazenamento das características específicas dos discos especiais.

| Campo | Tipo | Descrição |
|---|---|---|
| id_disco | INT | Chave primária e estrangeira relacionada à tabela disco. |
| edicao_limitada | BOOLEAN | Identificação de edição limitada. |
| numero_edicao | INT | Número da edição do exemplar. |
| conteudo_extra | VARCHAR | Descrição dos conteúdos adicionais. |

O relacionamento entre as tabelas permite representar a herança existente na aplicação Java, evitando a duplicação dos atributos comuns.

Um disco pode possuir zero ou um registro correspondente na tabela disco_especial.

## Diagrama de classes

O diagrama de classes representa a estrutura da aplicação, seus atributos, métodos e relacionamentos, evidenciando os conceitos de orientação a objetos utilizados no desenvolvimento.

![Diagrama de classes da Vinyl Shop](docs/diagrama-classes.png)

## Como executar o projeto

### Pré-requisitos

- Java JDK compatível com o projeto;
- MySQL Server;
- Maven ou uma IDE com suporte ao Maven;
- IntelliJ IDEA ou outro ambiente de desenvolvimento Java;
- Git.

### 1. Clonar o repositório

```bash
git clone https://github.com/isabelleschmidt/vinylShop.git
```

### 2. Acessar o projeto

```bash
cd vinylShop
```

### 3. Configurar o banco de dados

Execute o script SQL disponibilizado no repositório utilizando o MySQL Workbench ou outro cliente MySQL.

O script é responsável pela criação do banco `vinyl_shop` e de suas respectivas tabelas.

### 4. Configurar as variáveis de ambiente

Configure as seguintes variáveis no ambiente de execução da aplicação:

| Variável | Descrição |
|---|---|
| VINYL_DB_USER | Usuário do MySQL. |
| VINYL_DB_PASSWORD | Senha do MySQL. |

A conexão utiliza o endereço local:

```text
jdbc:mysql://localhost:3306/vinyl_shop
```

As credenciais são obtidas por meio de variáveis de ambiente, evitando o armazenamento de senhas diretamente no código-fonte.

### 5. Executar a aplicação

Abra o projeto no IntelliJ IDEA, carregue as dependências do Maven e execute a classe `Main.java`, localizada no pacote `school.sptech`.

O menu principal será apresentado no console da aplicação.

## Estrutura de arquivos

```text
vinylShop/
|
|-- src/
|   |-- main/
|       |-- java/
|           |-- school/
|               |-- sptech/
|                   |-- Main.java
|                   |-- Menu.java
|                   |-- Locadora.java
|                   |-- Disco.java
|                   |-- DiscoEspecial.java
|                   |-- DiscoDAO.java
|
|-- sql/
|   |-- banco.sql
|
|-- docs/
|   |-- diagrama-classes.png
|
|-- pom.xml
|-- README.md
|-- .gitignore
```

## Possíveis melhorias futuras

- Desenvolvimento de uma interface gráfica;
- Cadastro e gerenciamento de clientes;
- Histórico de locações e devoluções;
- Controle de prazos de locação;
- Cálculo de multas por atraso;
- Relatórios de faturamento;
- Validação de entradas fornecidas pelo usuário;
- Controle transacional no cadastro de discos especiais.

## Considerações finais

O desenvolvimento da Vinyl Shop possibilitou a aplicação prática dos fundamentos de Programação Orientada a Objetos, juntamente com a integração entre Java e bancos de dados relacionais.

A organização das classes, a utilização de herança e polimorfismo e a persistência das informações permitiram a construção de um sistema funcional de gerenciamento de discos de vinil, consolidando os conhecimentos adquiridos ao longo da disciplina.

---

Projeto desenvolvido para fins acadêmicos — Sistemas de Informação.
