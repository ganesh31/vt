package com.google.appinventor.components.runtime;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.runtime.errors.YailRuntimeError;
import com.google.appinventor.components.runtime.repackaged.org.json.JSONArray;
import com.google.appinventor.components.runtime.repackaged.org.json.JSONException;
import com.google.appinventor.components.runtime.repackaged.org.json.JSONObject;
import com.google.appinventor.components.runtime.util.YailDictionary;
import com.google.appinventor.components.runtime.util.YailList;
import com.onesignal.outcomes.OSOutcomeConstants;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;

@DesignerComponent(category = ComponentCategory.LAYOUT, description = "Dynamic Recycler View", iconName = "images/niotronRecyclerView.png", nonVisible = false, version = 1)
@UsesLibraries(libraries = "json.jar")
@SimpleObject
/* loaded from: classes.dex */
public final class NiotronRecyclerListView extends AndroidViewComponent {
    private int a;

    /* renamed from: a, reason: collision with other field name */
    private Context f1190a;

    /* renamed from: a, reason: collision with other field name */
    private android.widget.LinearLayout f1191a;

    /* renamed from: a, reason: collision with other field name */
    private LinearLayoutManager f1192a;

    /* renamed from: a, reason: collision with other field name */
    private final RecyclerView f1193a;

    /* renamed from: a, reason: collision with other field name */
    private StaggeredGridLayoutManager f1194a;

    /* renamed from: a, reason: collision with other field name */
    private ComponentContainer f1195a;

    /* renamed from: a, reason: collision with other field name */
    private MyAdapter f1196a;

    /* renamed from: a, reason: collision with other field name */
    private final a f1197a;

    /* renamed from: a, reason: collision with other field name */
    private VerticalArrangement f1198a;

    /* renamed from: a, reason: collision with other field name */
    private JSONArray f1199a;

    /* renamed from: a, reason: collision with other field name */
    private HashMap<View, AndroidViewComponent> f1200a;

    /* renamed from: a, reason: collision with other field name */
    private Class[] f1201a;
    private HashMap<AndroidViewComponent, String> b;
    private HashMap<Integer, Object> c;

    public NiotronRecyclerListView(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.a = 0;
        this.f1201a = new Class[]{ComponentContainer.class};
        this.f1200a = new HashMap<>();
        this.b = new HashMap<>();
        this.c = new HashMap<>();
        this.f1191a = null;
        this.f1197a = new a();
        this.f1199a = new JSONArray();
        this.f1195a = componentContainer;
        this.f1190a = componentContainer.$context();
        this.f1193a = new RecyclerView(componentContainer.$context());
        componentContainer.$add(this);
        this.f1193a.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.f1193a.setNestedScrollingEnabled(false);
        VerticalArrangement verticalArrangement = new VerticalArrangement(componentContainer);
        this.f1198a = verticalArrangement;
        verticalArrangement.Visible(false);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.f1193a;
    }

    class a {
        a() {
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

        public void parse(String str, JSONObject jSONObject) throws JSONException {
            JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
            jSONObject2.remove("components");
            if (!"".equals(str)) {
                jSONObject2.put("in", str);
            }
            NiotronRecyclerListView.this.f1199a.put(jSONObject2);
            if (jSONObject.has("components")) {
                for (int i = 0; i < jSONObject.getJSONArray("components").length(); i++) {
                    parse(jSONObject2.optString(OSOutcomeConstants.OUTCOME_ID, ""), jSONObject.getJSONArray("components").getJSONObject(i));
                }
            }
        }
    }

    public class MyAdapter extends RecyclerView.Adapter<ViewHolder> {
        public MyAdapter() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return NiotronRecyclerListView.this.a;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            ViewHolder viewHolder = new ViewHolder(new android.widget.LinearLayout(NiotronRecyclerListView.this.f1190a));
            NiotronRecyclerListView.this.f1191a = viewHolder.item;
            NiotronRecyclerListView.this.OnCreateViewHolder();
            return viewHolder;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(ViewHolder viewHolder, int i) {
            NiotronRecyclerListView.this.f1191a = viewHolder.item;
            NiotronRecyclerListView.this.OnBindView(i);
        }

        public class ViewHolder extends RecyclerView.ViewHolder {
            public android.widget.LinearLayout item;

