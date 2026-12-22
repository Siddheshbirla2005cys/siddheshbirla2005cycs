import java.util.*;
public class LLDemo{
    public static void main(String[] args){
        LinkedList <String> cities = new LinkedList<>();
        cities.add("Pune");
        cities.add("Mumbai");
        cities.addFirst("Nashik");
        cities.addLast("Kolhapur");
        System.out.println(cities);
        cities.removeFirst();
        System.out.println(cities);
    }
}