package entity;
public class Tool extends NurseryItem{
	private String material;
	
	public Tool(){
		super();
		System.out.println("E-Tool");
	}
	public Tool(String id,String name,double price,String material){
		super(id,name,price);
		System.out.println("P-Tool");
		setMaterial(material); 
	}
	public Tool(String id,String name,double price,double quantity, String material){
		super(id,name,price,quantity);
		System.out.println("P-Tool");
		setMaterial(material);  
	}
	
	public void setMaterial(String material) {
    if(material.equals("Plastic") || material.equals("Wooden") || material.equals("Metal")) {
        this.material = material;
    } else {
        System.out.println("Invalid type! Must be one of the 3 types.");
    }
}
	public String getMaterial(){
		return material;}
	
	@Override
	public void displayDetails(){
		System.out.println("............................");
		System.out.println("Product-"+super.getId()+" "+super.getName());
		System.out.println("Price: "+super.getPrice());
		System.out.println("Material: "+material);
		System.out.println("Quantity : "+super.getQuantity());
		System.out.println("............................");
	}
	
	@Override
	public String toString(){
		String data = "";
		
		data+= "............................"+"\n";
		data+= "Product-"+super.getId()+" "+super.getName()+"\n";
		data+= "Price: "+super.getPrice()+"\n";
		data+= "Material: "+material+"\n";
		data+= "Quantity : "+super.getQuantity()+"\n";
		data+= "............................"+"\n";
		
		return data;
	}
	
	
}
