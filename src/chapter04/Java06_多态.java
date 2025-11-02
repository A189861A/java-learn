package chapter04;

public class Java06_多态 {
    public static void main(String[] args) {
        // 多态: 一个对象在不同场景下表现出不同的形态和状态。
        // 多态语法作用：对对象的使用场景进行了约束。
        Person p = new Person();
        p.testPerson();

        Person p1 = new Boy();
        p1.testPerson();
//        p1.testBoy();

        Person p2 = new Girl();
        p2.testPerson();
//        p2.testGirl();

        Boy boy = new Boy();
        boy.testBoy();

    }
}
class Person {
    void testPerson() {
        System.out.println("test person...");
    }
}

class Boy extends Person{
    void testBoy() {
        System.out.println("test boy...");
    }
}

class  Girl extends Person{
    void testGirl() {
        System.out.println("test girl...");
    }

}