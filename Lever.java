import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Lever {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int c = sc.nextInt();
        while (c > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            int[] b = new int[n];
            
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            for (int i = 0; i < n; i++) {
                b[i] = sc.nextInt();
            }

            List<Integer> ls = new ArrayList<>();
            List<Integer> ls2 = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                if (a[i] > b[i]) {
                    ls.add(i);
                } else if (b[i] > a[i]) ls2.add(i);
            }
            int ans = 0;
            boolean loop = true;
            while (loop) {
                if (!ls.isEmpty()) {
                    int ind = ls.get(0);
                    a[ind]--;
                    if (a[ind] <= b[ind]) {
                        ls.remove(0);
                    }
                } else {
                    loop = false;
                }
                if (!ls2.isEmpty()) {
                    int ind = ls2.get(0);
                    a[ind]++;
                    if (a[ind] >= b[ind]) {
                        ls2.remove(0);
                    }
                }
                ans++;
                if (!loop) System.out.println(ans);
            }
            c--;
        }
    } 
}
