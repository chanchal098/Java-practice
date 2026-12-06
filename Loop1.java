// Que1
// Write a program that prints all the numbers from 1 to 10 using a loop.


// public class Loop1 {
  
//     public static void main(String[] args) {
//       int n=10;
//       for(int i=1;i<=n;i++){
//         System.out.println(i);
//       }
//     }
//   }
  

// Que2
// Write a program that asks the user to enter a number and then prints all the even numbers from 0 to that number using a loop. 

// import java.util.*;
// public class Loop1{
//   public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//   int n=sc.nextInt();
//   for(int i=1;i<=n;i++){
//     if(i%2==0){
//       System.out.println(i);
//     }
//   }
    
//   }
// }




// Que 4
// Write a program that asks the user to enter a number and then prints the factorial of that number using a loop.
//  import java.util.*;
//  public class Loop1{
//   public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//     int n=sc.nextInt();
//     int b=1;
//      for(int i=1;i<=n;i++){
//        b=b*i;
//       System.out.println(b);
//      }
  
//   }
//  }

// que6
// Write a program that prints the multiplication table of a given number using a loop.
// import java.util.*;
// public class Loop1 {
//     public static void main(String[] args) {
//       Scanner sc=new Scanner(System.in);
//       int n=sc.nextInt();
//       for(int i=1;i<=10;i++){
        
//         System.out.println(n*i);
//       }
//     }
// }



// que 5
// Write a program that asks the user to enter a sentence and then prints the number of vowels in the sentence using a loop.

// import java.util.*;
// public class Loop1{
//   public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//     String sentence=sc.nextLine();
//     int count=0;
//     for(int i=0;i<sentence.length();i++){
//       char ch=sentence.charAt(i);
//       if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){
//         count++;
//       }
//     }
//     System.out.println(count);
//   }
// }




// que7
// Write a program that asks the user to enter a number and then checks whether it is a prime number using a loop

// import java.util.*;
// public class Loop1{
//   public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//     int num=sc.nextInt();
//     int count=0;
//     for(int i=1;i<=num;i++){
      
//       if(num%i==0){
//         count++;
//       }
//       }if(count==2){
//       System.out.println("prime no");
//     }else{
//       System.out.println("not prime");
//     }
    
   
//   }
// }



// que8
// Write a programme that asks the user to enter a number and then prints all the prime numbers up to that number using a loop.
// // 


// import java.util.*;
// public class Loop1 {
//     public static void main(String[] args) {
//       Scanner sc=new Scanner (System.in);
//       int num=sc.nextInt();
      
//       for(int i=2;i<=num;i++){
//         int count=0;

//       for(int j=1;j<=i;j++){
//         if(i%j==0){
//           count++;
//       }}
        
//         if(count==2){
//           System.out.println(i);
//         }}}}  
    



//**// que 13
// Write a program that asks the user to enter a string and then prints the reverse of that string using a loop.

// import java.util.*;
// public class Loop1{
//   public static void main(String[] args) {
//     String str="MOON";
//      String ans="";
//      int length=str.length();
//     for(int i=length-1;i>=0;i--){  /NOOM
//      char ch=str.charAt(i);
//      ans=ans+ch;
//     }
//     System.out.println(ans);
//   }
// }



// **//que 15
// Write a program to find the power of a number 
// Take two inputs. 

// import java.util.*;
// public class Loop1{
//   public static void main(String[] args) {
//     int n=3;
//     int x=4;
//     int y=1;
//   //   for(int i=1;i<=x;i++){
//   //     res=res*n;
//   //   }
//   //   System.out.println(res);
  
//     for(int i=1;i<=x/2;i++){
//       y=y*n;
     
//     }
//     if(x%2==0){
//       System.out.println(y*y);
//     }else{
//       System.out.println(y*y*n);
//     }
  
    
// }

//    }



  //  Que 7  with another approach

//   import java.util.*;
// public class Loop1{
//   public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//     int num=sc.nextInt();
//     boolean isprime=true;
//     for(int i=2;i<=num-1;i++){
// if(num%i==0){
//   isprime=false;
//   break;
// }
// if(isprime==true){
//   System.out.println("prime");
// }else{
// System.out.println("not prime");
// }
//     }
//   }
// }


//    print prime no between any two numbers



// import java.util.*;
// public class Loop1{
//   public static void main(String[] args) {
//     int n=7;
//     int m=20;
    
//   //   for(int i=n;i<=m;i++){
//   //     int count=0;
    
//   //   for(int j=1;j<=i;j++){
//   //     if(i%j==0){
//   //       count++;
//   //     }

//   //   }if(count==2){
//   //     System.out.println(i);
//   //   }}


//   for(int i=n;i<=m;i++){
//     int ele=i;
//      boolean isprime=true;
//     for( int j=2;j<n;j++){
//     if(ele%j==0){
//      isprime=false;
//     break;
// }}
// if(isprime=true){
//   System.out.println(ele);


//     } 
//   }

//   }}
  

// to find even number



// import java.util.*;
// public class Loop1 {
//     public static void main(String[] args) {
//       int n=10;
//       // for(int i=1;i<=10;i++){
//       //   if(i%2==0){
//       //     System.out.println(i);
//       //   }
//       // }
//       // n by 2 times series
// for(int i=0;i<=n;i+=2){
//   System.out.println(i);
// }

//     }
// }



//sum of numbers

// import java.util.*;
// public class Loop1{
//   public static void main(String[] args) {
//     int n=7;
//     int sum=0;
//     for(int i=1;i<=n;i++){
      
//       sum=sum+i;
//     }
//     System.out.println(sum);
//   }
// }





// factorial of annumber

// public class Loop1 {
//     public static void main(String[] args) {
//       int n=5;
//       int fact=1;
//       for(int i=1;i<=n;i++){
//         fact=fact*i;
//       }
//       System.out.println(fact);
//     }
// }


// fibbonacci series


// import java.util.*;
// public class Loop1{
//   public static void main(String[] args) {
//     int n=7;
//     int a=0;
//     int b=1;
//     for(int i=0;i<=n;i++){
//     System.out.println(a);
//     int c=a+b;
//     a=b;
//     b=c;
//     }
//   }
// }


// prime number



// import java.util.*;
// public class Loop1{
//   public static void main(String[] args) {
//     int n=7;
//      boolean isboolean=true;
//     for(int i=2;i<=n-1;i++){

//       if(n%i==0){
//         isboolean =false;
//         break;
//     }}
//     if(isboolean == true){
//       System.out.println("prime number");
//     }else{
//       System.out.println("not prime");
//     }
//   }
// }


// print prime number between 7 to 20

public class Loop1{
  public static void main(String[] args) {
    int n=7;
    int m=20;
    
    for(int i=n;i<=m;i++){
      int ele=i;
       boolean isprime=true;
      for( int j=2;j<=ele-1;j++){
      if(ele%j==0){
       isprime=false;
      break;
  }}
  if(isprime==true){
    System.out.println(ele);
  
  
  }
    
  }
}}