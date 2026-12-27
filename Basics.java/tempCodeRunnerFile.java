int n =5;
        for(int row=1;row<=n;row++){
            //for each row veiable columns
            // space
            for(int col=1;col<=n-row;col++){
                System.out.print(" ");

            }
            //star
            for(int col=1;col<=2*row-1;col++){
                System.out.print("*");

            }
            //move to next kine 
            System.out.println();

        }

