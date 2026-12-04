import java.util.*;

public class TempConvProgram {
static Scanner s=new Scanner(System.in);
  public static void main(String[] args){
    int x=0;
      while(x!=4){
    System.out.println("1 c to f");
        System.out.println("2 f to c");
    System.out.println("3 c to k");
      System.out.println("4 exit");
        System.out.println("choose");
    x=s.nextInt();
    if(x==1){
      System.out.println("enter t");
       double t=s.nextDouble();
      if(t<0){System.out.println("wrong");}
      double r=CtoF(t);
        System.out.println("result is "+r);
    }
    else if(x==2){
        System.out.println("enter t");
      double t=s.nextDouble();
      double r=FtoC(t);
      System.out.println("result is "+r);
    }
      else if(x==3){
      System.out.println("enter t");
        double t=s.nextDouble();
        if(t<0){System.out.println("wrong");}
      double r=CtoK(t);
       System.out.println("result is "+r);
      }
    else if(x==4){
      System.out.println("bye");
    }
    else{
        System.out.println("???");
    }
      }
  }
  public static double CtoF(double a){
      return a*9/5+32;
  }
   public static double FtoC(double a){ return (a-32)*5/9; }
  public static double CtoK(double a){
    double b = a+273.15;
      return b;}
}
