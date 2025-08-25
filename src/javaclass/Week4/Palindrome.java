package javaclass.Week4;

public class Palindrome {

        // Method to check if a string is a palindrome
        public static boolean isPalindrome(String str) {
            // Remove spaces and convert to lowercase
            str = str.replaceAll("\\s+", "").toLowerCase();

            int left = 0;
            int right = str.length() - 1;

            while (left < right) {
                if (str.charAt(left) != str.charAt(right)) {
                    return false; // Not a palindrome
                }
                left++;
                right--;
            }
            return true; // It's a palindrome
        }
        public static void main(String[] args) {
            String input1 = "Madam";
            String input2 = "Hello";

            System.out.println("\"" + input1 + "\" is palindrome? " + isPalindrome(input1));  // true
            System.out.println("\"" + input2 + "\" is palindrome? " + isPalindrome(input2));  // false
        }
    }
