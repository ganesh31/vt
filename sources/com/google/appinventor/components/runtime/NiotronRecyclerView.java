package com.google.appinventor.components.runtime;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.errors.YailRuntimeError;
import com.google.appinventor.components.runtime.util.YailList;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

@DesignerComponent(category = ComponentCategory.EXPERIMENTAL, description = "A new component ", iconName = "images/niotronRecyclerView.png", nonVisible = false, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public final class NiotronRecyclerView extends AndroidViewComponent {
    private int a;

    /* renamed from: a, reason: collision with other field name */
    private Context f1202a;

    /* renamed from: a, reason: collision with other field name */
    private final RecyclerView f1203a;

    /* renamed from: a, reason: collision with other field name */
    private ComponentContainer f1204a;

    /* renamed from: a, reason: collision with other field name */
    private ArrayList<a.C0039a> f1205a;

    /* renamed from: a, reason: collision with other field name */
    private HashMap<Integer, a.C0039a> f1206a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f1207a;
    private int b;

    /* renamed from: b, reason: collision with other field name */
    private HashMap<Integer, View> f1208b;
    private int c;

    public NiotronRecyclerView(ComponentContainer componentContainer) {
        super(componentContainer);
        this.a = 0;
        this.b = 0;
        this.c = 1;
        this.f1207a = false;
        this.f1205a = new ArrayList<>();
        this.f1206a = new HashMap<>();
        this.f1208b = new HashMap<>();
        this.f1204a = componentContainer;
        this.f1203a = new RecyclerView(componentContainer.$context());
        componentContainer.$add(this);
        this.f1202a = componentContainer.$context();
        this.f1203a.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.f1203a.setNestedScrollingEnabled(false);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.f1203a;
    }

    public void SetProperty(String str, int i, String str2, String str3) {
        try {
            a(this.f1206a.get(Integer.valueOf(i)).itemView.findViewWithTag(str), str2, YailList.makeList(new Object[]{str3}));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SimpleFunction
    public void AddComponentInPosition(AndroidViewComponent androidViewComponent, int i, int i2, int i3) {
        androidViewComponent.getView().setLayoutParams(new ViewGroup.LayoutParams(i2, i3));
        androidViewComponent.getView().setTag("customRecyclerViewByNiotron");
        this.f1208b.put(Integer.valueOf(i), androidViewComponent.getView());
        if (((LinearLayoutManager) this.f1203a.getLayoutManager()).findFirstVisibleItemPosition() > i || ((LinearLayoutManager) this.f1203a.getLayoutManager()).findLastVisibleItemPosition() < i) {
            return;
        }
        try {
            ((ViewGroup) this.f1206a.get(Integer.valueOf(i)).itemView).addView(androidViewComponent.getView(), new ViewGroup.LayoutParams(i2, i3));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SimpleFunction
    public void RemoveComponentFromInPosition(AndroidViewComponent androidViewComponent, int i) {
        androidViewComponent.getView().setTag("");
        this.f1208b.remove(Integer.valueOf(i));
        if (((LinearLayoutManager) this.f1203a.getLayoutManager()).findFirstVisibleItemPosition() > i || ((LinearLayoutManager) this.f1203a.getLayoutManager()).findLastVisibleItemPosition() < i) {
            return;
        }
        try {
            ((ViewGroup) this.f1206a.get(Integer.valueOf(i)).itemView).removeView(androidViewComponent.getView());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SimpleFunction
    public void SetListLength(int i) {
        this.a = i;
        this.f1203a.getAdapter().notifyDataSetChanged();
    }

    @SimpleFunction
    public void AddClickListener(final String str) {
        Iterator<a.C0039a> it = this.f1205a.iterator();
        while (it.hasNext()) {
            final a.C0039a next = it.next();
            View viewFindViewWithTag = next.itemView.findViewWithTag(str);
            if (viewFindViewWithTag != null) {
                viewFindViewWithTag.setOnClickListener(new View.OnClickListener() { // from class: com.google.appinventor.components.runtime.NiotronRecyclerView.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        NiotronRecyclerView.this.Click(str, next.getAbsoluteAdapterPosition());
                    }
                });
            }
        }
    }

    @SimpleFunction
    public void AddLongClickListener(final String str) {
        Iterator<a.C0039a> it = this.f1205a.iterator();
        while (it.hasNext()) {
            final a.C0039a next = it.next();
            View viewFindViewWithTag = next.itemView.findViewWithTag(str);
            if (viewFindViewWithTag != null) {
                viewFindViewWithTag.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.google.appinventor.components.runtime.NiotronRecyclerView.2
                    @Override // android.view.View.OnLongClickListener
                    public boolean onLongClick(View view) {
                        NiotronRecyclerView.this.LongClick(str, next.getAbsoluteAdapterPosition());
                        return false;
                    }
                });
            }
        }
    }

    @SimpleFunction(description = "Use this block to get component for Any Component, It Supports Label,Button,Image,Switch,CheckBox,Textbox")
    public Object GetComponent(String str, int i) {
        try {
            View viewFindViewWithTag = this.f1206a.get(Integer.valueOf(i)).itemView.findViewWithTag(str);
            Log.e("NiotronRecyclerView", viewFindViewWithTag.getClass().getName());
            if (viewFindViewWithTag instanceof TextView) {
                return new Label(this.f1204a, (TextView) viewFindViewWithTag);
            }
            if (viewFindViewWithTag instanceof android.widget.Button) {
                return new Button(this.f1204a, (android.widget.Button) viewFindViewWithTag);
            }
            if (viewFindViewWithTag instanceof ImageView) {
                return new Image(this.f1204a, (ImageView) viewFindViewWithTag);
            }
            if (viewFindViewWithTag instanceof SwitchCompat) {
                return new Switch(this.f1204a, (SwitchCompat) viewFindViewWithTag);
            }
            if (viewFindViewWithTag instanceof android.widget.CheckBox) {
                return new CheckBox(this.f1204a, (android.widget.CheckBox) viewFindViewWithTag);
            }
            if (viewFindViewWithTag instanceof EditText) {
                return new TextBox(this.f1204a, (EditText) viewFindViewWithTag);
            }
            throw new YailRuntimeError("GetComponent", "Component not supported to get in GetComponent");
        } catch (Exception unused) {
            return null;
        }
    }

    @SimpleEvent
    public void ItemAdded() {
        EventDispatcher.dispatchEvent(this, "ItemAdded", new Object[0]);
    }

    @SimpleEvent
    public void Click(String str, int i) {
        EventDispatcher.dispatchEvent(this, "Click", str, Integer.valueOf(i));
    }

    @SimpleEvent
    public void LongClick(String str, int i) {
        EventDispatcher.dispatchEvent(this, "LongClick", str, Integer.valueOf(i));
    }

    @SimpleEvent
    public void Scroll(int i) {
        EventDispatcher.dispatchEvent(this, "Scroll", Integer.valueOf(i));
    }

    @SimpleProperty
    @DesignerProperty(editorType = PropertyTypeConstants.PROPERTY_TYPE_ASSET)
    public void XmlResource(String str) {
        if (!this.f1204a.$form().isRepl()) {
            String strReplaceAll = str.replaceAll(".xml", "");
            try {
                String[] strArrSplit = this.f1204a.$context().getClass().getName().split("\\.");
                String[] strArr = new String[strArrSplit.length - 1];
                for (int i = 0; i < strArrSplit.length - 1; i++) {
                    strArr[i] = strArrSplit[i];
                }
                this.b = Class.forName(TextUtils.join(".", strArr) + ".R$layout").getField(strReplaceAll).getInt(null);
                return;
            } catch (Exception e) {
                throw new YailRuntimeError(e.getMessage().toString(), "Error");
            }
        }
        Toast.makeText(this.f1202a, "Sorry! Recycler View is not supported in companion yet", 0).show();
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "None", editorArgs = {"Vertical", "Horizontal", "Grid"}, editorType = PropertyTypeConstants.PROPERTY_TYPE_CHOICES)
    public void ListType(String str) {
        if (str.equalsIgnoreCase("vertical")) {
            this.f1203a.setLayoutManager(new LinearLayoutManager(this.f1202a));
        } else if (str.equalsIgnoreCase("horizontal")) {
            this.f1203a.setLayoutManager(new LinearLayoutManager(this.f1202a, 0, false));
        } else if (str.equalsIgnoreCase("grid")) {
            this.f1203a.setLayoutManager(new GridLayoutManager(this.f1202a, this.c));
        } else {
            this.f1203a.setLayoutManager(new LinearLayoutManager(this.f1202a));
        }
        this.f1203a.setAdapter(new a());
    }

    @SimpleProperty
    public void GridColumnCount(int i) {
        this.c = i;
        this.f1203a.setLayoutManager(new GridLayoutManager(this.f1202a, i));
    }

    class a extends RecyclerView.Adapter<C0039a> {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public C0039a onCreateViewHolder(ViewGroup viewGroup, int i) {
            C0039a c0039a = new C0039a(LayoutInflater.from(viewGroup.getContext()).inflate(NiotronRecyclerView.this.b, viewGroup, false));
            NiotronRecyclerView.this.f1205a.add(c0039a);
            NiotronRecyclerView.this.ItemAdded();
            return c0039a;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(C0039a c0039a, int i) {
            NiotronRecyclerView.this.f1206a.put(Integer.valueOf(i), c0039a);
            View viewFindViewWithTag = c0039a.itemView.findViewWithTag("customRecyclerViewByNiotron");
            if (viewFindViewWithTag != null) {
                ((ViewGroup) c0039a.itemView).removeView(viewFindViewWithTag);
            }
            if (NiotronRecyclerView.this.f1208b.containsKey(Integer.valueOf(i))) {
                ((ViewGroup) c0039a.itemView).addView((View) NiotronRecyclerView.this.f1208b.get(Integer.valueOf(i)));
            }
            NiotronRecyclerView.this.Scroll(i);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return NiotronRecyclerView.this.a;
        }

        /* renamed from: com.google.appinventor.components.runtime.NiotronRecyclerView$a$a, reason: collision with other inner class name */
        class C0039a extends RecyclerView.ViewHolder {
            public C0039a(View view) {
                super(view);
            }
        }
    }

    void a(View view, String str, YailList yailList) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method method;
        Method[] methods = view.getClass().getMethods();
        try {
            Object[] array = yailList.toArray();
            try {
                try {
                    method = view.getClass().getMethod(str, String.class);
                } catch (Exception unused) {
                    method = view.getClass().getMethod(str, CharSequence.class);
                }
            } catch (Exception unused2) {
                method = getMethod(methods, str, array.length);
            }
            Class<?>[] parameterTypes = method.getParameterTypes();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < parameterTypes.length; i++) {
                if ("int".equals(parameterTypes[i].getName())) {
                    arrayList.add(Integer.valueOf(Integer.parseInt(array[i].toString())));
                } else if ("float".equals(parameterTypes[i].getName())) {
                    arrayList.add(Float.valueOf(Float.parseFloat(array[i].toString())));
                } else if ("double".equals(parameterTypes[i].getName())) {
                    arrayList.add(Double.valueOf(Double.parseDouble(array[i].toString())));
                } else if ("java.lang.String".equals(parameterTypes[i].getName())) {
                    arrayList.add(array[i].toString());
                } else if ("boolean".equals(parameterTypes[i].getName())) {
                    arrayList.add(Boolean.valueOf(Boolean.parseBoolean(array[i].toString())));
                } else {
                    arrayList.add(array[i]);
                }
            }
            method.invoke(view, arrayList.toArray());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Method getMethod(Method[] methodArr, String str, int i) {
        String strReplaceAll = str.replaceAll("[^a-zA-Z0-9]", "");
        for (Method method : methodArr) {
            int length = method.getParameterTypes().length;
            if (method.getName().equals(strReplaceAll) && length == i) {
                return method;
            }
        }
        return null;
    }
}
