package Array;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
    Arrayss arr=new Arrayss();
       int []a={15,14,2,83,43,95,22,3,1,100};
       Arrays.sort(a);
       arr.traversal(a);
       int result=arr.binarysearch(a,33,0,a.length-1);

       if (result!=-1)
           System.out.println("value found at index"+result);
       else
           System.out.println("value not found");



       //Arrays.sort(a);استخدمنا الدالة حقه Arrays
        //arr.traversal(a);

       //int []a2= new int[7];
       //arr.input(a2);

       //arr.update(a, 4, 18 );


 //   arr.reverse_traversal(a);
     // arr.traversal2(a);



        //System.out.println(Arrays.toString(a2));



    }

}
