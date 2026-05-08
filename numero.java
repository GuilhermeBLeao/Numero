import java.util.Scanner;

public class numero{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Digite um numero inteiro para verificar se eh positivo, negativo ou zero: ");
        
        int numero = sc.nextInt();
        
        if(numero > 0)
            System.out.println("Positivo" + " - " +  numero);
        else if(numero < 0)
            System.out.println("Negativo" + " - " + numero);
        else
            System.out.println("Zero" + " - " + numero);
    }
}