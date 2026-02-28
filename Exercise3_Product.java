public class Exercise3_Product {

    private String productCode, productName, category;
    private double unitPrice;
    private int quantityInStock, reorderLevel;

    public Exercise3_Product(){
        reorderLevel=10;
    }

    public Exercise3_Product(String code,String name,String cat,double price,int qty){
        productCode=code; productName=name; category=cat;
        setUnitPrice(price); setQuantityInStock(qty);
        reorderLevel=10;
    }

    public void setUnitPrice(double price){
        if(price>0) unitPrice=price;
    }

    public void setQuantityInStock(int qty){
        if(qty>=0) quantityInStock=qty;
    }

    public void setReorderLevel(int level){
        if(level>0) reorderLevel=level;
    }

    public void addStock(int q){ quantityInStock+=q; }

    public boolean sellProduct(int q){
        if(q<=quantityInStock){ quantityInStock-=q; return true; }
        return false;
    }

    public double calculateStockValue(){
        return unitPrice*quantityInStock;
    }

    public boolean needsReorder(){
        return quantityInStock<=reorderLevel;
    }

    public void applyDiscount(double percent){
        unitPrice-=unitPrice*(percent/100);
    }

    public void displayProductInfo(){
        System.out.println(productName+" | Stock: "+quantityInStock+
                " | Value: "+calculateStockValue());
    }

    public static void main(String[] args){
        Exercise3_Product p1=new Exercise3_Product("PRD001","Laptop","Electronics",1500000,25);
        Exercise3_Product p2=new Exercise3_Product("PRD002","Office Chair","Furniture",350000,8);
        Exercise3_Product p3=new Exercise3_Product("PRD003","Notebook","Stationery",5000,100);

        p1.displayProductInfo();
        p2.displayProductInfo();
        p3.displayProductInfo();

        p1.sellProduct(20);
        System.out.println("Chair reorder? "+p2.needsReorder());

        p2.addStock(50);
        p3.applyDiscount(15);

        p1.displayProductInfo();
        p2.displayProductInfo();
        p3.displayProductInfo();
    }
}