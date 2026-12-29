public class patternprinting {
    static void main(){
     
    // pattern printing
    //  int n=4;
    //  for(int row=1;row<=4;row++){
    //     // for each row -n columns 
    //     for(int col=1;col<=n;col++){
    //         System.out.print("* ");
    //     }
    //     // move to next line 
    //     System.out.println();
    //   }




    //    solid rectengular

    //    int n=6;
    //    for(int row=1;row<=n;row++){
    //     //colomns ke liye 
    //     for(int col=1;col<=5;col++){
    //         System.out.print("* ");
    //     }
    //     System.out.println();
    //    }


    

        // print right angle triangl

        // int n=5;
        // for(int row=1; row<=n;row++){
        //     //for each row -> variable column
        //     // formula -> col -> value of row
        //     for(int col=1;col<=row;col++){
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }




        //  int n=5;
        //  for ( int row=1;row<=n;row++){
        //     //for each row star and space 
        //     for(int col=1;col<=n-row;col++){
        //         // space
        //         System.out.print(" ");
        //     }
        //     //star
        //     for( int col=1;col<=n;col++){
        //     System.out.print("* ");
        //  }
        //  //move to next line 
        //  System.out.println();
        // }



        // invered rightangle

        // int n=5;
        // for(int row=1;row<=n;row++){
        //     for(int col=1;col<=n-row+1;col++){
        //         System.out.print("* ");
        //     }
        //     //move to next row
        //     System.out.println();
        // }



        // solid peramid petturn

        // int n =5;
        // for(int row=1;row<=n;row++){
        //     //for each row veiable columns
        //     // space
        //     for(int col=1;col<=n-row;col++){
        //         System.out.print(" ");

        //     }
        //     //star
        //     for(int col=1;col<=2*row-1;col++){
        //         System.out.print("*");

        //     }
        //     //move to next kine 
        //     System.out.println();

        // }



        // solid peramid petturn

        // int n =5;
        // for(int row=1;row<=n;row++){
        //     //for each row veiable columns
        //     // space
        //     for(int col=1;col<=n-row;col++){
        //         System.out.print(" ");

        //     }
        //     //star
        //     for(int col=1;col<=2*row-1;col++){
        //         System.out.print("*");

        //     }
        //     //move to next kine 
        //     System.out.println();

        // }



    
        //inverted solid peramid

        // int n=4;
        // for(int row=1;row<=n;row++){
        //     for(int col=1;col<=row-1;col++){
        //         System.out.print(" ");

        //     }
        //     for(int col=1;col<=2*n-row-(row-1);col++){
        //     System.out.print("*");
        //     }
        //     System.out.println();

        // }





    //    int n=4;
    //    for(int row=1;row<=n;row++){
    //     //for each row -> 6 columns
    //     for(int col=1;col<=6;col++){
    //         if(row==1 || row==n){
    //             System.out.print("* ");
    //         }
    //         else{
    //             //middle rows
    //             if(col==1 ){
    //                 System.out.print("* ");
    //             }
    //             else if(col==6){
    //                 System.out.print("* ");
    //             }
    //             else{
    //                 System.out.print(" ");
    //             }
                
    //         }
    //     }
    //     System.out.println();
    //    }




     int n=10;
     for(int row=1;row<=n;row++){
        //for each row ->variable columns
        if(row==1 || row==2 || row==n){
            for(int col=1; col<=row;col++){
                System.out.print("*");
            }

        }
        else{
            // middle rows
            // 1*
            System.out.print("*");
            // (row-2) space
            for(int col=1;col<=(row-2);col++){
                System.out.print(" ");

            }
            //1*
            System.out.print("*");
        }
        //move to next line
        System.out.println();
     }




        



        












   
 }
}
