
## @Autowired vs Construtor
Diferença do uso do @Autowired na variavel para o Constructor Injection

- Com o @Autowired na variavel(Field Injection): O Spring cria o Controller vazio, sem o Service. Depois que o
  Controller ja nasceu, o Spring usa a tecnica chamada Reflection para "abrir" a sua classe e forçar o Service para dentro
  da variavel

- Com o Construtor(Constructo Injection): Eu obrigo o Spring a passar pelo construtor na hora de dar o "new" no
  Controller. O controller simplesmente nao consegue nascer sem que o Service seja entregue a ele na mesma hora.

- A dependencia pode ser final no construtor porque pelas regras, uma variavel final precisa receber seu valor no exato
  momento em que a classe nasce, ou seja, no construtor.
    - Com @Autowired direto na variavel a classe nasce primeiro e o valor é colocado uma fração de seg depois, o java nao
      deixa voce usar o final pois a variavel nasceria "vazia" temporariament
    - No construtor, o valor é passado no momento do nascimento, o java permite o final pois nao estará vazia, isso deixa
      mais seguro pois garante que o controller nunca vai perder a referencia do Service no meio da exec.



------------------------------------------------------------------------------------------------------------------------



## Por que omitir o @Autowired?
- Ate o Spring 4.2 mesmo usando construtor era necessario colocar um @Autowired, mesmo que a classe tivesse apenas um
  construtor, ou seja, voce avisava que ele deveria usar o unico construtor que tinha, e isso é obvio, pois nao tem outro
  para usar, após o Spring 4.3, deixou de ser necessario o uso do @Autowired quando a classe possui somente 1 construtor


  
