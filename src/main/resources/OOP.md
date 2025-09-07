## 🧠 OOP Explainer: Core Concepts
<span style="color:#FEE854;">Object-Oriented Programming (OOP)</span> is a paradigm built around objects and classes, promoting modularity, reusability, and abstraction.

---

### 🔗 <span style="color:#FEE854;">Inheritance</span>
Inheritance allows one class (child) to acquire properties and behaviors from another (parent).  
It promotes code reuse and hierarchical relationships.  
Example: A `Dog` class can inherit from an `Animal` class, gaining access to methods like `eat()` or `sleep()` without redefining them.

---

### 🧩 <span style="color:#FEE854;">Abstraction</span>
Abstraction is the process of separating the general functionality or rules
of an object type from the object's actual implementation. 
Example: A `Vehicle` class might define `start()` and `stop()` methods, but the internal engine logic is abstracted away.

---

### 🔀 <span style="color:#FEE854;">Polymorphism</span>
Polymorphism enables objects to be treated as instances of their parent class, allowing method overriding and dynamic behavior.  
Example: A `Shape` class with a `draw()` method can be extended by `Circle` and `Square`, each implementing `draw()` differently.

---

### 🔒 <span style="color:#FEE854;">Encapsulation</span>
Encapsulation restricts direct access to object data, bundling fields and methods together.  
It uses access modifiers (`private`, `protected`, `public`) to safeguard internal state.  
Example: A `BankAccount` class hides its balance field and provides `deposit()` and `withdraw()` methods for controlled access.
