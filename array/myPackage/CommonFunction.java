package myPackage;
import java.util.List;

public class CommonFunction {
    public int [] reverseArray(int [] arr, int left, int right){
        int temp;
        while( left < right ){
            temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        return arr;
    }
    public <T> List<T> reverseList(List<T> list, int left, int right){
        T temp;
        while( left < right ){
            temp = list.get(left);
            list.set(left, list.get(right));
            list.set(right, temp);
        }
        return list;
    }
}
