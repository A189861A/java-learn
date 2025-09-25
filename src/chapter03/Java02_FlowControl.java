package chapter03;

public class Java02_FlowControl {
    public static void main(String[] args) {
        // TODO 流程控制： 分支执行
        // 分支结构
        // 1. TODO 可选分支：单分支结构
        // 2. TODO 必选分支： 双分支结构（二选一）  语法上使用 if ... else
        // 3. TODO 多分支：多重判断

        System.out.println("step 1");
        System.out.println("step 2");
        int i = 20;

        switch (i) {
            case 10:
                System.out.println("分支1");
                //  不写break是，会有穿透现象
            case 20:
                System.out.println("分支2");
            case 30:
                System.out.println("分支3");
            default:
                System.out.println("default");
        }

        System.out.println("第三步");


    }
}
