package Collections;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class HashMapDemo {

	public static void main(String[] args) {
		
		// Declaration		
		HashMap b=new HashMap();
		Map c=new HashMap();
		HashMap<Integer,String> a=new HashMap<Integer,String>();
		
		// Adding Key Value Pairs
		
		a.put(1,"ABC");
		a.put(2, "DEQ");
		a.put(3, "FGH");
		a.put(4, "IJK");
		a.put(2, "PQR");
		
		System.out.println(a);
		
		System.out.println("Size of HashMap: " +a.size());
		
		// Removing a pair
		
		a.remove(3);
		
		System.out.println(a);
		
		// access the value of a Key
		
		System.out.println(a.get(2));
		
		// Get all the keys from the HashMap
		System.out.println(a.keySet());
		
		// Get all the values from the HashMap
		System.out.println(a.values());
		
		// Get all the Key-Values Pair from HashMap
		
		System.out.println(a.entrySet());
		
		System.out.println("---------------");
		
		for(int k:a.keySet()) {
			System.out.println(k + a.get(k));
		}
		
		System.out.println("---------------");
		
		Iterator<Entry<Integer,String>> it=a.entrySet().iterator();
		
		while(it.hasNext()) {
			Entry <Integer, String> e=it.next();
			System.out.println(e.getKey()+" "+e.getValue());
		}
		
		System.out.println(a.isEmpty());
		a.clear();
		System.out.println(a);
		System.out.println(a.isEmpty());
		
		
		

	}

}
