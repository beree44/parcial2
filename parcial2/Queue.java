public class Queue<T> {
    private LinkedList<T> list;
    
    public Queue() {
        this.list = new LinkedList<>();
    }
    
    public void enqueue(T data) {
        list.add(data);
    }
    
    public T dequeue() {
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(0); 
    }
    
    public T peek() {
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }
    
    public boolean isEmpty() {
        return list.isEmpty();
    }
    
    public int size() {
        return list.size();
    }
}