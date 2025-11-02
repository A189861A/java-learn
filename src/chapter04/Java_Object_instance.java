package chapter04;

public class Java_Object_instance {
    public static void main(String[] args) {
        // TODO 面向对象 - 构建对象
        // 构建方法: 专门用于构建对象
        // 如果一个类中没有任何构建方法，那么JVM会自动添加一个公共，无参的构造方法

        // TODO: 基本语法： 类名() {}
        // 1.构造方法也是方法，但是没有void关键字
        // 2.方法名和类名完全相同
        // 3.如果类中无构造方法，JVM默认提供无参构造方法，
        // 4.构造方法中的参数，一般用于对象属性的赋值

        User11 user = new User11("zhangsan");
        user.test();
        System.out.println(user.username);
        // 代码块，是在构造对象之前执行
    }
}

class User11 {
    String username;
//    代码块1
    {
        System.out.println("代码块1");
    }
    User11(String name) {
        System.out.println("--构造函数--");
        username = name;
    }
//    代码块2
    {
        System.out.println("代码块2");
    }

    void test() {
        System.out.println("test...");
    }
}
