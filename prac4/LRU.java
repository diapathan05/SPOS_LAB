import java.util.*;
public class LRU {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter frames: ");
        int f = sc.nextInt();
        int[] pages = {7,0,1,2,0,3,0,4,2,3,0,3,2,3};
        
        int[] mem = new int[f];
        int[] counter = new int[f];
        Arrays.fill(mem, -1);
        int faults = 0, time = 0;
        
        for(int page : pages) {
            boolean found = false;
            for(int j=0; j<f; j++) {
                if(mem[j] == page) {
                    found = true;
                    counter[j] = time++;
                    break;
                }
            }
            if(!found) {
                int lru = 0;
                for(int j=1; j<f; j++) 
                    if(counter[j] < counter[lru]) lru = j;
                mem[lru] = page;
                counter[lru] = time++;
                faults++;
            }
            System.out.println(Arrays.toString(mem));
        }
        System.out.println("Page Faults: " + faults);
    }
}