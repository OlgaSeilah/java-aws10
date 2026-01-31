package main;

import java.util.Arrays;

public class MyArray<E> implements IMyArray<E> {

    private static final int DEFAULT_CAPACITY = 16;
    private Object[] array;
    private int size; // фактический размер

    public MyArray(int capacity) {
        this.array = new Object[capacity];
    }

    public MyArray() {
        this(DEFAULT_CAPACITY); // вызвали тут предыдущий конструктор, и туда передали дефолтную капасити
    }

    @Override
    public boolean add(E obj) {
        if (obj == null) return false;

        if (size == array.length) {
            allocateArray(); // этот метод будет увеличивать массив на какое-то кол-во капасити
        }

        array[size++] = obj;
        return true;
    }

    private void allocateArray() {
        array = Arrays.copyOf(array, array.length * 2);
    }

    @Override
    public boolean add(int index, E obj) {
        if (index < 0 || index > size) return false;
        if (index == size) return add(obj);
        if (size == array.length) allocateArray();

        System.arraycopy(array, index, array, index + 1, size - index);
        array[index] = obj;
        size++;
        return true;
    }

    @SuppressWarnings("unchecked")
    @Override
    public E get(int index) {
        if (index < 0 || index >= size)
            return null;
        return (E) array[index];
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public int indexOf(E obj) {
        if (obj == null) {
            for (int i = 0; i < size; i++) {
                if (array[i] == null) return i;
            }
        } else {
            for (int i = 0; i < size; i++) {
                if (obj.equals(array[i])) return i;
            }
        }
        return -1;
    }

    @Override
    public int lastIndexOf(E obj) {
        if (obj == null) {
            for (int i = size - 1; i >= 0; i--) {
                if (array[i] == null) return i;
            }
        } else {
            for (int i = size - 1; i >= 0; i--) {
                if (obj.equals(array[i])) return i;
            }
        }
        return -1;
    }

    @Override
    public E remove(int index) {
        if (index < 0 || index >= size) return null;

        E removed = (E) array[index];

        if (index < size - 1) { // если это не единственный элемент в массиве
            System.arraycopy(array, index + 1, array, index, size - index - 1);
        }
        array[size - 1] = null; // могли пройти мимо условия, тогда тут просто 1 единственный элемент, который мы удаляем
        size--;
        // или можно просто написать array[--size] = null;
        return removed;
    }

    @Override
    public boolean remove(E obj) {
        if (indexOf(obj) == -1) return false;
        remove(indexOf(obj));
        return true;
    }

    @Override
    public boolean contains(E obj) {
        return indexOf(obj) != -1;
    }

    @Override
    public Object[] toArray() {
        return Arrays.copyOf(array, size);
    }

    public boolean addAll(MyArray<E> otherArray) {
        return addAll(size, otherArray);
    }

    public boolean addAll(int index, MyArray<E> otherArray) {
        if (otherArray == null || otherArray.size() == 0) return false;

        for (int i = 0; i < otherArray.size(); i++) {
            add(index + i, otherArray.get(i));
        }

        return true;
    }

    public boolean removeAll(MyArray<E> otherArray) {
        if (otherArray == null || otherArray.size() == 0) return false;

        System.out.println("First array: " + Arrays.toString(toArray()));
        System.out.println("Array to remove: " + Arrays.toString(otherArray.toArray()));

        for (int i = 0; i < otherArray.size(); i++) {
            if (remove(otherArray.get(i))) {
                System.out.println("Result array: " + Arrays.toString(toArray()));
            }
        }

        return true; // удалить все элементы из другого массива из первого массива. рассмотреть разные варианты, лучше 2 метода (что, если не все элементы из 2го есть в первом?)
    }
}
