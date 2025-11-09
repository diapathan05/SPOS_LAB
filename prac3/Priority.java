import java.util.*;
public class Priority {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        int[] bt = new int[n], priority = new int[n], wt = new int[n], tat = new int[n];
        
        for(int i=0; i<n; i++) {
            System.out.print("P"+(i+1)+" Burst: ");
            bt[i] = sc.nextInt();
            System.out.print("P"+(i+1)+" Priority: ");
            priority[i] = sc.nextInt();
        }
        
        // Sort by priority (lower number = higher priority)
        for(int i=0; i<n; i++) {
            for(int j=0; j<n-1; j++) {
                if(priority[j] > priority[j+1]) {
                    // Swap
                    int temp = priority[j]; priority[j] = priority[j+1]; priority[j+1] = temp;
                    temp = bt[j]; bt[j] = bt[j+1]; bt[j+1] = temp;
                }
            }
        }
        
        wt[0] = 0;
        for(int i=1; i<n; i++) 
            wt[i] = wt[i-1] + bt[i-1];
        
        for(int i=0; i<n; i++) 
            tat[i] = wt[i] + bt[i];
        
        System.out.println("\nProcess\tBT\tPriority\tWT\tTAT");
        for(int i=0; i<n; i++) 
            System.out.println("P"+(i+1)+"\t"+bt[i]+"\t"+priority[i]+"\t\t"+wt[i]+"\t"+tat[i]);
    }
}