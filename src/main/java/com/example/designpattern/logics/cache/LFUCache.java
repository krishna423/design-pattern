package com.example.designpattern.logics.cache;
import java.util.*;

public class LFUCache {
    //MFU also same-- remove only max frequency Element rather than min frequency element

    // HashMap(key, Node)
    // HashMap(frequency, IndividualLRUCache)
    Map<Integer, Node> map = new HashMap<>();
    Map<Integer, LRUCacheTypeDoublyLinkedList> freqMap = new HashMap<>();

    int capacity;
    int minFreq = 0;

    public LFUCache(int capacity) {
        this.capacity = capacity;
    }

    public int get(int key) {

        if (!map.containsKey(key)) {
            return -1;
        }

        Node node = map.get(key);
        // Increase frequency and update position
        increaseFrequency(node);
        return node.value;
    }

    public void put(int key, int value) {

        // Key already exists
        if (map.containsKey(key)) {

            Node node = map.get(key);
            node.value = value;

            increaseFrequency(node);
            return;
        }

        //Create space if cache is full--> remove lowest frequency element
        //FrequencyMao below:
        //Freq -> DoublyLinkList
        // 3 -> [1,2,3]
        // 2 -> [4,5]
        // 1 -> [6,7,8]
        // 8 will be removed , Min frequency + Last element

        if (map.size() == capacity) {
            LRUCacheTypeDoublyLinkedList list = freqMap.get(minFreq);
            Node lruNode = list.removeLast();
            map.remove(lruNode.key);
        }

        // Insert new node with frequency 1
        Node node = new Node(key, value);
        map.put(key, node);
        insertInFreqMap(node);
        minFreq = 1;
        print(key);
    }

    private void print(int key) {
        System.out.println("Put: " + key);
        System.out.println("Key-Value map : " + map.keySet());
        System.out.print("Frequency map : ");
        //Print frequency Map
        for (Map.Entry<Integer, LRUCacheTypeDoublyLinkedList> entry : freqMap.entrySet()) {
            int freq = entry.getKey();
            LRUCacheTypeDoublyLinkedList list = entry.getValue();
            System.out.print(freq + " : " );
            Node curr = list.head.next;
            while (curr != list.tail) {
                System.out.print(
                        "[k=" + curr.key + ", v=" + curr.value + ", f=" + curr.freq+ "] "
                );
                curr = curr.next;
            }
        }
        System.out.println();

    }

    private void increaseFrequency(Node node) {
        int oldFreq = node.freq;
        //1. Remove from Freq Map
        removeFromFrequencyMap(node);

        //2. Update MinFreq
        if (minFreq == oldFreq && !freqMap.containsKey(oldFreq)) {
            minFreq++;
        }

        //3. add update frequency in Map
        node.freq++;
        insertInFreqMap(node);
    }



    private void insertInFreqMap(Node node) {

        int freq = node.freq;
        if (!freqMap.containsKey(freq)) {
            freqMap.put(freq, new LRUCacheTypeDoublyLinkedList());
        }
        freqMap.get(freq).insert(node);
    }

    private void removeFromFrequencyMap(Node node) {
        int freq = node.freq;
        LRUCacheTypeDoublyLinkedList list = freqMap.get(freq);
        list.remove(node);
        if (list.size == 0) {
            freqMap.remove(freq);
        }
    }


    class Node {

        Node prev;
        Node next;

        int key;
        int value;
        int freq = 1;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    class LRUCacheTypeDoublyLinkedList {

        Node head = new Node(0, 0);
        Node tail = new Node(0, 0);

        int size = 0;

        LRUCacheTypeDoublyLinkedList() {
            head.next = tail;
            tail.prev = head;
        }

        // Insert at beginning (Most Recently Used)
        void insert(Node node) {

            node.next = head.next;
            node.prev = head;

            head.next.prev = node;
            head.next = node;
            size++;
        }

        void remove(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
            size--;
        }

        // Remove least recently used node
        Node removeLast() {
            if (size == 0) return null;
            Node node = tail.prev;
            remove(node);
            return node;
        }
    }

    public static void main(String[] args) {

        LFUCache cache = new LFUCache(2);

        cache.put(1, 1);
        cache.put(2, 2);

        System.out.println( "Get 1 " +cache.get(1)); // 1

        cache.put(3, 3); // Evicts key 2

        System.out.println("Get 2 " +cache.get(2)); // -1
        System.out.println("Get 3 " +cache.get(3)); // 3

        cache.put(4, 4); // Evicts key 1

        System.out.println("Get 1 " +cache.get(1)); // -1
        System.out.println("Get 3 " +cache.get(3)); // 3
        System.out.println("Get 4 " +cache.get(4)); // 4
    }
}

