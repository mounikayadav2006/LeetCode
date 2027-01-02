// class Solution {
//     public int secondHighest(String s) {

//         int[] arr = new int[s.length()];
//         int index = 0;

//         // Store digits
//         for (int i = 0; i < s.length(); i++) {
//             char c = s.charAt(i);

//             if (Character.isDigit(c)) {
//                 arr[index] = c - '0';
//                 index++;
//             }
//         }

//         // Find largest
//         int largest = -1;

//         for (int i = 0; i < index; i++) {
//             if (arr[i] > largest) {
//                 largest = arr[i];
//             }
//         }

//         // Find second largest DISTINCT digit
//         int second = -1;

//         for (int i = 0; i < index; i++) {
//             if (arr[i] != largest && arr[i] > second) {
//                 second = arr[i];
//             }
//         }

//         return second;
//     }
// }


class Solution {
    public int secondHighest(String s) {

        int largest = -1;
        int second = -1;

        for (int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);

            if (Character.isDigit(c)) {

                int num = c - '0';

                if (num > largest) {
                    second = largest;
                    largest = num;
                }
                else if (num > second && num != largest) {
                    second = num;
                }
            }
        }

        return second;
    }
}