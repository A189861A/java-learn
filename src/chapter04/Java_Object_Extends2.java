package chapter04;

public class Java_Object_Extends2 {
    // TODO 面向对象 - Extends - 继承
    // 父类对象是在子类对象创建前创建完成，创建子类对象前，会调用父类的构建方法完成父类的创建
    // 默认情况下，子类对象构建时，会默认调用父类的构建方法完成父类对象的创建.使用的是super的方式，只不过JVM自动完成。
    // 如果父类提供构造方法，那么JVM不会提供默认的构造方法，子类应该显示调用super方法构建父类对象。
    public static void main(String[] args) {
        Child2 c1 = new Child2();
        Child2 c2 = new Child2();
        Child2 c3 = new Child2();
    }

    // new: 只会

}
class Parent2 {
    Parent2(String name) {
        System.out.println("parent...");
    }
}

class Child2 extends Parent2 {
    Child2() {
        super("zhangsan");
        System.out.println("child2...");
    }
}