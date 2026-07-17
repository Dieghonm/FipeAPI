    package br.com.alura.FipeAPI.principal;

    import br.com.alura.FipeAPI.model.Dados;
    import br.com.alura.FipeAPI.model.Modelos;
    import br.com.alura.FipeAPI.service.ConsumoAPI;
    import br.com.alura.FipeAPI.service.ConverteDados;

    import java.sql.SQLOutput;
    import java.util.Comparator;
    import java.util.Objects;
    import java.util.Scanner;

    public class Principal {
        private Scanner leitura = new Scanner(System.in);

        private final String URL_BASE = "https://parallelum.com.br/fipe/api/v1/";
        private ConsumoAPI consumo = new ConsumoAPI();
        private ConverteDados conversor = new ConverteDados();

        public void exibeMenu() {

            var menu = """
                *** Opcões ***
                1 - carros
                2 - motos
                3 - caminhões
                
                digite um numero para iniciar a sua consulta: """;

            System.out.println(menu);
            var opcao = leitura.nextLine();

            String endereco;

            if(Objects.equals(opcao, "1")){
                System.out.println("carros");
                endereco = URL_BASE + "carros/marcas";
            }else if (Objects.equals(opcao, "2")) {
                System.out.println("motos");
                endereco = URL_BASE + "motos/marcas";
            } else if (Objects.equals(opcao, "3")) {
                System.out.println("caminhões");
                endereco = URL_BASE + "caminhoes/marcas";
            }else {
                System.out.println("Opção invalida, encerrando programa!");
                return;
            }

            var json = consumo.obterDados(endereco);

            var marcas = conversor.obterLista(json, Dados.class);
            marcas.stream()
                    .sorted(Comparator.comparing(d -> Integer.parseInt(d.codigo())))
                    .forEach(System.out::println);

            System.out.println("Informe o codiro relativo a marca do veiculo: ");
            var codigoMarca = leitura.nextLine();

            endereco = endereco +"/" + codigoMarca + "/modelos";
            json = consumo.obterDados(endereco);

            var modelos = conversor.obterDados(json, Modelos.class);
            modelos.modelos().stream()
                    .sorted(Comparator.comparing(d -> Integer.parseInt(d.codigo())))
                    .forEach(System.out::println);



        }
    }
