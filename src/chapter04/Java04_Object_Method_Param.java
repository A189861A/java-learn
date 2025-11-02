
package chapter04;

public class Java04_Object_Method_Param {
    public static void main(String[] args) {
        // TODO 面向对象 - 方法 - 参数
        int i = 10;
        test(i);
        System.out.println(i); // 10

    }

    public static void test(int i) {
        i = i + 10;
    }
}

