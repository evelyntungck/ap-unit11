public class Date {
    private int year;
    private int month;
    private int day;
    
    public Date () {
        this.year = 2008;
        this.month = 12;
        this.day = 19;
    }
    
    public Date (int year, int month, int day) {
        this.year = year;
        this.month = month;
        this.day = day;
    }
    
    public void printDate (Date date) {
        System.out.println ("DOB: " + year + " " + month + " " + day);
    }
    
    public static void main (String [] args) {
        Date birthday = new Date (2008, 12, 19);
        birthday.printDate (birthday);
    }
}