public class Metodos {

    static double somar(double total, double faltam){
        double resutlado = total + faltam;
        return resutlado;
    }

    static  void mostrarPreco(String nome, Double valor){
    }
    static void mostrarMenu() {
        System.out.println("1 - Cadastrar gasto");
        System.out.println("2 - Cadastrar extra");
        System.out.println("3 - Saldo atual");
        System.out.println("4 - Sair");
    }

    static void main() {
        mostrarMenu();
        mostrarPreco("Maça ", 99.9);
        double menos = somar(15, 13);
        System.out.println("Faltam: " + menos);
    }

}