package WEEK_7;

public class main
{
    public static void main(String[] args)
    {
        Students ashu= new Students();
        ashu.collegeId="np001";
        ashu.name="Ashimesh";
        ashu.age= 19;
        ashu.study();
        
        System.out.println(ashu.collegeId);
        System.out.println(ashu.name);
        System.out.println(ashu.age);
        
        Students s2= new Students();
        s2.collegeId="np002";
        s2.name="Magar";
        s2.age=20;
        
        System.out.println(s2.collegeId);
        System.out.println(s2.name);
        System.out.println(s2.age);
        
        Car lambo =new Car();
        lambo.colour="Black";
        lambo.model="SVJ";
        lambo.price=150000000;
        lambo.brand="lambo";
        lambo.drive();
        
        System.out.println(lambo.colour);
        System.out.println(lambo.model);
        System.out.println(lambo.price);
        System.out.println(lambo.brand);
        
        
        
    
        
        
    }
}