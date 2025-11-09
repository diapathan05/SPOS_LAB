import java.util.*;
import java.io.*;

public class MacroProcessor {
    static List<String> mnt = new ArrayList<>();
    static List<String> mdt = new ArrayList<>();
    
    public static void main(String[] args) throws Exception {
        // PASS 1
        BufferedReader in = new BufferedReader(new FileReader("input.txt"));
        PrintWriter out1 = new PrintWriter("output_pass1.txt");
        String line;
        
        while ((line = in.readLine()) != null) {
            if (line.equals("MACRO")) {
                String name = in.readLine().split(" ")[0];
                mnt.add(name);
                while (!(line = in.readLine()).equals("MEND")) {
                    mdt.add(line);
                }
            } else {
                out1.println(line);
            }
        }
        in.close(); out1.close();
        
        // PASS 2
        in = new BufferedReader(new FileReader("output_pass1.txt"));
        PrintWriter out2 = new PrintWriter("output_pass2.txt");
        
        while ((line = in.readLine()) != null) {
            if (mnt.contains(line.split(" ")[0])) {
                for (String macroLine : mdt) {
                    out2.println(macroLine);
                }
            } else {
                out2.println(line);
            }
        }
        in.close(); out2.close();
        
        System.out.println("DONE!");
    }
}