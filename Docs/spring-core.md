## Spring Boot

- Quem instancia o CPFValidatorService e o RestControllerCPF?
  O Spring faz esse trabalho, quando subimos uma aplicação, o Spring varre o codigo procurando anotações como
  @RestController, @Service. Ao encontrar, por tras dos panos o Spring da um new CPFValidatorService() e guarda o objeto
  na memoria, isso é chamado de Bean.

- Quem passa um para o outro?
  O Spring tambem, como ele ja fez o "new" e salvou na memoria, ele sabe que o @Restcontroller precisa do @Service, entao
  ele entraga o @Service dentro do @RestController, esse processo se chama Injeção de Dependencia.
