public class thisofmethod {
    String name = "ABC";
    void display() {
        System.out.println(name);
    }
    void show(thisofmethod s) {
        s.display();
    }
    void calldisplay() {
        // passing the current object
        show(this);
    }
    public static void main(String[] args) {
        thisofmethod s1 = new thisofmethod();
        s1.calldisplay();
    }
}
