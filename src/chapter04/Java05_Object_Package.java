package chapter04;

import java.util.Date;

public class Java05_Object_Package {
    public static void main(String[] args) {
        // TODO 面向对象 - package - 包
        // package中容纳类
        // 基本语法： package 包完整路径;
        // 路径中的多个包使用点隔开；
        // 报名为了区分类名，一般全部都是小写；
        // java.lang.Object；
        // 主要功能用于分类管理；

        // java中存在不同包的相同名称的类，可以使用包进行区分
        // 一般情况下，在使用类的情况下，我们都会使用类的全名（包名+类型）

        // new java.util.Date();
        Date d = new Date();

        // java.lang.String === String
        java.lang.String name = "zhangsan";
        String name_a = "xxxx";

    }
}
