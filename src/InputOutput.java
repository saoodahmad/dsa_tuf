import java.util.*;

public class InputOutput {

    static class Pair implements Comparable<Pair> {

        String value;

        int times;

        Pair(String value, int times) {
            this.value = value;
            this.times = times;
        }

        @Override
        public int compareTo(Pair o) {

            System.out.println("comparator called");

            if(this.times > o.times) {
                return -1;
            }else if(this.times < o.times) {
                return 1;
            }else {

                int val = this.value.compareTo(o.value);

                if(val == -1) {
                    return 1;
                }else {
                    return -1;
                }
            }
        }
    }
    static class AutoComplete{

        private final ArrayList<String>  sentences;

        private final ArrayList<Integer> times;

        private String inputString = "";

        AutoComplete( String [] sentences, int [] times ) {

            this.sentences = new ArrayList<>();
            this.times = new ArrayList<>();

            this.sentences.addAll(Arrays.asList(sentences));

            for (int time : times) {
                this.times.add(time);
            }
        }

        ArrayList<String> input(char c) {

            System.out.println("Character " + c);
            System.out.println("sentences");
            System.out.println(this.sentences);
            System.out.println("times");
            System.out.println(this.times);
            System.out.println("input string");
            System.out.println(this.inputString);


            ArrayList<String> ans = new ArrayList<>();

            if( c == '#') {
                System.out.println("Sentence is complete");
                this.sentences.add(this.inputString);

                this.inputString = "";

                return ans;
            }

            this.inputString += c + "";

            PriorityQueue<Pair> pq = new PriorityQueue<>();

            for(int i =0; i<this.sentences.size(); i++ ) {

                String sentence = this.sentences.get(i);

                System.out.println("Prefix " +  (this.inputString));

                if(sentence.startsWith( this.inputString )) {

                    System.out.println("Sentence");
                    System.out.println(sentence);
                    System.out.println("Time");
                    System.out.println(this.times.get(i));

                    Pair p = new Pair(sentence, this.times.get(i));

                    pq.add(p);

                }
            }

            System.out.println(pq);

            int cnt = 0;

            while(!pq.isEmpty() && cnt <3) {
                Pair p = pq.poll();

                System.out.println("Values " + p.value );

                ans.add(p.value);

                cnt++;
            }

            return ans;
        }

    }

    public static void main(String [] args) {

        String [] sentences = { "i love you", "island", "ironman", "i love geeksforgeeks" };

        int [] times = {5,6,2,2};

        AutoComplete ac = new AutoComplete(sentences, times);

        ArrayList<String> ans1 =  ac.input('i');

        System.out.println(ans1);

        System.out.println("===========================");

        ArrayList<String> ans2 =  ac.input(' ');

        System.out.println(ans2);

        System.out.println("===========================");

        ArrayList<String> ans3 =  ac.input('a');

        System.out.println(ans3);

        System.out.println("===========================");

        ArrayList<String> ans4 =  ac.input('#');

        System.out.println(ans4);

    }
}
