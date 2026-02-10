package com.google.appinventor.components.runtime;

import android.util.Log;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.Options;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.common.TransportMethod;
import com.google.appinventor.components.runtime.util.AsynchUtil;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.GeoJSONUtil;
import com.google.appinventor.components.runtime.util.GeometryUtil;
import com.google.appinventor.components.runtime.util.JsonUtil;
import com.google.appinventor.components.runtime.util.MapFactory;
import com.google.appinventor.components.runtime.util.YailDictionary;
import com.google.appinventor.components.runtime.util.YailList;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Array;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.jsoup.helper.HttpConnection;
import org.osmdroid.util.GeoPoint;

@SimpleObject
@UsesPermissions(permissionNames = "android.permission.INTERNET")
@DesignerComponent(category = ComponentCategory.MAPS, description = Navigation.a, iconName = "images/navigation.png", nonVisible = true, version = 2)
@UsesLibraries({"osmdroid.jar"})
/* loaded from: classes.dex */
public class Navigation extends AndroidNonvisibleComponent implements Component {
    public static final String OPEN_ROUTE_SERVICE_URL = "https://api.openrouteservice.org/v2/directions/";
    private static final String a = "Navigation";

    /* renamed from: a, reason: collision with other field name */
    private TransportMethod f792a;

    /* renamed from: a, reason: collision with other field name */
    private YailDictionary f793a;

    /* renamed from: a, reason: collision with other field name */
    private GeoPoint f794a;
    private String b;

    /* renamed from: b, reason: collision with other field name */
    private GeoPoint f795b;
    private String c;
    private String d;

    public Navigation(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.c = OPEN_ROUTE_SERVICE_URL;
        this.d = "en";
        this.f793a = YailDictionary.makeDictionary();
        this.b = "";
        this.f794a = new GeoPoint(0.0d, 0.0d);
        this.f795b = new GeoPoint(0.0d, 0.0d);
        this.f792a = TransportMethod.Foot;
    }

