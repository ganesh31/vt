package com.google.appinventor.components.runtime;

import android.R;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.net.Uri;
import android.provider.Contacts;
import android.text.TextUtils;
import android.text.util.Rfc822Token;
import android.view.View;
import android.widget.ResourceCursorAdapter;
import android.widget.TextView;
import com.google.appinventor.components.runtime.util.HoneycombMR1Util;
import com.google.appinventor.components.runtime.util.SdkLevel;
import com.google.firebase.messaging.Constants;

/* loaded from: classes.dex */
public class EmailAddressAdapter extends ResourceCursorAdapter {
    public static final int PRE_HONEYCOMB_DATA_INDEX = 2;
    public static final int PRE_HONEYCOMB_NAME_INDEX = 1;
    private static final String a = "EmailAddressAdapter";

    /* renamed from: a, reason: collision with other field name */
    private static final boolean f340a = false;
    private static String b;

    /* renamed from: a, reason: collision with other field name */
    private ContentResolver f343a;

    /* renamed from: a, reason: collision with other field name */
    private Context f344a;

    /* renamed from: a, reason: collision with other field name */
    private static final String[] f341a = {"_id", "name", Constants.ScionAnalytics.MessageType.DATA_MESSAGE};

    /* renamed from: b, reason: collision with other field name */
    private static final String[] f342b = HoneycombMR1Util.getEmailAdapterProjection();

    public EmailAddressAdapter(Context context) {
        super(context, R.layout.simple_dropdown_item_1line, null);
        this.f343a = context.getContentResolver();
        this.f344a = context;
        if (SdkLevel.getLevel() >= 12) {
            b = HoneycombMR1Util.getTimesContacted() + " DESC, " + HoneycombMR1Util.getDisplayName();
            return;
        }
        b = "times_contacted DESC, name";
    }

    @Override // android.widget.CursorAdapter
    public final String convertToString(Cursor cursor) {
        String string;
        String string2;
        int columnIndex = cursor.getColumnIndex(HoneycombMR1Util.getDisplayName());
        int columnIndex2 = cursor.getColumnIndex(HoneycombMR1Util.getEmailAddress());
        if (SdkLevel.getLevel() >= 12) {
            string = cursor.getString(columnIndex);
            string2 = cursor.getString(columnIndex2);
        } else {
            string = cursor.getString(1);
            string2 = cursor.getString(2);
        }
        return new Rfc822Token(string, string2, null).toString();
    }

    private final String a(Cursor cursor) {
        String string;
        String string2;
        int columnIndex = cursor.getColumnIndex(HoneycombMR1Util.getDisplayName());
        int columnIndex2 = cursor.getColumnIndex(HoneycombMR1Util.getEmailAddress());
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        if (SdkLevel.getLevel() >= 12) {
            string = cursor.getString(columnIndex);
            string2 = cursor.getString(columnIndex2);
        } else {
            string = cursor.getString(1);
            string2 = cursor.getString(2);
        }
        if (TextUtils.isEmpty(string)) {
            z = false;
        } else {
            sb.append(string);
        }
        if (z) {
            sb.append(" <");
        }
        sb.append(string2);
        if (z) {
            sb.append(">");
        }
        return sb.toString();
    }

    @Override // android.widget.CursorAdapter
    public final void bindView(View view, Context context, Cursor cursor) {
        ((TextView) view).setText(a(cursor));
    }

    @Override // android.widget.CursorAdapter
    public Cursor runQueryOnBackgroundThread(CharSequence charSequence) {
        Uri dataContentUri;
        StringBuilder sb = new StringBuilder();
        if (charSequence != null) {
            String strSqlEscapeString = DatabaseUtils.sqlEscapeString(charSequence.toString() + '%');
            if (SdkLevel.getLevel() >= 12) {
                dataContentUri = HoneycombMR1Util.getDataContentUri();
                sb.append("(" + HoneycombMR1Util.getDataMimeType() + "='" + HoneycombMR1Util.getEmailType() + "')");
                sb.append(" AND ");
                sb.append("(display_name LIKE ");
                sb.append(strSqlEscapeString);
                sb.append(")");
            } else {
                dataContentUri = Contacts.ContactMethods.CONTENT_EMAIL_URI;
                sb.append("(name LIKE ");
                sb.append(strSqlEscapeString);
                sb.append(") OR (display_name LIKE ");
                sb.append(strSqlEscapeString);
                sb.append(")");
            }
        } else {
            dataContentUri = null;
        }
        Uri uri = dataContentUri;
        String string = sb.toString();
        if (SdkLevel.getLevel() >= 12) {
            return this.f343a.query(uri, f342b, string, null, b);
        }
        return this.f343a.query(uri, f341a, string, null, b);
    }
}
