class Bank
{
    int getInterest(){
        return 5;
    }
}
public class SBI  extends Bank{
    int getInterest(){
        return 7;
    }
    public static void main(String args[])
    {
        Bank b = new SBI();

        System.out.println("Interest Rate = "+b.getInterest());
        b.getInterest();
    }

    
}
