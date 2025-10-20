package Task4;

public class Palindrome {

    public boolean isPalindromeWord(String str) {
        StringBuilder build = new StringBuilder(str);
        String b1 = build.toString();
        String b2 = build.reverse().toString();
        return b1.equals(b2);
    }
}