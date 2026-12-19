package ArrayEntry;

import lab14.EmptyMapException;
import lab14.KeyNotFoundException;

public interface IMap {
    void put(int key,String value);
    String get(int key) throws EmptyMapException, KeyNotFoundException;
    int size();
    String remove(int key) throws EmptyMapException, KeyNotFoundException;
    int[] keys();
    String[] values();
}
