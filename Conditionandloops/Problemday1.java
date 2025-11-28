package Conditionandloops;

import java.util.Scanner;

public class Problemday1 {
    
    public static void main(String[] args) {
        
        // 1. Even/Odd : Given an N integer Find Even and Odd Number ?

        Scanner sc = new Scanner(System.in);
        int number1 = sc.nextInt();
        
        //even

       /* if(number1%2==0){
            System.out.println( "Even number");
        }
        else{
            System.out.println("odd number");
        }  */

        // 2. Sum of N ntural number : 1,2,3,4,5,...N

         // first approch add n natural number 

        /* 
        int sum=0;
         for(int i=1; i<=number1;i++){
             sum = sum + i;
            System.out.println(sum);
             }
        */ 

        
         // second approch add n natural number 
           /* 
           int naturalnumber = number1*(number1+1)/2 ;c

            System.out.println(naturalnumber);
           */ 

           // 3. Factorial of the number = 5!
           
         /*  int Factorial=1;

           for(int i=1;i<=number1;i++){
            Factorial= Factorial*i;
            System.out.println(Factorial);
           } */

            // 4. find a prime number 

            
           /* 
           for(int i=2;i<=number1;i++){
                
                if(number1%i!=0){
                    System.out.println(" this is prime number");
                    
                    break;
                }
                else{
                    System.out.println("this is not prime number ");
                    break;
                }
                    }
           */ 
            
        



       

        
    }
}