    @SimpleFunction(description = "Request directions from the routing service.")
    public void RequestDirections() {
        if (this.b.equals("")) {
            this.form.dispatchErrorOccurredEvent(this, "Authorization", ErrorMessages.ERROR_INVALID_API_KEY, new Object[0]);
            return;
        }
        final GeoPoint geoPoint = this.f794a;
        final GeoPoint geoPoint2 = this.f795b;
        final TransportMethod transportMethod = this.f792a;
        AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.Navigation.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Navigation.this.a(geoPoint, geoPoint2, transportMethod);
                } catch (IOException unused) {
                    Navigation.this.form.dispatchErrorOccurredEvent(Navigation.this, "RequestDirections", 0, new Object[0]);
                } catch (JSONException unused2) {
                    Navigation.this.form.dispatchErrorOccurredEvent(Navigation.this, "RequestDirections", 0, new Object[0]);
                }
            }
        });
    }

    @SimpleProperty(userVisible = false)
    public void ServiceURL(String str) {
        this.c = str;
    }

    @SimpleProperty(description = "API Key for Open Route Service.")
    @DesignerProperty(editorType = "string")
    public void ApiKey(String str) {
        this.b = str;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "0.0", editorType = PropertyTypeConstants.PROPERTY_TYPE_LATITUDE)
    public void StartLatitude(double d) {
        if (GeometryUtil.isValidLatitude(d)) {
            this.f794a.setLatitude(d);
        } else {
            getDispatchDelegate().dispatchErrorOccurredEvent(this, "StartLatitude", ErrorMessages.ERROR_INVALID_LATITUDE, Double.valueOf(d));
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The latitude of the start location.")
    public double StartLatitude() {
        return this.f794a.getLatitude();
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "0.0", editorType = PropertyTypeConstants.PROPERTY_TYPE_LONGITUDE)
    public void StartLongitude(double d) {
        if (GeometryUtil.isValidLongitude(d)) {
            this.f794a.setLongitude(d);
        } else {
            getDispatchDelegate().dispatchErrorOccurredEvent(this, "StartLongitude", ErrorMessages.ERROR_INVALID_LONGITUDE, Double.valueOf(d));
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The longitude of the start location.")
    public double StartLongitude() {
        return this.f794a.getLongitude();
    }

    @SimpleProperty(description = "Set the start location.")
    public void StartLocation(MapFactory.MapFeature mapFeature) {
        GeoPoint centroid = mapFeature.getCentroid();
        double latitude = centroid.getLatitude();
        double longitude = centroid.getLongitude();
        if (!GeometryUtil.isValidLatitude(latitude)) {
            getDispatchDelegate().dispatchErrorOccurredEvent(this, "SetStartLocation", ErrorMessages.ERROR_INVALID_LATITUDE, Double.valueOf(latitude));
        } else if (!GeometryUtil.isValidLongitude(longitude)) {
            getDispatchDelegate().dispatchErrorOccurredEvent(this, "SetStartLocation", ErrorMessages.ERROR_INVALID_LONGITUDE, Double.valueOf(longitude));
        } else {
            this.f794a.setCoords(latitude, longitude);
        }
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "0.0", editorType = PropertyTypeConstants.PROPERTY_TYPE_LATITUDE)
    public void EndLatitude(double d) {
        if (GeometryUtil.isValidLatitude(d)) {
            this.f795b.setLatitude(d);
        } else {
            getDispatchDelegate().dispatchErrorOccurredEvent(this, "EndLatitude", ErrorMessages.ERROR_INVALID_LATITUDE, Double.valueOf(d));
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The latitude of the end location.")
    public double EndLatitude() {
        return this.f795b.getLatitude();
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "0.0", editorType = PropertyTypeConstants.PROPERTY_TYPE_LONGITUDE)
    public void EndLongitude(double d) {
        if (GeometryUtil.isValidLongitude(d)) {
            this.f795b.setLongitude(d);
        } else {
            getDispatchDelegate().dispatchErrorOccurredEvent(this, "EndLongitude", ErrorMessages.ERROR_INVALID_LONGITUDE, Double.valueOf(d));
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The longitude of the end location.")
    public double EndLongitude() {
        return this.f795b.getLongitude();
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    @Options(TransportMethod.class)
    public String TransportationMethod() {
        return TransportationMethodAbstract().toUnderlyingValue();
    }

    public TransportMethod TransportationMethodAbstract() {
        return this.f792a;
    }

    public void TransportationMethodAbstract(TransportMethod transportMethod) {
        this.f792a = transportMethod;
    }

    @SimpleProperty(description = "The transportation method used for determining the route.")
    @DesignerProperty(defaultValue = "foot-walking", editorType = PropertyTypeConstants.PROPERTY_TYPE_NAVIGATION_METHOD)
    public void TransportationMethod(@Options(TransportMethod.class) String str) {
        TransportMethod transportMethodFromUnderlyingValue = TransportMethod.fromUnderlyingValue(str);
        if (transportMethodFromUnderlyingValue != null) {
            TransportationMethodAbstract(transportMethodFromUnderlyingValue);
        }
    }

    @SimpleProperty(description = "Set the end location.")
    public void EndLocation(MapFactory.MapFeature mapFeature) {
        GeoPoint centroid = mapFeature.getCentroid();
        double latitude = centroid.getLatitude();
        double longitude = centroid.getLongitude();
        if (!GeometryUtil.isValidLatitude(latitude)) {
            getDispatchDelegate().dispatchErrorOccurredEvent(this, "SetEndLocation", ErrorMessages.ERROR_INVALID_LATITUDE, Double.valueOf(latitude));
        } else if (!GeometryUtil.isValidLongitude(longitude)) {
            getDispatchDelegate().dispatchErrorOccurredEvent(this, "SetEndLocation", ErrorMessages.ERROR_INVALID_LONGITUDE, Double.valueOf(longitude));
        } else {
            this.f795b.setCoords(latitude, longitude);
        }
    }

    @SimpleProperty(description = "The language to use for textual directions.")
    @DesignerProperty(defaultValue = "en")
    public void Language(String str) {
        this.d = str;
    }

    @SimpleProperty
    public String Language() {
        return this.d;
    }

    @SimpleProperty(description = "Content of the last response as a dictionary.")
    public YailDictionary ResponseContent() {
        return this.f793a;
    }

    @SimpleEvent(description = "Event triggered when the Openrouteservice returns the directions.")
    public void GotDirections(YailList yailList, YailList yailList2, double d, double d2) {
        Log.d(a, "GotDirections");
        EventDispatcher.dispatchEvent(this, "GotDirections", yailList, yailList2, Double.valueOf(d), Double.valueOf(d2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(GeoPoint geoPoint, GeoPoint geoPoint2, TransportMethod transportMethod) throws JSONException, IOException {
        byte[] bytes;
        BufferedOutputStream bufferedOutputStream;
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.c + transportMethod.toUnderlyingValue() + "/geojson/").openConnection();
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestProperty(HttpConnection.CONTENT_TYPE, "application/json; charset=UTF-8");
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("Authorization", this.b);
        try {
            try {
                bytes = ("{\"coordinates\": " + JsonUtil.getJsonRepresentation(a(geoPoint, geoPoint2)) + ", \"language\": \"" + this.d + "\"}").getBytes("UTF-8");
                httpURLConnection.setFixedLengthStreamingMode(bytes.length);
                bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
            } catch (Exception e) {
                this.form.dispatchErrorOccurredEvent(this, "RequestDirections", ErrorMessages.ERROR_UNABLE_TO_REQUEST_DIRECTIONS, e.getMessage());
                e.printStackTrace();
            }
            try {
                bufferedOutputStream.write(bytes, 0, bytes.length);
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
                if (httpURLConnection.getResponseCode() != 200) {
                    this.form.dispatchErrorOccurredEvent(this, "RequestDirections", ErrorMessages.ERROR_ROUTING_SERVICE_ERROR, Integer.valueOf(httpURLConnection.getResponseCode()), httpURLConnection.getResponseMessage());
                    return;
                }
                String strA = a(httpURLConnection);
                Log.d(a, strA);
                final YailDictionary yailDictionary = (YailDictionary) JsonUtil.getObjectFromJson(strA, true);
                YailList yailList = (YailList) yailDictionary.get("features");
                if (yailList.size() > 0) {
                    YailDictionary yailDictionary2 = (YailDictionary) yailList.getObject(0);
                    YailDictionary yailDictionary3 = (YailDictionary) yailDictionary2.getObjectAtKeyPath(Arrays.asList("properties", "summary"));
                    final double dDoubleValue = ((Double) yailDictionary3.get("distance")).doubleValue();
                    final double dDoubleValue2 = ((Double) yailDictionary3.get(TypedValues.TransitionType.S_DURATION)).doubleValue();
                    final YailList yailListMakeList = YailList.makeList((List) m123a(yailDictionary2));
                    final YailList yailListA = a(yailDictionary2);
                    this.form.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.Navigation.2
                        @Override // java.lang.Runnable
                        public void run() {
                            Navigation.this.f793a = yailDictionary;
                            Navigation.this.GotDirections(yailListMakeList, yailListA, dDoubleValue, dDoubleValue2);
                        }
                    });
                } else {
                    this.form.dispatchErrorOccurredEvent(this, "RequestDirections", ErrorMessages.ERROR_NO_ROUTE_FOUND, new Object[0]);
                }
            } catch (Throwable th) {
                bufferedOutputStream.close();
                throw th;
            }
        } finally {
            httpURLConnection.disconnect();
        }
    }

    private static String a(HttpURLConnection httpURLConnection) throws IOException {
        String contentEncoding = httpURLConnection.getContentEncoding();
        if (contentEncoding == null) {
            contentEncoding = "UTF-8";
        }
        Log.d(a, Integer.toString(httpURLConnection.getResponseCode()));
        InputStreamReader inputStreamReader = new InputStreamReader(httpURLConnection.getInputStream(), contentEncoding);
        try {
            int contentLength = httpURLConnection.getContentLength();
            StringBuilder sb = contentLength != -1 ? new StringBuilder(contentLength) : new StringBuilder();
            char[] cArr = new char[1024];
            while (true) {
                int i = inputStreamReader.read(cArr);
                if (i != -1) {
                    sb.append(cArr, 0, i);
                } else {
                    return sb.toString();
                }
            }
        } finally {
            inputStreamReader.close();
        }
    }

    private Double[][] a(GeoPoint geoPoint, GeoPoint geoPoint2) {
        Double[][] dArr = (Double[][]) Array.newInstance((Class<?>) Double.class, 2, 2);
        dArr[0][0] = Double.valueOf(geoPoint.getLongitude());
        dArr[0][1] = Double.valueOf(geoPoint.getLatitude());
        dArr[1][0] = Double.valueOf(geoPoint2.getLongitude());
        dArr[1][1] = Double.valueOf(geoPoint2.getLatitude());
        return dArr;
    }

    private YailList a(YailDictionary yailDictionary) {
        return GeoJSONUtil.swapCoordinates((YailList) yailDictionary.getObjectAtKeyPath(Arrays.asList("geometry", "coordinates")));
    }

    /* renamed from: a, reason: collision with other method in class */
    private List<?> m123a(YailDictionary yailDictionary) {
        return YailDictionary.walkKeyPath(yailDictionary, Arrays.asList("properties", "segments", YailDictionary.ALL, "steps", YailDictionary.ALL, "instruction"));
    }
}
