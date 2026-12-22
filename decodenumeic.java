import java.util.*;

public class decodenumeic {
    
    
     

    public static void main(String[] args) {

        Scanner sn = new Scanner(System.in);

        int n = sn.nextInt();

        String v = (n & 1) != 0 ? "Yes" : "No";
        String e = (n & 2) != 0 ? "Yes" : "No";
        String d = (n & 4) != 0 ? "Yes" : "No";

        System.out.println("Code " + n + " -> View: " + v
                + " | Edit: " + e + " | Delete: " + d);
    }
}

