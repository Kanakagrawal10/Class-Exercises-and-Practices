public class evnind {
    public static void main(String[] args){
        int[]arr = {11,22,33,44,55,66,77,88,99,100};
        System.out.println("Values at odd indices:");
        for (int i =1; i<arr.length;i +=2){
            System.out.println(arr[i]);
        }
    }

}
