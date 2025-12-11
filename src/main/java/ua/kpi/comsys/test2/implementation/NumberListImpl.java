/*
 * Copyright (c) 2014, NTUU KPI, Computer systems department and/or its affiliates. All rights reserved.
 * NTUU KPI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 *
 *
 */

package ua.kpi.comsys.test2.implementation;

import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

import ua.kpi.comsys.test2.NumberList;

import java.io.*;

/**
 * Автор: Тітов Сергій
 * Група: ІО-35
 * №22
 * Реалізація кільцевого однонаправленого списку
 * Основна система: 8
 * Додаткова система: 10
 * Операція: віднімання
 */
public class NumberListImpl implements NumberList {

    private class Node {
        byte value;
        Node next;

        Node(byte v) {
            value = v;
        }
    }

    private Node head;
    private int size;

    public NumberListImpl() {
        head = null;
        size = 0;
    }

    public NumberListImpl(File file) {
        this();
        if (file == null || !file.exists())
            return;

        try {
            BufferedReader br = new BufferedReader(new FileReader(file));
            String s = br.readLine();
            br.close();
            if (s != null) {
                loadFromString(s);
            }
        } catch (Exception e) {
        }
    }

    public NumberListImpl(String value) {
        this();
        loadFromString(value);
    }

    private void loadFromString(String s) {
        if (s == null || s.length() == 0)
            return;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!Character.isDigit(c)) {
                clear();
                return;
            }
            add((byte) (c - '0'));
        }
    }

    public void saveList(File file) {
        try {
            PrintWriter pw = new PrintWriter(file);
            pw.print(toDecimalString());
            pw.close();
        } catch (Exception e) {
        }
    }

    public static int getRecordBookNumber() {
        return 22;
    }

    private long toLongBase(int base) {
        if (size == 0)
            return 0;

        long res = 0;
        Node cur = head;
        for (int i = 0; i < size; i++) {
            res = res * base + cur.value;
            cur = cur.next;
        }
        return res;
    }

    public NumberListImpl changeScale() {
        long dec = toLongBase(8);
        return new NumberListImpl(String.valueOf(dec));
    }

    public NumberListImpl additionalOperation(NumberList arg) {
        long a = toLongBase(10);
        long b = 0;

        for (Byte x : arg) {
            b = b * 10 + x;
        }

        long r = a - b;
        if (r < 0)
            r = 0;

        return new NumberListImpl(String.valueOf(r));
    }

    public String toDecimalString() {
        return String.valueOf(toLongBase(10));
    }

    @Override
    public String toString() {
        if (size == 0)
            return "";

        StringBuilder sb = new StringBuilder();
        Node cur = head;

        for (int i = 0; i < size; i++) {
            sb.append(cur.value);
            cur = cur.next;
        }

        return sb.toString();
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean contains(Object o) {
        if (!(o instanceof Byte))
            return false;
        byte b = (Byte) o;
        Node cur = head;

        for (int i = 0; i < size; i++) {
            if (cur.value == b)
                return true;
            cur = cur.next;
        }
        return false;
    }

    public Iterator<Byte> iterator() {
        return new Iterator<Byte>() {

            Node cur = head;
            int cnt = 0;

            public boolean hasNext() {
                return cnt < size;
            }

            public Byte next() {
                Byte v = cur.value;
                cur = cur.next;
                cnt++;
                return v;
            }
        };
    }

    public boolean add(Byte e) {
        Node n = new Node(e);

        if (head == null) {
            head = n;
            n.next = n;
        } else {
            Node cur = head;
            while (cur.next != head)
                cur = cur.next;
            cur.next = n;
            n.next = head;
        }

        size++;
        return true;
    }

    public Byte get(int index) {
        Node cur = head;
        for (int i = 0; i < index; i++)
            cur = cur.next;
        return cur.value;
    }

    public void clear() {
        head = null;
        size = 0;
    }

    public boolean swap(int i1, int i2) {
        if (i1 < 0 || i2 < 0 || i1 >= size || i2 >= size)
            return false;

        Node a = head, b = head;

        for (int i = 0; i < i1; i++)
            a = a.next;
        for (int i = 0; i < i2; i++)
            b = b.next;

        byte tmp = a.value;
        a.value = b.value;
        b.value = tmp;

        return true;
    }

    public void sortAscending() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size - 1; j++) {
                byte x = get(j);
                byte y = get(j + 1);
                if (x > y)
                    swap(j, j + 1);
            }
        }
    }

    public void sortDescending() {
        sortAscending();
        for (int i = 0; i < size / 2; i++) {
            swap(i, size - 1 - i);
        }
    }

    public void shiftLeft() {
        if (head != null)
            head = head.next;
    }

    public void shiftRight() {
        if (head == null)
            return;

        Node cur = head;
        while (cur.next.next != head)
            cur = cur.next;

        head = cur.next;
    }

    public Object[] toArray() {
        return null;
    }

    public <T> T[] toArray(T[] a) {
        return null;
    }

    public boolean remove(Object o) {
        return false;
    }

    public boolean containsAll(Collection<?> c) {
        return false;
    }

    public boolean addAll(Collection<? extends Byte> c) {
        return false;
    }

    public boolean addAll(int i, Collection<? extends Byte> c) {
        return false;
    }

    public boolean removeAll(Collection<?> c) {
        return false;
    }

    public boolean retainAll(Collection<?> c) {
        return false;
    }

    public Byte set(int i, Byte e) {
        return null;
    }

    public void add(int i, Byte e) {
    }

    public Byte remove(int i) {
        return null;
    }

    public int indexOf(Object o) {
        return 0;
    }

    public int lastIndexOf(Object o) {
        return 0;
    }

    public ListIterator<Byte> listIterator() {
        return null;
    }

    public ListIterator<Byte> listIterator(int i) {
        return null;
    }

    public List<Byte> subList(int f, int t) {
        return null;
    }

    public boolean equals(Object o) {
        if (!(o instanceof NumberListImpl))
            return false;
        NumberListImpl other = (NumberListImpl) o;

        if (other.size != size)
            return false;

        Node a = head;
        Node b = other.head;

        for (int i = 0; i < size; i++) {
            if (a.value != b.value)
                return false;
            a = a.next;
            b = b.next;
        }

        return true;
    }
}
