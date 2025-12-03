public class LinkedList<T> {
    private static class Node<T> {
    private T data;
    private Node<T> next;
        
    public Node(T data) {
            this.data = data;
            this.next = null;
        }
    public T getData() { return data; }
    public Node<T> getNext() { return next; }
    public void setNext(Node<T> next) { this.next = next; }
        
 @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Node<?> other = (Node<?>) obj;
        return data != null && data.equals(other.data);
        }
    }

    private Node<T> head;
    private int size;
    
    public LinkedList() {
        this.head = null;
        this.size = 0;
    }
    public boolean add(T data) {
        Node<T> newNode = new Node<>(data);
        
        if (head == null) {
            head = newNode;
        } else {
            Node<T> current = head;
            while (current.getNext() != null) {
                current = current.getNext();
            }
            current.setNext(newNode);
        }
        size++;
        return true;
    }
    public T get(int index) {
     if (index < 0 || index >= size) {
         throw new IndexOutOfBoundsException("Índice fuera de rango: " + index);
    }
        
    Node<T> current = head;
    for (int i = 0; i < index; i++) {
          current = current.getNext();
     }
    return current.getData();
    }
  public boolean remove(T data) {
        if (head == null) return false;
         if (head.getData().equals(data)) {
        head = head.getNext();
        size--;
        return true;
    }
    Node<T> current = head;
    while (current.getNext() != null) {
        if (current.getNext().getData().equals(data)) {
        current.setNext(current.getNext().getNext());
        size--;
        return true;
    }
    current = current.getNext();
        }
    return false;
    }
    public T remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Índice fuera de rango: " + index);
        }
        
        T dataToRemove;
        if (index == 0) {
            dataToRemove = head.getData();
            head = head.getNext();
        } else {
            Node<T> current = head;
            for (int i = 0; i < index - 1; i++) {
                current = current.getNext();
            }
            dataToRemove = current.getNext().getData();
            current.setNext(current.getNext().getNext());
        }
        size--;
        return dataToRemove;
    }
    public void clear() {
        head = null;
        size = 0;
    }
    public boolean contains(T data) {
        Node<T> current = head;
        while (current != null) {
            if (current.getData().equals(data)) {
                return true;
            }
            current = current.getNext();
        }
        return false;
    }
    public int size() {
        return size;
    }
    public boolean isEmpty() {
        return size == 0;
    }
    
    @Override
    public String toString() {
        if (isEmpty()) return "[]";
        
        StringBuilder sb = new StringBuilder("[");
        Node<T> current = head;
        while (current != null) {
            sb.append(current.getData());
            if (current.getNext() != null) {
                sb.append(", ");
            }
            current = current.getNext();
        }
        sb.append("]");
        return sb.toString();
    }
}
        