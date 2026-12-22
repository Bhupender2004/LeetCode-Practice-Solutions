class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        // Step 1: Count character frequencies
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }
        // Step 2: Store non-zero frequencies
        List<Integer> list = new ArrayList<>();
        for (int f : freq) {
            if (f > 0) {
                list.add(f);
            }
        }
        // Step 3: If distinct characters <= k
        if (list.size() <= k) {
            return 0;
        }
        // Step 4: Sort frequencies
        Collections.sort(list);

        // Step 5: Delete least frequent characters
        int deletions = 0;
        int remove = list.size() - k;

        for (int i = 0; i < remove; i++) {
            deletions += list.get(i);
        }
        return deletions;
    }
}
