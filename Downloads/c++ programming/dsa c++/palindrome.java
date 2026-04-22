
public class palindrome {
public static void main(String[] args){
    //mirror string problem 
    String str="java";
    String str1="";
    for(int i=str.length()-1; i>=0; i--){
        str1+=str.charAt(i);
    }
   StringBuffer s=new StringBuffer(str+str1);
   System.out.println(s);
   

}
}

//     String str="java";
//     int n=4;
//     for(int i=1; i<=n; i++){

//       for(int space=1; space<=n-1; space++){
//         System.out.print("  ");
//       }
//     System.out.println(str);

//     }


// }
// }

//     String str="java";
//     str=str.toLowerCase();
//     for(int i=0; i<4; i++){
//         System.out.println(str);
//     }

// }
// }
//     String str="java";
//     str=str.toUpperCase();
//     for(int i=0; i<3; i++){
//         System.out.println(str);

//     }



// }
// }
// String str="PATTERN";
// int n=str.length();
// for(int i=0; i<n; i++){

//  for(int j=0; j<n; j++){
//     if(i==j || i+j == n-1){
//         System.out.print(str.charAt(i));

//     }else {
//         System.out.print(" ");
//     }
//  }
// System.err.println(" ");
// }

// }
// }
// String str="java";
// str=str.toUpperCase();
// for(int i=0; i<str.length(); i++){
// String rotation=str.substring(i)+str.substring(0, i);

//  System.out.println(rotation);
// }


// }
// }
//      String str="java";
//     str=str.toUpperCase();
//     for(int i=str.length()-1; i>=0; i--){
//         for(int j=0; j<=i; j++){
//             System.out.print(str.charAt(j));
//         }
//         System.out.println(" ");
//     }
// }
// }
// // find the all string pattern
// String str="vikas";
// int cont=0;
// int len=str.length();
// str=str.toUpperCase();

// for(int i=0; i<len; i++){
//     if(str.charAt(i)=='A' || str.charAt(i)=='I' || str.charAt(i)=='E'||str.charAt(i)=='U'|| str.charAt(i)=='O'){
//         cont++;

//     }
// }
// System.out.println("total count of vowvels is "+cont);
//     }
// }

// public static void search(String text, String pattern){

//  int n=text.length();
//  int m=pattern.length();
 
//  for( int i=0 ; i<=n-m; i++ ){
//     int j;

//     for(j=0; j<m; j++){
//         if(text.charAt(i+j)!=pattern.charAt(j)){
//             break;
//         }

//     }
//     if(j==m){
//         System.out.println("patteren found at index "+i);

//     }
//  }


// }


// public static void main(String args[]){
// // naiveSearch pattern logic in java language 
// search("AABAACAADAABAABA", "AABA");
   
    
//  }


// }

// public static void main(String args[]){
//     String str="vikaspawar";
//     HashMap<Character,Integer> countmap=new HashMap<>();
// for(int i=0; i<str.length(); i++){
//   char ch=str.charAt(i);
//   if(countmap.containsKey(ch)){
//     countmap.put(ch, countmap.get(ch)+1);
//   }
//   else{
//     countmap.put(ch, 1);
//   }

// }
//   for(Character ch:countmap.keySet()){
//     System.out.println( ch +" "+ countmap.get(ch));
//   }

// }

// }

// public static void main(String args[]){
// String str="vikas pawar";
// int count =1;
// for(int i=0; i<str.length(); i++){
//    if(str.charAt(i)==' '){
//        count++;
//    }


// }
//  System.out.println(count);
       
// }

// }

