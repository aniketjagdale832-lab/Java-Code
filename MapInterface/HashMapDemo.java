package MapInterface;

public class HashMapDemo {
    
    public static void main(String[] args) {

        // HashMapp =============================================
        // HashMap<String ,String> map = new  HashMap<String,String>();
        // map.put("Aniket","Student");
        // map.put("Rahul","Student");
        // map.put("Sagar","Java Developer");
        // map.put("Aniket","Java Developer"); //Duplicata key not allowed
        // map.put("Rohit","null");
        // map.put("Sachin","null");
        // map.put("null","Youtuber");
        // map.put("null","reelstar"); //single null key only

        // HashMap method ======================
        //  System.out.println(map); // print the map
        // System.out.println(map.size()); // to check size map duplicate not allowed

        // System.out.println(map.keySet()); // to get only key from map
        // System.out.println(map.values()); // to get only values from map 
        // map.clear(); // to remove all entries from map
        // System.out.println(map.isEmpty()); //to check map is empty or not
        // System.out.println(map.get("Aniket")); // give the key get the value 
        // map.remove("Rahul"); //give the key and remove entries
        // System.out.println(map); // print the map
        // map.replace("Aniket","Full java Developer" ); // replace the value

        // System.out.println(map.containsKey("Aniket")); //to check the key prsent or not
        // System.out.println(map.containsValue("Java Developer")); //to check the values present or not

        // HashMap Iterate Ways =========================

        // Set<Entry<String, String>> entrySet = map.entrySet();

        // for(Entry<String, String> data :entrySet){
        //     System.out.println(data.getKey()+"="+data.getValue());
        // }


        // LinkedHashMap==============================

        // LinkedHashMap<String,String> lh = new LinkedHashMap<String , String>();

        // lh.put("aniket", "Student");
        // lh.put("sagar","java developer");
        // lh.put("rahul","java trainer");
        // System.out.println(lh);


        // treeMap============================================

        // TreeMap<String,String> tm = new TreeMap<>();
        // tm.put("aniket", "Student");
        // tm.put("sagar","java developer");
        // tm.put("rahul","java trainer");
        // System.out.println(tm);

        // Hashtable==================================================
        // Hashtable<String,String> ht = new Hashtable<>();
        // ht.put("aniket", "student");
        // ht.put("sagar","java trainer");
        // ht.put("rahul","java developer");
        // System.out.println(ht);

    }
    
}
