package chapter04;

public class Java_Object_Extends {
    public static void main(String[] args) {
        // TODO 面向对象 - Extends - 继承
        // 面向对象中有3个重要特征：继承，封装，多态

        // 继承采用extends语法: 子类 extends 父类
        Child c = new Child();
        c.test();

    }
}

class Parent{
    String name = "zhangsan";
    void test() {
        System.out.println("---test---");
    }
}
class Child extends  Parent {

}