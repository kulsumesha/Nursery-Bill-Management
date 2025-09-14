package entity;
public class Plant extends NurseryItem{
	private String type;
	private String season;
	
	public Plant(){
		super();
		System.out.println("E-Plant");
	}
	public Plant(String id,String name,double price,String type, String season){
		super(id,name,price);
		System.out.println("P-Plant");
		setType(type); 
		setSeason(season);
	}
	public Plant(String id,String name,double price,double quantity, String type, String season){
		super(id,name,price,quantity);
		System.out.println("P-Plant");
		setType(type); 
		setSeason(season); 
	}
	
	public void setType(String type) {
    if(type.equals("Flower") || type.equals("Fruit") || type.equals("Vegetable") ||
       type.equals("Herbal") || type.equals("Cactus")) {
        this.type = type;
    } else {
        System.out.println("Invalid type! Must be one of the 5 types.");
    }
}
	public String getType(){
		return type;}
	
	public void setSeason(String season) {
    if (season != null && !season.isEmpty()) {
        this.season = season;
    } else {
        System.out.println("Invalid Season Input!");
    }
}
	
	public String getSeason(){return season;}
	@Override
	public void displayDetails(){
		System.out.println("............................");
		System.out.println("Product-"+super.getId()+" "+super.getName());
		System.out.println("Price: "+super.getPrice());
		System.out.println("Type: "+type);
		System.out.println("Best Season: "+season);
		System.out.println("Quantity : "+super.getQuantity());
		System.out.println("............................");
	}
	
	@Override
	public String toString(){
		String data = "";
		
		data+= "............................"+"\n";
		data+= "Product-"+super.getId()+" "+super.getName()+"\n";
		data+= "Quantity : "+super.getQuantity()+"\n";
		data+= "Price Per Unit : "+super.getPrice()+"\n";
		data+= "Type: "+type+"\n";
		data+= "Best Season: "+season+"\n";
		data+= "............................"+"\n";
		
		return data;
	}
	
	
}
