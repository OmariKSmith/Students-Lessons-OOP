package com.javaclass;

public abstract class _07Abstraction {
//-                                         Abstraction

//`                 Abstraction is the process of separating the general functionality or rules
// `                of an object from the object's actual implementation.

//`                 In Java basic abstraction is achieved through the use of abstract classes
//`                 and interfaces.


//-                                 Abstract Classes and Abstraction

//`                 Abstract classes serve as blueprints for classes. They are used to set the
//`                 the general structure of a class type.
//`
//`                 Abstract classes can have variables, methods, and constructors like regular
//`                 classes, but the real power of an abstract class comes from abstract methods.
//`
//`                 Abstract methods don't have a body and are marked with the abstract keyword:

                    public abstract void setVariable();

 //`                The body of an abstract method can only be set in a class that extends the
 //`                the abstract class. This forces the extending class to implement its own
 //`                versions of the method. This is known as method overriding.
//`
//`                 Abstract classes themselves cannot be implemented as objects. They can only
//`                 be extended by another class. Any abstract methods have to be implemented in
//`                 in the extending classes.



}
//-                                     Interfaces and Abstraction

//`                 Interfaces and abstract classes have many of the same properties:
//`                 They both establish the general functionality of a class type.
//`                 They both cannot be instantiated.
//`                 They both have abstract methods.
//`                 They both require all abstract methods to be implemented by extending classes.
//`
//`                 Interfaces are different from abstract classes in that:
//`                 Interfaces are NOT consider classes.
//`                 Interface abstract methods DO NOT need the abstract keyword in the declaration.
//`                 Interface members are all public, static, and final.
//`                 Interfaces can ONLY contain methods with bodies if they are marked with
//`                 the default keyword.

             interface ASuperType{
                void getAValue(); //interface abstract method

             }