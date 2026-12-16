
class Solution {
    public String reverseVowels(String s) {

        char[] arr = s.toCharArray();

        int left = 0;
        int right = arr.length - 1;
        String vowel = "AEIOUaeiou";

        while (left < right) {

            if (vowel.indexOf(arr[left]) != -1 &&
                vowel.indexOf(arr[right]) != -1) {

                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
                right--;
            }
            else if (vowel.indexOf(arr[left]) == -1) {
                left++;
            }
            else if (vowel.indexOf(arr[right]) == -1) {
                right--;
            }
        }

        return new String(arr);
    }
}
