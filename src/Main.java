package src;

public class Main {
    public static void main(String[] args) {
        System.out.println("Test point: ");
        Point point = new Point();
        System.out.println(point);

        point = new Point(1, 2);
        System.out.println(point);

        System.out.println("Test moveable point: ");

        MoveablePoint mp = new MoveablePoint();
        System.out.println(mp);

        mp = new MoveablePoint(3, 4);
        System.out.println(mp);

        mp = new MoveablePoint(5, 6, 7, 8);
        System.out.println(mp);

    }
}
