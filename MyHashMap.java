public final class MyHashMap {
    private static final class Node {
        final int key;
        int value;
        Node next;

        Node(int key, int value, Node next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private Node[] buckets = new Node[16];
    private long size;

    private static int index(int key, int capacity) {
        int hash = key ^ (key >>> 16);
        return hash & (capacity - 1);
    }

    private Node find(int key) {
        for (Node node = buckets[index(key, buckets.length)]; node != null; node = node.next) {
            if (node.key == key) return node;
        }
        return null;
    }

    public int get(int key) {
        Node node = find(key);
        return node == null ? -1 : node.value;
    }

    public void put(int key, int value) {
        Node existing = find(key);
        if (existing != null) {
            existing.value = value;
            return;
        }
        if (size >= buckets.length - buckets.length / 4 && buckets.length < (1 << 30)) {
            grow();
        }
        int slot = index(key, buckets.length);
        buckets[slot] = new Node(key, value, buckets[slot]);
        size++;
    }

    public void remove(int key) {
        int slot = index(key, buckets.length);
        Node previous = null;
        for (Node node = buckets[slot]; node != null; node = node.next) {
            if (node.key == key) {
                if (previous == null) buckets[slot] = node.next;
                else previous.next = node.next;
                size--;
                return;
            }
            previous = node;
        }
    }

    private void grow() {
        Node[] larger = new Node[buckets.length * 2];
        for (Node head : buckets) {
            while (head != null) {
                Node next = head.next;
                int slot = index(head.key, larger.length);
                head.next = larger[slot];
                larger[slot] = head;
                head = next;
            }
        }
        buckets = larger;
    }

    public static void main(String[] args) {
        MyHashMap map = new MyHashMap();
        map.put(1, 10);
        map.put(17, 20);
        map.put(1, 30);
        System.out.println(map.get(1));
        map.remove(1);
        System.out.println(map.get(1));
        System.out.println(map.get(17));
    }
}
