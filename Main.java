package lab14;

public class Main {
    public static void main(String[] args){
        IMap map = new MapIml();
        map.put(3,"3");
        map.put(1,"1");
        map.put(2,"2");
        map.put(1,"4");
        System.out.println(map);
    }
}
