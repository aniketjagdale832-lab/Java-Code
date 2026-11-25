package Collection;

import java.util.TreeSet;

public class List {

    public static void main(String[] args) {

        // LinkedList===============================
        // LinkedList<String> ls =new LinkedList<String>();
        // ls.add("Aniket");
        // ls.add("Swami");
        // ls.add("Sagar");
        // System.out.println(ls);
        // ls.remove("Sagar");
        // System.out.println(ls);



        // Vector ==================================
        // Vector<Integer> vi = new Vector<Integer>();
        // vi.add(10);
        // vi.add(20);
        // vi.add(30);
        // System.out.println(vi);
        // for(int i=0;i<vi.size();i++){
        //     System.out.println(vi.get(i));
        // }


        // Stack ========================================
        // Stack<Integer> st = new Stack<Integer>();

        // st.add(10);
        // st.add(20);
        // st.add(30);
        // st.add(11);
        // st.add(15);
        // st.add(40);

        // // System.out.println(st.peek()); //get top element

        // System.out.println(st.pop()); //remove the top element
        // System.out.println(st);




        // set ===============
        // HashSet ===============

        // HashSet<Integer> hs = new HashSet<Integer>();
        // hs.add(10);
        // hs.add(15);
        // hs.add(10);
        // hs.add(25);
        // hs.add(30);
        // hs.add(12);
        // hs.add(null);
        // hs.add(null);

        // System.out.println(hs);
        // System.out.println(hs.hashCode());

        // LinkedHashSet ===================================

        // LinkedHashSet<Integer> lh = new LinkedHashSet<>();

        // lh.add(10);
        // lh.add(13);
        // lh.add(40);
        // lh.add(30);
        // lh.add(13);

        // System.out.println(lh);
    
        // TreeSet ==============================================

        TreeSet<Integer> ts = new TreeSet<>();
        ts.add(11);
        ts.add(15);
        ts.add(20);
        ts.add(10);
        ts.add(30);
        
        System.out.println(ts);



        // Queue ==========================
        // 1) PriorityQueue======================

        // PriorityQueue<Integer> pq = new PriorityQueue<>();
        // pq.add(100);
        // pq.add(200);
        // pq.add(300);
        // pq.add(-30);
        // pq.add(20);
        // pq.add(-50);

        // System.out.println(pq);


        // ArrayDequeue============================

        // ArrayDeque<Integer> ad = new ArrayDeque<>();
        // ad.add(20);
        // ad.add(30);
        // ad.add(40);
        // ad.add(10);
        // ad.add(15);
        // ad.add(50);
        // ad.add(10);

        // System.out.println(ad.peekFirst());
        // System.out.println(ad.peekLast());
        // System.out.println(ad.peek());
        // System.out.println(ad.pop());
        // System.out.println(ad.pollFirst());
        // System.out.println(ad.pollLast());
        // System.out.println(ad);



    }

    
}
