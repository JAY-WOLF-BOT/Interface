interface MyInterface {
    public void Method1();
    public void Method2();
}
class Main implements MyInterface {
    public void Method1() {
        System.out.println("Implementation of Method1");
    }
    public void Method2() {
        System.out.println("Implementation of Method2");
    }
    public static void main(String[] args) {
        MyInterface obj = new Main();
        obj.Method1();
        obj.Method2();
    }
}                            