public class Constructor {
    private String name;
    private int gpa;

    
    public Constructor() {
        System.out.println("HELLO I AM non parameterized CONSTRUCTOR");
    }

    
    public Constructor(String a, int b) {
        this.name = a;
        this.gpa = b;
        System.out.println("HELLO I AM Parameterized CONSTRUCTOR");
        System.out.println("Name: " + name);
        System.out.println("GPA: " + gpa);
    }
}

class Practice {
    public static void main(String[] args) {
      
        Constructor c2 = new Constructor("Haris", 4);

                Constructor c1 = new Constructor();
    }
}
