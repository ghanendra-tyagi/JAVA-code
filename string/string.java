import java.util.*; 
//public class string{
//     public static void main(String args[]){
//         String name = "ghanendra tyagi";
//         System.out.println(name);
//     }
// }

// public class string{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         // String name = sc.next();    // this is for one ward string
//         // String name = sc.nextLine();   // this is for long string
//         System.out.println("your name is " + name);
//     }
// }

                       // concatenation
// public class string{
//     public static void main(String args[]){
//        String firstname = "ghanendra";
//        String lastname = "tyagi";
//        String fullname = firstname + " " + lastname;
//     //    System.out.println(fullname);
//     //    System.out.println(fullname.length());
          
//        //charAT
//        for(int i=0;i<fullname.length();i++){
//         System.out.println(fullname.charAt(i));
//        }
//     }
// }

//      compair 

// public class string{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String name1 = "tyaga";
//         String name2 = "tyagi";
//         //1 s1 > s2 = +ve value;
//         //2 s1 = s2 = 0 value;
//         //3 s1 < s2 = -ve value;
//         if(name1.compareTo(name2)>0){
//             System.out.println("String1 is gretar");
//         }
//         else{
//             System.out.println("String2 is gretar");
//         }
//     }
// }

// substring 

// public class string{
//     public static void main(String args[]){
//        String sentence = "ghanendra is a good boy ";
//        //Substring (starting index , ending index)
//        String name = sentence.substring(9,15 );
//        System.out.println(name);
//     }
// }

//      stringbuilder


public class string{
    public static void main(String args[]){
       StringBuilder sb = new StringBuilder("tony stark");
       System.out.println(sb);

    //    //char at index 0
    //    System.out.println(sb.charAt(0));

    //    //set char at index 0
    //    sb.setCharAt(2, 'p');
    //    System.out.println(sb);
          
    //      // insert an extra 's'
    //    sb.insert(0, 's');
    //    System.out.println(sb);

    // // delete an extra 's'
    //    sb.delete(2,3);
    //    System.out.println(sb);

    // append 
    // sb.append("stark");
    // System.out.println(sb);
    // //length
    // System.out.println(sb.length());

    //   reverse a string 
     
    for(int i=0;i<sb.length()/2;i++){
        int front = i;
        int back = sb.length()-1-i;

        char frontChar = sb.charAt(front);
        char backChar = sb.charAt(back);

        sb.setCharAt(front, backChar);
        sb.setCharAt(back, frontChar);
    }
    System.out.println(sb);

    }
}
