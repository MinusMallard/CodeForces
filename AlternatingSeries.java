import java.util.Scanner;

public class AlternatingSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int c = sc.nextInt();
        while (c > 0) {
            int n = sc.nextInt();
            int[] ans = new int[n]; 
            for (int i = 0; i < n; i=i+2) {
                ans[i] = -1;
            }
            for (int i = n-1; i > 0; i--) {

                if(i%2 == 1) {
                    if (i == n-1) {
                        ans[i] = 2;
                    } else {
                        ans[i] = 3;
                    }
                    
                }
            }
            String ansString = "";
            for (int i = 0; i < n; i++) {
                ansString += (ans[i]);
                ansString+=(" ");
            }
            System.out.println(ansString);
            c--;
        }
        sc.close();
    }
    
}
