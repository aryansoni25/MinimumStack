package org.studyeasy;

public class Main {
    public static void main(String[] args) {
        StackMin newS=new StackMin();
        newS.push(5);
        newS.push(6);
        newS.push(3);
        newS.push(4);
        System.out.println(newS.min());
        System.out.println(newS.pop());
        System.out.println(newS.min());
    }
}