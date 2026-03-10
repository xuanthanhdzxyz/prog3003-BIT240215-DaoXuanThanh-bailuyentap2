package baitap;

import java.util.TreeSet;

public class Bai1_TreeSet {
    public static void main(String[] args) {

        TreeSet<String> names = new TreeSet<>();
        names.add("John");
        names.add("Alice");
        names.add("Zack");
        names.add("Bob");
        
        
        System.out.println("Danh sach ten (da sap xep theo thu tu alphabet):");
        for (String name : names) {
            System.out.println(name);
        }
        
        
        String first = names.first();
        String last = names.last();
        
        System.out.println("\nPhan tu dau tien (nho nhat): " + first);
        System.out.println("Phan tu cuoi cung (lon nhat): " + last);
    }
}