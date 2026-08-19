## Java Basic

- O que é instanciar?
  No java, uma classe é como a "planta de uma casa" (o projeto), e o Objeto é a "casa construida"
  Instanciar é o ato de pegar essa planta e construir a casa na memoria do computador. No java puro, fazemos isso usando a
  palavra "new". Exemplo: Para usar o validador sem o Spring, teriamos que adicionar: CPFValidatorService
  meuValidador = new CPFValidatorService(), nesse momento eu instancio a classe CPFValidadorService().

- O que é Dependencia?
  Dependencia é quando uma classe precisa de outra para fazer o trabalho dela, exemplo: o RestControllerCPF tem a função
  de receber a request mas ele nao sabe validar o CPF, ele depende do CPFValidatorService para validar, logo, o Service é
  uma dependencia do Controller.

- O que é Final?
  A palavra final significa "definitivo" ou "constante", quando declaramos uma variavel como final, estamos dizendo:
  Depois que eu colocar um valor aqui pela primeira vez, ele nunca mais poderá ser alterado.
