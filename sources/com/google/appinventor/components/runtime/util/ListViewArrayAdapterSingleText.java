package com.google.appinventor.components.runtime.util;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Filter;
import android.widget.TextView;
import com.google.appinventor.components.runtime.Component;
import com.google.appinventor.components.runtime.ComponentContainer;
import java.util.List;

/* loaded from: classes.dex */
public class ListViewArrayAdapterSingleText {
    private int a;

    /* renamed from: a, reason: collision with other field name */
    private ArrayAdapter<YailDictionary> f1921a;

    /* renamed from: a, reason: collision with other field name */
    private final Filter f1922a = new Filter() { // from class: com.google.appinventor.components.runtime.util.ListViewArrayAdapterSingleText.1
        @Override // android.widget.Filter
        protected Filter.FilterResults performFiltering(CharSequence charSequence) {
            String lowerCase = charSequence.toString().toLowerCase();
            Filter.FilterResults filterResults = new Filter.FilterResults();
            if (lowerCase == null || lowerCase.length() == 0) {
                filterResults.count = ListViewArrayAdapterSingleText.this.f1925b.size();
                filterResults.values = ListViewArrayAdapterSingleText.this.f1925b;
            } else {
                for (YailDictionary yailDictionary : ListViewArrayAdapterSingleText.this.f1925b) {
                    ListViewArrayAdapterSingleText.this.f1924a.clear();
                    if (yailDictionary.get(Component.LISTVIEW_KEY_MAIN_TEXT).toString().contains(lowerCase)) {
                        ListViewArrayAdapterSingleText.this.f1924a.add(yailDictionary);
                    }
                }
                filterResults.count = ListViewArrayAdapterSingleText.this.f1924a.size();
                filterResults.values = ListViewArrayAdapterSingleText.this.f1924a;
            }
            return filterResults;
        }

        @Override // android.widget.Filter
        protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
            ListViewArrayAdapterSingleText.this.f1924a = (List) filterResults.values;
            ListViewArrayAdapterSingleText.this.f1921a.clear();
            if (ListViewArrayAdapterSingleText.this.f1924a != null) {
                for (int i = 0; i < ListViewArrayAdapterSingleText.this.f1924a.size(); i++) {
                    ListViewArrayAdapterSingleText.this.f1921a.add(ListViewArrayAdapterSingleText.this.f1924a.get(i));
                }
            }
        }
    };

    /* renamed from: a, reason: collision with other field name */
    private ComponentContainer f1923a;

    /* renamed from: a, reason: collision with other field name */
    private List<YailDictionary> f1924a;
    private int b;

    /* renamed from: b, reason: collision with other field name */
    private List<YailDictionary> f1925b;

    public ListViewArrayAdapterSingleText(int i, int i2, ComponentContainer componentContainer, List<YailDictionary> list) {
        this.a = i;
        this.b = i2;
        this.f1923a = componentContainer;
        this.f1925b = list;
        this.f1924a = list;
    }

    public ArrayAdapter<YailDictionary> createAdapter() {
        ArrayAdapter<YailDictionary> arrayAdapter = new ArrayAdapter<YailDictionary>(this.f1923a.$context(), R.layout.simple_list_item_1, this.f1925b) { // from class: com.google.appinventor.components.runtime.util.ListViewArrayAdapterSingleText.2
            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i, view, viewGroup);
                TextView textView = (TextView) view2.findViewById(R.id.text1);
                textView.setText(ElementsUtil.toStringEmptyIfNull(((YailDictionary) ListViewArrayAdapterSingleText.this.f1924a.get(i)).get(Component.LISTVIEW_KEY_MAIN_TEXT)));
                textView.setTextColor(ListViewArrayAdapterSingleText.this.b);
                textView.setTextSize(ListViewArrayAdapterSingleText.this.a);
                return view2;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Filterable
            public Filter getFilter() {
                return ListViewArrayAdapterSingleText.this.f1922a;
            }
        };
        this.f1921a = arrayAdapter;
        return arrayAdapter;
    }
}
