package test;

import main.MyArray;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


public class MyArrayTest {

    @Test
    void add() {
        MyArray<Integer> arr = new MyArray<>();
        arr.add(1);

        Assertions.assertEquals(1, arr.size());
    }

    @Test
    void addToIndex() {
        MyArray<Integer> arr = new MyArray<>();
        arr.add(1);
        arr.add(2);
        arr.add(3);

        Assertions.assertEquals(3, arr.size());
        Assertions.assertEquals(2, (int) arr.get(1));
    }

    @Test
    void remove() {
        MyArray<String> arr = new MyArray<>();
        arr.add("Hello");
        arr.add(" ");
        arr.add("world");

        arr.remove(" ");
        Assertions.assertEquals(2, arr.size());
        Assertions.assertEquals("Hello", arr.get(0));
        Assertions.assertEquals("world", arr.get(1));
    }

    @Test
    void removeByIndex() {
        MyArray<Integer> arr = new MyArray<>();
        arr.add(1);
        arr.add(2);
        arr.add(3);

        arr.remove(1);
    }

    @Test
    void addString() {
        MyArray<String> stringArr = new MyArray<>();
        stringArr.add("Hello");
        stringArr.add("World");
        Assertions.assertEquals(2, stringArr.size());
        Assertions.assertEquals("Hello", stringArr.get(0));
        Assertions.assertEquals("World", stringArr.get(1));
    }

    @Test
    public void addNum() {
        MyArray<Integer> numArr = new MyArray<>();
        numArr.add(10);
        numArr.add(20);
        Assertions.assertEquals(2, numArr.size());
        Assertions.assertEquals(10, (int) numArr.get(0));
        Assertions.assertEquals(20, (int) numArr.get(1));
    }

    @Test
    public void addAll() {
        MyArray<Integer> firstArr = new MyArray<Integer>();
        firstArr.add(1);
        firstArr.add(2);
        firstArr.add(3);

        MyArray<Integer> secondArr = new MyArray<Integer>();
        secondArr.add(4);
        secondArr.add(5);
        secondArr.add(6);

        Assertions.assertTrue(firstArr.addAll(secondArr));
        Assertions.assertEquals(6, firstArr.size());
        Assertions.assertEquals(1, (int) firstArr.get(0));
        Assertions.assertEquals(4, (int) firstArr.get(3));
        Assertions.assertEquals(6, (int) firstArr.get(5));
    }

    @Test
    public void addAllByIndex() {
        MyArray<Integer> firstArr = new MyArray<>();
        firstArr.add(1);
        firstArr.add(2);
        firstArr.add(3);

        MyArray<Integer> secondArr = new MyArray<>();
        secondArr.add(4);
        secondArr.add(5);

        boolean result = firstArr.addAll(1, secondArr);

        Assertions.assertTrue(result);
        Assertions.assertEquals(5, firstArr.size());
        Assertions.assertEquals(1, (int) firstArr.get(0));
        Assertions.assertEquals(4, (int) firstArr.get(1));
        Assertions.assertEquals(5, (int) firstArr.get(2));
        Assertions.assertEquals(2, (int) firstArr.get(3));
        Assertions.assertEquals(3, (int) firstArr.get(4));
    }

    @Test
    void get() {
        MyArray<Integer> arr = new MyArray<>();
        arr.add(1);
        arr.add(2);
        arr.add(3);
        arr.add(4);

        arr.get(2);

        Assertions.assertEquals(3, (int) arr.get(2));
    }

    @Test
    void indexOf() {
        MyArray<Integer> arr = new MyArray<>();
        arr.add(1);
        arr.add(2);
        arr.add(3);
        arr.add(2);

        Assertions.assertEquals(2, arr.indexOf(2));
    }

    @Test
    void contains() {
        MyArray<Integer> arr = new MyArray<>();
        arr.add(1);
        arr.add(2);
        arr.add(3);
        arr.add(2);

        Assertions.assertTrue(arr.contains(2));
    }

    @Test
    void lastIndexOf() {
        MyArray<Integer> arr = new MyArray<>();
        arr.add(1);
        arr.add(2);
        arr.add(3);
        arr.add(2);

        Assertions.assertEquals(3, arr.lastIndexOf(2));
    }

    @Test
    public void removeAll() {
        MyArray<Integer> firstArr = new MyArray<>();
        firstArr.add(1);
        firstArr.add(2);
        firstArr.add(3);
        firstArr.add(4);

        MyArray<Integer> secondArr = new MyArray<>();
        secondArr.add(2);
        secondArr.add(3);

        Assertions.assertTrue(firstArr.removeAll(secondArr));
        Assertions.assertEquals(2, firstArr.size());
        Assertions.assertEquals(1, (int) firstArr.get(0));
    }

    @Test
    public void removeAll2() {
        MyArray<Integer> firstArr = new MyArray<>();
        firstArr.add(1);
        firstArr.add(2);
        firstArr.add(3);
        firstArr.add(4);

        MyArray<Integer> secondArr = new MyArray<>();
        secondArr.add(6);
        secondArr.add(8);

        Assertions.assertTrue(firstArr.removeAll(secondArr));
        Assertions.assertEquals(4, firstArr.size());
    }


}