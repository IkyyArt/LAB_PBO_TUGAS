public class MainOverload {

    public static void main(String[] args) {
        System.out.println("main(String[]) dipanggil - ini entry point JVM");
        main(10);
        main("Hello");
    }

    public static void main(int x) {
        System.out.println("main(int) dipanggil dengan nilai: " + x);
    }

    public static void main(String s) {
        System.out.println("main(String) dipanggil dengan nilai: " + s);
    }
}
