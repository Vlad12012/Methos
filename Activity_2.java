class Parent {
    public void sayHello() {
        System.out.println("Hello from Parent");
    }
}

class Child extends Parent {
    public void sayHello() {
        System.out.println("Hello from Child");
    }
}

class Main {
    public static void main(String[] args) {
        Parent p = new Child();
        p.sayHello();// Output: Hello from Child (polymorphism)
    }
}