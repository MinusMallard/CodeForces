import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class MakeItEqual {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        while (x-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            HashMap<Integer, Integer> s = new HashMap<>();
            HashMap<Integer, Integer> t = new HashMap<>();

            for (int i = 0; i < n; i++) {
                int num = sc.nextInt();
                s.put(num, s.getOrDefault(num, 0) +1 );
            }

            for (int i = 0; i < n; i++) {
                int num = sc.nextInt();
                t.put(num, t.getOrDefault(num, 0) +1 );
            }
            
            HashMap<Integer, Integer> sn = new HashMap<>();
            HashMap<Integer, Integer> tn = new HashMap<>();
            for (Map.Entry<Integer, Integer> entry: s.entrySet()) {
                int key = entry.getKey();
                int value = entry.getValue();
                int minValue = Math.min(key%k, (k-key%k)%k);
                if (sn.containsKey(minValue)) {
                    sn.put(minValue, sn.get(minValue)+value);
                } else {
                    sn.put(minValue, value);
                }
            }

            for (Map.Entry<Integer, Integer> entry: t.entrySet()) {
                int key = entry.getKey();
                int value = entry.getValue();
                int minValue = Math.min(key%k, Math.abs(key%k-k));
                if (tn.containsKey(minValue)) {
                    tn.put(minValue, tn.get(minValue)+value);
                } else {
                    tn.put(minValue, value);
                }
            }
            
            if (sn.equals(tn)) System.out.println("yes");
            else System.out.println("no");
        }

        sc.close();
    }
}