class Solution {
    public String oddString(String[] words) {
        int n = words[0].length();

        int[] first = new int[n - 1];
        int[] second = new int[n - 1];

        for (int j = 0; j < n - 1; j++) {
            first[j] = words[0].charAt(j + 1) - words[0].charAt(j);
            second[j] = words[1].charAt(j + 1) - words[1].charAt(j);
        }

        // Check whether first and second have the same differences
        boolean same = true;

        for (int j = 0; j < n - 1; j++) {
            if (first[j] != second[j]) {
                same = false;
                break;
            }
        }

        // If first two are same, search from third word
        if (same) {
            for (int i = 2; i < words.length; i++) {
                boolean match = true;

                for (int j = 0; j < n - 1; j++) {
                    int diff = words[i].charAt(j + 1) - words[i].charAt(j);

                    if (diff != first[j]) {
                        match = false;
                        break;
                    }
                }

                if (!match) {
                    return words[i];
                }
            }
        }

        // If first two are different, check which one matches the third
        else {
            boolean thirdMatchesFirst = true;

            for (int j = 0; j < n - 1; j++) {
                int diff = words[2].charAt(j + 1) - words[2].charAt(j);

                if (diff != first[j]) {
                    thirdMatchesFirst = false;
                    break;
                }
            }

            return thirdMatchesFirst ? words[1] : words[0];
        }

        return "";
    }
}