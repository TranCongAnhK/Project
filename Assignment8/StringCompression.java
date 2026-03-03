
package Assignment8;
    import java.util.Scanner;
    import java.util.Arrays;
public class StringCompression {
    public static void main(String[] args) {
        Scanner A = new Scanner (System.in);
        System.out.print("Nhap chuoi: ");
        String n = A.nextLine();
        StringBuilder sb = new StringBuilder();
        int count = 1;
        
        for (int i =1; i < n.length(); i++ ){
        if (n.charAt(i) == n.charAt(i-1)){
        count ++;
        }else{
        sb.append(n.charAt(i-1)).append(count);
        count =1;
        }
        }
        sb.append(n.charAt(n.length()-1)).append(count);
        System.out.println("Chuoi sau khi nen: "+ sb.toString());
    }
}
