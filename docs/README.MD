1. Arquitetura MVC

A arquitetura MVC divide a aplicação em três partes de estrutura:

Model

O Model é responsável pelas regras de negócio e pelos dados da aplicação. Ele realiza cálculos, validações e manipulação de informações.

View

A View é a parte visual da aplicação, ou seja, aquilo que o usuário vê. Em Java Web, normalmente usamos JSP para criar as páginas.

Controller

O Controller recebe as requisições do usuário e controla o funcionamento da aplicação. Em Java Web, os Servlets funcionam como Controller.

Funcionamento

O usuário envia uma requisição, o Servlet recebe os dados, processa as informações e encaminha o resultado para uma JSP mostrar na tela.

2. Processamento das requisições HTTP

O protocolo HTTP funciona através de requisição e resposta. O navegador envia uma requisição ao servidor e o servidor devolve uma resposta.

Em aplicações Java Web, o Servlet recebe a requisição e processa os dados enviados pelo usuário.

O ciclo de vida de um Servlet possui três etapas principais:

init() → executado quando o Servlet é iniciado.
service() → processa as requisições recebidas.
destroy() → executado quando o Servlet é encerrado.

Os principais métodos HTTP são:

GET → utilizado para buscar informações.
POST → utilizado para enviar dados.

Os Servlets utilizam métodos como:

doGet() e doPost()

para tratar cada tipo de requisição.

O cabeçalho Content-Type informa o tipo de conteúdo da resposta. Exemplo:

response.setContentType("text/html");

3. Arquivos estáticos e dinâmicos
a.Arquivos estáticos são arquivos que não mudam, como HTML, CSS, JavaScript e imagens.

Arquivos dinâmicos são gerados durante a execução da aplicação. As JSPs permitem criar páginas dinâmicas com dados processados pelo servidor.

b.Os arquivos estáticos normalmente ficam na pasta:

src/main/webapp

Por padrão, esses arquivos podem ser acessados diretamente pelo navegador.

c.Os arquivos JSP geralmente ficam na pasta:

WEB-INF

Essa pasta é usada para proteger os arquivos da camada de visualização.

Declaração de Uso de IA:
Foi utilizada uma ferramenta de Inteligência Artificial como apoio para estudo do conteúdo, esclarecimento de dúvidas e auxílio na elaboração dos códigos e respostas teóricas desta atividade.