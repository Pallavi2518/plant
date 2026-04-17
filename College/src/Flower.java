class plantA
{
    void lotus()
    {
        System.out.println("Plant Lotus");
    }
}

class plantB extends plantA
{
    void jasmine()
    {
        System.out.println("Plant jasmine");
    }
}
class plantC extends plantB
{
    void rose()
    {
        System.out.println("Plant Rose");
    }
}
public class Flower
{
    public static void main(String args[])
    {
        plantC f1=new plantC();
        f1.lotus();
        f1.jasmine();
        f1.rose();
    }
}


