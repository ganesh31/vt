package com.google.appinventor.components.runtime.util;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Filter;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.appinventor.components.runtime.Component;
import com.google.appinventor.components.runtime.ComponentContainer;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class ListViewArrayAdapterTwoTextLinear {
    private static ComponentContainer a;

    /* renamed from: a, reason: collision with other field name */
    private int f1931a;

    /* renamed from: a, reason: collision with other field name */
    private ArrayAdapter<YailDictionary> f1932a;

    /* renamed from: a, reason: collision with other field name */
    private final Filter f1933a;

    /* renamed from: a, reason: collision with other field name */
    private List<YailDictionary> f1934a;
    private int b;

    /* renamed from: b, reason: collision with other field name */
    private List<YailDictionary> f1935b;
    private int c;
    private int d;

    public ListViewArrayAdapterTwoTextLinear(int i, int i2, int i3, int i4, ComponentContainer componentContainer, List<YailDictionary> list) {
        this.f1931a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        a = componentContainer;
        this.f1934a = list;
        this.f1935b = list;
        this.f1933a = new Filter() { // from class: com.google.appinventor.components.runtime.util.ListViewArrayAdapterTwoTextLinear.1
            @Override // android.widget.Filter
            protected Filter.FilterResults performFiltering(CharSequence charSequence) {
                String lowerCase = charSequence.toString().toLowerCase();
                Filter.FilterResults filterResults = new Filter.FilterResults();
                if (lowerCase == null || lowerCase.length() == 0) {
                    filterResults.count = ListViewArrayAdapterTwoTextLinear.this.f1934a.size();
                    filterResults.values = ListViewArrayAdapterTwoTextLinear.this.f1934a;
                } else {
                    ListViewArrayAdapterTwoTextLinear.this.f1935b.clear();
                    for (YailDictionary yailDictionary : ListViewArrayAdapterTwoTextLinear.this.f1934a) {
                        if (yailDictionary.get(Component.LISTVIEW_KEY_MAIN_TEXT).toString().concat(ElementsUtil.toStringEmptyIfNull(yailDictionary.get(Component.LISTVIEW_KEY_DESCRIPTION))).contains(charSequence)) {
                            ListViewArrayAdapterTwoTextLinear.this.f1935b.add(yailDictionary);
                        }
                    }
                    filterResults.count = ListViewArrayAdapterTwoTextLinear.this.f1935b.size();
                    filterResults.values = ListViewArrayAdapterTwoTextLinear.this.f1935b;
                }
                return filterResults;
            }

            @Override // android.widget.Filter
            protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
                ListViewArrayAdapterTwoTextLinear.this.f1935b = (List) filterResults.values;
                ListViewArrayAdapterTwoTextLinear.this.f1932a.clear();
                Iterator it = ListViewArrayAdapterTwoTextLinear.this.f1935b.iterator();
                while (it.hasNext()) {
                    ListViewArrayAdapterTwoTextLinear.this.f1932a.add((YailDictionary) it.next());
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View a() {
        LinearLayout linearLayout = new LinearLayout(a.$context());
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setId(1);
        linearLayout.setOrientation(0);
        linearLayout.setPadding(15, 15, 15, 15);
        TextView textView = new TextView(a.$context());
        textView.setPadding(10, 10, 10, 10);
        textView.setGravity(3);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 1.0f));
        textView.setId(2);
        TextView textView2 = new TextView(a.$context());
        textView2.setPadding(10, 10, 10, 10);
        textView2.setGravity(5);
        textView2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 1.0f));
        textView2.setId(3);
        linearLayout.addView(textView);
        linearLayout.addView(textView2);
        return linearLayout;
    }

    public ArrayAdapter<YailDictionary> createAdapter() {
        ArrayAdapter<YailDictionary> arrayAdapter = new ArrayAdapter<YailDictionary>(a.$context(), 0, this.f1934a) { // from class: com.google.appinventor.components.runtime.util.ListViewArrayAdapterTwoTextLinear.2
            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i, View view, ViewGroup viewGroup) {
                View viewA = ListViewArrayAdapterTwoTextLinear.this.a();
                TextView textView = (TextView) viewA.findViewById(2);
                TextView textView2 = (TextView) viewA.findViewById(3);
                YailDictionary yailDictionary = (YailDictionary) ListViewArrayAdapterTwoTextLinear.this.f1935b.get(i);
                String stringEmptyIfNull = ElementsUtil.toStringEmptyIfNull(yailDictionary.get(Component.LISTVIEW_KEY_MAIN_TEXT));
                String stringEmptyIfNull2 = ElementsUtil.toStringEmptyIfNull(yailDictionary.get(Component.LISTVIEW_KEY_DESCRIPTION));
                textView.setText(stringEmptyIfNull);
                textView2.setText(stringEmptyIfNull2);
                textView.setTextColor(ListViewArrayAdapterTwoTextLinear.this.c);
                textView2.setTextColor(ListViewArrayAdapterTwoTextLinear.this.d);
                textView.setTextSize(ListViewArrayAdapterTwoTextLinear.this.f1931a);
                textView2.setTextSize(ListViewArrayAdapterTwoTextLinear.this.b);
                return viewA;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Filterable
            public Filter getFilter() {
                return ListViewArrayAdapterTwoTextLinear.this.f1933a;
            }
        };
        this.f1932a = arrayAdapter;
        return arrayAdapter;
    }
}
