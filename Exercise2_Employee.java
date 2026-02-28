public class Exercise2_Employee {

    private String employeeId, fullName, department;
    private double basicSalary;
    private int yearsOfService;

    public Exercise2_Employee() {}

    public Exercise2_Employee(String id,String name,String dept,double salary){
        employeeId=id; fullName=name; department=dept;
        setBasicSalary(salary);
    }

    public String getEmployeeId(){ return employeeId; }
    public String getFullName(){ return fullName; }
    public String getDepartment(){ return department; }
    public double getBasicSalary(){ return basicSalary; }
    public int getYearsOfService(){ return yearsOfService; }

    public void setBasicSalary(double salary){
        if(salary>=500000) basicSalary=salary;
    }

    public void setYearsOfService(int years){
        if(years>=0) yearsOfService=years;
    }

    public double calculateBonus(){
        double percent = Math.min(yearsOfService*0.10,0.50);
        return basicSalary*percent;
    }

    public double calculateNetSalary(){
        double total = basicSalary + calculateBonus();
        return total - (total*0.15);
    }

    public void promote(String dept,double increase){
        department=dept;
        setBasicSalary(basicSalary+increase);
    }

    public void displayPayslip(){
        System.out.println(fullName+" - "+department);
        System.out.println("Basic: "+basicSalary);
        System.out.println("Bonus: "+calculateBonus());
        System.out.println("Net: "+calculateNetSalary());
        System.out.println();
    }

    public static void main(String[] args){
        Exercise2_Employee e1=new Exercise2_Employee("EMP001","Ali Hassan","IT",1500000);
        Exercise2_Employee e2=new Exercise2_Employee("EMP002","Fatma Said","HR",1200000);

        e1.setYearsOfService(5);
        e2.setYearsOfService(2);

        e1.displayPayslip();
        e2.displayPayslip();

        e1.promote("Senior IT",300000);
        e1.displayPayslip();
    }
}