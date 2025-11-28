package Conditionandloops;

class PatternPrinting {

    public static void main(String[] args) {
       // print the star

     /*  for(int i=1; i<=5;i++){// create row
         for(int j=1;j<=i;j++){// create column
            System.out.print("*");

         }    
         System.out.println();
    } */

         //print the number 

         /*  for(int i=1;i<=5;i++){
            for(int j=1; j<=i;j++){

                System.out.print(j);

            }
            System.out.println();
         }
             */

         // reverse star

        /*  for(int i=5;i>=1;i--){
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
         } */

            // full palidrom start

         /*    int rows = 3;
            for(int i=1;i<=rows;i++){

                for(int j= rows-i; j>0;j--){

                    System.out.print(" ");
                }
             
                for(int k=1;k<=(2*i-1); k++){
                    System.out.print("*");
                }
                System.out.println();
            }

            // 

            for(int i= rows-1; i>0 ; i--){

                for(int j=1; j<= rows-i ;j++ ){

                    System.out.print(" ");
                }

                for(int k=1; k<=(2*i-1); k++){
                    System.out.print("*");
                }

                System.out.println();
            } */

                // print the name by star

                // print the VISHWA 

                for (int i=0; i<5;i++){

                    for (int j=0;j<5;j++){

                        if(i==0 || i==1 || i==2 && j==0 || j==4){
                            
                            System.out.println("*");
                        }
                        if(i==3 && j==1){
                            System.out.println("*");
                        }

                        if(i==1 && j==1 || j==3){
                            System.out.println("*");
                        }

                        else{
                            System.out.println(" ");
                        }
                    
                        
                        }
                }
    
    }
}