Public class Array {
    private int[] data;
    private int size;

    public Array(int capacity) {
        this.data = new int[capacity];
        this.size = 0;
    }

    public void add(int element) {
        if (size < data.length) {
            data[size] = element;
            size++;
        }
    }

    public int get(int index) {
        if (index >= 0 && index < size) {
            return data[index];
        }
        throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
    }

    public int size() {
        return size;
    }
} 
export default Array;