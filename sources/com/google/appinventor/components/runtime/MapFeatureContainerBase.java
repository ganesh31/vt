package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.util.Log;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.runtime.util.AsynchUtil;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.GeoJSONUtil;
import com.google.appinventor.components.runtime.util.MapFactory;
import com.google.appinventor.components.runtime.util.YailList;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;

@SimpleObject
/* loaded from: classes.dex */
public abstract class MapFeatureContainerBase extends AndroidViewComponent implements MapFactory.MapFeatureContainer {
    private static final int a = -1;

    /* renamed from: a, reason: collision with other field name */
    private static final String f767a = MapFeatureContainerBase.class.getSimpleName();
    private static final int b = -2;

    /* renamed from: b, reason: collision with other field name */
    private static final String f768b = "The URL is malformed";
    private static final int c = -3;

    /* renamed from: c, reason: collision with other field name */
    private static final String f769c = "Unable to download content from URL";
    private static final int d = -4;

    /* renamed from: d, reason: collision with other field name */
    private static final String f770d = "Malformed GeoJSON response. Expected FeatureCollection as root element.";
    private static final String e = "Unrecognized/invalid type in JSON object";
    private static final String f = "type";
    private static final String g = "FeatureCollection";
    private static final String h = "GeometryCollection";
    private static final String i = "features";

    /* renamed from: a, reason: collision with other field name */
    private final MapFactory.MapFeatureVisitor<Void> f771a;
    protected List<MapFactory.MapFeature> features;

