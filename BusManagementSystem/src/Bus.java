//abstraction + inheritance + polymorphism + encapsulation 
//(partial abstraction)
abstract class Bus implements Vehicle{
	@Override
	public void breaks(){
         System.out.println("Bus has normal breaks");
	}
}
//We have created sub type object Bus by using abstarct class
	//because one of the operations engine() inheriting
	//from Vehicle can not be implemented in Bus, because
	//its implmentation logic will be changed from one type of bus 
	//to another type of bus

	//Because Bus class contains both concrete method breaks() and
	//abstract method engine(), we must declare Bus class as abstract class

