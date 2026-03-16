import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        
        System.out.println("1 - Dolar");
        System.out.println("2 - Real");
        
        Scanner cv = new Scanner(System.in);
        
        int escolha = cv.nextInt();
        System.out.println("Entre com a quantidade");
        double quantidade = cv.nextDouble();

        // conversor de moedas

        switch(escolha) {
            case 1:
                Dolar_troca(quantidade);
                break;
            case 2:                
                Real_troca(quantidade);
                break;
            default:
                System.out.println("Escolha Inválida");   
        }
    }

public static void Dolar_troca(double quantidade) {
    System.out.println("1 Dolar = 4.95 em Reais");
    System.out.println(quantidade+" Dolar= " +(quantidade*4.95)+" Reais");
}

public static void Real_troca(double quantidade) {
    System.out.println("1 Real = 0.20 em Dolares");
    System.out.println(quantidade+" Real= " +(quantidade*0.20)+" Dolares");

}
 
}