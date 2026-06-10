import java.util.Arrays;

public class day5 {
    
    public static void main(String[] args) {
        // int[] arr;
        // arr=new int[5];
        // arr[0]=10;
        // arr[1]=20;
        // arr[2]=30;
        // arr[3]=40;
        // arr[4]=50;
        // int[] arr2={100,200,300,400,500};
        // System.out.println(arr2[1]);

        // int sum=0;

        // for(int i=0;i<arr2.length;i++){
        //     //sum of elements
        //     // int sum=0;
        //     sum=sum+arr2[i];
        //     // System.out.println(sum);
        // }
        // System.out.println(sum);


        // for (int num:arr){
        //     if (num%2==0){
        //         System.out.println("Even number found, skipping: "+num);
        //         continue;
        //     }
        //     else{
        //         num=num*2;
        //     }
        //     System.out.println(num);
        // }

        // int sum=0;
        // for (int num:arr2) sum+=num;
        // System.out.println("Sum of elements in arr2: "+sum);

        // int[] arr3={5,10,15,20,25};
        // //search 15 in arr3
        // int searchNum=55;
        // boolean isFound=false;
        // for (int num:arr3){
        //     if (num==searchNum){
        //         isFound=true;
        //         System.out.println("Found number: "+searchNum +" in arr3");
        //         break;
        //     }
        // }
        // if (!isFound){
        //     System.out.println("Number: "+searchNum+" not found in arr3");
        // }

        // int[] a={10,20,30,40,50};
        // System.out.println(Arrays.toString(a));

        // int[] b={11,1,23,45,77,1,67,90};
        // b=Arrays.sort(b);
        // System.out.println(Arrays.toString(b));
        int[] a={11,23,45,77,1,67,90};
        int[] b={11,1,23,45,77,1,67,90};
        System.out.println(Arrays.equals(a, b));
        int[] c=new int[5];
        Arrays.fill(c, 1);
        System.out.println(Arrays.toString(c));
        int[] d=Arrays.copyOf(a,10);
        System.out.println(Arrays.toString(d));
        //copyrange
        //binary search
        //2d arrays
        
    }
    
}
