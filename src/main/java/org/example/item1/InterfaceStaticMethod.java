package org.example.item1;

class InterfaceStaticMethod {
    public static void main(String[] args) {
        StaticPossible.isPossible();
    }
}

interface StaticPossible {
    static void isPossible() {
        System.out.println("Is it possible?");
    };
}