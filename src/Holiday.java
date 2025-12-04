public class Holiday {
    private String name;
    private  int day;
    private String month;


    Holiday(String name,int day,String month)
    {
        this.name=name;
        this.day=day;
        this.month=month;
    }
Holiday()
{

}
    public boolean inSameMonth(Holiday m,Holiday g)
    {
        return m.month.equals(g.month);
    }

    public double avgDate(Holiday[] m)
    {
        double sum=0;
        for (int i = 0; i < m.length; i++) {
            sum+=m[i].day;
        }
        return (sum/m.length);
    }

    public static void main(String[] args) {
        Holiday holy=new Holiday();
        Holiday independencyDay=new Holiday("safari",4,"july");
        Holiday independencyDay2=new Holiday("Alex",10,"may");
        Holiday independencyDay3=new Holiday("Alex",10,"may");

        System.out.println(holy.inSameMonth((independencyDay3),independencyDay2));
        System.out.println(holy.inSameMonth((independencyDay),independencyDay2));

        Holiday[]array={independencyDay3,independencyDay,independencyDay2};
        System.out.println(holy.avgDate(array));

    }
}
