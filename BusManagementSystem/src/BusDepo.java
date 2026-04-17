//Message passing 
	//-> passing sub type object as argument 
	//   to a user class method to store in super class type ref var
	//   is called message passing

//BusDepo.java
class BusDepo {
	public static void main(String[] args) {

		Driver hk = new Driver();
		//hk.drive( new RedBus() ); //Message passing
		hk.drive( new Volvo() );
		//hk.drive( new SL() );
					
	}
}
/*
cmd>javac BusDepo.java
	|-> BusDepo.class
	|-> Driver.class
	|-> Vehicle.class
	|-> RedBus.class
	|-> Bus.class
	
cmd>java BusDepo
	1. BusDepo class is loaded and main method execution is started
	2. Driver class is loaded, its object is created
	3. RedBus class, Bus class, Vehicle interface are loaded,. RedBus object is created
	4. RedBus object is passed as argument to Driver class drive() method
	5. Inside drive() method RedBus object is stored in Vechicle parameter v
	6. Then engine() and breaks() methods are searched in Vechicle interface
	   found as non-static methods ,then they are execued from runtime object RedBus class
	   Note: breaks() method is not overridden in RedBus class, hence it is executed from Bus class
	7. The way of developing user class to accept sub class objects and 
	   calling super class calling methods to be executed for sub classes,
	   this style of exection code development is called 
	   Loosely coupled, Runtime Polymorphic application development
*/


//Summary 
//1. Abstaction => your must visualize interface with abstarct methods

//2. Inheritance => you must visualize sub types with 
					//abstract class/concrete class/final class 
					//with extends or implements keywords

//3. Encapsulation=> you must visualize sub classes with private fileds
				// providing access to them via the abstract methods 
				// declared inside the interface 

//4. Polymorphism=> you must visualize super class or super interface methods
				//overriding or implementing in sub class or implementation class

//5. Loose Coupling => you must visualize user class with super class type ref var
				//either as a parameter or as a local variable to accept 
				//sub class or implementation class objects as arugment

//6. Runtime polymorphsim=> you must visualize user class invoking super class methods 
                //with super class type ref var for executing them from diff sub classes 
				//based on the sub class object passed as arugment
				
//7. Message passing=> you must visualize main method class calling user class method
				//by passing sub class or implementation class objects as arugment


//The above project is not 100% Loosely coupled
	//becasue we must modify User class BusDepo code
	//every time when we need to change one 
	//sub class to another sub class object.

//To make this User class BusDepo code loosely coupled
//with sub types, we must read sub types names (classnames)  
//either from keyboard or from properties file or from
//xml file by using Scanner, then we must load sub type class byte code
//into JVM and must create its object dynamically by using 
//Reflection API, as shown in the next chapter.

