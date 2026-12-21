class constructoroverloading {
    String name;
    int age;
    String department;

    // constructor 1 - no arguments
    constructoroverloading() {
        name = "Unknown";
        age = 0;
        department = "Not assigned";
    }

    // constructor 2 - one parameter
    constructoroverloading(String n) {
        name = n;
        age = 20;
        department = "CS";
    }

    // constructor 3 - two parameters
    constructoroverloading(String n, int a) {
        name = n;
        age = a;
        department = "AIDS";
    }

    // constructor 4 - three arguments
    constructoroverloading(String n, int a, String d) {
        name = n;
        age = a;
        department = d;
    }

    void display() {
        System.out.println(name);
        System.out.println(age);
        System.out.println(department);
    }

    public static void main(String[] args) {
        constructoroverloading s1 = new constructoroverloading();
        constructoroverloading s2 = new constructoroverloading("Priya");
        constructoroverloading s3 = new constructoroverloading("Pooja", 20);
        constructoroverloading s4 = new constructoroverloading("Arun", 19, "CSE");
        s1.display();
        s2.display();
        s3.display();
        s4.display();
    }
}
