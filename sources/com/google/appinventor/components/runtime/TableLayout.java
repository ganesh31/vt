package com.google.appinventor.components.runtime;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import com.google.appinventor.components.annotations.SimpleObject;

@SimpleObject
/* loaded from: classes.dex */
public class TableLayout implements Layout {
    private int a;

    /* renamed from: a, reason: collision with other field name */
    private final Handler f1605a = new Handler();

    /* renamed from: a, reason: collision with other field name */
    private final android.widget.TableLayout f1606a;
    private int b;

    TableLayout(Context context, int i, int i2) {
        this.f1606a = new android.widget.TableLayout(context);
        this.a = i;
        this.b = i2;
        for (int i3 = 0; i3 < i2; i3++) {
            TableRow tableRow = new TableRow(context);
            for (int i4 = 0; i4 < i; i4++) {
                tableRow.addView(a(), i4, m205a());
            }
            this.f1606a.addView(tableRow, i3, new TableLayout.LayoutParams());
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    int m206a() {
        return this.a;
    }

    void a(int i) {
        int i2 = this.a;
        int i3 = 0;
        if (i <= i2) {
            if (i < i2) {
                while (i3 < this.b) {
                    ((TableRow) this.f1606a.getChildAt(i3)).removeViews(i, this.a - i);
                    i3++;
                }
                this.a = i;
                return;
            }
            return;
        }
        this.f1606a.getContext();
        while (i3 < this.b) {
            TableRow tableRow = (TableRow) this.f1606a.getChildAt(i3);
            for (int i4 = this.a; i4 < i; i4++) {
                tableRow.addView(a(), i4, m205a());
            }
            i3++;
        }
        this.a = i;
    }

    /* renamed from: b, reason: collision with other method in class */
    int m207b() {
        return this.b;
    }

    void b(int i) {
        int i2 = this.b;
        if (i <= i2) {
            if (i < i2) {
                this.f1606a.removeViews(i, i2 - i);
                this.b = i;
                return;
            }
            return;
        }
        Context context = this.f1606a.getContext();
        for (int i3 = this.b; i3 < i; i3++) {
            TableRow tableRow = new TableRow(context);
            for (int i4 = 0; i4 < this.a; i4++) {
                tableRow.addView(a(), i4, m205a());
            }
            this.f1606a.addView(tableRow, i3, new TableLayout.LayoutParams());
        }
        this.b = i;
    }

    @Override // com.google.appinventor.components.runtime.Layout
    public ViewGroup getLayoutManager() {
        return this.f1606a;
    }

    @Override // com.google.appinventor.components.runtime.Layout
    public void add(AndroidViewComponent androidViewComponent) {
        androidViewComponent.getView().setLayoutParams(b());
        a(androidViewComponent);
    }

    private void a(final AndroidViewComponent androidViewComponent) {
        this.f1605a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.TableLayout.1
            @Override // java.lang.Runnable
            public void run() {
                TableLayout.this.b(androidViewComponent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(AndroidViewComponent androidViewComponent) {
        int iRow = androidViewComponent.Row();
        int iColumn = androidViewComponent.Column();
        if (iRow == -1 || iColumn == -1) {
            a(androidViewComponent);
            return;
        }
        if (iRow >= 0 && iRow < this.b) {
            if (iColumn >= 0 && iColumn < this.a) {
                TableRow tableRow = (TableRow) this.f1606a.getChildAt(iRow);
                tableRow.removeViewAt(iColumn);
                View view = androidViewComponent.getView();
                tableRow.addView(view, iColumn, view.getLayoutParams());
                return;
            }
            Log.e("TableLayout", "Child has illegal Column property: " + androidViewComponent);
            return;
        }
        Log.e("TableLayout", "Child has illegal Row property: " + androidViewComponent);
    }

    private View a() {
        return new TextView(this.f1606a.getContext());
    }

    /* renamed from: a, reason: collision with other method in class */
    private static TableRow.LayoutParams m205a() {
        return new TableRow.LayoutParams(0, 0);
    }

    private static TableRow.LayoutParams b() {
        return new TableRow.LayoutParams();
    }
}
