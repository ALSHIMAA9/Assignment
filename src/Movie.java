import java.util.Arrays;

public class Movie {
    private String title;
    private String Studio;
    private String rating;

    Movie(String title,String studio,String rating)
    {
        this.title=title;
        this.Studio=studio;
        this.rating=rating;
    }
    Movie(String title,String studio)
    {
        this.title=title;
        this.Studio=studio;
        rating="PG";
    }
    public String[] getPg(Movie[]m)
    {
        String[]rating=new String[m.length];
        for (int i = 0; i < m.length; i++) {
            rating[i]=m[i].rating;
        }
        return rating;
    }

    public static void main(String[] args) {
        Movie m1=new Movie("Casino Royal1","Eon Production1","PG131");
        Movie m2=new Movie("Casino Royal2","Eon Production2","PG132");
        Movie m3=new Movie("Casino Royal3","Eon Production3","PG133");
        Movie m4=new Movie("Casino Royal4","Eon Production4","PG134");
        Movie[] array={m1,m2,m3,m4};
        String[]arr=m1.getPg(array);
        for (String s : arr) {
            System.out.println(s);
        }

    }
}
