package com.google.appinventor.components.runtime;

import android.app.TimePickerDialog;
import android.os.Handler;
import android.text.format.DateFormat;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.runtime.util.Dates;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import java.util.Calendar;

@DesignerComponent(category = ComponentCategory.USERINTERFACE, description = "<p>A button that, when clicked on, launches  a popup dialog to allow the user to select a time.</p>", version = 4)
@SimpleObject
/* loaded from: classes.dex */
public class TimePicker extends ButtonBase {
    private int a;

    /* renamed from: a, reason: collision with other field name */
    private TimePickerDialog.OnTimeSetListener f1663a;

    /* renamed from: a, reason: collision with other field name */
    private TimePickerDialog f1664a;

    /* renamed from: a, reason: collision with other field name */
    private Handler f1665a;

    /* renamed from: a, reason: collision with other field name */
    private Form f1666a;

    /* renamed from: a, reason: collision with other field name */
    private Calendar f1667a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f1668a;
    private int b;

    public TimePicker(ComponentContainer componentContainer) {
        super(componentContainer);
        this.a = 0;
        this.b = 0;
        this.f1668a = false;
        this.f1663a = new TimePickerDialog.OnTimeSetListener() { // from class: com.google.appinventor.components.runtime.TimePicker.1
            @Override // android.app.TimePickerDialog.OnTimeSetListener
            public void onTimeSet(android.widget.TimePicker timePicker, int i, int i2) {
                if (timePicker.isShown()) {
                    TimePicker.this.a = i;
                    TimePicker.this.b = i2;
                    TimePicker timePicker2 = TimePicker.this;
                    timePicker2.f1667a = Dates.TimeInstant(timePicker2.a, TimePicker.this.b);
                    TimePicker.this.f1665a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.TimePicker.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            TimePicker.this.AfterTimeSet();
                        }
                    });
                }
            }
        };
        this.f1666a = componentContainer.$form();
        Calendar calendar = Calendar.getInstance();
        this.a = calendar.get(11);
        this.b = calendar.get(12);
        this.f1664a = new TimePickerDialog(this.container.$context(), this.f1663a, this.a, this.b, DateFormat.is24HourFormat(this.container.$context()));
        this.f1667a = Dates.TimeInstant(this.a, this.b);
        this.f1665a = new Handler();
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "The hour of the last time set using the time picker. The hour is in a 24 hour format. If the last time set was 11:53 pm, this property will return 23.")
    public int Hour() {
        return this.a;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "The minute of the last time set using the time picker")
    public int Minute() {
        return this.b;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "The instant of the last time set using the time picker")
    public Calendar Instant() {
        return this.f1667a;
    }

    @SimpleFunction(description = "Set the time to be shown in the Time Picker popup. Current time is shown by default.")
    public void SetTimeToDisplay(int i, int i2) {
        if (i < 0 || i > 23) {
            this.f1666a.dispatchErrorOccurredEvent(this, "SetTimeToDisplay", ErrorMessages.ERROR_ILLEGAL_HOUR, new Object[0]);
            return;
        }
        if (i2 < 0 || i2 > 59) {
            this.f1666a.dispatchErrorOccurredEvent(this, "SetTimeToDisplay", ErrorMessages.ERROR_ILLEGAL_MINUTE, new Object[0]);
            return;
        }
        this.f1664a.updateTime(i, i2);
        this.f1667a = Dates.TimeInstant(i, i2);
        this.f1668a = true;
    }

    @SimpleFunction(description = "Set the time from the instant to be shown in the Time Picker dialog. Current time is shown by default.")
    public void SetTimeToDisplayFromInstant(Calendar calendar) {
        int iHour = Dates.Hour(calendar);
        int iMinute = Dates.Minute(calendar);
        this.f1664a.updateTime(iHour, iMinute);
        Dates.TimeInstant(iHour, iMinute);
        this.f1668a = true;
    }

    @SimpleFunction(description = "Launches the TimePicker dialog.")
    public void LaunchPicker() {
        click();
    }

    @Override // com.google.appinventor.components.runtime.ButtonBase
    public void click() {
        if (!this.f1668a) {
            Calendar calendar = Calendar.getInstance();
            this.f1664a.updateTime(calendar.get(11), calendar.get(12));
            this.f1667a = Dates.TimeInstant(this.a, this.b);
        } else {
            this.f1668a = false;
        }
        this.f1664a.show();
    }

    @SimpleEvent(description = "This event is run when a user has set the time in the popup dialog.")
    public void AfterTimeSet() {
        EventDispatcher.dispatchEvent(this, "AfterTimeSet", new Object[0]);
    }
}
