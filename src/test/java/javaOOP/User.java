package javaOOP;

public class User {
    public static void main(String[] args) {
        //Khởi tạo
        //Object/ Instance
        Car car = new Car();
        car.fullName="Honda Civic";
        car.setFullName();

        Car secondCar = new Car();

        //class abstract ko thể khởi tạo
        //Animal animal = new Animal();

        //Khởi tạo
        Computer computer = new Computer();
        computer.setRAM();

        //Person
        Person firstEmp = new Person("Nguyen Van Linh","25","12 le lai");
        Person secondEmp = new Person("Nguyen Van An","32","26 Trường Chinh");
    }
}
