package SamplePrograms.practice;

public class mainmain {
    public static void main(String[] args)
    {
        C c = new C();
        c.firstMethod();
        c.secondMethod();
        c.thirdMethod();
    }
}

abstract class A
{
    protected abstract void firstMethod();
    public void secondMethod()
    {
        System.out.println("SECOND");
        firstMethod();
    }
}

abstract class B extends A
{

    @Override
   protected void firstMethod()
    {
        System.out.println("FIRST");
        thirdMethod();
    }
    protected abstract void thirdMethod();
}


class C extends B
{
    @Override
   protected void thirdMethod()
    {
        System.out.println("THIRD");
    }
}


