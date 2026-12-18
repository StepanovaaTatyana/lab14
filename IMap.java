package lab14;

public interface IMap {
    void put(int key,String value);
    String get(int key) throws EmptyMapException, KeyNotFoundException;
    int size();
    String remove(int key) throws EmptyMapException, KeyNotFoundException;
    int[] keys();
    String[] values();
}
