



public class Rectangle
{
   
    public static void rectpattern(int totrow,int totcolumn)
    {
        for (int i=1;i<=totrow;i++)
        {
            for (int j=1;j<=totcolumn;j++)
            {
                if(i==1 || i==totrow || j==1 || j==totcolumn)
                {
                    System.out.print("*");
                }else
                 {
                    System.out.print(" ");
                }
            }
             System.out.println();
        }
    }
    public static void invertedpyramid(int n){
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=n-i;j++)
            {
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }


    }
    public static void invertednum(int n){
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=n-i+1;j++)
            {
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public static void number(int n)
    {
        int counter=1;
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=i;j++)
            {
                System.out.print(counter);
                counter++;
            }
            System.out.println();
        }

    }
    public static void zero_one_traingle(int n)
    {
        for(int i=1;i<=n;i++)
    {
        for(int j=1;j<=i;j++)
        {
            if((i+j)%2==0)
            {
                System.out.print("1");
            }else
            System.out.print("0");
        }
        System.out.println();
    }
    }
    public static void pattern(int n)
    {
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            for(int j=1;j<=2*(n-i);j++)
            {
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=n;i>=1;i--)
        {
            for(int j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            for(int j=1;j<=2*(n-i);j++)
            {
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            System.out.println();

        }
    }
    public static void rhombus(int n)
    {
        for(int i=1;i<=n;i++)
        {
            for (int j=1;j<=(n-i);j++)
            {
                System.out.print(" ");

            }
            for(int j=1;j<=n;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
        
    }
    public static void hollowrhombus(int n)
    {
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=(n-i);j++)
            {
                System.out.print(" ");
            }
            for(int j=1;j<=n;j++)
            {
                if(i==1 ||i==n ||j==1||j==n){
                    System.out.print("*");
                
                }else{
                     System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void diamond(int n)
    {
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=(n-i);j++)
            {
                System.out.print(" ");
            }
            for(int j=1;j<=(2*i)-1;j++)
            {
               System.out.print("*");
            }
            System.out.println();
        }
        for(int i=n;i>=1;i--)
        {
            for(int j=1;j<=(n-i);j++)
            {
                System.out.print(" ");
            }
            for(int j=1;j<=(2*i)-1;j++)
            {
               System.out.print("*");
            }
              System.out.println();
        }
    }
     public static void main(String args[])
    {
        //rectpattern(10,5);
        //invertedpyramid(7);
       // invertednum(5);
      // number(6);
      //zero_one_traingle(5);
       // pattern(4);
        //rhombus(5);
       // hollowrhombus(5);
       diamond(5);
    }
}