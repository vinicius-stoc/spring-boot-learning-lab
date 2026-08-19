
# **Question**


## **O que faz o @SpringBootApplication?**
É a anotação principal da uma aplicação Spring Boot, combina:
  - `@Configuration`: Permite declara Bean
  - `@EnableAutoConfiguration`: Ativa a configuração automatica
  - `@ComponentScan`: Procura componentes no pacote atual e nos subpacotes


------------------------------------------------------------------------------------------------------------------------


## **O que é um Bean?**
Um Bean é um objeto criado e gerenciado pelo contêiner do Spring, o Spring controla:
- Instanciação
- Configuração
- Injeção de dependências
- Ciclo de vida
- Destruição, quando aplicavel
Em vez de a aplicação criar diretamente a dependencia com `new`, o Spring fornece por injeção


------------------------------------------------------------------------------------------------------------------------


## **Por que CPFValidatorService virou um Bean?**
- Porque ele possui a anotation @Service antes da classe, isso indica para o Spring que ele deve gerenciar esse objeto d
forma automatica


------------------------------------------------------------------------------------------------------------------------


## **Quem instancia esse service?**
- O proprio Spring faz isso utilizando IoC


------------------------------------------------------------------------------------------------------------------------


## **Por que posso usar esse service sem `new`**
- Porque o Spring injeta a instancia no objeto que depende dela, isso reduz o acoplamento, facilita e centraliza o geren
ciamento das dependencias
`
@RestController
public class ClinteController{
  private final CPFValidatorService cpfValidatorService;
  public ClienteController(CPFValidatorService cpfValidatorService){
    this.cpfValidatorService = cpfValidatorService;
  }
}
`



------------------------------------------------------------------------------------------------------------------------


## **O que significa IoC?**
- Inversao de controle, sugere que a responsabilidade de criar, ligar e gerenciar objetos e suas dependencais seja do 
framework e nao da propria classe

**O que significa DI?**
- É um padrao de projeto de software, usado para criar codigos mais faceis de manter, é a forma resumida de enviar objetos
necessarios (dependencias) para dentro de uma classe, em vez de a propria classe cria-los por conta propria


**Qual a diferença entre @RestController, @Controller e @Service?**
- **Controller** Define uma classe da camada web no Spring MVC, nromalmente retorna o nome de uma pag HTML

`
  @Controller
  public class ProdutoController{
    @GetMapping("/produtos")
    public String listar(){
      return "produtos";
    }
  }
`
- **RestController** Define uma API REST, o retorno dos metodos é enviado diretamente no corpo da resposta, geralmente 
convertido para JSON. Equivale a `@Controller + @ResponseBody`
`
  @RestController
  @RequestMapping("/api/produtos)
  public String ProdutosRestController(){
    @GetMappging
    public List<Produto> listar(){
      return produtosService.listar();
    }
  }
`
- **Service** Identifica uma classe da camada de negocio. Ela concentra regras, validações e operações sem tratar diretamente requisições HTTP
`
@Service
public class ProdutoService{
  public List<Produto> listar(){
    return prodtuoRepository.findAll();
  }
}
`
Fluxo Comum:
  Requisição HTTP
  ↓
  @Controller ou @RestController
  ↓
  @Service
  ↓
  @Repository
  ↓
  Banco de dados


------------------------------------------------------------------------------------------------------------------------


##  **Qual a diferença entre @RequestMapping e @GetMapping?**
- `@RequestMapping` pode mapear qualquer método HTTP (GET, POST, PUT, DETELE...). Ja o `@GetMapping` é especifico para
requisições GET, sendo um atalho para `@RequestMapping(method = RequestMethod.GET)`
`
@RequestMapping(value = "/usuarios", method = RequestMethod.GET)
public List<Usuario> listar(){
  return service.listar();
}
`
Equivale a:
`
@GetMapping("/Usuarios")
public List<Usuario> listar(){
  return service.listar();
}
`
Uso comum:
`
@RestController
@RequestMapping("/usuarios")
public class UsuarioController{
  @GetMapping("/{id}")
  public Usuario buscar(@PathVariable Long id){
    retrn service.buscar(id);
  }
}
`


------------------------------------------------------------------------------------------------------------------------


## **O que o @RequestBody realmente faz?**
- Manda o Spring ler o corpo da requisição e converte-lo em um objeto Java


------------------------------------------------------------------------------------------------------------------------


## **Quem transforma HTTP em objeto Java?**
- o Spring Boot ao ler a anotation @RequestBody


------------------------------------------------------------------------------------------------------------------------


## **Para que serve ResponseEntity?**
- Serve para controlar a resposta HTTP enviada pelo Controller


------------------------------------------------------------------------------------------------------------------------


## **Quando usar 200, 201, 400 e 404?**
- 200 para ok, 201 para criado, 400 para bad requests, 404 not found
