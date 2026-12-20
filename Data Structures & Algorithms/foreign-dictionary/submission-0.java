class Solution {
    public String foreignDictionary(String[] words) {
        List<List<Integer>> graph = new ArrayList<>();

        // Create graph with 26 characters
        for (int i = 0; i < 26; i++) {
            graph.add(new ArrayList<>());
        }

        int[] indegree = new int[26];

        // Track characters present in words
        boolean[] present = new boolean[26];

        int count = 0;

        // Mark all unique characters
        for (String word : words) {

            for (char ch : word.toCharArray()) {

                int c = ch - 'a';

                if (!present[c]) {
                    present[c] = true;
                    count++;
                }
            }
        }

        // Build graph by comparing adjacent words
        for (int i = 0; i < words.length - 1; i++) {

            String s1 = words[i];
            String s2 = words[i + 1];

            int len = Math.min(s1.length(), s2.length());

            boolean found = false;

            for (int j = 0; j < len; j++) {

                char c1 = s1.charAt(j);
                char c2 = s2.charAt(j);

                if (c1 != c2) {

                    int u = c1 - 'a';
                    int v = c2 - 'a';

                    graph.get(u).add(v);

                    indegree[v]++;

                    found = true;

                    break;
                }
            }

            // Invalid prefix case
            if (!found && s1.length() > s2.length()) {
                return "";
            }
        }

        // Add characters with indegree 0
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < 26; i++) {

            if (present[i] && indegree[i] == 0) {
                q.offer(i);
            }
        }

        StringBuilder ans = new StringBuilder();

        // BFS
        while (!q.isEmpty()) {

            int curr = q.poll();

            ans.append((char) (curr + 'a'));

            for (int next : graph.get(curr)) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    q.offer(next);
                }
            }
        }

        // Cycle detection
        if (ans.length() != count) {
            return "";
        }

        return ans.toString();
    }
}

