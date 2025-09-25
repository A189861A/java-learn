package chapter03;

public class Java04_FlowControl_Test {
    public static void main(String[] args) {
        // TODO 流程控制 - 小练习
        // 九层妖塔
        /*
                    *
                   ***
                  *****
                 *******
                 ...
         */
        // printIn方法打印字符串之后，会自动添加换行符
        // print方法打印字符串后，不会换行
        /*
            0 -> 1
            1 -> 3
            2 -> 5
            3 -> 7
            4 -> 9

            4 => 0 -> 3
            4 => 1 -> 2
            4 => 2 -> 1
            4 => 3 -> 0
         */
            for (int j = 0; j < 9; j++) {
                for (int i = 0; i < 8 - j; i++) {
                    System.out.print(" ");
                }
                for (int i =0; i < j *2 +1; i++) {
                    System.out.print("*");
                }
                System.out.println("");
            }
    }

}
