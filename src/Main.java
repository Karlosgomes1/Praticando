import java.util.Scanner;

public class Main {
    static void main() {
        /*nome
        valor
        parcela atual e total de parcelas
        se já foi pago
        uma frase mostrando tudo
        quantas parcelas faltam*/


        String nome = "Dexter";
        double valor = 77.99;
        int parcelaAtual = 7;
        int qtdParcelas = 10;
        boolean jaFoiPago = false;

        System.out.println("Gasto: "+nome+", valor "+valor+" Reais, parcela "+ parcelaAtual+" de "+qtdParcelas+" pago: "+jaFoiPago);

        int faltamParcelas = qtdParcelas - parcelaAtual;

        System.out.println("Faltam "+faltamParcelas+" parcelas");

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

        System.out.println("Gasto: "+gasto+" ,valor: "+preco);
        int pagamentoDeParcelas = parcelasTotal - parcelasAtuais;

        // se faltam parcelas for igual a 0
        //     mostra "Gasto quitado!"
        // senão
        //     mostra "Faltam X parcelas"

      if (parcelasAtuais > parcelasTotal) {
          System.out.println("Parcela incorreta");
      }else if (pagamentoDeParcelas ==0){
          System.out.println("Gasto quitado");
      }else{
          System.out.println("Faltam "+pagamentoDeParcelas+" de "+parcelasTotal+ " parcelas");
      }
        System.out.println("===========================");

        double total = 0;
        System.out.println("Quantos gastos quer cadastrar? ");
        int cadastroDeGasto = leitor.nextInt();

        for (int i = 1; i <= cadastroDeGasto; i++) {
            System.out.println("Cadastrando gasto: "+i);

            System.out.print("Nome do gasto: ");
            String nomeDoGasto = leitor.next();

            System.out.print("Gasto: ");
             double valores = leitor.nextDouble();

            total = total + valores;
            //ou total+= valores
            System.out.println("Gasto com: "+nomeDoGasto+" "+valores+" Reais, cadastrado no item "+i);

        }
        System.out.println("Total: "+ total);






    }
}
