
package ByteStream;

import java.io.FileInputStream;
import java.io.IOException;

public class FStreams {

    public static void main(String[] args) {

        String path = "C:\\Users\\anbalan\\Downloads\\shopping-cart.png";
        

        try {
        	
            System.out.println("Reading started...");

            FileInputStream fins = new FileInputStream(path);

            int data;
            long count = 0;

            while ((data = fins.read()) != -1) {
                count++;
            }

            fins.close();

            System.out.println("Reading completed!");
            System.out.println("Total bytes read: " + count);
            System.out.println("Size in KB: " + (count / 1024.0));
            System.out.println("Size in MB: " + (count / (1024.0 * 1024.0)));

        }
        catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
