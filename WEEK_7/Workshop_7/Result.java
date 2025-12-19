package WEEK_7.Workshop_7;


/**
 * Write a description of class Result here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Result
{ 
    int Subject1;
    int Subject2;
    int Subject3;
    
    public Result(int Subject1, int Subject2, int Subject3)
    {
        this.Subject1= Subject1;
        this.Subject2= Subject2;
        this.Subject3= Subject3;
    }
     void totalmarks()
     {
         System.out.println("total marks: ");
         System.out.println(Subject1+Subject2+Subject3);
         
     }
     void totalpercentage()
     {
         System.out.println("total percentage: ");
         System.out.println((Subject1+Subject2+Subject3)/3);
     }
    
}