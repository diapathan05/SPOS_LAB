import java.util.*;
public class Optimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter frames: ");
        int f = sc.nextInt();
        int[] pages = {7,0,1,2,0,3,0,4,2,3,0,3,2,3};
        
        int[] mem = new int[f];
        Arrays.fill(mem, -1);
        int faults = 0;
        
        for(int i=0; i<pages.length; i++) {
            boolean found = false;
            for(int j=0; j<f; j++) {
                if(mem[j] == pages[i]) {
                    found = true;
                    break;
                }
            }
            if(!found) {
                if(i < f) {
                    mem[i] = pages[i];
                } else {
                    int farthest = -1, replace = 0;
                    for(int j=0; j<f; j++) {
                        int next = pages.length;
                        for(int k=i+1; k<pages.length; k++) {
                            if(mem[j] == pages[k]) {
                                next = k;
                                break;
                            }
                        }
                        if(next > farthest) {
                            farthest = next;
                            replace = j;
                        }
                    }
                    mem[replace] = pages[i];
                }
                faults++;
            }
            System.out.println(Arrays.toString(mem));
        }
        System.out.println("Page Faults: " + faults);
    }
}