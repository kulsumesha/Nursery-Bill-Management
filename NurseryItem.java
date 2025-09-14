package entity;
public abstract class NurseryItem{
	private String id;
	private String name;
	private double price;
	private double quantity;
	
	public NurseryItem(){
		System.out.println("E-Nursery");
	}
	public NurseryItem(String id,String name,double price){
		System.out.println("P-Nursery");
		setId(id);
		setName(name);
		setPrice(price);
	}
	public NurseryItem(String id,String name,double price, double quantity){
		System.out.println("P-Nursery");
		setId(id);
		setName(name);
		setPrice(price);
		setQuantity(quantity);
	}
	
	public void setId(String id){
		if(id.length() >=3 ){
			this.id = id;
		}
		else{
			System.out.println("Invalid Item Id");
		}
	}
	public String getId(){
		return id;
	}
	
	public void setName(String name){
		if(!name.isEmpty()){
			this.name = name;
		}
		else{
			System.out.println("Invalid Item Name");
		}
	}
	public String getName(){return name;}
	
	public void setPrice(double price){
		if(price>=0){
			this.price = price;
		}
		else{
			System.out.println("Invalid Item Price");
		}
	}
	public double getPrice(){
		return price;
	}
	
	public void setQuantity(double quantity){
		if(quantity>=0){			
			this.quantity = quantity;
		}
	}
	public double getQuantity(){
		return quantity;
	}
	
	public void addQuantity(double quantity){
		this.quantity += quantity;
	}
	public void sellQuantity(double quantity){
		if(quantity<= this.quantity){
			this.quantity -= quantity;
		}
	}
	
	public abstract void displayDetails();
	public abstract String toString();
	 }
