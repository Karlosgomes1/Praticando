import java.util.Scanner;

public class Aprendizado {
    static void Menu() {
        //menu de metodo usado na linha 148, para facilitar a chamada.
        System.out.println("1 - Cadastrar gasto");
        System.out.println("2 - Cadastrar extra");
        System.out.println("3 - Saldo atual");
        System.out.println("4 - Sair");
    }

    static void main() {

        //declarações de Variaveis, String para nome, int e double para valores e boolean para verdadeiro ou falso.

        String nome = "Dexter";
        double valor = 77.99;
        int parcelaAtual = 7;
        int qtdParcelas = 10;
        boolean jaFoiPago = false;

        //Junção de valores, nomes e parcelas pagas para uma compreensão melhor.
        System.out.println("Gasto: " + nome + ", valor " + valor + " Reais, parcela " + parcelaAtual + " de " + qtdParcelas + " pago: " + jaFoiPago);
        int faltamParcelas = qtdParcelas - parcelaAtual;
        System.out.println("Faltam " + faltamParcelas + " parcelas");

        //entrada de dados atraves do Scanner, nextLine para textos e nextInt para números

        System.out.println("=============================");

        Scanner leitor = new Scanner(System.in);

        System.out.print("Nome do Gasto: ");
        String gasto = leitor.nextLine();

        System.out.print("Qual foi o preco: ");
        double preco = leitor.nextDouble();

        System.out.print("Qual a parcela Atual: ");
        int parcelasAtuais = leitor.nextInt();

        System.out.print("Quantas parcelas são? ");
        int parcelasTotal = leitor.nextInt();

        System.out.println("Gasto: " + gasto + " ,valor: " + preco);
        int pagamentoDeParcelas = parcelasTotal - parcelasAtuais;
        //Acima vemos a subtração alocado na variável pagamentoDeParcelas e abaixo a saída dela apenas chamando pelo nome e mostrando o restante das parcelas.
        System.out.println(pagamentoDeParcelas);

        //Estrutura if e else if, identificando de outra forma quantas parcelas faltam mostrando o meu conhecimento em cadeias de if, else if e else.

        if (parcelasAtuais > parcelasTotal) {
            System.out.println("Parcela incorreta");
        } else if (pagamentoDeParcelas == 0) {
            System.out.println("Gasto quitado");
        } else {
            System.out.println("Faltam " + pagamentoDeParcelas + " de " + parcelasTotal + " parcelas");
        }

        System.out.println("===========================");

        //Aqui pode ver um breve menu sobre registro de gastos do cliente aqui poderia adicionar métodos para facilitar, mas preferi deixar para além do código.

        //Começo o total em para ter um ponto de partida.

        double total = 0;
        System.out.println("Quantos gastos quer cadastrar? ");
        int cadastroDeGasto = leitor.nextInt();

        // começando em 1 para que na hora da saida sai como cadastrando gasto: 1 e não 0.

        for (int i = 1; i <= cadastroDeGasto; i++) {
            System.out.println("Cadastrando gasto: " + i);

            System.out.println("Por favor com números decimais digite com virgula");

            System.out.print("Nome do gasto: ");
            String nomeDoGasto = leitor.next();

            System.out.println("Gasto: ");
            double valores = leitor.nextDouble();

            System.out.println("Gasto com " + nomeDoGasto + " no valor de " + valores + " Reais, cadastrado no item de numero " + i);

            total = total + valores;
            //ou total+= valores para ser mais prático na hora de somar e salva o valor anterior


        }
        System.out.println("Total: " + total);

        //Aqui veremos a estrutura de while e do-while, para o while abaixo ele repete em quanto for verdadeiro.

        int k = 1;

        while (k <= 5) {

            System.out.println(k + " Gasto cadastrado");
            k++;
        }

        //Aqui tem a mesma logica no de cima, porém com o if fazendo um filtro pois so

        int parcela = 0;

        while (parcela < 1) {
            System.out.println("Qual a parcela a ser paga?");
            parcela = leitor.nextInt();

            //aqui podemos ver que a parcela tem de ser maior que para não repetir e caso seja o if toma a decide de mostrar o porq está a repetir a pergunta.

            if (parcela < 1) {
                System.out.println("Digite um numero maior que 0.");
            }

        }

        System.out.println("Parcela " + parcela);

        int idade;

        do { System.out.print("Quantos anos voce tem? ");
            idade = leitor.nextInt();
        } while (idade < 18);

        System.out.println("Acesso liberado: " + idade);

        //aqui nesse laço de do while vou fazer uma liberação por meio de texto com equals.

        String Resposta;

        boolean maiorDeIdade;
        do { System.out.println("Voce tem mais de 18 anos? (sim/não): ");
            Resposta = leitor.next();

            maiorDeIdade = Resposta.equals("sim");
        } while (!maiorDeIdade);


        //Menu interativo com if e do e do-while, usando de forma que repita até que a opção 4 n seja a escolhida.

        int opcao;
        double cadastrando = 0;
        do {
            System.out.println("Bem vindo ao Menu de gastos");

            System.out.println("=============================");

            //Menu chamado através do método declarado antes do Main.

            Menu();

            opcao = leitor.nextInt();
            if (opcao == 1) {
                System.out.println("Qual o valor do gasto?");
                cadastrando = leitor.nextDouble();

                System.out.println("Valor " + cadastrando + " castrado");
            } else if (opcao == 2 || opcao == 3)
                System.out.println("Erro");


        } while (opcao != 4); {

            System.out.println("Menu fechado!");

        }
        //forma 1 de trabalhar com vetores


        double[] gastamos = new double[4];

        gastamos[0] = 11.4;
        gastamos[1] = 111.4;
        gastamos[2] = 1.4;
        gastamos[3] = 1.9;

        System.out.println(gastamos[0]);
        System.out.println(gastamos[1]);
        System.out.println(gastamos[2]);
        System.out.println(gastamos[3]);


        //forma 2 de declarar vetores

        double[] gastei = {10, 50.5, 60.8};
        System.out.println(gastei[2]);

        for (int i = 0; i < gastamos.length; i++) {
            System.out.println("Resultado: " + gastamos[i]);
        }


        Scanner teclado = new Scanner(System.in);

        double[] precos = new double[4];


        double aTotal = 0;
        for (int i = 0; i < precos.length; i++) {
            System.out.println("Preço " + (i + 1) + ": ");
            precos[i] = teclado.nextDouble();
        }

        for (int i = 0; i < precos.length; i++) {
            System.out.println("Preço " + precos[i] + ": ");
            aTotal = aTotal + precos[i];
            //aTotal += preco[i];

        }
        System.out.println(aTotal);
    }
}






