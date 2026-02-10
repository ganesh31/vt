package com.google.appinventor.components.runtime;

import android.app.DatePickerDialog;
import android.os.Handler;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.runtime.util.Dates;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import java.text.DateFormatSymbols;
import java.util.Calendar;
import java.util.GregorianCalendar;

@DesignerComponent(category = ComponentCategory.USERINTERFACE, description = "<p>A button that, when clicked on, launches a popup dialog to allow the user to select a date.</p>", iconName = "images/datePicker.png", version = 4)
@SimpleObject
/* loaded from: classes.dex */
public class DatePicker extends ButtonBase {
    private int a;

    /* renamed from: a, reason: collision with other field name */
    private DatePickerDialog.OnDateSetListener f329a;

    /* renamed from: a, reason: collision with other field name */
    private DatePickerDialog f330a;

    /* renamed from: a, reason: collision with other field name */
    private Handler f331a;

    /* renamed from: a, reason: collision with other field name */
    private Form f332a;

    /* renamed from: a, reason: collision with other field name */
    private Calendar f333a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f334a;

    /* renamed from: a, reason: collision with other field name */
    private String[] f335a;
    private int b;
    private int c;
    private int d;

    public DatePicker(ComponentContainer componentContainer) {
        super(componentContainer);
        this.f335a = new DateFormatSymbols().getMonths();
        this.f334a = false;
        this.f329a = new DatePickerDialog.OnDateSetListener() { // from class: com.google.appinventor.components.runtime.DatePicker.1
            @Override // android.app.DatePickerDialog.OnDateSetListener
            public void onDateSet(android.widget.DatePicker datePicker, int i, int i2, int i3) {
                if (datePicker.isShown()) {
                    DatePicker.this.a = i;
                    DatePicker.this.c = i2;
                    DatePicker datePicker2 = DatePicker.this;
                    datePicker2.b = datePicker2.c + 1;
                    DatePicker.this.d = i3;
                    DatePicker.this.f330a.updateDate(DatePicker.this.a, DatePicker.this.c, DatePicker.this.d);
                    DatePicker datePicker3 = DatePicker.this;
                    datePicker3.f333a = Dates.DateInstant(datePicker3.a, DatePicker.this.b, DatePicker.this.d);
                    DatePicker.this.f331a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.DatePicker.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            DatePicker.this.AfterDateSet();
                        }
                    });
                }
            }
        };
        this.f332a = componentContainer.$form();
        Calendar calendar = Calendar.getInstance();
        this.a = calendar.get(1);
        int i = calendar.get(2);
        this.c = i;
        this.b = i + 1;
        int i2 = calendar.get(5);
        this.d = i2;
        this.f333a = Dates.DateInstant(this.a, this.b, i2);
        this.f330a = new DatePickerDialog(this.container.$context(), this.f329a, this.a, this.c, this.d);
        this.f331a = new Handler();
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "the Year that was last picked using the DatePicker")
    public int Year() {
        return this.a;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "the number of the Month that was last picked using the DatePicker. Note that months start in 1 = January, 12 = December.")
    public int Month() {
        return this.b;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Returns the name of the Month that was last picked using the DatePicker, in textual format.")
    public String MonthInText() {
        return this.f335a[this.c];
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "the Day of the month that was last picked using the DatePicker.")
    public int Day() {
        return this.d;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "the instant of the date that was last picked using the DatePicker.")
    public Calendar Instant() {
        return this.f333a;
    }

    @SimpleFunction(description = "Allows the user to set the date to be displayed when the date picker opens.\nValid values for the month field are 1-12 and 1-31 for the day field.\n")
    public void SetDateToDisplay(int i, int i2, int i3) {
        int i4 = i2 - 1;
        try {
            GregorianCalendar gregorianCalendar = new GregorianCalendar(i, i4, i3);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.getTime();
        } catch (IllegalArgumentException unused) {
            this.f332a.dispatchErrorOccurredEvent(this, "SetDateToDisplay", ErrorMessages.ERROR_ILLEGAL_DATE, new Object[0]);
        }
        this.f330a.updateDate(i, i4, i3);
        this.f333a = Dates.DateInstant(i, i2, i3);
        this.f334a = true;
    }

    @SimpleFunction(description = "Allows the user to set the date from the instant to be displayed when the date picker opens.")
    public void SetDateToDisplayFromInstant(Calendar calendar) {
        int iYear = Dates.Year(calendar);
        int iMonth = Dates.Month(calendar);
        int iDay = Dates.Day(calendar);
        this.f330a.updateDate(iYear, iMonth, iDay);
        Dates.DateInstant(iYear, iMonth, iDay);
        this.f334a = true;
    }

    @SimpleFunction(description = "Launches the DatePicker dialog.")
    public void LaunchPicker() {
        click();
    }

    @Override // com.google.appinventor.components.runtime.ButtonBase
    public void click() {
        if (!this.f334a) {
            Calendar calendar = Calendar.getInstance();
            int i = calendar.get(1);
            int i2 = calendar.get(2);
            int i3 = calendar.get(5);
            this.f330a.updateDate(i, i2, i3);
            this.f333a = Dates.DateInstant(i, i2 + 1, i3);
        } else {
            this.f334a = false;
        }
        this.f330a.show();
    }

    @SimpleEvent(description = "Event that runs after the user chooses a Date in the dialog")
    public void AfterDateSet() {
        EventDispatcher.dispatchEvent(this, "AfterDateSet", new Object[0]);
    }
}
