//abstraction  
//(full abstraction)
interface Vehicle {
   void engine();
   void breaks();
} 

//We have created the main type object Vehicle 
//by using interface and its operations 
//by using abstract methods, because 
	//every vehicle will have 
	//different implemetation to above
	//two operations, hence we must declare
	//them as abstract methods, 
	//1. for forcing implemation classes(sub type)
	//   developers to implement those two methods
	//   according to their requirements and  
	//2. to support mutliple type inheritance.


