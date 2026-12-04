import java.io.*;
import java.util.*;
class ProductWithoutSelf{
    public static void main(){
        int a[] = new int[10];
        int i = 0;
        int prod[] = new int[a.length];
        Arrays.fill(prod,1);
        int left = a[0];
        for(int i = )               
    }

    int[] productWS(int[] nums){
        int valueSoFar = a[0],index =0,n = nums.length;
        int[] result = new int[n];
        Arrays.fill(result,1);

        while(index<n-1){
            valueSoFar *=nums[index];
            result[index+1] *=valueSoFar;
            index++;
        }

        index = n-1;
        valueSoFar = 1;
        while(index>0){
            valueSoFar *=nums[index];
            result[index-1] *= valueSoFar;
            index--;
        }

        return result;

        
    }
}