package Latihan;

import java.util.ArrayList;

public class Test {
    public static void main(String[] args) {
    ArrayList<String> nama = new ArrayList<>();
        Test test = new Test();
        nama.add("Ani");
        nama.add("Budi");
        nama.add("Cici");
        System.out.println("ArrayList berisi : " + nama.size() + " yaitu : " + nama);
        nama.clear();
    }
}
