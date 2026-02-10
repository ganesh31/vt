package com.google.appinventor.components.runtime;

import android.graphics.drawable.BitmapDrawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.appinventor.components.runtime.util.MediaUtil;
import com.google.appinventor.components.runtime.util.TextViewUtil;
import com.google.appinventor.components.runtime.util.ViewUtil;
import com.google.appinventor.components.runtime.util.YailDictionary;
import com.google.appinventor.components.runtime.util.YailList;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class ListAdapterWithRecyclerView extends RecyclerView.Adapter<a> implements Filterable {
    private static final String a = "ListAdapterRecyclerView";

    /* renamed from: a, reason: collision with other field name */
    private float f661a;

    /* renamed from: a, reason: collision with other field name */
    private int f662a;

    /* renamed from: a, reason: collision with other field name */
    private ClickListener f663a;

    /* renamed from: a, reason: collision with other field name */
    private List<YailDictionary> f664a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f665a;

    /* renamed from: a, reason: collision with other field name */
    private CardView[] f666a;
    private float b;

    /* renamed from: b, reason: collision with other field name */
    private int f667b;

    /* renamed from: b, reason: collision with other field name */
    private List<YailDictionary> f668b;
    private int c;
    protected final ComponentContainer container;
    private int d;
    private int e;
    private int f;
    protected final Filter filter;
    private int g;
    private int h;
    private int i;
    public boolean isSelected;
    public Boolean[] isVisible;
    private int j;
    private int k;
    private int l;
    private int m;
    public Boolean[] selection;

    public interface ClickListener {
        void onItemClick(int i, View view);
    }

    public ListAdapterWithRecyclerView(ComponentContainer componentContainer, List<YailDictionary> list, int i, int i2, float f, float f2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, boolean z) {
        this.filter = new Filter() { // from class: com.google.appinventor.components.runtime.ListAdapterWithRecyclerView.1
            @Override // android.widget.Filter
            protected Filter.FilterResults performFiltering(CharSequence charSequence) {
                String lowerCase = charSequence.toString().toLowerCase();
                Filter.FilterResults filterResults = new Filter.FilterResults();
                ArrayList arrayList = new ArrayList();
                if (lowerCase != null && lowerCase.length() != 0) {
                    for (YailDictionary yailDictionary : ListAdapterWithRecyclerView.this.f664a) {
                        Object obj = yailDictionary.get(Component.LISTVIEW_KEY_DESCRIPTION);
                        String string = yailDictionary.get(Component.LISTVIEW_KEY_MAIN_TEXT).toString();
                        if (obj != null) {
                            string = string + " " + obj.toString().toLowerCase();
                        }
                        if (string.toLowerCase().contains(lowerCase)) {
                            arrayList.add(yailDictionary);
                        }
                    }
                } else {
                    arrayList = new ArrayList(ListAdapterWithRecyclerView.this.f664a);
                }
                filterResults.count = arrayList.size();
                filterResults.values = arrayList;
                return filterResults;
            }

            @Override // android.widget.Filter
            protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
                ListAdapterWithRecyclerView.this.f668b = (List) filterResults.values;
                for (int i10 = 0; i10 < ListAdapterWithRecyclerView.this.f664a.size(); i10++) {
                    if (ListAdapterWithRecyclerView.this.f668b.size() > 0 && ListAdapterWithRecyclerView.this.f668b.contains(ListAdapterWithRecyclerView.this.f664a.get(i10))) {
                        ListAdapterWithRecyclerView.this.isVisible[i10] = true;
                        if (ListAdapterWithRecyclerView.this.f666a[i10] != null) {
                            ListAdapterWithRecyclerView.this.f666a[i10].setVisibility(0);
                            ListAdapterWithRecyclerView.this.f666a[i10].getLayoutParams().height = -2;
                        }
                    } else {
                        ListAdapterWithRecyclerView.this.isVisible[i10] = false;
                        if (ListAdapterWithRecyclerView.this.f666a[i10] != null) {
                            ListAdapterWithRecyclerView.this.f666a[i10].setVisibility(8);
                            ListAdapterWithRecyclerView.this.f666a[i10].getLayoutParams().height = 0;
                        }
                    }
                }
            }
        };
        this.isSelected = false;
        this.j = -1;
        this.k = -1;
        this.l = -1;
        this.m = 1;
        this.f664a = list;
        this.container = componentContainer;
        this.f661a = f;
        this.f662a = i;
        this.f667b = i2;
        this.b = f2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
        this.h = i9;
        this.i = i8;
        this.f666a = new CardView[list.size()];
        this.f665a = z;
        Boolean[] boolArr = new Boolean[list.size()];
        this.selection = boolArr;
        Arrays.fill(boolArr, Boolean.FALSE);
        Boolean[] boolArr2 = new Boolean[list.size()];
        this.isVisible = boolArr2;
        Arrays.fill(boolArr2, Boolean.TRUE);
    }

    public ListAdapterWithRecyclerView(ComponentContainer componentContainer, YailList yailList, int i, float f, int i2, int i3, int i4) {
        this.filter = new Filter() { // from class: com.google.appinventor.components.runtime.ListAdapterWithRecyclerView.1
            @Override // android.widget.Filter
            protected Filter.FilterResults performFiltering(CharSequence charSequence) {
                String lowerCase = charSequence.toString().toLowerCase();
                Filter.FilterResults filterResults = new Filter.FilterResults();
                ArrayList arrayList = new ArrayList();
                if (lowerCase != null && lowerCase.length() != 0) {
                    for (YailDictionary yailDictionary : ListAdapterWithRecyclerView.this.f664a) {
                        Object obj = yailDictionary.get(Component.LISTVIEW_KEY_DESCRIPTION);
                        String string = yailDictionary.get(Component.LISTVIEW_KEY_MAIN_TEXT).toString();
                        if (obj != null) {
                            string = string + " " + obj.toString().toLowerCase();
                        }
                        if (string.toLowerCase().contains(lowerCase)) {
                            arrayList.add(yailDictionary);
                        }
                    }
                } else {
                    arrayList = new ArrayList(ListAdapterWithRecyclerView.this.f664a);
                }
                filterResults.count = arrayList.size();
                filterResults.values = arrayList;
                return filterResults;
            }

            @Override // android.widget.Filter
            protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
                ListAdapterWithRecyclerView.this.f668b = (List) filterResults.values;
                for (int i10 = 0; i10 < ListAdapterWithRecyclerView.this.f664a.size(); i10++) {
                    if (ListAdapterWithRecyclerView.this.f668b.size() > 0 && ListAdapterWithRecyclerView.this.f668b.contains(ListAdapterWithRecyclerView.this.f664a.get(i10))) {
                        ListAdapterWithRecyclerView.this.isVisible[i10] = true;
                        if (ListAdapterWithRecyclerView.this.f666a[i10] != null) {
                            ListAdapterWithRecyclerView.this.f666a[i10].setVisibility(0);
                            ListAdapterWithRecyclerView.this.f666a[i10].getLayoutParams().height = -2;
                        }
                    } else {
                        ListAdapterWithRecyclerView.this.isVisible[i10] = false;
                        if (ListAdapterWithRecyclerView.this.f666a[i10] != null) {
                            ListAdapterWithRecyclerView.this.f666a[i10].setVisibility(8);
                            ListAdapterWithRecyclerView.this.f666a[i10].getLayoutParams().height = 0;
                        }
                    }
                }
            }
        };
        this.isSelected = false;
        this.j = -1;
        this.k = -1;
        this.l = -1;
        this.m = 1;
        this.container = componentContainer;
        this.f661a = f;
        this.f662a = i;
        this.c = i2;
        this.f667b = i;
        this.b = 0.0f;
        this.d = 0;
        this.e = 0;
        this.f = i3;
        this.g = i4;
        this.h = 0;
        this.i = 0;
        this.f665a = false;
        this.f666a = new CardView[yailList.size()];
        Boolean[] boolArr = new Boolean[yailList.size()];
        this.selection = boolArr;
        Arrays.fill(boolArr, Boolean.FALSE);
        Boolean[] boolArr2 = new Boolean[yailList.size()];
        this.isVisible = boolArr2;
        Arrays.fill(boolArr2, Boolean.TRUE);
        this.f664a = new ArrayList();
        for (int i5 = 1; i5 <= yailList.size(); i5++) {
            String strYailListElementToString = YailList.YailListElementToString(yailList.get(i5));
            YailDictionary yailDictionary = new YailDictionary();
            yailDictionary.put(Component.LISTVIEW_KEY_MAIN_TEXT, strYailListElementToString);
            this.f664a.add(yailDictionary);
        }
    }

    public void clearSelections() {
        Arrays.fill(this.selection, Boolean.FALSE);
        int i = 0;
        while (true) {
            CardView[] cardViewArr = this.f666a;
            if (i >= cardViewArr.length) {
                return;
            }
            cardViewArr[i].setBackgroundColor(this.f);
            i++;
        }
    }

    public void toggleSelection(int i) {
        Arrays.fill(this.selection, Boolean.FALSE);
        int i2 = 0;
        while (true) {
            CardView[] cardViewArr = this.f666a;
            if (i2 >= cardViewArr.length) {
                break;
            }
            if (cardViewArr[i2] != null) {
                cardViewArr[i2].setBackgroundColor(this.f);
            }
            i2++;
        }
        if (i >= 0) {
            this.selection[i] = true;
            this.f666a[i].setBackgroundColor(this.g);
        }
    }

    public void changeSelections(int i) {
        this.selection[i] = Boolean.valueOf(!r0[i].booleanValue());
        if (this.selection[i].booleanValue()) {
            this.f666a[i].setBackgroundColor(this.g);
        } else {
            this.f666a[i].setBackgroundColor(this.f);
        }
    }

    public boolean hasVisibleItems() {
        return Arrays.asList(this.isVisible).contains(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        CardView cardView = new CardView(this.container.$context());
        cardView.setUseCompatPadding(true);
        cardView.setContentPadding(10, 10, 10, 10);
        cardView.setPreventCornerOverlap(true);
        cardView.setCardElevation(2.1f);
        cardView.setRadius(0.0f);
        cardView.setMaxCardElevation(3.0f);
        cardView.setBackgroundColor(this.f);
        cardView.setClickable(this.isSelected);
        int iGenerateViewId = ViewCompat.generateViewId();
        this.m = iGenerateViewId;
        cardView.setId(iGenerateViewId);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, 0, 0, 0);
        ViewCompat.setElevation(cardView, 20.0f);
        TextView textView = new TextView(this.container.$context());
        int iGenerateViewId2 = ViewCompat.generateViewId();
        this.j = iGenerateViewId2;
        textView.setId(iGenerateViewId2);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = 10;
        textView.setLayoutParams(layoutParams2);
        textView.setTextSize(this.f661a);
        textView.setTextColor(this.f662a);
        TextViewUtil.setFontTypeface(textView, this.c, false, false, this.container.$form());
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(this.container.$context());
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setOrientation(0);
        int i2 = this.e;
        if (i2 == 4 || i2 == 3) {
            ImageView imageView = new ImageView(this.container.$context());
            int iGenerateViewId3 = ViewCompat.generateViewId();
            this.l = iGenerateViewId3;
            imageView.setId(iGenerateViewId3);
            imageView.setLayoutParams(new LinearLayout.LayoutParams(this.i, this.h));
            linearLayout.addView(imageView);
        }
        int i3 = this.e;
        if (i3 == 0 || i3 == 3) {
            linearLayout.addView(textView);
        } else {
            TextView textView2 = new TextView(this.container.$context());
            int iGenerateViewId4 = ViewCompat.generateViewId();
            this.k = iGenerateViewId4;
            textView2.setId(iGenerateViewId4);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            textView2.setTextSize(this.b);
            TextViewUtil.setFontTypeface(textView2, this.d, false, false, this.container.$form());
            textView2.setTextColor(this.f667b);
            int i4 = this.e;
            if (i4 == 1 || i4 == 4) {
                layoutParams3.topMargin = 10;
                textView2.setLayoutParams(layoutParams3);
                android.widget.LinearLayout linearLayout2 = new android.widget.LinearLayout(this.container.$context());
                linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 2.0f));
                linearLayout2.setOrientation(1);
                linearLayout2.addView(textView);
                linearLayout2.addView(textView2);
                linearLayout.addView(linearLayout2);
            } else if (i4 == 2) {
                layoutParams3.setMargins(50, 10, 0, 0);
                textView2.setLayoutParams(layoutParams3);
                textView2.setMaxLines(1);
                textView2.setEllipsize(null);
                linearLayout.addView(textView);
                linearLayout.addView(textView2);
            }
        }
        cardView.setLayoutParams(layoutParams);
        cardView.addView(linearLayout);
        return new a(cardView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(final a aVar, int i) {
        aVar.f671a.setOnClickListener(new View.OnClickListener() { // from class: com.google.appinventor.components.runtime.ListAdapterWithRecyclerView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                aVar.onClick(view);
            }
        });
        YailDictionary yailDictionary = this.f664a.get(i);
        String string = yailDictionary.get(Component.LISTVIEW_KEY_MAIN_TEXT).toString();
        String string2 = yailDictionary.containsKey(Component.LISTVIEW_KEY_DESCRIPTION) ? yailDictionary.get(Component.LISTVIEW_KEY_DESCRIPTION).toString() : "";
        int i2 = this.e;
        if (i2 == 0) {
            aVar.f670a.setText(string);
        } else if (i2 == 1 || i2 == 2) {
            aVar.f670a.setText(string);
            aVar.b.setText(string2);
        } else if (i2 == 3) {
            String string3 = yailDictionary.get(Component.LISTVIEW_KEY_IMAGE).toString();
            BitmapDrawable bitmapDrawable = new BitmapDrawable();
            try {
                bitmapDrawable = MediaUtil.getBitmapDrawable(this.container.$form(), string3);
            } catch (IOException e) {
                Log.e(a, "onBindViewHolder Unable to load image " + string3 + ": " + e.getMessage());
            }
            aVar.f670a.setText(string);
            ViewUtil.setImage(aVar.a, bitmapDrawable);
        } else if (i2 == 4) {
            String string4 = yailDictionary.get(Component.LISTVIEW_KEY_IMAGE).toString();
            BitmapDrawable bitmapDrawable2 = new BitmapDrawable();
            try {
                bitmapDrawable2 = MediaUtil.getBitmapDrawable(this.container.$form(), string4);
            } catch (IOException e2) {
                Log.e(a, "onBindViewHolder Unable to load image " + string4 + ": " + e2.getMessage());
            }
            aVar.f670a.setText(string);
            aVar.b.setText(string2);
            ViewUtil.setImage(aVar.a, bitmapDrawable2);
        } else {
            Log.e(a, "onBindViewHolder Layout not recognized: " + this.e);
        }
        if (this.selection[i].booleanValue()) {
            aVar.f671a.setBackgroundColor(this.g);
        } else {
            aVar.f671a.setBackgroundColor(this.f);
        }
        if (!this.isVisible[i].booleanValue()) {
            aVar.f671a.setVisibility(8);
            aVar.f671a.getLayoutParams().height = 0;
        } else {
            aVar.f671a.setVisibility(0);
            aVar.f671a.getLayoutParams().height = -2;
        }
        this.f666a[i] = aVar.f671a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f666a.length;
    }

    class a extends RecyclerView.ViewHolder implements View.OnClickListener {
        public ImageView a;

        /* renamed from: a, reason: collision with other field name */
        public TextView f670a;

        /* renamed from: a, reason: collision with other field name */
        public CardView f671a;
        public TextView b;

        public a(View view) {
            super(view);
            view.setOnClickListener(this);
            this.f671a = (CardView) view.findViewById(ListAdapterWithRecyclerView.this.m);
            this.f670a = (TextView) view.findViewById(ListAdapterWithRecyclerView.this.j);
            if (ListAdapterWithRecyclerView.this.k != -1) {
                this.b = (TextView) view.findViewById(ListAdapterWithRecyclerView.this.k);
            }
            if (ListAdapterWithRecyclerView.this.l != -1) {
                this.a = (ImageView) view.findViewById(ListAdapterWithRecyclerView.this.l);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int adapterPosition = getAdapterPosition();
            if (ListAdapterWithRecyclerView.this.f665a) {
                ListAdapterWithRecyclerView.this.changeSelections(adapterPosition);
            } else {
                ListAdapterWithRecyclerView.this.toggleSelection(adapterPosition);
            }
            ListAdapterWithRecyclerView.this.f663a.onItemClick(adapterPosition, view);
        }
    }

    public void setOnItemClickListener(ClickListener clickListener) {
        this.f663a = clickListener;
    }

    public String getSelectedItems() {
        StringBuilder sb = new StringBuilder();
        String str = "";
        int i = 0;
        while (true) {
            Boolean[] boolArr = this.selection;
            if (i < boolArr.length) {
                if (boolArr[i].booleanValue()) {
                    YailDictionary yailDictionary = this.f664a.get(i);
                    sb.append(str);
                    sb.append(yailDictionary.get(Component.LISTVIEW_KEY_MAIN_TEXT).toString());
                    str = ",";
                }
                i++;
            } else {
                return sb.toString();
            }
        }
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        return this.filter;
    }
}
