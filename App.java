import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

import model.*;


public class App{
    public static void main( String [] args)throws Exception{
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Random Random = new Random();
        
        System.out.println("Por favor, digite seu nome, ou [S] para sair: ");
        String answer = sc.nextLine();
        if(answer.equalsIgnoreCase("s")){
            System.out.println(" O sistema está sendo encerrado...");
            System.exit(0);
            
        }
        
        
        String holder = answer;
        System.out.printf("Muito prazer %s", holder);
        
        System.out.println("\n SUA CONTA ESTÁ SENDO CRIADA...");
        int number = 1000 + Random.nextInt(9000);
        Account a1 = new Account(number, holder, 0);
        
        Thread.sleep(3000);
        
        System.out.println( "  O numero da sua conta é: "+ number);
        
        System.out.println(holder + ", voce gostaria de efetuar um deposito inicial? S/N ");
        char initialDeposit = sc.nextLine().charAt(0);
        if(initialDeposit == 's' || initialDeposit =='s'){
            System.out.println(" Digite o valor desejado: ");
            double amount = sc.nextDouble();
            
            a1.depositValue(amount);
        }
        
        


        try{
       
            System.out.println(a1);
        }catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }


        
        
        sc.close();
    
    }
        


    }


    
