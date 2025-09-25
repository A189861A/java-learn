package chapter03;

public class Java03_FlowControl {
    public static void main(String[] args) {
        // TODO 流程控制 - 重复执行(循环执行)
        // 根据条件重复执行某段代码
        // java中主要用于循环的语法有3个：

        // 1.while: 有条件循环
        // while(条件表达式) {需要循环的代码}
        // 循环语法可能执行，可能不执行
        int age = 30;
//            while(age < 40) {
//                age++;
//                System.out.println("循环代码" + age);
//            }
        // 2.do while
        /**
         *基本语法结构
         * do { 循环代码 } while (条件表达式)
         * do ... while循环语法中的循环代码至少执行一次
         */
//        do {
//            System.out.println("循环代码" + age);
//            age++;
//        } while (age < 40);

        // 3.for
        // 如果条件表达式返回结果为false，那么跳过循环语句，直接执行后续代码；反之执行循环代码；
        /*
            for (初始化表达式 ; 条件表达式 ; 更新表达式) {
                循环表达式
            }
         */
//        for (;age < 40; age++) {
//            System.out.println("循环代码" + age);
//        }

        for (int i = 1; i < 40; i++) {
            System.out.println("循环代码" + i);
        }

        // break关键字直接会跳出循环，不再执行循环后续的操作；
        // continue关键字直接会跳过当前循环，执行下一次循环；
        for( int i=0; i<10;i++) {
            if (i == 4) {
                // 切断，跳出循环
                System.out.println("break-"+i);
                break;
//                continue;
            }
            System.out.println(i);
        }

    }
}
