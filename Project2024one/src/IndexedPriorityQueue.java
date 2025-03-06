
public class IndexedPriorityQueue<T extends Comparable<T>> {

  private final T[] heap;
  private final int[] indexMap;  // maps element to its position in the heap
  private final int maxSize;
  private int size;

  public IndexedPriorityQueue(int maxSize) {
    this.maxSize = maxSize;
    heap = (T[]) new Comparable[maxSize + 1]; // 1-based indexing for heap
    indexMap = new int[maxSize + 1];  // initialize with -1 to represent not present
    size = 0;
  }

  // Helper functions for heap operations (standard binary heap functions)
  private int parent(int i) {
    return i / 2;
  }

  private int left(int i) {
    return 2 * i;
  }

  private int right(int i) {
    return 2 * i + 1;
  }

  private void swap(int i, int j) {
    T temp = heap[i];
    heap[i] = heap[j];
    heap[j] = temp;
    indexMap[heap[i].hashCode()] = i;  // update index for swapped element
    indexMap[heap[j].hashCode()] = j;  // update index for swapped element
  }

  // Heapify functions to maintain priority order (min-heap by default)
  private void siftUp(int i) {
    while (i > 1 && heap[i].compareTo(heap[parent(i)]) < 0) {
      swap(i, parent(i));
      i = parent(i);
    }
  }

  private void siftDown(int i) {
    while (left(i) <= size) {
      int j = left(i);
      if (j < size && heap[j].compareTo(heap[j + 1]) > 0) {
        j++;
      }
      if (heap[i].compareTo(heap[j]) <= 0) {
        break;
      }
      swap(i, j);
      i = j;
    }
  }

  // Public methods for the Indexed Priority Queue

  public boolean isEmpty() {
    return size == 0;
  }

  public void insert(T element) {
    if (size == maxSize) {
      throw new IllegalStateException("Queue overflow");
    }
    size++;
    heap[size] = element;
    indexMap[element.hashCode()] = size;  // store element's index
    siftUp(size);
  }

  public T extractMin() {
    if (isEmpty()) {
      throw new IllegalStateException("Queue underflow");
    }
    T min = heap[1];
    heap[1] = heap[size];
    indexMap[min.hashCode()] = -1;  // remove element's index
    size--;
    siftDown(1);
    return min;
  }

  public int getIndex(T element) {
    int index = indexMap[element.hashCode()];
    if (index > 0 && heap[index] == element) {
      return index;
    }
    return -1;  // element not found
  }

  public boolean decreaseKey(T element, T newKey) {
    if (newKey.compareTo(element) > 0) {
      throw new IllegalArgumentException("New key must be less than current key");
    }
    int index = getIndex(element);
    if (index == -1) {
      return false;  // element not found
    }
    heap[index] = newKey;
    siftUp(index);
    return true;
  }

public void insert(int i, int index) {
	// TODO Auto-generated method stub
	
}
}


