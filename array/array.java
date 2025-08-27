// import java.util.*;
// public class Main
// {
// 	public static void main(String[] args) {
// // 		System.out.println("Hello World");
// int[] marks= new int[3];
// marks[0]=97;
// marks[1]=98;
// marks[2]=95;
// System.out.println(marks[0]);
// System.out.println(marks[1]);
// System.out.println(marks[2]);
// 	}
// }

//to input the size of array
// import java.util.*;
// public class Main
// {
// 	public static void main(String[] args) {
// // 		System.out.println("Hello World");
// int[] marks= new int[3];
// marks[0]=97;
// marks[1]=98;
// marks[2]=95;
// // System.out.println(marks[0]);
// // System.out.println(marks[1]);
// // System.out.println(marks[2]);
// for(int i=0;i<=3;i++){
//    System.out.println(marks[i]);
// }
// 	}
// }

// to input the element in the array

// import java.util.*;
// public class Main
// {
// 	public static void main(String[] args) {
// // 		System.out.println("Hello World");
// Scanner sc = new Scanner(System.in);
// int size = sc.nextInt();
// int marks[]= new int[size];

// for (int i=0;i<size;i++){
//    marks[i]=sc.nextInt();
// }

// for(int i=0;i<size;i++){
//    System.out.println(marks[i]);
// }
// 	}
// }
//to find index of element 

// import java.util.*;
// public class Main
// {
// 	public static void main(String[] args) {
// 	   Scanner sc = new Scanner(System.in);
// 	   int size = sc.nextInt();
//       int marks[] = new int[size];
//       for(int i=0;i<size;i++){
//          marks[i]=sc.nextInt();
//       }
//       int x=sc.nextInt();
//        for (int i=0;i<size;i++){
//           if (marks[i]==x){
//           System.out.println("x found on index="+i);
//           }
//        }
// 	}
// }

//  to find the largest number in an array
// import java.util.*;
// public class Main
// {
// 	public static void main(String[] args) {
// // 		System.out.println("Hello World"); 
// Scanner sc = new Scanner(System.in);
// int size = sc.nextInt();
// int marks[] = new int[size];
// // int larg=sc.nextInt();
// int larg=marks[0];
// for (int i=0;i<size;i++){
//    marks[i]=sc.nextInt();
// }
// for (int i=0;i<size;i++){
//    if(marks[i]>larg){
//       larg=marks[i];
//    }
 
// }
//  System.out.println("the number is found "+larg);
// 	}
// }

// import java.util.*;
// public class Main
// {
// 	public static void main(String[] args) {
// // 		System.out.println("Hello World"); 
// Scanner sc = new Scanner(System.in);
// int size = sc.nextInt();
// int marks[] = new int[size];
// // int larg=sc.nextInt();
// int smoll=marks[0];
// for (int i=0;i<size;i++){
//    marks[i]=sc.nextInt();
// }
// for (int i=0;i<size;i++){
//    if(marks[i]<smoll){
//       smoll=marks[i];
//    }
 
// }
//  System.out.println("the number is found "+smoll);
// 	}
// }