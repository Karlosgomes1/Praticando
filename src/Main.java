import java.awt.*;
import java.util.Scanner;

public  class  Main {
    static void Menu() {
        System.out.println("1 - Cadastrar gasto");
        System.out.println("2 - Cadastrar extra");
        System.out.println("3 - Saldo atual");
        System.out.println("4 - Sair");
    }

    static void main() {
        /*nome
        valor
        parcela atual e total de parcelas
        se já foi pago
        uma frase mostrando tudo
        quantas parcelas faltam*/

        //metodos
        Menu();

        //declarações de Variaveis, String para nome, int e double para valores e boolean para verdadeiro ou falso.

        String nome = "Dexter";
        double valor = 77.99;
        int parcelaAtual = 7;
        int qtdParcelas = 10;
        boolean jaFoiPago = false;

        System.out.println("Gasto: " + nome + " ,valor " + valor + " Reais, parcela " + parcelaAtual + " de " + qtdParcelas + " pago: " + jaFoiPago);

        int faltamParcelas = qtdParcelas - parcelaAtual;

        System.out.println("Faltam " + faltamParcelas + " parcelas");

        /*nome do gasto
                valor
        parcela atual
        total de parcelas*/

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

        // se faltam parcelas for igual a 0
        //     mostra "Gasto quitado!"
        // senão
        //     mostra "Faltam X parcelas"

        if (parcelasAtuais > parcelasTotal) {
            System.out.println("Parcela incorreta");
        } else if (pagamentoDeParcelas == 0) {
            System.out.println("Gasto quitado");
        } else {
            System.out.println("Faltam " + pagamentoDeParcelas + " de " + parcelasTotal + " parcelas");
        }
        System.out.println("===========================");

        double total = 0;
        System.out.println("Quantos gastos quer cadastrar? ");
        int cadastroDeGasto = leitor.nextInt();

        for (int i = 1; i <= cadastroDeGasto; i++) {
            System.out.println("Cadastrando gasto: " + i);

            System.out.print("Nome do gasto: ");
            String nomeDoGasto = leitor.next();

            System.out.println("Gasto: ");
            double valores = leitor.nextDouble();

            total = total + valores;
            //ou total+= valores
            System.out.println("Gasto com: " + nomeDoGasto + " " + valores + " Reais, cadastrado no item " + i);

        }
        System.out.println("Total: " + total);


        int k = 0;

        while (k <= 5) {

            System.out.println(k + "Gasto cadastrado");
            k++;
        }

        int parcela = 0;

        while (parcela < 1) {
            System.out.println("Qual a parcela a ser paga?");
            parcela = leitor.nextInt();

            if (parcela < 1) {
                System.out.println("Digite um numero maior que 0.");
            }

        }

        System.out.println("Parcela " + parcela);

        int idade;

        System.out.print("Quantos anos voce tem? ");
        do {
            idade = leitor.nextInt();
        } while (idade < 18);

        System.out.println("Acesso liberado: " + idade);

        //aqui nesse laço de do while vou fazer uma liberação através de texto com equals.

        String Resposta;




            int opcao;
            double cadastrando = 0;
            do {
                System.out.println("Bem vindo ao Menu de gastos");

                System.out.println("=============================");
                Menu();

                opcao = leitor.nextInt();
                if (opcao == 1) {
                    System.out.println("Qual o valor do gasto?");
                    cadastrando = leitor.nextDouble();

                    System.out.println("Valor " + cadastrando + " castrado");
                } else if (opcao == 2 || opcao == 3)
                    System.out.println("Erro");


            } while (opcao != 4);
            {
                System.out.println("Menu fechado!");

                {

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












