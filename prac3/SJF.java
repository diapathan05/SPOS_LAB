import java.util.*;
public class SJF {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        int[] at = new int[n], bt = new int[n], rt = new int[n];
        
        for(int i=0; i<n; i++) {
            System.out.print("P"+(i+1)+" Arrival: ");
            at[i] = sc.nextInt();
            System.out.print("P"+(i+1)+" Burst: ");
            bt[i] = sc.nextInt();
            rt[i] = bt[i];
        }
        
        int complete=0, time=0, min=999, shortest=0;
        boolean check = false;
        
        while(complete != n) {
            for(int i=0; i<n; i++) {
                if(at[i]<=time && rt[i]<min && rt[i]>0) {
                    min = rt[i];
                    shortest = i;
                    check = true;
                }
            }
            if(!check) { time++; continue; }
            
            rt[shortest]--;
            min = rt[shortest];
            if(min==0) min=999;
            
            if(rt[shortest]==0) {
                complete++;
                System.out.println("P"+(shortest+1)+" finished at: "+(time+1));
            }
            time++;
        }
    }
}