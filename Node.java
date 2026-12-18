package lab14;

public class Node {
    private IEntry pair;
    private Node next;
    public Node(IEntry pair){
        this.pair = pair;
    }
    public IEntry getPair(){
        return pair;
    }
    public void setPair(IEntry newPair){
        newPair = pair;
    }

    public Node getNext() {
        return next;
    }

    public void setNext(Node newNext) {
        newNext = next;
    }
}