            public ViewHolder(android.widget.LinearLayout linearLayout) {
                super(linearLayout);
                this.item = linearLayout;
            }
        }
    }

    @SimpleFunction
    public void Initialize(int i, int i2, boolean z, boolean z2) {
        this.f1200a = new HashMap<>();
        this.b = new HashMap<>();
        this.c = new HashMap<>();
        if (z2) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(i, i2);
            this.f1194a = staggeredGridLayoutManager;
            this.f1193a.setLayoutManager(staggeredGridLayoutManager);
        } else {
            if (i == 1) {
                this.f1192a = new LinearLayoutManager(this.f1190a, i2, z);
            } else {
                this.f1192a = new GridLayoutManager(this.f1190a, i, i2, z);
            }
            this.f1193a.setLayoutManager(this.f1192a);
        }
        this.f1193a.setItemAnimator(new DefaultItemAnimator());
        MyAdapter myAdapter = new MyAdapter();
        this.f1196a = myAdapter;
        this.f1193a.setAdapter(myAdapter);
    }

    @SimpleFunction
    public void SetItemCount(int i) {
        this.a = i;
        this.f1196a.notifyDataSetChanged();
    }

    @SimpleFunction
    public int GetCount() {
        return this.a;
    }

    @SimpleEvent
    public void OnBindView(int i) {
        EventDispatcher.dispatchEvent(this, "OnBindView", Integer.valueOf(i));
    }

    @SimpleEvent
    public void OnCreateViewHolder() {
        EventDispatcher.dispatchEvent(this, "OnCreateViewHolder", new Object[0]);
    }

    @SimpleFunction
    public void CreateComponent(Object obj, Object obj2, String str) {
        String name;
        boolean z = obj2 instanceof String;
        if (z && obj2.toString().contains(".")) {
            name = obj2.toString().replace(" ", "");
        } else if (z) {
            name = "com.google.appinventor.components.runtime." + obj2.toString().replace(" ", "");
        } else {
            name = obj2 instanceof AndroidViewComponent ? obj2.getClass().getName() : "";
        }
        try {
            AndroidViewComponent androidViewComponent = (AndroidViewComponent) Class.forName(name.trim().replace(" ", "")).getConstructor(this.f1201a).newInstance((ComponentContainer) (obj.toString().equals("") ? this.f1198a : obj));
            androidViewComponent.getView().setTag(str);
            this.f1200a.put(androidViewComponent.getView(), androidViewComponent);
            if (obj.toString().equals("")) {
                android.widget.LinearLayout linearLayout = this.f1191a;
                View view = androidViewComponent.getView();
                if (view.getParent() != null) {
                    ((ViewGroup) view.getParent()).removeView(view);
                }
                linearLayout.addView(view);
            }
        } catch (Exception e) {
            ErrorOccurred(e.toString());
        }
    }

    public Object Invoke(Component component, String str, YailList yailList) throws SecurityException {
        if (component != null) {
            Method[] methods = component.getClass().getMethods();
            try {
                try {
                    Object[] array = yailList.toArray();
                    Method method = this.f1197a.getMethod(methods, str, array.length);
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
                    return method.invoke(component, arrayList.toArray());
                } catch (Exception e) {
                    throw new YailRuntimeError(e.getMessage(), "Recycler View");
                }
            } catch (Throwable unused) {
                return null;
            }
        }
        throw new YailRuntimeError("Component cannot be null.", "Recycler View");
    }

