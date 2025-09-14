package entity;
public class Seed extends NurseryItem{
	private int germinationPeriod;
	
	public Seed(){
		super();
		System.out.println("E-Seed");
	}
	public Seed(String id,String name,double price,int germinationPeriod){
		super(id,name,price);
		System.out.println("P-Seed");
		setGerminationPeriod(germinationPeriod); 
	}
	public Seed(String id,String name,double price,double quantity, int germinationPeriod){
		super(id,name,price,quantity);
		System.out.println("P-Seed");
		setGerminationPeriod(germinationPeriod);  
	}
	
	public void setGerminationPeriod(int days){
        this.germinationPeriod = days;
    }

    public int getGerminationPeriod(){
        return germinationPeriod;
    }
	
	@Override
	public void displayDetails(){
		System.out.println("............................");
		System.out.println("Product-"+super.getId()+" "+super.getName());
		System.out.println("Price: "+super.getPrice());
		System.out.println("Germination Period: "+germinationPeriod);
		System.out.println("Quantity : "+super.getQuantity());
		System.out.println("............................");
	}
	
	@Override
	public String toString(){
		String data = "";
		
		data+= "............................"+"\n";
		data+= "Product-"+super.getId()+" "+super.getName()+"\n";
		data+= "Price: "+super.getPrice()+"\n";
		data+= "Germination Period: "+germinationPeriod+"\n";
		data+= "Quantity : "+super.getQuantity()+"\n";
		data+= "............................"+"\n";
		
		return data;
	}
	
	
}
