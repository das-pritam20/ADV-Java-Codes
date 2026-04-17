//LC and RP
class Driver {
					//Loose Coupling  (accepts all different sub types and allows to change 
	void drive(Vehicle v) {				//one sub type to another sub type without modifying code
		//Runtime Polymorphism			
		v.engine();  //executed from Vehicle implementation classes
		v.breaks();  //based on the runtime object passed as argument
					  //and stored in the method parameter v
	}
}

//Loose Coupling (Super class Type Ref var with sub class object)
	//Storing different sub type objects in the same referenced variable(super type)
	//and allowing to change from one sub type to another sub type object at run time 
	//during program execution without modifying code is called Loose Coupling.
		//user class will be loosely coupled with sub type object via 
		//super calss type referenced variable


//Runtime Polymorphism
	//Invoking a method with super class type ref var 
	//and executing it from different implementation classes 
	//at runtime based on the sub type object passed and stored 
	//in super class type ref var is called runtime polymorphism


