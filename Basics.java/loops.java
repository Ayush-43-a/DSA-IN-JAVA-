public class loops {
     public static void main(String [] args){

        // for loop 

            //    for(int i=1; i<=10; i=i+1){
            //  System.out.println("velue of i:" +i);
            //  }

            //   for(int i=1; i<=100; i++){
            //     System.out.println("Shikha");
            //   }

            //   for(int i=1; i<=20; i=i+2){
            //     System.out.println(i);
            //   }

            // for(int i=2; i<=20; i=i+2){
            //    System.out.println(i);
            //}


        // Nested loop
          
          //   for( int i=1; i<=5; i++){
          //     for(int j=1; j<=5; j++){
          //         System.out.print("* ");
          //     }
          //     System.out.println();
          //   }


          //   for(int i=1; i<=3; i++){
          //     for(int j=1; j<=2; j++){
          //         for(int k=1; k<=1; k++){
          //             System.out.print("*");
          //         }
           //     System.out.println();
          //       }
          //   System.out.println();
          //   }


          //   for(int i=1; i<=3; i++){
          //     for(int j=1; j<=3; j++){
          //         System.out.println("i = " + i + " j = " + j);
          //     }
          //   }
    
        // For and continous keyword
          // jaise hi loop ke ander ek break keyword mil jaye to usi current loop se bahar nikal deta hai 
          //  for(int i=1; i<=10; i++ ){
          //     if(i==6){
          //         break;
          //     }
          //     System.out.println(i);
          //  }

          // continous keyword current look ko skip kr deta hai baki velue print karega 
         //for(int i=1; i<=10; i++){
           // if(i==4){
            //    continue;
            //}
            //System.out.println(i);
         //}
          //for(int i=1; i<=10; i++){
         //   if(i==4 || i==6|| i==8){
           //     continue;
           // }
            //System.out.println(i);
         // }



        // While loop
        
         // int i = 1;
         // while( i<=10);
          //System.out.println(i);
         // i++;

        // Nested while loop 
          
         int i=1;
         while(i<=2){
           int j=1;
           while(j <= 3){
            System.out.println("i=" + i + ", j=" + j);
            j++;
           }
           i++;
         }

        // Do while loop 
         // ye ek baar to chalega hi condition true ho ya ma ho neche dekh lo code mai kyoki code exicute hone
         // ke baad  condition  cheak hui hai  

         int p=1;
         do{
            System.out.println(p);
            // updation 
            p++;
         } while(p<=0);
          // condition 


          




         
      
      

    }
}