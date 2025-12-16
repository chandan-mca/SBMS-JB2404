package basics;

public class Basics {

    public static void main(String[] args) {

        //variables
        int x = 10;
        double y = 10.0;
        String name = "John Doe";
        boolean isActive = true;

        System.out.println("x = " + x);
        System.out.println("y = " + y);
        System.out.println("name = " + name);

        //conditional  statement
        if(isActive) {
            System.out.println(name + " is active.");
        } else {
            System.out.println(name + " is not active.");
        }

        Student student1 = new Student();
        student1.setName("Chandan");
        student1.setAge(29);
        student1.setRollNumber("101");
        student1.setAddress("Bangalore");

        Student student2 = new Student();
        student2.setName("Mohan");
        student2.setAge(28);
        student2.setRollNumber("102");
        student2.setAddress("Delhi");

        System.out.println(student1.getName());
        System.out.println(student2.getName());
        System.out.println(student1);
        System.out.println(student2);

    }
}