    protected MapFeatureContainerBase(ComponentContainer componentContainer) {
        super(componentContainer);
        this.features = new CopyOnWriteArrayList();
        this.f771a = new MapFactory.MapFeatureVisitor<Void>() { // from class: com.google.appinventor.components.runtime.MapFeatureContainerBase.1
            @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeatureVisitor
            public Void visit(MapFactory.MapMarker mapMarker, Object... objArr) {
                MapFeatureContainerBase.this.a(mapMarker);
                return null;
            }

            @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeatureVisitor
            public Void visit(MapFactory.MapLineString mapLineString, Object... objArr) {
                MapFeatureContainerBase.this.a(mapLineString);
                return null;
            }

            @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeatureVisitor
            public Void visit(MapFactory.MapPolygon mapPolygon, Object... objArr) {
                MapFeatureContainerBase.this.a(mapPolygon);
                return null;
            }

            @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeatureVisitor
            public Void visit(MapFactory.MapCircle mapCircle, Object... objArr) {
                MapFeatureContainerBase.this.a(mapCircle);
                return null;
            }

            @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeatureVisitor
            public Void visit(MapFactory.MapRectangle mapRectangle, Object... objArr) {
                MapFeatureContainerBase.this.a(mapRectangle);
                return null;
            }
        };
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeatureContainer
    @SimpleProperty
    public void Features(YailList yailList) {
        Iterator<MapFactory.MapFeature> it = this.features.iterator();
        while (it.hasNext()) {
            it.next().removeFromMap();
        }
        this.features.clear();
        ListIterator listIterator = yailList.listIterator(1);
        while (listIterator.hasNext()) {
            Object next = listIterator.next();
            if (next instanceof MapFactory.MapFeature) {
                addFeature((MapFactory.MapFeature) next);
            }
        }
        getMap().getView().invalidate();
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "The list of features placed on this %type%. This list also includes any features created by calls to FeatureFromDescription")
    public YailList Features() {
        return YailList.makeList((List) this.features);
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeatureContainer
    @SimpleEvent(description = "The user clicked on a map feature.")
    public void FeatureClick(MapFactory.MapFeature mapFeature) {
        EventDispatcher.dispatchEvent(this, "FeatureClick", mapFeature);
        if (getMap() != this) {
            getMap().FeatureClick(mapFeature);
        }
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeatureContainer
    @SimpleEvent(description = "The user long-pressed on a map feature.")
    public void FeatureLongClick(MapFactory.MapFeature mapFeature) {
        EventDispatcher.dispatchEvent(this, "FeatureLongClick", mapFeature);
        if (getMap() != this) {
            getMap().FeatureLongClick(mapFeature);
        }
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeatureContainer
    @SimpleEvent(description = "The user started dragging a map feature.")
    public void FeatureStartDrag(MapFactory.MapFeature mapFeature) {
        EventDispatcher.dispatchEvent(this, "FeatureStartDrag", mapFeature);
        if (getMap() != this) {
            getMap().FeatureStartDrag(mapFeature);
        }
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeatureContainer
    @SimpleEvent(description = "The user dragged a map feature.")
    public void FeatureDrag(MapFactory.MapFeature mapFeature) {
        EventDispatcher.dispatchEvent(this, "FeatureDrag", mapFeature);
        if (getMap() != this) {
            getMap().FeatureDrag(mapFeature);
        }
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeatureContainer
    @SimpleEvent(description = "The user stopped dragging a map feature.")
    public void FeatureStopDrag(MapFactory.MapFeature mapFeature) {
        EventDispatcher.dispatchEvent(this, "FeatureStopDrag", mapFeature);
        if (getMap() != this) {
            getMap().FeatureStopDrag(mapFeature);
        }
    }

    @SimpleFunction(description = "<p>Load a feature collection in <a href=\"https://en.wikipedia.org/wiki/GeoJSON\">GeoJSON</a> format from the given url. On success, the event GotFeatures will be raised with the given url and a list of the features parsed from the GeoJSON as a list of (key, value) pairs. On failure, the LoadError event will be raised with any applicable HTTP response code and error message.</p>")
    public void LoadFromURL(final String str) {
        AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.MapFeatureContainerBase.2
            @Override // java.lang.Runnable
            public void run() {
                MapFeatureContainerBase.this.m122a(str);
            }
        });
    }

    @SimpleFunction
    public Object FeatureFromDescription(YailList yailList) {
        try {
            return GeoJSONUtil.processGeoJSONFeature(f767a, this, yailList);
        } catch (IllegalArgumentException e2) {
            $form().dispatchErrorOccurredEvent(this, "FeatureFromDescription", -3, e2.getMessage());
            return e2.getMessage();
        }
    }

    @SimpleEvent(description = "A GeoJSON document was successfully read from url. The features specified in the document are provided as a list in features.")
    public void GotFeatures(String str, YailList yailList) {
        if (EventDispatcher.dispatchEvent(this, "GotFeatures", str, yailList)) {
            return;
        }
        Iterator it = yailList.iterator();
        it.next();
        while (it.hasNext()) {
            FeatureFromDescription((YailList) it.next());
        }
    }

    @SimpleEvent(description = "An error was encountered while processing a GeoJSON document at the given url. The responseCode parameter will contain an HTTP status code and the errorMessage parameter will contain a detailed error message.")
    public void LoadError(String str, int i2, String str2) {
        if (EventDispatcher.dispatchEvent(this, "LoadError", str, Integer.valueOf(i2), str2)) {
            return;
        }
        if (str.startsWith("file:")) {
            $form().dispatchErrorOccurredEvent(this, "LoadFromURL", ErrorMessages.ERROR_CANNOT_READ_FILE, str);
        } else {
            $form().dispatchErrorOccurredEvent(this, "LoadFromURL", ErrorMessages.ERROR_WEB_UNABLE_TO_GET, str);
        }
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public Activity $context() {
        return this.container.$context();
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public Form $form() {
        return this.container.$form();
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public void $add(AndroidViewComponent androidViewComponent) {
        throw new UnsupportedOperationException("Map.$add() called");
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public List<? extends Component> getChildren() {
        return this.features;
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public void setChildWidth(AndroidViewComponent androidViewComponent, int i2) {
        throw new UnsupportedOperationException("Map.setChildWidth called");
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public void setChildHeight(AndroidViewComponent androidViewComponent, int i2) {
        throw new UnsupportedOperationException("Map.setChildHeight called");
    }

    public void removeFeature(MapFactory.MapFeature mapFeature) {
        this.features.remove(mapFeature);
        getMap().removeFeature(mapFeature);
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeatureContainer, java.lang.Iterable
    public Iterator<MapFactory.MapFeature> iterator() {
        return this.features.iterator();
    }

    void a(MapFactory.MapMarker mapMarker) {
        this.features.add(mapMarker);
        getMap().a(mapMarker);
    }

    void a(MapFactory.MapLineString mapLineString) {
        this.features.add(mapLineString);
        getMap().a(mapLineString);
    }

    void a(MapFactory.MapPolygon mapPolygon) {
        this.features.add(mapPolygon);
        getMap().a(mapPolygon);
    }

    void a(MapFactory.MapCircle mapCircle) {
        this.features.add(mapCircle);
        getMap().a(mapCircle);
    }

    void a(MapFactory.MapRectangle mapRectangle) {
        this.features.add(mapRectangle);
        getMap().a(mapRectangle);
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeatureContainer
    public void addFeature(MapFactory.MapFeature mapFeature) {
        mapFeature.accept(this.f771a, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a, reason: collision with other method in class */
    public void m122a(String str) {
        try {
            String strA = a(str);
            if (strA == null) {
                return;
            }
            processGeoJSON(str, strA);
        } catch (Exception e2) {
            Log.e(f767a, "Exception retreiving GeoJSON", e2);
            $form().dispatchErrorOccurredEvent(this, "LoadFromURL", -4, e2.toString());
        }
    }

    private String a(final String str) throws IOException {
        try {
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            uRLConnectionOpenConnection.connect();
            if (uRLConnectionOpenConnection instanceof HttpURLConnection) {
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                final int responseCode = httpURLConnection.getResponseCode();
                final String responseMessage = httpURLConnection.getResponseMessage();
                if (responseCode != 200) {
                    $form().runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.MapFeatureContainerBase.3
                        @Override // java.lang.Runnable
                        public void run() {
                            MapFeatureContainerBase.this.LoadError(str, responseCode, responseMessage);
                        }
                    });
                    httpURLConnection.disconnect();
                    return null;
                }
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(uRLConnectionOpenConnection.getInputStream(), "UTF-8"));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line);
                    sb.append("\n");
                } else {
                    bufferedReader.close();
                    return sb.toString();
                }
            }
        } catch (MalformedURLException unused) {
            $form().runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.MapFeatureContainerBase.4
                @Override // java.lang.Runnable
                public void run() {
                    MapFeatureContainerBase.this.LoadError(str, -1, MapFeatureContainerBase.f768b);
                }
            });
            return null;
        } catch (IOException unused2) {
            $form().runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.MapFeatureContainerBase.5
                @Override // java.lang.Runnable
                public void run() {
                    MapFeatureContainerBase.this.LoadError(str, -2, MapFeatureContainerBase.f769c);
                }
            });
            return null;
        }
    }

    protected void processGeoJSON(final String str, String str2) throws JSONException {
        String geoJSONType = GeoJSONUtil.getGeoJSONType(str2, f);
        if (!g.equals(geoJSONType) && !h.equals(geoJSONType)) {
            $form().runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.MapFeatureContainerBase.6
                @Override // java.lang.Runnable
                public void run() {
                    MapFeatureContainerBase.this.LoadError(str, -3, MapFeatureContainerBase.f770d);
                }
            });
        } else {
            final List<YailList> geoJSONFeatures = GeoJSONUtil.getGeoJSONFeatures(f767a, str2);
            $form().runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.MapFeatureContainerBase.7
                @Override // java.lang.Runnable
                public void run() {
                    MapFeatureContainerBase.this.GotFeatures(str, YailList.makeList(geoJSONFeatures));
                }
            });
        }
    }
}
