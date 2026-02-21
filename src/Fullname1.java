public class Fullname1 {
    String firstname;
    String lastname;
}
    class Employee1 {
    int id;
    Fullname1 name;
    double salary;
}
    class Customer1 {
    int id;
    Fullname1 name;
    String tel;
}
    class Test4 {
    public static void main(String[] args) {
        Employee1 e1 = new Employee1();
        Customer1 c1 = new Customer1();
        Fullname1 f1 = new Fullname1();
        Fullname1 f2 = new Fullname1();

        f1.firstname = "Jane";
        f1.lastname = "Smith";

        f2.firstname = "Robert";
        f2.lastname = "Peterson";

        e1.id = 111;
        e1.name = f2;
        e1.salary = 20000;

        c1.id = 101;
        c1.name = f1;
        c1.tel = "0879208767";

        System.out.println(c1.id + " " + c1.name.firstname + " " + c1.name.lastname + " " + c1.tel);
        System.out.println(e1.id + " " + e1.name.firstname + " " + e1.name.lastname + " " + e1.salary);
    }
}





