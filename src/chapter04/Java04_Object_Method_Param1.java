
package chapter04;

public class Java04_Object_Method_Param1 {
    public static void main(String[] args) {
        // TODO 面向对象 - 方法 - 参数
        String s = "abc"; //引用数据类型(变量值为引用地址)
        test(s);
        System.out.println(s); // abc

    }

    public static void test(String s) {
        s = s + 10;
    }
}

