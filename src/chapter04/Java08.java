package chapter04;

public class Java08 {
    public static void main(String[] args) {
        // TODO 面向对象
        // 多态其实就是约束对象的使用场景
        // 方法重载：方法名相同，参数列表不同(个数，顺序，类型)
//        AAA aaa = new AAA();
//        BBB bbb = new BBB();

        // AAA -> Object
        // BBB -> AAA -> Object
        AAA aaa = new BBB();
        test(aaa);

    }

    static void test(AAA aaa) {
        System.out.println("aaa");
    }

    static void test(BBB bbb) {
        System.out.println("bbb");
    }
}

class AAA {}
class BBB extends AAA {}