
public class Date {
    private int month;
    private int date;
    private int year;

    public Date(){
        this.month = 1;
        this.date = 1;
        this.year = 2000;
    }
    public Date(int date,int month, int year){
        this();
        if(est_valid(date, month, year)){
            this.date = date;
            this.month=month;
            this.year = year;
        }
    }
    public boolean est_valid(int d, int m, int y){
        if(y<0 || m<1 || m>12 || d<1 || d > 31)   return false;
        int[] daymonth = {31,28,31,30,31,30,31,31,30,31,30,31};
        return d <= daymonth[m-1];
    }

    public Date(Date d){
        this.month=d.month;
        this.date = d.date;
        this.year = d.year;
    }

    public int compareTo(Date d){
        if(this.year > d.year)  return 1;
        if(this.year < d.year)  return -1;
        if(this.month > d.month)    return 1;
        if(this.month < d.month)    return -1;
        if(this.date > d.date)  return 1;
        if(this.date < d.date)  return -1;
        return 0;
    }
    public boolean same_year(Date d){
        return this.year == d.year;
    }
@Override
    public String toString(){
        return this.date+"/"+this.month+"/"+this.year;
    }
    public static void main(String[] args) {
        Date d =new Date(1,2,2015);
        Date d1 = new Date(21, 4, 2025);
        System.out.println(d.date+"/"+d.month+"/"+d.year);
        System.out.println(d1.date+"/"+d1.month+"/"+d1.year);
        System.out.println(d.compareTo(d1));
        Date d3 = d1;
        System.out.println(d3.date+"/"+d3.month);
    }
}
