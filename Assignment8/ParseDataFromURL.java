
package Assignment8;
    import java.util.Scanner;
public class ParseDataFromURL {
    public static void main(String[] args) {
      Scanner A = new Scanner (System.in);
        System.out.print("Nhap URl: ");
        String n = A.nextLine();
        
        int startPr = n.indexOf("://");
        String pro = n.substring(0, startPr);
        
        int startDm = startPr +3;
        int startPa = n.indexOf("/",startDm);
        
        String Dm = n.substring(startDm, startPa);
        String pa = n.substring(startPa);
        
        System.out.println("Protocol: "+pro);
        System.out.println("Domain: "+Dm);
        System.out.println("Path: "+pa);
    }
}
