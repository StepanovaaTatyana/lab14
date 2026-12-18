package lab14;

public class MapIml implements IMap{
    private Node first;
    private int size;
    public void put(int key,String value) {
        if(first == null){
            first = new Node(new EntryImpl(key,value));
            size++;
            return;
        }
        Node current = first;
        Node last = null;
        while(current != null){
            last = current;
            if(current.getPair().getKey() == key){
                current.setPair(new EntryImpl(key,value));
                return;
            }
            current = current.getNext();
        }
        last.setNext(new Node(new EntryImpl(key, value)));
        size++;
    }
    @Override
    public String get(int key) throws EmptyMapException, KeyNotFoundException{
        if (size == 0){
            throw new EmptyMapException("Операция невозможна, список пуст");
        }
        Node current = first;
        while (current != null){
            if(current.getPair().getKey() == key){
                return current.getPair().getValue();
            }
            current = current.getNext();
        }
        throw new KeyNotFoundException("Ключ не найден");
    }
    @Override
    public int size() {
        return size;
    }
    @Override
    public String remove(int key) throws EmptyMapException,KeyNotFoundException{
        if (size == 0){
            throw new EmptyMapException("Операция невозможна, список пуст");
        }
        Node current = first;
        Node prev = null;
        if(first.getPair().getKey() == key){
            String removed = current.getNext().getPair().getValue();
            first = current.getNext();
            size--;
            return removed;
        }
        while (current != null) {
            if (current.getPair().getKey() == key) {
                String removed = current.getPair().getValue();
                prev.setNext(current.getNext());
                return removed;
            }
            prev = current;
            current = current.getNext();
        }
        throw new KeyNotFoundException("Ключ не найден");

    }
    @Override
    public int[] keys() {
        int[] result = new int[size];
        Node current = first;
        int index = 0;
        while (current != null){
            result[index++] = current.getPair().getKey();
            current = current.getNext();
        }
        return result;
    }
    @Override
    public String[] values() {
        String[] result = new String[size];
        Node current = first;
        int index = 0;
        while (current != null){
            result[index++] = current.getPair().getValue();
            current = current.getNext();
        }
        return result;
    }
    @Override
    public String toString(){
        String result = "";
        Node current = first;
        while (current != null){
            result = result + current.getPair() + ", ";
            current = current.getNext();
        }
        return result;
    }

}
