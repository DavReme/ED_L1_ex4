package view;

import controller.Controller;

public class Main {
    public static void main(String[] args) {
        Controller controller = new Controller();
        int[] vector = vectorCreator();
        showVector(vector);

        System.out.println(controller.negativeShow(vector, vector.length - 1));
    }

    public static int[] vectorCreator() {
        int[] vector = new int[(int) (Math.random() * 10 + 10)];
        int length = vector.length;

        for (int i = 0; i <length; i++) {
            vector[i] = (int) (Math.random() * 100) - 50;
        }
        return vector;
    }

    public static void showVector(int[] vector) {
        /*
        System.out.println("Showing vector:");
        for (int e : vector) {
            System.out.println(e);
        }
        System.out.println("====================");
        */

        int length = vector.length - 1;
        StringBuffer sb = new StringBuffer("[");
        for (int i = 1; i < length; i++) {
            sb.append(vector[i]);
            sb.append(", ");
        }
        sb.append(vector[length]);
        sb.append("]");
        System.out.println("Vector ==> " + sb.toString());
    }
}