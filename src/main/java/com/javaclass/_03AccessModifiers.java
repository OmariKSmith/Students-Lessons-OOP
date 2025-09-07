package com.javaclass;

public class _03AccessModifiers {
//-                                             Access Modifiers

//`                     Access modifiers are keywords used to restrict access to Java classes.

//-                                             Why use Access Modifiers?
//-
//                                                  SECURITY
//`                     Real world applications are often comprised of many classes.
//`                     Some classes will handle security sensitive information, while
//`                     other classes perform standard task. Access modifiers will restrict
//`                     other classes from accessing the values of security sensitive classes.
//`
//                                                  Encapsulation
//`                     Access modifiers also prevent classes from purposeful or accidental
//`                     misuse. Direct access to class members can allow for changes that can
//`                     break or change the behaviour of a class.

//-                                         Access Modifiers Keywords and Levels

//`                     In the class context, there 4 access modifier levels and
//`                     3 keywords associated with them:
//`
//`                     1. public    : all access
//`                     2. private   : no access outside the class
//`                     3. protected : access outside the class and package through a child class
//`                     4. default   : access to all classes inside the package the class is
//`                                    declared in. NOTE: there is no keyword for default access.
//`                                    To set default access simply use no access modifier.
}
                         class User {
                            public String name = "Jack";    // accessible everywhere
                            private String hobby = "fun";   // Only accessible inside this class
                            int age = 100;                  // accessible only in package
                            protected double height = 6.0;  //accessible through child of the User class
                        }


