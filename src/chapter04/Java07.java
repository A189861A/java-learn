package chapter04;

public class Java07 {
    public static void main(String[] args) {
        // TODO　面向对象 -- 方法重载
        // 一个类中，不能重复声明相同的方法和属性。
        // 相同的方法指的是方法名，参数列表相同，和返回值类型无关。
        // 方法名相同，参数不同，也会被认为是不同的方法
        // 构造方法也存在方法重载；

        User07 user = new User07();
        user.login(123322313);
        user.login("xxxxx");
        user.login("xxxxx", "456456464");
    }
}

class User07 {
    void login(String account, String password) {
        System.out.println("账号，密码登录");
    }

    void login (int tel) {
        System.out.println("手机验证码登录");
    }

    void login(String wx) {
        System.out.println("微信，支付宝登录");
    }
}