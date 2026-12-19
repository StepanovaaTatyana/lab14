package ArrayEntry;

import lab14.EmptyMapException;
import lab14.KeyNotFoundException;

import javax.management.openmbean.KeyAlreadyExistsException;

public class Main {
    public static void main(String[] args)throws EmptyMapException, KeyNotFoundException {
        IMap map = new ArrayMapImpl();
        map.put(3,"3");
        map.put(1,"1");
        map.put(2,"2");
        map.put(1,"4");
        System.out.println(map);
        System.out.println("Size: " + map.size());
        System.out.println("Get key 3: " + map.get(3));
        map.remove(1);
        System.out.println(map);
        System.out.println("Ключи: " + java.util.Arrays.toString(map.keys()));
        System.out.println("Значения: " + java.util.Arrays.toString(map.values()));

    }
}
