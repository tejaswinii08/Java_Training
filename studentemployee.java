interface student {
    void studying();
}

interface employee {
    void working();
}

class Person implements student,employee {
    public void studying() {
        System.out.println("The student is studying");
    }

    public void working() {
        System.out.println("The person is working.");
    }
}

public class studentemployee {
    public static void main(String[] args) {
        Person obj = new Person();
        obj.studying();
        obj.working();
    }
}