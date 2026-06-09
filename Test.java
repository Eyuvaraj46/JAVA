class Test {

    public static void change(int a) {
        a = a + 50;
    }

    public static void main(String[] args) {

        int a = 30;

        change(a);

        System.out.println(a);
    }
}