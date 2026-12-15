class Superclass {
    int num = 56;    
}

class Subclass extends Superclass {
    int num = 100;

    void display() {
        System.out.println(num);
    }
}

class Activity_3 {
    public static void main(String[] args) {
        Subclass obj = new Subclass();
        obj.display(); // Output: 100
    }
}