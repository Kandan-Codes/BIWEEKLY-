import java.util.PriorityQueue;

public class RearrangeWordsSolver {

    public static void main(String[] args) {
        String str = "To be or not to be";
        RearrangeWordsSolver obj1 = new RearrangeWordsSolver();
        System.out.println(obj1.rearrangeWords(str));
    }


    public String rearrangeWords(String s) {

        int n = s.length();
        s = s.toLowerCase();

        String[] str = s.split(" ");

        PriorityQueue<Word> pQueue = new PriorityQueue<>(
                (a, b) -> {
                    if(a.text.length() != b.text.length()) {
                        return a.text.length() - b.text.length();
                    }
                    return a.order - b.order;
                }
        );

        int index = 0;
        for(String ss : str) {
            pQueue.offer(new Word(ss, index++));
        }

        StringBuilder builder = new StringBuilder();
        while (!pQueue.isEmpty()) {
            builder.append(pQueue.poll().text).append(" ");
        }

        String result = builder.toString();
        result = Character.toUpperCase(result.charAt(0)) + result.substring(1);
        return result;
    }
}

class Word {
    String text;
    int order;
    Word(String text, int order) {
        this.text = text;
        this.order = order;
    }
}