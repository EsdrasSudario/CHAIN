PASSO A PASSO PARA INICIALIZAR O SISTEMA

1. Crie o banco de dados com o nome chain em seu SGDB ( EX: pgAdmin ou DBeaver ).

2. Execute o sistema, ele conectará ao banco de dados e criará as tabelas.

3. Acesse a página do sistema com a documentação feita pelo Swagger no link, http://localhost:8080/swagger-ui/index.html

4. No auth-controller, em  POST /api/auth/register-role  , clique em Try it out. Em seguida no Execute. Esse procedimento 
   só registra uma vez no banco 3 roles, admin, mod, user .

5. Registre um usuário em POST /api/auth/register-user . A chave username deve ser de no mínimo 3 caracteres. A chave
   email deve ter a estrutura string@string, exemplo: ab@mail . A chave role pode ser mais de um valor, que pode ser
   entre admin , mod , user  .

6. Com o usuário registrado faça o login em, POST  /api/auth/login . Informe username e password cadastrado anteriormente.
   após clicar em execute, você terá a resposta com seus dados. Copie o accessToken para utilizar nos outros end-points.

7. No começo da página tem um botão verde do lado direito como o nome Authorize. Clique nele e uma caixa de diálogo aparecerá
   para informar o accessToken copiado anteriormente. Coloque no campo e clique em Authorize e depois em Close.

8. Pronto, você já pode usar o SWAGGER para os demais end-points, de acordo com seu role de acesso.

































<!--# Getting Started

### Reference Documentation
For further reference, please consider the following sections:

* [Official Apache Maven documentation](https://maven.apache.org/guides/index.html)
* [Spring Boot Maven Plugin Reference Guide](https://docs.spring.io/spring-boot/3.5.6/maven-plugin)
* [Create an OCI image](https://docs.spring.io/spring-boot/3.5.6/maven-plugin/build-image.html)
* [Spring Data JPA](https://docs.spring.io/spring-boot/3.5.6/reference/data/sql.html#data.sql.jpa-and-spring-data)
* [Spring HATEOAS](https://docs.spring.io/spring-boot/3.5.6/reference/web/spring-hateoas.html)
* [Thymeleaf](https://docs.spring.io/spring-boot/3.5.6/reference/web/servlet.html#web.servlet.spring-mvc.template-engines)
* [Validation](https://docs.spring.io/spring-boot/3.5.6/reference/io/validation.html)
* [Spring Web](https://docs.spring.io/spring-boot/3.5.6/reference/web/servlet.html)

### Guides
The following guides illustrate how to use some features concretely:

* [Accessing Data with JPA](https://spring.io/guides/gs/accessing-data-jpa/)
* [Building a Hypermedia-Driven RESTful Web Service](https://spring.io/guides/gs/rest-hateoas/)
* [Handling Form Submission](https://spring.io/guides/gs/handling-form-submission/)
* [Validation](https://spring.io/guides/gs/validating-form-input/)
* [Building a RESTful Web Service](https://spring.io/guides/gs/rest-service/)
* [Serving Web Content with Spring MVC](https://spring.io/guides/gs/serving-web-content/)
* [Building REST services with Spring](https://spring.io/guides/tutorials/rest/)

### Maven Parent overrides

Due to Maven's design, elements are inherited from the parent POM to the project POM.
While most of the inheritance is fine, it also inherits unwanted elements like `<license>` and `<developers>` from the parent.
To prevent this, the project POM contains empty overrides for these elements.
If you manually switch to a different parent and actually want the inheritance, you need to remove those overrides.

-->