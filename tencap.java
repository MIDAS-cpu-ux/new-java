public class tencap
{
    public static void main(String[] args)
    {
        Student s = new Student();
        s.setName("Phat Chim To");
        System.out.println(s.getName());
    }
}

class Student
{
    private String name;

    public void setName(String n)
    {
        name = n;
    }
    public String getName()
    {
        return name;
    }
}