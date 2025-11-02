
package chapter04;

public class Java04_Object_Method_Param2 {
    public static void main(String[] args) {
        // TODO 面向对象 - 方法 - 参数
        UserA user = new UserA(); //引用数据类型(变量值为引用地址)
        user.name = "zhangsan";
        test(user);
        System.out.println(user.name); // lisi

    }

    public static void test(UserA user) {
        user.name = "lisi";
    }
}

class UserA {
    String name;

}