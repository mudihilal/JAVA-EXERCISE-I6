public class Exercise5_Rectangle {

    private double length, width;
    private String color;
    private boolean isFilled;

    public Exercise5_Rectangle(){
        length=1; width=1; color="white"; isFilled=false;
    }

    public Exercise5_Rectangle(double l,double w){
        setLength(l); setWidth(w);
        color="white"; isFilled=false;
    }

    public Exercise5_Rectangle(double l,double w,String c,boolean f){
        setLength(l); setWidth(w);
        color=c; isFilled=f;
    }

    public void setLength(double l){ if(l>0) length=l; }
    public void setWidth(double w){ if(w>0) width=w; }

    public double calculateArea(){ return length*width; }
    public double calculatePerimeter(){ return 2*(length+width); }
    public double calculateDiagonal(){
        return Math.sqrt(Math.pow(length,2)+Math.pow(width,2));
    }

    public boolean isSquare(){ return length==width; }

    public void resize(double factor){
        length*=factor; width*=factor;
    }

    public String compare(Exercise5_Rectangle other){
        if(calculateArea()>other.calculateArea()) return "larger";
        if(calculateArea()<other.calculateArea()) return "smaller";
        return "equal";
    }

    public void displayInfo(){
        System.out.println("Area: "+calculateArea()+
                " Perimeter: "+calculatePerimeter()+
                " Diagonal: "+calculateDiagonal());
    }

    public static void main(String[] args){
        Exercise5_Rectangle r1=new Exercise5_Rectangle();
        Exercise5_Rectangle r2=new Exercise5_Rectangle(10,5);
        Exercise5_Rectangle r3=new Exercise5_Rectangle(7,7,"blue",true);

        r1.displayInfo();
        r2.displayInfo();
        r3.displayInfo();

        System.out.println("r3 square? "+r3.isSquare());
        System.out.println("r1 vs r2: "+r1.compare(r2));

        r1.resize(3);
        r1.displayInfo();

        double total=r1.calculateArea()+r2.calculateArea()+r3.calculateArea();
        System.out.println("Total Area: "+total);
    }
}