import java.util.*;
public class RoundRobin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        int[] bt = new int[n], wt = new int[n], tat = new int[n], rem_bt = new int[n];
        
        System.out.println("Enter Burst Time:");
        for(int i=0; i<n; i++) {
            System.out.print("P"+(i+1)+": ");
            bt[i] = sc.nextInt();
            rem_bt[i] = bt[i];
        }
        
        System.out.print("Enter Time Quantum: ");
        int tq = sc.nextInt();
        int t = 0;
        
        while(true) {
            boolean done = true;
            for(int i=0; i<n; i++) {
                if(rem_bt[i] > 0) {
                    done = false;
                    if(rem_bt[i] > tq) {
                        t += tq;
                        rem_bt[i] -= tq;
                    } else {
                        t += rem_bt[i];
                        wt[i] = t - bt[i];
                        rem_bt[i] = 0;
                    }
                }
            }
            if(done) break;
        }
        
        for(int i=0; i<n; i++) 
            tat[i] = bt[i] + wt[i];
        
        System.out.println("\nProcess\tBT\tWT\tTAT");
        for(int i=0; i<n; i++) 
            System.out.println("P"+(i+1)+"\t"+bt[i]+"\t"+wt[i]+"\t"+tat[i]);
    }
}