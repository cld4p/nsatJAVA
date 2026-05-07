
public class Date {

    int day;
    int month;
    int year;

    public Date() {
        this.day = 1;
        this.month = 1;
        this.year = 2026;
    }

    public Date(int day, int month, int year) {

        if(day > 31 || day < 1) {
            throw new IllegalArgumentException("Invalid Day Value");
        }
        if(month > 12 || month < 1) {
            throw new IllegalArgumentException("Invalid Month Value");
        }

        if(String.valueOf(year).length() != 4) {
            throw new IllegalArgumentException("Invalid Year Value");
        }

        this.day = day;
        this.month = month;
        this.year = year;
    }

    public Date(String date) {
        if(date.length() > 10) {
            throw new IllegalArgumentException("Invalid Date Value, Format: dd-mm-yyyy");
        }

        String[] dData = date.split("-");

        if(dData[0].length() > 2 || dData[1].length() > 2 || dData[2].length() > 4 ) {
            throw new IllegalArgumentException("Invalid Date Value, Format: dd-mm-yyyy");
        }

        int day = Integer.parseInt(dData[0]);
        int month = Integer.parseInt(dData[1]);
        int year = Integer.parseInt(dData[2]);

        if(day > 31 || day < 1) {
            throw new IllegalArgumentException("Invalid Day Value");
        }
        if(month > 12 || month < 1) {
            throw new IllegalArgumentException("Invalid Month Value");
        }

        this.day = day;
        this.month = month;
        this.year = year;
    }

    public boolean isDateSame(Date d1) {
        return d1.day == this.day && d1.month == this.month && d1.year == this.year;
    }

    public String showDate() {
        return this.day + "-" + this.month + "-" + this.year;
    }


}
