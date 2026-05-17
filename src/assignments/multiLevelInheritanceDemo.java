/*
13.Inheritance (Multilevel)
	Create three classes:
	Device -> method start()
	Mobile extends Device -> method calling()
	SmartPhone extends Mobile -> method internet()
	Create object of SmartPhone and call all methods.
 */
package assignments;
class Device {
    void start() { System.out.println("Device starting..."); }
}

class Mobile extends Device {
    void calling() { System.out.println("Mobile making a call..."); }
}

class SmartPhone extends Mobile {
    void internet() { System.out.println("SmartPhone browsing internet..."); }
}

public class multiLevelInheritanceDemo {
    public static void main(String[] args) {
             
        SmartPhone obj = new SmartPhone();
        obj.start();
        obj.calling();
        obj.internet();
        
        System.out.println("\nConcept: Multilevel Inheritance involves a chain of classes where a derived class inherits from another derived class.");
    }
}