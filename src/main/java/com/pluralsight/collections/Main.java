package com.pluralsight.collections;

public class Main {
    public static void main(String[] args) {
        FixedList<Integer> list = new FixedList(3);
        list.add(5);
        list.add(4);
        list.add(3);
        list.add(2);
        System.out.println(list.getItems().size());
    }
}
