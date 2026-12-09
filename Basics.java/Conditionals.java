import java.util.Scanner;

public class Conditionals {
    public static void main(String[] args) {

      // if else case


       // int dailyPractice = 12;
       //  if ( dailyPractice >= 10 ) {
       //   System.out.println("good consistensy");
       //   }

     //  int age = 18 ;
     //  if ( age >=18 ){
     //   System.out.println( "you are eligible");
     //  }

     // ager condition true hai to if bali condition chalegi fulse to else bali condition run kAREGI

     // int age = 12;
     // if(age>18){
     //   System.out.println("can vote");
     // }
     //  else{
     //   System.out.println("can not vote");

     // }


     // if else if case
     
     
      // int accuracy = 50;
      // if(accuracy >= 90){
      //   System.out.println("Excellent");
      //  }
      //  else if (accuracy == 70){
      //   System.out.println("good");
      //  }
      //  else if(accuracy > 60){
      //    System.out.println( "average");
      //  }
      //  else {
      //    System.out.println("need improvement");
      //  } 


      // int day = 25;
      // if(day==1){
      //   System.out.println("sunday");
      // } else if ( day==2){
      //   System.out.println("munday");
      // } else if ( day==3){
      //   System.out.println("tuesday");
      // } else if ( day==3){
      //   System.out.println("wednwsday");
      // } else if ( day==4){
      //   System.out.println("thirsday");
      // } else if ( day==5){
      //   System.out.println("friday");
      // } else if ( day==6){
      //   System.out.println("saturday");
      // }  else {
      //   System.out.println("not difine");
     // }

       // nested if else 
      // int age  = 18;
      // char gender = 'F';
      // if(gender == 'M'){
      //   // true aayga to if ko execute kro and eske ko ignore kro
      //     System.out.println("you are a male");
        
      //   if(age>19){
      //   System.out.println("you are a male and age > 18");
      //   }
      //   else{
      //   System.out.println("you are a male and age <= 18");
      //   }
      // }
      // else{
      //   System.out.println("you are not a male ");
      //   if (age>18){
      //     System.out.print("you are not a male and age > 18");
      //   }
      //   else{
      //     System.out.println("you are not a male and age <= 18");
      //   }

      // }

       

      // Ternary operatory

      // int streakDays = 35;
      // String status = (streakDays >= 30) ? "Consistent" : "Irregular";
      // System.out.println(status);

      // int age = 20;
      // int ans = (age > 30) ? 22 : 12;
        
      // System.out.println("Ans:" + ans);

      // switch case 

       // break nhi layayge to code exicute hota rahega esi liye break use kiya jata hai 
       // agar koi case skip krna hai to continous lagate h 
       // agar output bali line se pahle break lga diya to out put nhi aayga 
       // default case mandetory nhi hai 
      
       System.out.println("enter the velue of day");
       Scanner sc = new Scanner(System.in);
       int day = sc.nextInt();

       switch(day){
       
        case 1:
          System.out.println("monday");
          break;
        case 2:
          System.out.println("tuesday");
          break;
        case 3:
          System.out.println("wednesay");
          break;
        case 4:
          System.out.println("thursday");
          break;
        case 5:
          System.out.println("fridayday");
          break;
        case 6:
          System.out.println("saturdayday");
          break;
        default:
          System.out.println("sunday");
       }


       


      




       







     

    


       

        










    }
}

