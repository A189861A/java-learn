
package chapter04;

public class Java04_Object {
    public static void main(String[] args) {
        // TODO 面向对象 - 方法
        // 使用外部数据控制方法内部实现的操作，使用的是参数语法实现，也叫方法参数。
        // 语法：方法名(参数类型 参数名称, 参数类型1 参数名称1)  参数列表，多参数
        // 当方法传递多个参数时，注意事项：
        // 1. 参数个数需要匹配
        // 2. 参数类型需要匹配
        // 3. 参数顺序需要匹配
        // 4. 当参数的个数不确定，但类型相同时，可以采用特殊的语法参数声明：可变参数
            // 如果参数中还有其他含义的参数，可变参数放在最后
            // 语法： 参数类型 ... 参数名称
        User user = new User();
        String name = "zhangsan";
        int age = 30;
        // 传递参数
        user.sayHello(name, age);

        user.test(11, "bbb", "ccc");
    }
}

class  User {
    void sayHello(String name, int age) {
        // 使用参数
        System.out.println("Hello-" + name + " / " + age);
    }
    void test(int age ,String... values){
        System.out.println("test-" + age);
        // 可变参数本质上是数组，可以通过循环遍历
        for (Object value : values) {
            System.out.print(value + " ");
        }
        System.out.println(); // 换行
    }
}
