import java.io.*;

public class TwoPass {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("input.txt"));
        String line;
        
        // PASS 1 - Symbol Table
        String sym[] = new String[10];
        int addr[] = new int[10];
        int symcount = 0;
        int lc = 0;
        
        System.out.println("PASS 1:");
        System.out.println("LC\tCODE");
        
        while ((line = br.readLine()) != null) {
            String t[] = line.split(" ");
            
            if (t[0].equals("START")) {
                lc = Integer.parseInt(t[1]);
            }
            
            System.out.println(lc + "\t" + line);
            
            if (!t[0].equals("") && !t[0].equals("START") && !t[0].equals("END") && 
                !t[0].equals("READ") && !t[0].equals("MOVER") && !t[0].equals("MOVEM")) {
                sym[symcount] = t[0];
                addr[symcount] = lc;
                symcount++;
            }
            
            lc++;
        }
        br.close();
        
        System.out.println("\nSYMBOL TABLE:");
        System.out.println("SYMBOL\tADDRESS");
        for (int i = 0; i < symcount; i++) {
            System.out.println(sym[i] + "\t" + addr[i]);
        }
        
        // PASS 2 - Machine Code
        br = new BufferedReader(new FileReader("input.txt"));
        lc = 0;
        
        System.out.println("\nPASS 2:");
        System.out.println("LC\tMACHINE CODE");
        
        while ((line = br.readLine()) != null) {
            String t[] = line.split(" ");
            
            if (t[0].equals("START")) {
                lc = Integer.parseInt(t[1]);
                continue;
            }
            if (t[0].equals("END")) break;
            
            String code = lc + "\t";
            
            if (t[0].equals("READ")) {
                for (int i = 0; i < symcount; i++) {
                    if (sym[i].equals(t[1])) {
                        code += "09 " + addr[i];
                    }
                }
            }
            else if (t[0].equals("MOVER")) {
                code += "04 ";
                for (int i = 0; i < symcount; i++) {
                    if (sym[i].equals(t[2])) {
                        code += addr[i];
                    }
                }
            }
            else if (t[1].equals("DS")) {
                code += "00";
            }
            else if (t[1].equals("DC")) {
                code += "01";
            }
            else {
                code += "--";
            }
            
            System.out.println(code);
            lc++;
        }
        br.close();
    }
}