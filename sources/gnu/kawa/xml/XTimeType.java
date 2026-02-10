package gnu.kawa.xml;

import com.onesignal.influence.OSInfluenceConstants;
import gnu.bytecode.ClassType;
import gnu.math.DateTime;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* loaded from: classes.dex */
public class XTimeType extends XDataType {
    private static TimeZone fixedTimeZone;
    static ClassType typeDateTime = ClassType.make("gnu.math.DateTime");
    public static final XTimeType dateTimeType = new XTimeType("dateTime", 20);
    public static final XTimeType dateType = new XTimeType("date", 21);
    public static final XTimeType timeType = new XTimeType(OSInfluenceConstants.TIME, 22);
    public static final XTimeType gYearMonthType = new XTimeType("gYearMonth", 23);
    public static final XTimeType gYearType = new XTimeType("gYear", 24);
    public static final XTimeType gMonthType = new XTimeType("gMonth", 27);
    public static final XTimeType gMonthDayType = new XTimeType("gMonthDay", 25);
    public static final XTimeType gDayType = new XTimeType("gDay", 26);

    static int components(int i) {
        switch (i) {
            case 20:
                return 126;
            case 21:
                return 14;
            case 22:
                return 112;
            case 23:
                return 6;
            case 24:
                return 2;
            case 25:
                return 12;
            case 26:
                return 8;
            case 27:
                return 4;
            case 28:
                return 126;
            case 29:
                return 6;
            case 30:
                return 120;
            default:
                return 0;
        }
    }

    XTimeType(String str, int i) {
        super(str, typeDateTime, i);
    }

    public DateTime now() {
        return new DateTime(components(this.typeCode) | 128, (GregorianCalendar) Calendar.getInstance(fixedTimeZone()));
    }

    private static synchronized TimeZone fixedTimeZone() {
        if (fixedTimeZone == null) {
            fixedTimeZone = DateTime.minutesToTimeZone(TimeZone.getDefault().getRawOffset() / 60000);
        }
        return fixedTimeZone;
    }

    public static DateTime parseDateTime(String str, int i) {
        DateTime dateTime = DateTime.parse(str, i);
        if (dateTime.isZoneUnspecified()) {
            dateTime.setTimeZone(fixedTimeZone());
        }
        return dateTime;
    }

    @Override // gnu.kawa.xml.XDataType
    public Object valueOf(String str) {
        return parseDateTime(str, components(this.typeCode));
    }

    @Override // gnu.kawa.xml.XDataType, gnu.bytecode.Type
    public boolean isInstance(Object obj) {
        return (obj instanceof DateTime) && components(this.typeCode) == ((DateTime) obj).components();
    }
}
