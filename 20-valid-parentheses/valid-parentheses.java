// class Solution {
//     public boolean isValid(String s) {
//         char[] arr = s.toCharArray();
//         int n = arr.length;

//         boolean changed = true;
//         while (changed) {
//             changed = false;
//             int k = 0; // new length after removing pairs

//             for (int i = 0; i < n; i++) {
//                 if (i < n - 1 &&
//                    ((arr[i] == '(' && arr[i+1] == ')') ||
//                     (arr[i] == '{' && arr[i+1] == '}') ||
//                     (arr[i] == '[' && arr[i+1] == ']'))) {
//                     i++;        // skip this valid pair
//                     changed = true;
//                 } else {
//                     arr[k++] = arr[i]; // keep this character
//                 }
//             }
//             n = k; // shrink array size
//         }

//         return n == 0;
//     }
// }



class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(ch == '(' || ch == '{' || ch == '[') {
                st.push(ch);
            }
            else {
                if(st.isEmpty()) {
                    return false;
                }

                char top = st.peek();

                if((ch == ')' && top == '(') ||
                   (ch == '}' && top == '{') ||
                   (ch == ']' && top == '[')) {
                    st.pop();
                }
                else {
                    return false;
                }
            }
        }

        return st.isEmpty();
    }
}
