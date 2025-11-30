package project2;

public class Project2 {

    public static void main(String[] args) {
        Arrylist x = new Arrylist (5);
        x.add(0, 1);
        x.add(1, 2);
        x.add(2, 3);
        x.add(3, 4);
        x.add(4, 5);
        x.add(5, 6);
        x.swap(1, 3);
        System.out.println(x.toString());
    }
    
}
