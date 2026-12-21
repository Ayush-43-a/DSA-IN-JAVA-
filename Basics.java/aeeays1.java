import java.util.Scanner;
public class aeeays1 {
    public static void main(){
        // decalarrion
        // int arr [];
        // //allocation
        // arr = new int[5];
        // //init
        // int brr[] = {10,20,30};

        //  System.out.println("Value at 0 index " + brr[0]);
        //  System.out.println("Value at 0 index " + brr[2]);
        //   System.out.println("Value at 0 index " + brr[1]);
        
        //  int n = brr.length;
        //  for(int index = 0; index <= n-1; index++){
        //     System.out.println(brr[index]);
        //  }


        //  FOR EACH LOOP

        // for(int val: brr){
        //     System.out.println(val);
        // }


        // INPUT IN ARRAY

        // int arr[] = new int[5];
        // Scanner sc = new Scanner(System.in);
        // int n = arr.length;
        // //input
        // for(int i=0; i<=n-1; i++){
        //     System.out.println("provide input for index " + i);
        //     arr[i] = sc.nextInt();
        // }
        // //
        // System.out.println("you array contains: ");
        // for(int val: arr){
        //     System.out.println(val);
        // }



        // prectice
        //  int arr[] = {23,24,25,54};
        //  int n = arr.length;
        //  for(int i=0;i<=n-1;i++){
        //  System.out.println(arr[i]);
        //  }


        // sum of array

        // int arr[] = {21,32,23,45,25};
        // int sum = 0;
        // int n = arr.length;
        // for(int i=0;i<=n-1;i++){
        //    int value = arr[i];
        //    sum=sum+value;
        // }
        // System.out.println(sum);



        // multiply

        // int arr[] = {2,3,4,5,6,};
        // int ans = 1;
        // int n = arr.length;
        // for(int i=0; i<=n-1;i++){
        //     int value = arr[i];
        //     ans = ans*value;
        // }
        // System.out.println(ans);




        // find the maximum value inside the array

        // int arr[] = {2,3,5,7,9};
        // int maxvalue = arr[0];
        // int n = arr.length;
        
        // // maxvalue lo array ke sabhi element ke sath campare kro 
        // for(int i=0; i<=n-1; i++){
        //     if(arr[i]>maxvalue){
        //         //update maxvalue
        //         maxvalue = arr[i];
        //     }
        // }
        // System.out.println(maxvalue);




        // find the minimum value of array

        int arr[] = {2,3,5,63,53,55,34};
        int minimumValue = arr[0];
        int n = arr.length;

        // minimum value ko sabhi value se cheack karenge
        for(int i=0;i<=n-1;i++){
            if(arr[i]<minimumValue ){
                //update minimumValue
                minimumValue = arr[i];
            }
        }
        System.out.println(minimumValue);





        














        





         
    }
    
}