    @SimpleFunction
    public void Schema(AndroidViewComponent androidViewComponent, String str, YailList yailList) throws Exception {
        JSONObject jSONObject = new JSONObject(str);
        this.f1199a = new JSONArray();
        if (!str.replace(" ", "").isEmpty() && jSONObject.has("components")) {
            JSONArray jSONArray = jSONObject.has("keys") ? jSONObject.getJSONArray("keys") : null;
            if (jSONArray != null && jSONArray.length() == yailList.size() - 1) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    String str2 = "%" + jSONArray.getString(i);
                    String str3 = "{" + jSONArray.getString(i) + "}";
                    String strReplace = yailList.getString(i).replace("\"", "");
                    str = str.replace(str2, strReplace).replace(str3, strReplace);
                }
            }
            this.f1197a.parse("", new JSONObject(str));
            this.f1199a.remove(0);
            for (int i2 = 0; i2 < this.f1199a.length(); i2++) {
                if (!this.f1199a.getJSONObject(i2).has(OSOutcomeConstants.OUTCOME_ID)) {
                    throw new YailRuntimeError("One or multiple components do not have a specified ID in the template.", "Recycler View");
                }
                JSONObject jSONObject2 = this.f1199a.getJSONObject(i2);
                String string = jSONObject2.getString(OSOutcomeConstants.OUTCOME_ID);
                CreateComponent(!jSONObject2.has("in") ? androidViewComponent : (AndroidViewComponent) GetComponentWithId(jSONObject2.getString("in")), jSONObject2.getString("type"), string);
                JSONObject jSONObject3 = jSONObject2.getJSONObject("properties");
                JSONArray jSONArrayNames = jSONObject3.names();
                for (int i3 = 0; i3 < jSONArrayNames.length(); i3++) {
                    Invoke((Component) GetComponentWithId(string), jSONArrayNames.getString(i3), YailList.makeList(new Object[]{jSONObject3.get(jSONArrayNames.getString(i3))}));
                }
            }
            return;
        }
        throw new YailRuntimeError("The template is empty, or is does not have any components.", "GridRecyclerView");
    }

    @SimpleFunction
    public void SetUniqueId(AndroidViewComponent androidViewComponent, String str) {
        this.b.put(androidViewComponent, str);
    }

    @SimpleFunction
    public void SetProperty(AndroidViewComponent androidViewComponent, String str, Object obj) {
        try {
            Invoke(androidViewComponent, str, YailList.makeList(new Object[]{obj}));
        } catch (Exception e) {
            ErrorOccurred(e.toString());
        }
    }

    @SimpleFunction
    public void SetProperties(Component component, YailDictionary yailDictionary) throws Exception {
        JSONObject jSONObject = new JSONObject(yailDictionary.toString());
        JSONArray jSONArrayNames = jSONObject.names();
        for (int i = 0; i < jSONObject.length(); i++) {
            String string = jSONArrayNames.getString(i);
            Invoke(component, string, YailList.makeList(new Object[]{jSONObject.get(string)}));
        }
    }

    @SimpleFunction
    public void DeleteComponent(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        View viewFindViewWithTag = this.f1191a.findViewWithTag(str);
        AndroidViewComponent androidViewComponent = this.f1200a.get(viewFindViewWithTag);
        if (androidViewComponent != null) {
            try {
                androidViewComponent.getClass().getMethod("Visible", Boolean.TYPE).invoke(androidViewComponent, false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (viewFindViewWithTag.getParent() != null) {
            ((ViewGroup) viewFindViewWithTag.getParent()).removeView(viewFindViewWithTag);
        }
    }

    @SimpleFunction
    public Object GetComponentWithId(String str) {
        return this.f1200a.get(this.f1191a.findViewWithTag(str));
    }

    @SimpleFunction
    public void SetPosition(int i) {
        this.f1191a = ((MyAdapter.ViewHolder) this.c.get(Integer.valueOf(i))).item;
    }

    @SimpleFunction
    public String GetUniqueIdWithComponent(AndroidViewComponent androidViewComponent) {
        String str = this.b.get(androidViewComponent);
        return str == null ? "none" : str;
    }

    @SimpleFunction
    public boolean IsDynamicAndSetUnique(AndroidViewComponent androidViewComponent) {
        return this.b.get(androidViewComponent) != null;
    }

    @SimpleFunction
    public int GetFirstVisibleItemPosition() {
        LinearLayoutManager linearLayoutManager = this.f1192a;
        if (linearLayoutManager != null) {
            return linearLayoutManager.findFirstVisibleItemPosition();
        }
        return 0;
    }

    @SimpleFunction
    public int GetLastVisibleItemPosition() {
        LinearLayoutManager linearLayoutManager = this.f1192a;
        if (linearLayoutManager != null) {
            return linearLayoutManager.findLastVisibleItemPosition();
        }
        return 0;
    }

    @SimpleEvent
    public void ErrorOccurred(String str) {
        EventDispatcher.dispatchEvent(this, "ErrorOccurred", str);
    }
}
