public class MinFrogsSolver {
    public int minNumberOfFrogs(String crokOfFrogs) {

         int c = 0, r = 0, o = 0, a = 0, k = 0;
         int frogsCount = 0;
         int maxFrogsRequired = 0;

         for(char ch : crokOfFrogs.toCharArray()) {
               if(ch == 'c') {
                   c++;
                   frogsCount++;
                   maxFrogsRequired = Math.max(maxFrogsRequired, frogsCount);
               }
               else if(ch == 'r') {
                   if(c == 0) return -1;
                   c--;
                   r++;
               }
               else if(ch == 'o') {
                   if(r == 0) return -1;
                   r--;
                   o++;
               }
               else if(ch == 'a') {
                   if(o == 0) return -1;
                   o--;
                   a++;
               }
               else if(ch == 'k') {
                   if(a == 0) return -1;
                   a--;
                   frogsCount--;
               }
         }

         if(c != 0 || r != 0 || o != 0 || a != 0 || k != 0) return -1;
         return maxFrogsRequired;
    }

    public static void main(String[] args) {
        String str = "croakcrook";
        MinFrogsSolver solver = new MinFrogsSolver();
        System.out.println(solver.minNumberOfFrogs(str));
    }
}
