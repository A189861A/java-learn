package chapter02;

public class Java04_Operator {
    public static void main(String[] args) {
        // TODO 运算符：参与数据运算的符号

        // TODO 表达式：采用 运算符和数据 连接在一起形成符合java语法规则的指令代码；
        // 1.二元运算符：两个元素参与运算的运算符, 1 + 2;

        // 2.一元运算符，一个元素参与运算的运算符
        // ++ ,--
        int i = 0;
//        int j = 0;// j = 0
//        i = i + 1;// i = 1

        int j = i++;
        System.out.println("i=" + i);
        System.out.println("j=" + j);

    }
}
