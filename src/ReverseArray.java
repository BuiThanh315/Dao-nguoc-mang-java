import java.util.Scanner;

public class ReverseArray {
    public static void main(String[] args){
        int size;
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập độ dài mảng: ");
        size = sc.nextInt();
        int array[] = new int[size];
        for (int i = 0; i < array.length; i++){
            array[i] = (int) (Math.random()*100);
        }

        System.out.println("-------------------");
        System.out.println("Mảng ban đầu");
        for (int i = 0; i < array.length; i++){
            System.out.print(array[i] + " ");
        }
        System.out.println();

        for (int i = 0; i < array.length / 2; i++){
            int temp = array[i];
            array[i] = array[size - 1 - i];
            array[size - 1 - i] = temp;
        }
        System.out.println("-------------------");
        System.out.println("Mảng sau khi đảo ngược");
        for (int i = 0; i < array.length; i++){
            System.out.print(array[i] + " ");
        }
    }
}
