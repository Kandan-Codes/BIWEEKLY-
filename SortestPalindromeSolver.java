public class SortestPalindromeSolver {
    public String solve(String s) {

        if(isPalindrome(s, 0, s.length() - 1)) return s;

        StringBuilder builder = new StringBuilder(s);

        builder = builder.reverse();

        for(int i = 1; i < s.length(); i++) {
              builder.append(s.charAt(i));

              if(isPalindrome(builder.toString(), 0, builder.length() - 1)) {
                  break;
              }
        }

        return builder.toString();
    }


    private boolean isPalindrome(String s, int start, int end) {
        while (start < end) {
            if(s.charAt(start) != s.charAt(end)) return false;
            start++;
            end--;
        }
        return true;
    }

    public static void main(String[] args) {

        String str = "abcd";
        SortestPalindromeSolver solver = new SortestPalindromeSolver();
        System.out.println(solver.solve(str));

    }
}
