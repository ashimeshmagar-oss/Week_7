package WEEK_7.Workshop_7;


/**
 * Write a description of class mainmethod here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class mainmethod
{
    public static void main(String[] args)
    {
        Book b1=new Book();
        b1.title="Seek inspiration";
        b1.author="Ashimesh";
        b1.price=150;
        
        Book b2=new Book();
        b2.title="Fire";
        b2.author="magar";
        b2.price=245;
         
        System.out.println(b1.title);
        System.out.println(b1.author);
        System.out.println(b1.price);
        System.out.println(b2.title);
        System.out.println(b2.author);
        System.out.println(b2.price);
        
        // Rectangle length Q2
        
        Rectangle r1= new Rectangle();
        r1.length=5;
        r1.breadth=10;
        r1.area();
        
        Rectangle r2= new Rectangle();
        r2.length=10;
        r2.breadth=15;
        r2.area();
        
        System.out.println(r1.length);
        System.out.println(r1.breadth);
        System.out.println(r2.length);
        System.out.println(r2.breadth);
        
        // Employee Q3
        
        Employee E1=new Employee();
        E1.id= 01;
        E1. name="Prajwal";
        E1.salary=21000;
        E1.details();
        
        System.out.println();
        
        Employee E2=new Employee();
        E2.id=02;
        E2.name="Bardan";
        E2.salary=20000;
        E2.details();
        System.out.println();
        
        Employee E3=new Employee();
        E3.id=03;
        E3.name="Aabash";
        E3.salary=18000;
        E3.details();
        
        System.out.println();
        
        if(E1.salary> E2.salary && E1.salary > E3.salary)
        {
            System.out.println("Details of the employee with highest salary");
            E1.details();
        } 
        else if(E2.salary> E1.salary && E2.salary > E3.salary)
        {
            System.out.println("Details of the employee with highest salary");
            E2.details();
        }
        else if (E3.salary> E2.salary && E3.salary > E1.salary)
        {
            System.out.println("Details of the employee with highest salary");
            E3.details();
        }
        
        // Laptop Q4
         
        Laptop l1 = new Laptop( "Lenovo",8 ,950000 );
        Laptop l2 = new Laptop("Dell",16,150000);
        Laptop l3 = new Laptop("Mac",16,250000);
        
        l1.details();
        l2.details();
        l3.details();
        
        System.out.println();
        
        // MOBILE Q5
        
        Mobile m1 = new Mobile("Apple",150000);
        Mobile m2= new Mobile("Samsung",650000);
        Mobile m3= new Mobile("Nokia",2599);
        
        m1.isAffordable();
        m2.isAffordable();
        m3.isAffordable();
        
        
        System.out.println();
        
        // Result Q6
        
        Result R1 = new Result(75,85,95);
        Result R2 = new Result (85,65,85);
        
        R1.totalmarks();
        R1.totalpercentage();
        System.out.println();
        
        R2.totalmarks();
        R2.totalpercentage();
        System.out.println();
        

        System.out.println();
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        }  
    }
