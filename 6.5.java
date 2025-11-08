import java.util.*;
import java.text.*;

public class DatePart {

    private Date fromDate = null;
    private SimpleDateFormat formatter = null;

    public DatePart(Date anyDate) {
        fromDate = anyDate;
        formatter = new SimpleDateFormat("EEE MMM dd hh:mm:ss yyyy", Locale.getDefault());
    }
    // DatePart constructor

    // возвращает день
    public int getDay() {
        formatter.applyPattern("d");
        return Integer.parseInt(formatter.format(fromDate));
    }
    // getDay()

    // возвращает месяц
    public int getMonth() {
        formatter.applyPattern("M");
        return Integer.parseInt(formatter.format(fromDate));
    }
    // getMonth()

    // возвращает год
    public int getYear() {
        formatter.applyPattern("y");
        return Integer.parseInt(formatter.format(fromDate));
    }
    // getYear()

    // возвращает час
    public int getHour() {
        formatter.applyPattern("H");
        return Integer.parseInt(formatter.format(fromDate));
    }
    // getHour()

    // возвращает минуты
    public int getMinute() {
        formatter.applyPattern("m");
        return Integer.parseInt(formatter.format(fromDate));
    }
    // getMinute()
} // DatePart class