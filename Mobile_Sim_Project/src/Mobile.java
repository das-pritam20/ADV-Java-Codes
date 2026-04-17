//Mobile.java (User class with Reflection API with LC and RP)
public class Mobile {
	
	private SIM sim;
	
	public void insertSIM(String simName) throws Exception {
		try{
			//loading and instantiating
			Class	cls = Class.forName(simName);
			Object	obj = cls.newInstance();
			
			//checking object type whether it is SIM or not
			if(obj instanceof SIM){ 
				this.sim = (SIM)obj;  //type casting to SIM
			}else {
				throw new Exception(simName + " is not a SIM");
			}

		}catch(ClassNotFoundException | InstantiationException | IllegalAccessException e){
			e.printStackTrace();
		}
		
	}//insertSIM() close

	public void recharge(double amt){
		sim.recharge(amt);
	}

	public void currentBalance(){
		sim.currentBalance();
	}

	public String call(long mn){
		return sim.call(mn);
	}

	public String sms(long mn, String msg) {
		return sim.sms(mn, msg);
	}
	
}
