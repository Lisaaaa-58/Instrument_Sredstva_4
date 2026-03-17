import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader f = new BufferedReader(new FileReader("26.txt"));

        String[] firstLine = f.readLine().split(" ");
        int a = Integer.parseInt(firstLine[0]);
        int b = Integer.parseInt(firstLine[1]);

        ArrayList<Integer> d = new ArrayList<>();
        int s = 0;
        int count = 0;

        String line;
        while ((line = f.readLine()) != null) {
            int weight = Integer.parseInt(line);
            if (weight >= 200 && weight <= 210) {
                s += weight;
                count++;
            } else {
                d.add(weight);
            }
        }
        f.close();

        Collections.sort(d);

        ArrayList<Integer> d2 = new ArrayList<>();
        int i = 0;
        while (i < d.size() && sumList(d2) + d.get(i) <= b - s) {
            count++;
            d2.add(d.get(i));
            i++;
        }

        int k = d.size() - 1;
        while (i > 0) {
            while (k >= 0) {
                if (d.get(k) != 0 && sumList(d2) - d2.get(i-1) + d.get(k) <= b - s) {
                    d2.set(i-1, d.get(k));
                    d.set(k, 0);
                    i--;
                    break;
                } else {
                    k--;
                }
            }
        }

        s += sumList(d2);
        System.out.println(count + " " + s);
    }

    private static int sumList(ArrayList<Integer> list) {
        int sum = 0;
        for (int num : list) {
            sum += num;
        }
        return sum;
    }
}