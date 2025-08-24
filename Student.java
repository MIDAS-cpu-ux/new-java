public class Student
{
    private String name;
    private int age;

    // Phương thức public để truy cập

    public String getname()
    {
        return name;
    }
    public void setName(String n)
    {
        name = n;
    }
    public int getAge()
    {
        return age;
    }
    public void setAge(int a)
    {
        if (a >= 0)
        {
            age = a;
        }
    }
}