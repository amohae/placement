package mamgivingquestion;

public class frequencyofeachstring {

    public static void main(String[] args) {

        String[] s = {"Apple", "Orange", "Apple", "Gova", "Orange", "Apple"};

        boolean[] visited = new boolean[s.length];

        for (int i = 0; i < s.length; i++) {

            if (visited[i] == true) {
                continue;
            }

            int count = 1;

            for (int j = i + 1; j < s.length; j++) {

                if (s[i].equals(s[j])) {
                    count++;
                    visited[j] = true;
                }
            }

            System.out.println(s[i] + " = " + count);
        }
    }
}