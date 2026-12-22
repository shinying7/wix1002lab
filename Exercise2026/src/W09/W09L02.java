package W09;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.net.URL;
import java.net.URLConnection;
import java.util.Scanner;

public class W09L02 {
    public static void main(String[] args) {
        try {
            URL u = new URL("http://www.fsktm.um.edu.my");
            URLConnection cnn = u.openConnection();
            InputStream stream = cnn.getInputStream();
            Scanner in = new Scanner(stream);

            PrintWriter out = new PrintWriter(new FileOutputStream("index.htm"));
            while (in.hasNextLine()) {
                out.println(in.nextLine());
            }
            out.close();
            in.close();
            System.out.println("The web page is saved to index.htm");
        } catch (IOException e) {
            System.out.println("IO Error:" + e.getMessage());
        }
    }
}
