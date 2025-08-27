////////////count the digit of given number///////////

// // import java.util.*;
// class main{
//     public static void main (String args[]){
//         // Scanner sc = new scanner(System.in);
//         // int nums = sc.nextInt();
//            int nums = 1684164386 ;
//            int c=0;
//            while (nums>0) {
//             nums=nums/10;
//             c++;

//            }
//            System.out.println(c);
//     }
//     }
    
////////////count the digit of given number///////////
// import java.util.*;
// public class Main {
//    public static void countnum(int n)
//    {
//       int count=0;
//       while(n>0){
//         int n=n/10;
//         count++;
//       }
//       System.out.println(count);
//        return;
//    }
//    public static void main(String [] args)
//    {
//       Scanner sc = new Scanner(System.in);
//       int n = sc.nextInt();

//       countnum(n);

//    }
// }

//  Q1  TO SWAP A TWO NUMBER 
// import java.util.*;
// public class Main
// {
// 	public static void main(String[] args) {
// // 		System.out.println("Hello World");
//       Scanner sc = new Scanner(System.in);
//       int n = sc. nextInt();
//       int m = sc. nextInt();
//       n=n+m;
//       m=n-m;
//       n=n-m;
//       System.out.println(n);
//       System.out.print(m);
//       }
//    }

                     // OR  
// // Q1  TO SWAP A TWO NUMBER 
// import java.util.*;
// public class Main
// {
// 	public static void main(String[] args) {
// // 		System.out.println("Hello World");
//       Scanner sc = new Scanner(System.in);
//       int n = sc. nextInt();
//       int m = sc. nextInt();
//       int tem=0;
//       tem=n;
//       n=m;
//       m=tem;
        
//       System.out.println(n);
//       System.out.print(m);
//       }
//    }

// Q2   TO FIND FACTORIAL OF N NUMBER 
// import java.util.*;
// public class Main
// {
// 	public static void main(String[] args) {
// // 		System.out.println("Hello World");
//       Scanner sc = new Scanner(System.in);
//       int n = sc. nextInt();
//       int f=1;
//       for (int i=1;i<=n;i++){
//          f=f*i;
//       }
//       System.out.println(f);
//       }
//    }

// Q4   TO FIND leap year 
// import java.util.*;
// public class Main
// {
// 	public static void main(String[] args) {
// // 		System.out.println("Hello World");
//       Scanner sc = new Scanner(System.in);
//       int year = sc. nextInt();
//       if (year%400==0  && year%100==0){
//                System.out.println("leap year and century year ");
//       }
//       else if(year%4==0 && year%100!=0){
//          System.out.println("leap year ");
//       }
//       else{
//          System.out.println("not leap year");
//       }
//       }
//    }

//  Q1  TO CHECK THE NUMBER IS PERFECT
// import java.util.*;
// public class Main
// {
// 	public static void main(String[] args) {
// // 		System.out.println("Hello World");
//       Scanner sc = new Scanner(System.in);
//       int n = sc. nextInt();
//       int sum=0;
//       for(int i=1;i<n;i++){
//    if(n%i==0){
//       sum=sum+i;
//    }
// }
// if(n==sum){
//    System.out.print("perfect number");
// }
// else{
//    System.out.print("not perfect");
// }
//       }
//    }



//  Q1  TO CHECK THE NUMBER IS PALINDROM
// import java.util.*;
// public class Main
// {
// 	public static void main(String[] args) {
// // 		System.out.println("Hello World");
//       Scanner sc = new Scanner(System.in);
//       int n = sc. nextInt();
//       int s=0,c,r;
//       c=n;
//       while(n!=0){
//          r=n%10;
//          s=(s*10)+r;
//          n=n/10;
//       }
//       if (c==s){
//          System.out.print("palindrom");
//       }
//       else {
//          System.out.print("not palindrom");
//       }
//       }
//    }


//  Q1  TO CHECK THE NUMBER IS armstrong
// import java.util.*;
// public class Main
// {
// 	public static void main(String[] args) {
// // 		System.out.println("Hello World");
//       Scanner sc = new Scanner(System.in);
//       int n = sc. nextInt();
//       int s=0,c,r;
//       c=n;
//       while(n!=0){
//          r=n%10;
//          s=(r*r*r)+s;
//          n=n/10;
//       }
//       if (c==s){
//          System.out.print("armstrong");
//       }
//       else {
//          System.out.print("not armstrong");
//       }
//       }
//    }


//// Q WAP TO CHECK THE NUMBER IS PRIME 
// import java.util.*;
// public class Main
// {
// 	public static void main(String[] args) {
// // 		System.out.println("Hello World");
//       Scanner sc = new Scanner(System.in);
//       int n = sc. nextInt();
//       int c=0;
//       for(int i=1;i<=n;i++){
//        if (n%i==0){
//           c++;
//        }
//       }
//       if (c==2){
//          System.out.print("prime");
//       }
//       else {
//          System.out.print("not prime");
//       }
//       }
//    }

// Q WAP TO PRINT FIBONA SERES

// import java.util.*;
// public class Main
// {
// 	public static void main(String[] args) {
// // 		System.out.println("Hello World");
//       Scanner sc = new Scanner(System.in);
//       int n = sc. nextInt();
//       int a=0,b=1,c;
//       for(int i=1;i<=n;i++){
//          System.out.println(a);
//          c=a+b;
//          a=b;
//          b=c;
//       }
      
//       }
//    }

//q WAP TO REVERSE THE NUMBER
// import java.util.*;
// public class Main
// {
// 	public static void main(String[] args) {
// // 		System.out.println("Hello World");
//       Scanner sc = new Scanner(System.in);
//       int n = sc. nextInt();
//       int s=0,r;
//       while(n!=0){
//          r=n%10;
//          n=n/10;
//          System.out.print(r);
//       }
//       }
//    }
