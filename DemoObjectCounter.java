class ObjectCounter {
    // Static variable to count objects
    static int count = 0;

    // Constructor - increases count when object is created
    ObjectCounter() {
        count++;
        System.out.println("Object created. Total objects: " + count);
    }
}

public class DemoObjectCounter {
    public static void main(String[] args) {
        // Creating objects
        ObjectCounter obj1 = new ObjectCounter();
        ObjectCounter obj2 = new ObjectCounter();
        ObjectCounter obj3 = new ObjectCounter();

        // Display final count
        System.out.println("\nTotal number of objects created: " + ObjectCounter.count);
    }
}