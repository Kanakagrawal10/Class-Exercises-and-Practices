public class evennumbeer {
    public static void main(String[] args){
        int[]arr = {2,3,4,5,6,7,8,9,10,12};
        int i = 0;
        System.out.println("Even numbers are:");
        while(i<arr.length){
            if(arr[i] % 2 == 0){
                System.out.println(arr[i]);
            }
            i++;
        }

    }

}
