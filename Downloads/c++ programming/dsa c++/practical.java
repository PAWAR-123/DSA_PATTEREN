import java.util.HashSet;
import java.util.Scanner;
import java.util.*;
public class practical {
    public static void main(String args[]){
        int arr[]={1,2,3,4,5,1, 2};
        for(int i=0; i<arr.length; i++){
            
            for(int j=0; j<i; j++){
                if(arr[i]==arr[j]){
                    System.out.println(arr[i]);
                    break;

                }
            }

                     
        }
    



    }

}

//     static boolean isAnagram(String str, String str1){
//      if(str.length()!=str1.length()){
//         return false;
//       }

//       int freq[]=new int[256];
//        for(int i=0; i<str.length(); i++){
//         freq[str.charAt(i)]++;
//         freq[str1.charAt(i)]--;

//        }

//        for(int i=0; i<256; i++){
//         if(freq[i]!=0){
//             return false;
//         }
//        }
//        return true;
//     }
//  public static void main(String args[]){
//     String str="vikas";
//     String str1="sakvi";
//     if(isAnagram(str, str1)){

//     }else{


//     }

    




// }
// }

//     int arr[]={12,11,22,44,12};
//     Set<Integer> num=new HashSet<>();
//     for(int number :arr){
//         num.add(number);

//     }
//     System.out.println(num);
// }
// }
//     int arr[]={1,2,2,3,4,4,5};

//     for(int i=0; i<arr.length; i++){
//         boolean isDuplicate=false;

//         for(int j=0; j<i; j++){
//             if(arr[i]==arr[j]){
//                 isDuplicate=true;
//                 break;
//             }
//         }

//         if(!isDuplicate){
//             System.out.print(arr[i]);
//         }
//     }


// }
// }
//    String str="abaca";
//     int arr[]=new int[256];
   
//     for(int i=0; i<str.length(); i++){
//     char ch=str.charAt(i);
//     arr[ch]++;
//    }

//    for(int i=0; i<str.length(); i++){
//     char ch=str.charAt(i);
//     if(arr[ch]==1){
//         System.out.println(ch);
//         return;
//     }
    
//    }
//    System.out.println("no non reapeating charecter found");



// }
// }
//     String str="ababca";
//     int arr[]=new int[256]; 

//     for(int i=0; i<str.length(); i++){
//         char ch=str.charAt(i);
//         arr[ch]++;
//     }

//     for(int i=0; i<256; i++){
//         if(arr[i]>0){

//             System.out.println((char)i + " --> "+ arr[i]);

//         }
//     }

// }
// }
//     int arr[]={12,23,1,2,5};
//     int target=7;

//     for(int i=0; i<arr.length-1; i++){
//         if(arr[i]+arr[i+1]==target){
//             System.out.println(i+" "+ (i+1));

//         }
//     }
// }
// }
//    String  str="vikas";

//    String reversed=new StringBuilder(str).reverse().toString();

//    System.out.println("reversed string: "+reversed);

//    // print vowels (case insensitive)
//    for(int i=0; i<str.length(); i++){
//     char ch=str.charAt(i);

//     if("AEIOUaeiou".indexOf(ch)!=-1){
//         System.out.println("vowel found "+ch);

//     }
//    }

//     }
// }

// public static void main(String[] args){
// //check number is palindrome or not 
// System.out.println("Enter the number ");
// Scanner sc=new Scanner(System.in);
// int num=sc.nextInt();
// int temp=num;
// int rev=0;
// while(num!=0){
//     int last=num%10;
//     rev=rev*10+last;   //121  10+2=120+1
//     num=num/10;
// }
// if(rev==temp){
//     System.out.println("palindrome number");

// }else{
//     System.out.println("number is not palindrome number");

// }
   



// }

// }

 
    // // find trhe first and last digit number sum 
    // System.out.println("Enter the number you want ");
    // Scanner sc=new Scanner(System.in);
    // int num=sc.nextInt();
    // int last=num%10;
    // int firs=num/10;
    // int sum=last+firs;
    // System.out.println("sum of last and first nnumber "+sum);
    // }
    // }
    // //find the digit number sum
    // System.out.println("Enter the number to find digit");
    // Scanner sc=new Scanner(System.in);
    // int num=sc.nextInt();
    // int sum=0;
    //  while(num !=0){
    //     int last=num%10;
    //     sum=sum+last;
    //     num=num/10;
    // }
    // System.out.println("sum of the number digit is "+sum);
    // }
    // }


        // //write a program to find even number 
        // System.out.println("Enter the number to find even number ");
        // Scanner sc=new Scanner(System.in);
        // int num=sc.nextInt();

        // if(num%2==0){
        //     System.out.println("number is even number");
        // }else{
        //     System.out.println("number is not even number ");      
        // }


        


        




    // //swap the two number
    // int a=12;
    // int b=15;
    // a=a-b;      // 12-15  //-3
    // b=b+a;     // -3-15 =-18
    // a=b-a;   //-18 -3= 15

    // System.out.println(a);


    // System.out.println(b);






     

      
    
















