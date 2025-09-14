package chapter02;

public class Java04_Operator_3 {
    public static void main(String[] args) {
        // TODO 逻辑运算符：用于描述多个条件 表达式之间 的关系的运算符；
        // TODO 基本的语法结构：
        // 变量 = (条件表达式1)  逻辑运算符  (条件表达式2)
        // 结果的变量的类型依然为布尔值类型；
        // 因为条件表达式的结果为布尔值类型，所以逻辑运算符表达式的结果类型也是布尔值类型。

        // TODO & 与运算符
        // 只有当两个结果都是true时，最终结果才能为true
//        int i = 10;
//        boolean resulte = (i > 5) & (i < 20);
//        System.out.println(resulte); // true

        // TODO | 或运算符
        // 任何一个结果为true， 最终结果就是true

        // TODO && 短路与运算符: 根据第一个条件表达式的结果来判断，是否执行第二个条件表达式。
        // 如果第一个表达式的结果为false，那么就无需执行第二个表达式
//        int i = 10;
//        int j = 20;
//        boolean result = (i > 10) && (++j > 30);
//        System.out.println(result);
//        System.out.println(j); // 20

        // TODO || 短路或运算符: 根据第一个条件表达式的结果来判断，是否执行第二个条件表达式。
//        int i = 10;
//        int j = 20;
//        boolean result = (i > 10) || (++j > 30);
//        System.out.println(result);
//        System.out.println(j); // 21

        // TODO ! 非（相反）运算符
        int i = 10;
        boolean result = i == 10;
        System.out.println(!result); // false


    }
}
