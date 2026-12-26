import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class ArrayProblem1 {
    public static void main(String[] args) {
        int[] arr = {8,0,1,0,1};

        int ans = findUniquesNum(arr);
        System.out.println(ans);

        /*int[] ans = sortZeroOne(arr);
        System.out.println(ans);*/
        //int[] ans = getMultiple(arr);
        //System.out.println(Arrays.toString(ans));
        //getAverage(arr);
        //getMultiple(arr);
        //boolean ans = searchArray(arr, 5);
        //int[] ans = countZeroOne(arr);
        //int ans = unsortedElement(arr);
        //System.out.println(ans);

        /*Before Swap
        System.out.println("Before Swapping : " + Arrays.toString(arr));
        swapExtremeElement(arr);
        System.out.println("After Swapping : " + Arrays.toString(arr));*/

        /*Reverse
        int[] ans = reverseArray(arr);
        System.out.println(Arrays.toString(ans));*/

        /*sortZeroOne(arr);
        System.out.println(Arrays.toString(arr));*/
    }





    public static double getAverage(int[] arr){
        double sum = 0;
        for(int i=0; i<= arr.length-1; i++){
            sum = sum + arr[i];
        }
        System.out.println(sum);
        int size = arr.length;
        double avg = 0;
        avg = sum/size;
        System.out.println(avg);
        return avg;
    }

    public static int[] getMultiple(int[] arr){
        int size = arr.length;
        int newArray[] = new int[size];
        for(int i=0; i<size; i++) {
            int element = arr[i];
            int newElement = element * 10;
            newArray[i] = newElement;
        }
        return newArray;
    }

    public static boolean searchArray(int[] arr, int target){
        int size = arr.length;
        for(int i=0; i<size; i++){
            if(arr[i] == target){
                return true;
            }
        }
        return false;
    }

    public static int findMax(int arr[]) {
        int max = arr[0];
        for(int i=0; i< arr.length; i++){
            /*if(arr[i] > max){
            max = arr[i];
            }*/
            max = Math.max(max, arr[i]);

        }
        return max;
    }

    public static int[] posNegSum(int[] arr){
        int posSum = 0;
        int negSum = 0;

        for(int i=0; i< arr.length; i++){
            if(arr[i] > 0){
                posSum = posSum + arr[i];
            }
            else {
                negSum = negSum + arr[i];
            }
        }
        int ans[] = {posSum, negSum};
        return ans;
    }

    public static int[] countZeroOne(int[] arr){
        int ones = 0;
        int zero = 0;
        for(int i=0; i<arr.length; i++){
            if(arr[i] ==  1){
                ones++;
            }else {
                zero++;
            }
        }
        int[] ans = {ones,zero};
        return ans;
    }

    public static int unsortedElement(int[] arr){

        for(int i=0; i< arr.length; i++){
            if(arr[i+1] <= arr[i]) {
                return arr[i+1];
            }
        }
        return -1;
    }

    public static void swapAlternateElement(int[] arr){

        for(int i=0; i+1<arr.length; i+=2) {
            int swap = arr[i];
            arr[i] = arr[i + 1];
            arr[i+1] = swap;
        }
    }

    public static void swapExtremeElement(int[] arr){

        int last = arr.length - 1;
        for(int i=0; i< arr.length-1; i++){
            int temp = arr[0];
            arr[0] = arr[last];
            arr[last] = temp;
        }

    }

    public static int[] reverseArray(int[] arr){
        int size = arr.length;
        int[] newArr = new int[size];
        int last = size;
        for(int i=0; i<size; i++){
           newArr[last-1] = arr[i];
           last--;
        }
        return newArr;
    }

    public static int[] justRightShift(int[] arr){
        int n = arr.length-1;
        for(int i=0; i<n; i++){
            int temp = arr[i];
            arr[i] = arr[i+1];
            arr[i+1] = temp;
        }
        return arr;
    }

    public static int[] printExtremeElement(int[] arr){
        int n = arr.length;
        int[] newArr = new int[n];
        for(int i=0; i<n; i++){
            if(arr[i] == newArr[i]){
                System.out.println(arr[i]);
            }
            arr[i] = newArr[n-1];

        }
        return arr;
    }

    public static void modeOfNumber(int[] arr){

        HashMap<Integer, Integer> freq = new HashMap<>();
        for(int num: arr){
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        int highestFreq = Integer.MIN_VALUE;
        int highestNum = -1;
        for(int key: freq.keySet()){
            int currentKey = key;
            int currentfreq = freq.get(key);
            if(currentfreq > highestFreq){
                highestFreq = currentfreq;
                highestNum = currentKey;

            }

        }
    }

    public static void sortZeroOne(int[] arr){
        int n = arr.length;
        int i = 0;
        int j = n-1;

        while(i<j){
          if(arr[i] == 1 && arr[j] == 0){
              arr[i] = 0;
              arr[j] = 1;
          }
          if (arr[i] == 0){
              i++;
          }
          if (arr[j] == 1){
              j--;
          }
        }
    }

    public static int findUniquesNum(int[]arr){
        int result = 0;
        for(int num : arr){
            result = result ^ num;
        }
        return result;
    }
}
