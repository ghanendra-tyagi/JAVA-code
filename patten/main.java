
/////////////////PATTEN PRINTING SQUARE///////////
// import java.util.*;
// public class main
// {
// 	public static void main(String[] args) {
// // 		System.out.println("Hello World");
//       for (int i=1; i<=5; i++)
//       {
//          for (int j=1;j<=5; j++){
//             System.out.print("*");
//          }
//          System.out.println();
//       }
// 	}
// }

/////////////////PATTEN PRINTING HOLO SQUARE///////////

//  class Main
// {
// 	public static void main(String[] args) {
// // 		System.out.println("Hello World");
//       for (int i=1; i<=5; i++)
//       {
//          for (int j=1;j<=5; j++){
//             if(i==1 || i==5 ||j==1 ||j==5){
//             System.out.print("*");
//             }
//             else{
//             System.out.print(" ");
//             }
//          }
//          System.out.println();
//       }
// 	}
// }

/////////////////PATTEN PRINTING PRAMIDAL///////////

// class Main
// {
// 	public static void main(String[] args) {
// // 		System.out.println("Hello World");
//       for (int i=1; i<=5; i++)
//       {
//          for (int j=1;j<=i; j++){
//             System.out.print("*");
//          }
//          System.out.println();
//       }
// 	}
// }

/////////////////PATTEN PRINTING ULTHA PRAMIDAL///////////

// class Main
// {
// 	public static void main(String[] args) {
// // 		System.out.println("Hello World");
//       for (int i=5; i>=1; i--)
//       {
//          for (int j=1;j<=i; j++){
//             System.out.print("*");
//          }
//          System.out.println();
//       }
// 	}
// }

// /////////////////PATTEN PRINTING NUMBER PRAMIDAL ///////////
// class Main
// {
// 	public static void main(String[] args) {
// // 		System.out.println("Hello World");
//       for (int i=1; i<=5; i++)
//       {
//          for (int j=1;j<=i; j++){
//             System.out.print(j);
//          }
//          System.out.println();
//       }
// 	}
// }

///////////////PATTEN PRINTING ULTHA NUMBER PRAMIDAL ///////////
// class Main
// {
// 	public static void main(String[] args) {
// // 		System.out.println("Hello World");
//       for (int i=5; i>=1; i--)
//       {
//          for (int j=1;j<=i; j++){
//             System.out.print(j);
//          }
//          System.out.println();
//       }
// 	}
// }
//+++++++++++++++++++++  OR   +++++++++++
/////////////////PATTEN PRINTING ULTHA NUMBER PRAMIDAL ///////////
// public class Main
// {
// 	public static void main(String[] args) {
// // 		System.out.println("Hello World");
//     int n=5;
//       for (int i=1; i<=n; i++)
//       {
//          for (int j=1;j<=n-i+1; j++){
//             System.out.print(j);
//          }
//          System.out.println();
//       }
// 	}
// }

// /////////////////PATTEN PRINTING ULTHA NUMBER PRAMIDAL ///////////
// public class Main
// {
// 	public static void main(String[] args) {
// // 		System.out.println("Hello World");
//       for (int i=1; i<=5; i++)
//       {
//          for (int j=1;j<=i; j++){
//             System.out.print(i);
//          }
//          System.out.println();
//       }
// 	}
// }

// ///////////////PATTEN PRINTING NUMBER PRAMIDAL with increing order ///////////
// class Main
// {
// 	public static void main(String[] args) {
// // 		System.out.println("Hello World");
// int num=1;
//       for (int i=1; i<=5; i++)
//       {
//          for (int j=1;j<=i; j++){
//             System.out.print(num);
//             num++;
//          }
//          System.out.println();
//       }
// 	}
// }

///////////////PATTEN PRINTING 0  or 1  PRAMIDAL ///////////
// class Main
// {
// 	public static void main(String[] args) {
// // 		System.out.println("Hello World");
// int n=5;
//       for (int i=1; i<=n; i++)
//       {
//          for (int j=1;j<=i; j++){
//             int sum = i+j ;
//             if (sum % 2 == 0 ){
//             System.out.print("1");}
//             else {
//                System.out.print("0");
//             }
//          }
//          System.out.println();
//       }
// 	}
// }

///////////////// *************** ADVANCE  PATTERN  ***********////////////

class Main {
    public static void main(String[] args) {
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            int spaces = 2 * (n - i);
            for (int j = 1; j <= spaces; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        // lower half
        // for (int i = n; i >= 1; i--) {
        //     for (int j = 1; j <= i; j++) {
        //         System.out.print("*");
        //     }
        //     int spaces = 2 * (n - i);
        //     for (int j = 1; j <= spaces; j++) {
        //         System.out.print(" ");
        //     }
        //     for (int j = 1; j <= i; j++) {
        //         System.out.print("*");
        //     }
            System.out.println();
        }
    }



//////////////// question 2 ///solid rombus////

// public class Main
// {
// public static void main(String[] args) {
// // System.out.println("Hello World");
// int n= 5;
// for (int i=1; i<=n; i++)
// {
// for (int j=1;j<=n-i; j++){
// System.out.print(" ");
// }
// for (int j=1;j<=5; j++){
// System.out.print("*");
// }
// System.out.println();
// }
// }
// }
//////////// question 3//////////

// public class Main
// {
// public static void main(String[] args) {
// // System.out.println("Hello World");
// int n= 5;
// for (int i=1; i<=n; i++)
// {
// for (int j=1;j<=n-i; j++){
// System.out.print(" ");
// }
// for (int j=1;j<=i; j++){
// System.out.print(i+" ");
// }
// System.out.println();
// }
// }
// }

//////////// question 4//////////
// import java.util.*;
// public class Main
// {
// public static void main(String[] args) {
// // System.out.println("Hello World");
// int n= 5;
// for (int i=1; i<=n; i++)
// {
// for (int j=1;j<=n-i; j++){
// System.out.print(" ");
// }
// for (int j=i;j>=1; j--){
// System.out.print(j);
// }
// for(int j=2;j<=i;j++){//for(int j=1;j<=i;j++)
// System.out.print(j);
// }
// System.out.println();
// }
// }
// }

////////////// diomand////////////

// public class Main
// {
// public static void main(String[] args) {
// // System.out.println("Hello World");
// int n=5;
// for (int i=1; i<=n; i++)
// {
// for (int j=1;j<=n-i; j++){
// System.out.print(" ");
// }
// for (int j=1;j<=2*i-1; j++){
// System.out.print("*");
// }
// System.out.println();
// }
// // lower half///
// for (int i=n; i>=1; i--)
// {
// for (int j=1;j<=n-i; j++){
// System.out.print(" ");
// }
// for (int j=1;j<=2*i-1; j++){
// System.out.print("*");
// }
// System.out.println();
// }
// }
// }
