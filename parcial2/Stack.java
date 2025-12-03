public class Stack<T> {
    private LinkedList<T> list;
    
    public Stack() {
        this.list = new LinkedList<>();
    }
   
    public void push(T data) {
        list.add(data);
    }
  
    public T pop() {
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(list.size() - 1); 
    }
   
    public T peek() {
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }
    
    public boolean isEmpty() {
        return list.isEmpty();
    }
    
    public int size() {
        return list.size();
    }
}