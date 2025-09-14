package chapter02;

public class Java01_Variable {
    public static void main(String[] args) {
        // TODO 变量
        // 变量：可以改变的向量存储
        //1.  变量声明
        // 数据类型   变量的名称
        String name;

        //2.变量的赋值
        // 变量名称 = 数据
        name = "hello - world";

        //3.变量使用
        //直接访问变量的名称即可
        System.out.println(name);

        // 将变量的声明和赋值在一行代码中完成
        String username = "list";
        System.out.println(username);

        // 在使用变量之前必须先赋值 即 变量的初始化
    }
}
