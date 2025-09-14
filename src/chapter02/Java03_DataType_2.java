package chapter02;

public class Java03_DataType_2 {
    public static void main(String[] args) {
        // TODO 数据类型转换
        // byte -> short -> int -> long -> float > double
        // java中范围小的数据可以转换为范围大的数据，反之不行；

        // 如果想要将范围大的数据转为范围小的数据，需要使用小括号进行转换
        byte b =10;
        short s = b;
        int i = s;
        long lon = i;
        float f = lon;
        double d = f;
        int i1= (int)d;

    }
}
