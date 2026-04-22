import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;
import java.util.stream.Collector;
import java.util.stream.Collectors;
// java 8 feature learn with practical example and example how to create logic on it 
public class zero {
public static void main(String[] args){
   String str="VIKAS";
  str.toUpperCase();
   int vowel=0;
   for(int i=0; i<str.length(); i++){
    if(str.charAt(i)=='A' || str.charAt(i)=='E' || str.charAt(i)=='I' || str.charAt(i)=='O' || str.charAt(i)=='U'){
    vowel++;
    }else{

    }
  

   }
 
  System.out.println(vowel);
  }
}


//   int arr[]={1,2,0,3,5,0,3};
//    int sum=0;
//    int max=0;
//    int k=3;

//    for(int i=0; i<k; i++){
//     sum=sum+arr[i];
//    }
//    for(int i=k; i<arr.length; i++){
//     sum=sum+ arr[i]- arr[i-k];
//     max=Math.max(max, sum);

//    }
//    System.out.println(max+" "+ sum);
// }
// }

//   int j=0;
//   for(int i=0; i<arr.length; i++){
//     if(arr[i]!=0){
//      int temp=arr[i];
//      arr[i]=arr[j];
//      arr[j]=temp;
//      j++;
//     }

    
//   }
//  for(int i=0; i<arr.length; i++){
//   System.out.print(arr[i]);
//  }


// }
// }
// //   int arr[]={12,3,11,2,1};
// //   int start=0;
//   int end=arr.length-1;
//   while(start<end){
//      int temp=arr[start];
//      arr[start]=arr[end];
//      arr[end]=temp;
//      start++;
//      end--;

//   }
//  for(int i=0; i<arr.length; i++){
//   System.out.println(arr[i]);
//  }

// }
// }
//    int arr[]={12,13,14,13};
//    int target=25;
//    int start=0;
//    int end=arr.length-1;
//    while(start< end){
//     if(arr[start]+arr[end]==target){
//       System.out.println(arr[start]+ " "+ arr[end]); 
//     }

//     start++;
//     end--;
//    }
// }
// }

//  int arr[]={12,13,11,44,66,3};
//  int sum=0;
//  for(int i=0; i<arr.length; i++){
//     if(arr[i]%2!=0){
//         sum=sum+arr[i];

//     }
//  }
//  System.out.println(sum);
// }
// }


//  int arr[]={1,2,3,0,0,4};
//  int n=arr.length;
//  int temp[]=new int[n];
//  int index=0;

//  for(int i=0; i<arr.length; i++){
//     if(arr[i]!=0){
//         temp[index++]=arr[i];
//     }
//  }
//  while(index<n){
//     temp[index++]=0;
//  }

//  for(int i=0; i<temp.length; i++){
//     System.out.print(temp[i]);

//  }
// }
//  }
//    int arr[]={12,0,0,2,1};
//    int arr1[]=new int[arr.length];
//    for(int i=0; i<arr.length; i++){
//  if(arr[i]!=0){
//  arr1[i]=arr[i];
//  } 
//  else{
//   arr1[i]=arr[i];
//  }

//  }
 
//  for(int i=0; i<arr1.length; i++){
//     System.out.println(arr1[i]);
//  }
 
//    }




// }
 

//     for(int i=0; i<arr.length; i++){
//          for(int j=0; j<arr.length; j++){
//               if(arr[i]< arr[j]){
//                 int temp=arr[i];
//                 arr[i]=arr[j];
//                 arr[j]=temp;
//               }
//          }
//     }
//    for(int i=0; i<arr.length; i++){
//        System.out.println(arr[i]);
//    }
// }
// }
//       int arr[]={12,13,4,16,88};
//       PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)->a-b);
//       for(int num:arr){
//         pq.add(num);
//       }
//       pq.poll();
//       int second=pq.poll();
//       System.out.println(second);
// }
// }
//       int max=0;
//       int second=0;
//       for(int i=0; i<arr.length; i++){
//            if(max<arr[i]){
//               second=max;
//               max=arr[i];
              
            
//            }else if(arr[i]> second && max!=second){
//             second=arr[i];
//            }
//       }
//       System.out.println(second);


// }
// }
//    int arr[]=new int[6];
//      arr[0]=12;
//      arr[1]=13;
//      arr[2]=14;
//      arr[3]=15;
//      int n=4;
//      int pos=2;
//      int element=25;
//      for(int i=n; i>pos; i--){
//         arr[i]=arr[i-1];
//      }
//      arr[pos]=element;
//      n++;

//   for(int i=0; i<n; i++){
//     System.out.println(arr[i]);
//   }


//  }
// }
    
//     int newlenght=0;
//      int arr1[]=new int [newlenght];
//     for(int i=0; i<arr.length; i++){
//         if(arr[i]!=4){
//         arr1[newlenght]=arr[i];
//         newlenght++;
            
//         }
       
//     }

//    for(int i=0; i<newlenght; i++){
//         System.out.println(arr1[i]);
//        }
      
//     }
// }

// public static void main(String[] args) {
// List<String>  list=Arrays.asList("A","B","C");
// list.forEach(s->System.out.println(s));
// list.forEach(System.out::println);

// }

// }






// public class zero {
//      public static void main(String[] args) {
//         String str="javaprogramming";
//         int start=str.indexOf('p');
//         int end=str.indexOf('g');
//        if(start!=-1 && end !=-1 && start< end){
//         String result=str.substring(start, end+1);
//         System.out.println(result);

//        }        


// }
// }

//     public static void main(String args[]){
//    int arr[]={1,2,3,0,0,3};
//    Arrays.sort(arr);
//    Collections.reverse(Arrays.asList(arr));
//    System.out.println(Arrays.toString(arr));

//     }
// }
//     for(int i=cx`0; i<arr.length; i++){
//         for(int j=0; j<arr.length-1; j++){
//             if(arr[j]==0){
//             int temp=arr[j];
//               arr[j]=arr[j+1];
//               arr[j+1]=temp;

//          }
//         }
         
//     }
//  for(int i=0; i<arr.length; i++){
//     System.out.print(arr[i]);
//  }

//     }



// }
    

