package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.app.FragmentTransaction;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.LocationListener;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapFragment;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.UiSettings;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.GroundOverlayOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolygonOptions;
import com.google.android.gms.maps.model.TileOverlayOptions;
import com.google.android.gms.maps.model.UrlTileProvider;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.OnInitializeListener;
import com.google.appinventor.components.runtime.util.YailList;
import com.onesignal.OneSignalDbContract;
import gnu.math.DFloNum;
import gnu.math.IntNum;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

@SimpleObject
@UsesPermissions(permissionNames = "android.permission.WRITE_EXTERNAL_STORAGE, android.permission.ACCESS_NETWORK_STATE, android.permission.INTERNET, android.permission.ACCESS_COARSE_LOCATION, android.permission.ACCESS_FINE_LOCATION, com.google.android.providers.gsf.permission.READ_GSERVICES, android.permission.WRITE_EXTERNAL_STORAGE")
@DesignerComponent(category = ComponentCategory.MAPS, description = "Visible component that show information on Google map.", version = 1)
@UsesLibraries(libraries = "play-services-base.aar,play-services-tasks.jar,play-services-tasks.aar,play-services-maps.jar,play-services-maps.aar,play-services-location.jar,play-services-location.aar,play-services-places-placereport.jar,play-services-places-placereport.aar,play-services-basement.jar,play-services-basement.aar,gson-2.8.4.jar,play-services-base.jar,google-api-client.jar")
/* loaded from: classes.dex */
public class NiotronGoogleMaps extends AndroidViewComponent implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener, LocationListener, GoogleMap.OnCameraChangeListener, GoogleMap.OnInfoWindowClickListener, GoogleMap.OnMapClickListener, GoogleMap.OnMapLongClickListener, GoogleMap.OnMarkerClickListener, GoogleMap.OnMarkerDragListener, OnMapReadyCallback, OnPauseListener, OnResumeListener, OnInitializeListener {
    public static final double RADIUS_OF_EARTH_METERS = 6371009.0d;
    private static final double a = 1000000.0d;

    /* renamed from: a, reason: collision with other field name */
    private static final String f1003a = "NiotronGoogleMaps";

    /* renamed from: a, reason: collision with other field name */
    private float f1005a;

    /* renamed from: a, reason: collision with other field name */
    private int f1006a;

    /* renamed from: a, reason: collision with other field name */
    private final Activity f1007a;

    /* renamed from: a, reason: collision with other field name */
    private Bundle f1008a;

    /* renamed from: a, reason: collision with other field name */
    private final Handler f1009a;

    /* renamed from: a, reason: collision with other field name */
    private android.widget.LinearLayout f1010a;

    /* renamed from: a, reason: collision with other field name */
    private GoogleApiClient f1011a;

    /* renamed from: a, reason: collision with other field name */
    private GoogleMap f1012a;

    /* renamed from: a, reason: collision with other field name */
    private MapFragment f1013a;

    /* renamed from: a, reason: collision with other field name */
    private UiSettings f1014a;

    /* renamed from: a, reason: collision with other field name */
    private final Form f1015a;

    /* renamed from: a, reason: collision with other field name */
    private YailList f1016a;

    /* renamed from: a, reason: collision with other field name */
    private HashMap<com.google.android.gms.maps.model.Marker, Integer> f1017a;

    /* renamed from: a, reason: collision with other field name */
    private List<a> f1018a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f1019a;

    /* renamed from: b, reason: collision with other field name */
    private int f1020b;

    /* renamed from: b, reason: collision with other field name */
    private GoogleMap f1021b;

    /* renamed from: b, reason: collision with other field name */
    private final String f1022b;

    /* renamed from: b, reason: collision with other field name */
    private HashMap<Object, Integer> f1023b;

    /* renamed from: b, reason: collision with other field name */
    private boolean f1024b;

    /* renamed from: c, reason: collision with other field name */
    private int f1025c;

    /* renamed from: c, reason: collision with other field name */
    private HashMap<com.google.android.gms.maps.model.Polygon, Integer> f1026c;

    /* renamed from: c, reason: collision with other field name */
    private boolean f1027c;
    private int d;

    /* renamed from: d, reason: collision with other field name */
    private boolean f1028d;
    private int e;

    /* renamed from: e, reason: collision with other field name */
    private boolean f1029e;
    private int f;

    /* renamed from: f, reason: collision with other field name */
    private boolean f1030f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;

    /* renamed from: a, reason: collision with other field name */
    private static final AtomicInteger f1004a = new AtomicInteger(1);
    private static final AtomicInteger b = new AtomicInteger(1);
    private static final AtomicInteger c = new AtomicInteger(1);

    /* renamed from: a, reason: collision with other field name */
    private static final LocationRequest f1002a = LocationRequest.create().setInterval(5000).setFastestInterval(16).setPriority(100);

    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
    public void onConnectionFailed(ConnectionResult connectionResult) {
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public void onConnectionSuspended(int i) {
    }

    @Override // com.google.appinventor.components.runtime.util.OnInitializeListener
    public void onInitialize() {
    }

    public NiotronGoogleMaps(ComponentContainer componentContainer) throws PackageManager.NameNotFoundException, IOException {
        super(componentContainer);
        this.f1017a = new HashMap<>();
        this.f1006a = 1;
        this.f1019a = false;
        this.f1024b = true;
        this.f1027c = true;
        this.f1028d = true;
        this.f1029e = true;
        this.f1030f = true;
        this.f1020b = Component.COLOR_BLUE;
        this.g = false;
        this.h = false;
        this.i = false;
        this.j = false;
        this.f1023b = new HashMap<>();
        this.f1018a = new ArrayList(1);
        this.f1026c = new HashMap<>();
        this.f1005a = 2.0f;
        this.f1025c = -16777216;
        this.d = 0;
        this.e = 20;
        this.f = Color.HSVToColor(20, new float[]{0, 1.0f, 1.0f});
        this.f1009a = new Handler();
        this.k = false;
        this.f1007a = componentContainer.$context();
        Form form$form = componentContainer.$form();
        this.f1015a = form$form;
        this.f1008a = form$form.getOnCreateBundle();
        this.f1011a = new GoogleApiClient.Builder(this.f1007a, this, this).addApi(LocationServices.API).addConnectionCallbacks(this).addOnConnectionFailedListener(this).build();
        this.f1010a = new android.widget.LinearLayout(this.f1007a);
        this.f1010a.setId(a());
        this.f1022b = "map_" + System.currentTimeMillis();
        Log.i(f1003a, "map_tag:" + this.f1022b);
        e();
        f();
        MapFragment mapFragmentFindFragmentByTag = this.f1015a.getFragmentManager().findFragmentByTag(this.f1022b);
        this.f1013a = mapFragmentFindFragmentByTag;
        if (mapFragmentFindFragmentByTag == null) {
            this.f1013a = MapFragment.newInstance();
            FragmentTransaction fragmentTransactionBeginTransaction = this.f1015a.getFragmentManager().beginTransaction();
            Log.i(f1003a, "here before adding fragment");
            fragmentTransactionBeginTransaction.replace(this.f1010a.getId(), this.f1013a, this.f1022b);
            if (!componentContainer.$context().isFinishing()) {
                fragmentTransactionBeginTransaction.commit();
            }
        }
        m138a();
        componentContainer.$add(this);
        Width(-2);
        Height(-2);
        this.f1015a.registerForOnInitialize(this);
        this.f1015a.registerForOnResume(this);
        this.f1015a.registerForOnPause(this);
    }

    private static int a() {
        int i;
        int i2;
        do {
            i = b.get();
            i2 = i + 1;
            if (i2 > 16777215) {
                i2 = 1;
            }
        } while (!b.compareAndSet(i, i2));
        return i;
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent, com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty(description = "Sets the google map width")
    public void Width(int i) {
        if (i == -1) {
            i = -2;
        }
        super.Width(i);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent, com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty(description = "Sets the google map height")
    public void Height(int i) {
        if (i == -1) {
            i = -2;
        }
        super.Height(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a, reason: collision with other method in class */
    public void m138a() {
        if (this.f1021b == null) {
            this.k = false;
            Log.i(f1003a, "setUpMapIfNeeded. mMap is null");
            this.f1013a.getMapAsync(this);
            return;
        }
        this.k = true;
    }

    public void onMapReady(GoogleMap googleMap) {
        Log.i(f1003a, "Yes, we have a google map...");
        this.k = true;
        this.f1021b = googleMap;
        m141c();
    }

    /* renamed from: b, reason: collision with other method in class */
    private void m140b() {
        if (this.f1011a == null) {
            this.f1011a = new GoogleApiClient.Builder(this.f1007a, this, this).addApi(LocationServices.API).addConnectionCallbacks(this).addOnConnectionFailedListener(this).build();
        }
    }

    /* renamed from: c, reason: collision with other method in class */
    private void m141c() {
        Log.i(f1003a, "in setUpMap()");
        this.f1021b.setOnMarkerClickListener(this);
        this.f1021b.setOnInfoWindowClickListener(this);
        this.f1021b.setOnMarkerDragListener(this);
        d();
        MapIsReady();
    }

    private void d() {
        GoogleMap googleMap;
        if (this.f1014a != null || (googleMap = this.f1021b) == null) {
            return;
        }
        UiSettings uiSettings = googleMap.getUiSettings();
        this.f1014a = uiSettings;
        uiSettings.setCompassEnabled(this.f1024b);
        this.f1014a.setRotateGesturesEnabled(this.f1027c);
        this.f1014a.setScrollGesturesEnabled(this.f1028d);
        this.f1014a.setZoomControlsEnabled(this.f1029e);
        this.f1014a.setZoomGesturesEnabled(this.f1030f);
    }

    @SimpleFunction(description = "Enables/disables the compass widget on the map's ui. Call this only after event \"MapIsReady\" is received")
    public void EnableCompass(boolean z) {
        if (this.k) {
            if (this.f1014a == null) {
                d();
            }
            this.f1024b = z;
            this.f1014a.setCompassEnabled(z);
        }
    }

    @SimpleProperty(description = "Indicates whether the compass widget is currently enabled in the map ui")
    public boolean CompassEnabled() {
        return this.f1014a.isCompassEnabled();
    }

    @SimpleFunction(description = "Enables/disables the capability to rotate a map on the ui. Call this only after the event \"MapIsReady\" is received.")
    public void EnableRotate(boolean z) {
        if (this.k) {
            if (this.f1014a == null) {
                d();
            }
            this.f1027c = z;
            this.f1014a.setRotateGesturesEnabled(z);
        }
    }

    @SimpleProperty(description = "Indicates whether the capability to rotate a map on the ui is currently enabled")
    public boolean RotateEnabled() {
        return this.f1014a.isRotateGesturesEnabled();
    }

    @SimpleFunction(description = "Enables/disables the capability to scroll a map on the ui. Call this only after the event \"MapIsReady\" is received")
    public void EnableScroll(boolean z) {
        if (this.k) {
            if (this.f1014a == null) {
                d();
            }
            this.f1028d = z;
            this.f1014a.setScrollGesturesEnabled(z);
        }
    }

    @SimpleProperty(description = "Indicates whether the capability to scroll a map on the ui is currently enabled")
    public boolean ScrollEnabled() {
        return this.f1014a.isScrollGesturesEnabled();
    }

    @SimpleFunction(description = "Enables/disables the zoom widget on the map's ui. Call this only after the event \"MapIsReady\" is received")
    public void EnableZoomControl(boolean z) {
        if (this.f1014a == null) {
            d();
        }
        this.f1029e = z;
        this.f1014a.setZoomControlsEnabled(z);
    }

    @SimpleProperty(description = "Indicates whether the zoom widget on the map ui is currently enabled")
    public boolean ZoomControlEnabled() {
        return this.f1014a.isZoomControlsEnabled();
    }

    @SimpleFunction(description = "Enables/disables zoom gesture on the map ui. Call this only after the event  \"MapIsReady\" is received. ")
    public void EnableZoomGesture(boolean z) {
        if (this.k) {
            if (this.f1014a == null) {
                d();
            }
            this.f1030f = z;
            this.f1014a.setZoomGesturesEnabled(z);
        }
    }

    @SimpleProperty(description = "Indicates whether the zoom gesture is currently enabled")
    public boolean ZoomGestureEnabled() {
        return this.f1014a.isZoomGesturesEnabled();
    }

    @SimpleEvent(description = "Indicates that the map has been rendered and ready for adding markers or changing other settings. Please add or updating markers within this event")
    public void MapIsReady() {
        Log.i(f1003a, "Map is ready for adding markers and other setting");
        this.k = true;
        EventDispatcher.dispatchEvent(this, "MapIsReady", new Object[0]);
    }

    private void e() {
        int iIsGooglePlayServicesAvailable = GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(this.f1007a);
        Log.i(f1003a, "googlePlayServicesAvailable:" + iIsGooglePlayServicesAvailable);
        if (iIsGooglePlayServicesAvailable == 1) {
            this.f1015a.dispatchErrorOccurredEvent(this, "checkGooglePlayServiceSDK", ErrorMessages.ERROR_GOOGLE_PLAY_NOT_INSTALLED, new Object[0]);
            return;
        }
        if (iIsGooglePlayServicesAvailable == 2) {
            this.f1015a.dispatchErrorOccurredEvent(this, "checkGooglePlayServiceSDK", ErrorMessages.ERROR_GOOGLE_PLAY_SERVICE_UPDATE_REQUIRED, new Object[0]);
        } else if (iIsGooglePlayServicesAvailable == 3) {
            this.f1015a.dispatchErrorOccurredEvent(this, "checkGooglePlayServiceSDK", ErrorMessages.ERROR_GOOGLE_PLAY_DISABLED, new Object[0]);
        } else {
            if (iIsGooglePlayServicesAvailable != 9) {
                return;
            }
            this.f1015a.dispatchErrorOccurredEvent(this, "checkGooglePlayServiceSDK", ErrorMessages.ERROR_GOOGLE_PLAY_INVALID, new Object[0]);
        }
    }

    private void f() throws PackageManager.NameNotFoundException {
        try {
            this.f1007a.getPackageManager().getApplicationInfo("com.google.android.apps.maps", 0);
        } catch (PackageManager.NameNotFoundException unused) {
            this.f1015a.dispatchErrorOccurredEvent(this, "checkGoogleMapInstalled", ErrorMessages.ERROR_GOOGLE_MAP_NOT_INSTALLED, new Object[0]);
        }
    }

    @SimpleFunction(description = "Create a circle overlay on the map UI with specified latitude and longitude for center. \"hue\" (min 0, max 360) and \"alpha\" (min 0, max 255) are used to set color and transparency level of the circle, \"strokeWidth\" and \"strokeColor\" are for the perimeter of the circle. Returning a unique id of the circle for future reference to events raised by moving this circle. If the circle isset to be draggable, two default markers will appear on the map: one in the center of the circle, another on the perimeter.")
    public int AddCircle(double d, double d2, double d3, int i, float f, float f2, int i2, boolean z) {
        int iC = c();
        int iHSVToColor = Color.HSVToColor(i, new float[]{f, 1.0f, 1.0f});
        if (z) {
            a aVar = new a(new LatLng(d, d2), d3, f2, i2, iHSVToColor);
            this.f1018a.add(aVar);
            this.f1023b.put(aVar, Integer.valueOf(iC));
        } else {
            this.f1023b.put(this.f1021b.addCircle(new CircleOptions().center(new LatLng(d, d2)).radius(d3).strokeWidth(f2).strokeColor(i2).fillColor(iHSVToColor)), Integer.valueOf(iC));
        }
        return iC;
    }

    /* renamed from: a, reason: collision with other method in class */
    private Object m136a(int i) {
        Object objA = a(this.f1023b, (HashMap<Object, Integer>) Integer.valueOf(i));
        if (objA != null) {
            return objA;
        }
        this.f1015a.dispatchErrorOccurredEvent(this, "getCircleIfExisted", ErrorMessages.ERROR_GOOGLE_MAP_CIRCLE_NOT_EXIST, Integer.toString(i));
        return null;
    }

    @SimpleFunction(description = "Remove a circle for the map. Returns true if successfully removed, false if the circle does not exist with the specified id")
    public boolean RemoveCircle(int i) {
        Object objA = a(this.f1023b, (HashMap<Object, Integer>) Integer.valueOf(i));
        if (objA == null) {
            return false;
        }
        if (objA instanceof a) {
            ((a) objA).removeFromMap();
            this.f1018a.remove(objA);
        }
        if (objA instanceof com.google.android.gms.maps.model.Circle) {
            ((com.google.android.gms.maps.model.Circle) objA).remove();
        }
        this.f1023b.remove(objA);
        return true;
    }

    @SimpleFunction(description = "Set the property of an existing circle. Properties include: \"alpha\"(number, value ranging from 0~255), \"color\" (nimber, hue value ranging 0~360), \"radius\"(number in meters)")
    public void UpdateCircle(int i, String str, Object obj) {
        Log.i(f1003a, "inputs: " + i + "," + str + ", " + obj);
        float[] fArr = new float[3];
        Object objM136a = m136a(i);
        if (objM136a != null) {
            com.google.android.gms.maps.model.Circle circle = objM136a instanceof a ? ((a) objM136a).getCircle() : null;
            if (objM136a instanceof com.google.android.gms.maps.model.Circle) {
                circle = (com.google.android.gms.maps.model.Circle) objM136a;
            }
            try {
                Float fValueOf = Float.valueOf(Float.parseFloat(obj.toString()));
                if (str.equals("alpha")) {
                    Color.colorToHSV(circle.getFillColor(), fArr);
                    circle.setFillColor(Color.HSVToColor(Integer.valueOf(fValueOf.intValue()).intValue(), fArr));
                }
                if (str.equals("color")) {
                    circle.setFillColor(Color.HSVToColor(Color.alpha(circle.getFillColor()), new float[]{fValueOf.floatValue(), 1.0f, 1.0f}));
                }
                if (str.equals("radius")) {
                    circle.setRadius(fValueOf.floatValue());
                    if (objM136a instanceof a) {
                        com.google.android.gms.maps.model.Marker centerMarker = ((a) objM136a).getCenterMarker();
                        ((a) objM136a).getRadiusMarker().remove();
                        ((a) objM136a).setRadiusMarker(this.f1021b.addMarker(new MarkerOptions().position(b(centerMarker.getPosition(), fValueOf.floatValue())).draggable(true).icon(BitmapDescriptorFactory.defaultMarker(210.0f))));
                        return;
                    }
                    return;
                }
                return;
            } catch (NumberFormatException unused) {
                this.f1015a.dispatchErrorOccurredEvent(this, "UpdateCircle", ErrorMessages.ERROR_GOOGLE_MAP_INVALID_INPUT, obj.toString());
                return;
            }
        }
        this.f1015a.dispatchErrorOccurredEvent(this, "UpdateCircle", ErrorMessages.ERROR_GOOGLE_MAP_CIRCLE_NOT_EXIST, Integer.valueOf(i));
    }

    @SimpleFunction(description = "Get all circles Ids. A short cut to get all the references for the eixisting circles")
    public YailList GetAllCircleIDs() {
        return YailList.makeList(this.f1023b.values());
    }

    @SimpleEvent(description = "Event been raised after the action of moving a draggable circle is finished. Possible a user drag the center of the circle or drag the radius marker of the circle")
    public void FinishedDraggingCircle(final int i, final double d, final double d2, final double d3) {
        this.f1007a.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronGoogleMaps.1
            @Override // java.lang.Runnable
            public void run() {
                Log.i(NiotronGoogleMaps.f1003a, "a draggable circle:" + i + "finished been dragged");
                EventDispatcher.dispatchEvent(NiotronGoogleMaps.this, "FinishedDraggingCircle", Integer.valueOf(i), Double.valueOf(d), Double.valueOf(d2), Double.valueOf(d3));
            }
        });
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.f1010a;
    }

    @Override // com.google.appinventor.components.runtime.OnResumeListener
    public void onResume() {
        Log.i(f1003a, "in onResume...Google Map redraw");
        if (this.f1019a) {
            m140b();
            this.f1011a.connect();
        }
        m138a();
        this.l = true;
    }

    private void g() {
        this.f1013a = MapFragment.newInstance();
        this.f1009a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronGoogleMaps.5
            @Override // java.lang.Runnable
            public void run() {
                if (NiotronGoogleMaps.this.f1013a != null) {
                    FragmentTransaction fragmentTransactionBeginTransaction = NiotronGoogleMaps.this.f1015a.getFragmentManager().beginTransaction();
                    fragmentTransactionBeginTransaction.add(NiotronGoogleMaps.this.f1010a.getId(), NiotronGoogleMaps.this.f1013a, NiotronGoogleMaps.this.f1022b);
                    fragmentTransactionBeginTransaction.commit();
                    NiotronGoogleMaps.this.m138a();
                    return;
                }
                NiotronGoogleMaps.this.f1009a.post(this);
            }
        });
    }

    @SimpleFunction(description = "Enable or disable my location widget control for Google Map. One can call GetMyLocation() to obtain the current location after enable this.\"")
    public void EnableMyLocation(boolean z) {
        Log.i(f1003a, "@EnableMyLocation:" + z);
        if (this.f1019a != z) {
            this.f1019a = z;
        }
        GoogleMap googleMap = this.f1021b;
        if (googleMap != null) {
            googleMap.setMyLocationEnabled(z);
            if (z) {
                m140b();
                this.f1011a.connect();
            } else {
                this.f1011a.disconnect();
            }
        }
    }

    @SimpleProperty(description = "Indicates whether my locaiton UI control is currently enabled for the Google map.")
    public boolean MyLocationEnabled() {
        return this.f1019a;
    }

    @SimpleFunction(description = "Get current location using Google Map Service. Return a YailList with first item beingthe latitude, the second item being the longitude, and last time being the accuracy of the reading.")
    public YailList GetMyLocation() {
        ArrayList arrayList = new ArrayList();
        GoogleApiClient googleApiClient = this.f1011a;
        if (googleApiClient != null && googleApiClient.isConnected()) {
            Log.i(f1003a, "client is connected");
            Location lastLocation = LocationServices.FusedLocationApi.getLastLocation(this.f1011a);
            arrayList.add(Double.valueOf(lastLocation.getLatitude()));
            arrayList.add(Double.valueOf(lastLocation.getLongitude()));
            arrayList.add(Float.valueOf(lastLocation.getAccuracy()));
        }
        return YailList.makeList((List) arrayList);
    }

    @SimpleFunction(description = "Set the layer of Google map. Default layer is \"normal\", other choices including \"hybrid\",\"satellite\", and \"terrain\" ")
    public void SetMapType(String str) {
        if (str.equals("normal")) {
            this.f1006a = 1;
        } else if (str.equals("hybrid")) {
            this.f1006a = 4;
        } else if (str.equals("satellite")) {
            this.f1006a = 2;
        } else if (str.equals("terrain")) {
            this.f1006a = 3;
        } else {
            Log.i(f1003a, "Error setting layer with name " + str);
            this.f1015a.dispatchErrorOccurredEvent(this, "SetMapType", ErrorMessages.ERROR_GOOGLE_MAP_INVALID_INPUT, str + " is not the correct type");
        }
        GoogleMap googleMap = this.f1021b;
        if (googleMap != null) {
            googleMap.setMapType(this.f1006a);
        }
    }

    @SimpleFunction(description = "Enable/Disable to listen to map's click event")
    public void EnableMapClickListener(boolean z) {
        Log.i(f1003a, "@EnableMapClickListener:" + z);
        if (this.h != z) {
            this.h = z;
        }
        if (this.f1021b != null) {
            Log.i(f1003a, "enable map listener?: " + z);
            this.f1021b.setOnMapClickListener(z ? this : null);
        }
    }

    @SimpleProperty(description = "Indicates if the mapClick event listener is currently enabled")
    public boolean MapClickListenerEnabled() {
        return this.h;
    }

    @SimpleFunction(description = "Enable/disable to listen to map's long click event")
    public void EnableMapLongClickListener(boolean z) {
        Log.i(f1003a, "@EnableMapLongClickListener:" + z);
        if (this.i != z) {
            this.i = z;
        }
        if (this.f1021b != null) {
            Log.i(f1003a, "enable long click listener?:" + z);
            this.f1021b.setOnMapLongClickListener(z ? this : null);
        }
    }

    @SimpleProperty(description = "Indicates if the map longClick listener is currently enabled")
    public boolean MapLongClickListenerEnabled() {
        return this.i;
    }

    @SimpleFunction(description = "Enable/Disable to listen to map's camera position changed event")
    public void EnableMapCameraPosChangeListener(boolean z) {
        Log.i(f1003a, "@EnableMapCameraPosChangeListener:" + z);
        if (this.j != z) {
            this.j = z;
        }
        if (this.f1021b != null) {
            Log.i(f1003a, "enable cameraChangedListener?:" + z);
            this.f1021b.setOnCameraChangeListener(z ? this : null);
        }
    }

    @SimpleProperty(description = "Indicates if the map camera's position changed listener is currently enabled")
    public boolean MapCameraChangedListenerEnabled() {
        return this.j;
    }

    @SimpleProperty(description = "Indicates the current map type")
    public String MapType() {
        int i = this.f1006a;
        if (i == 1) {
            return "normal";
        }
        if (i == 2) {
            return "satellite";
        }
        if (i == 3) {
            return "terrain";
        }
        if (i != 4) {
            return null;
        }
        return "hybrid";
    }

    @SimpleFunction(description = "Adding a list of YailLists for markers. The representation of a maker in the inner YailList is composed of: lat(double) [required], long(double) [required], Color, title(String), snippet(String), draggable(boolean). Return a list of unqiue ids for the added  markers. Note that the markers ids are not meant to persist after  the app is closed, but for temporary references to the markers within the program only. Return an empty list if any error happen in the input")
    public YailList AddMarkers(YailList yailList) {
        float[] fArr;
        Double dValueOf;
        Double dValueOf2;
        String str;
        String string;
        boolean zBooleanValue;
        float[] fArr2 = new float[3];
        ArrayList arrayList = new ArrayList();
        Object[] array = yailList.toArray();
        int length = array.length;
        int i = 0;
        int i2 = 0;
        while (i2 < length) {
            Object obj = array[i2];
            if (obj instanceof YailList) {
                Log.i(f1003a, "interior YailLiat");
                YailList yailList2 = (YailList) obj;
                boolean z = yailList2.size() >= 2;
                Object object = yailList2.getObject(i);
                Object object2 = yailList2.getObject(1);
                Log.i(f1003a, "Type: " + object.getClass());
                Log.i(f1003a, "Type: " + object2.getClass());
                float[] fArr3 = fArr2;
                Double d = new Double(0.0d);
                Double d2 = new Double(0.0d);
                if ((object instanceof DFloNum) && (object2 instanceof DFloNum)) {
                    dValueOf = Double.valueOf(((DFloNum) object).doubleValue());
                    dValueOf2 = Double.valueOf(((DFloNum) object2).doubleValue());
                } else {
                    dValueOf = d;
                    dValueOf2 = d2;
                    z = false;
                }
                if (dValueOf.doubleValue() < -90.0d || dValueOf.doubleValue() > 90.0d || dValueOf2.doubleValue() < -180.0d || dValueOf2.doubleValue() > 180.0d) {
                    z = false;
                }
                int iIntValue = this.f1020b;
                boolean z2 = this.g;
                if (yailList2.size() >= 3) {
                    str = "Value: ";
                    Log.i(f1003a, "Type: " + yailList2.getObject(2).getClass());
                    Log.i(f1003a, str + yailList2.getObject(2).toString());
                    if (yailList2.getObject(2) instanceof IntNum) {
                        iIntValue = ((IntNum) yailList2.getObject(2)).intValue();
                    } else {
                        z = false;
                    }
                } else {
                    str = "Value: ";
                }
                String string2 = "";
                boolean z3 = z;
                if (yailList2.size() >= 4) {
                    Log.i(f1003a, "Type: " + yailList2.getObject(3).getClass());
                    Log.i(f1003a, str + yailList2.getObject(3).toString());
                    string = yailList2.getObject(3).toString();
                } else {
                    string = "";
                }
                if (yailList2.size() >= 5) {
                    Log.i(f1003a, "Type: " + yailList2.getObject(4).getClass());
                    Log.i(f1003a, str + yailList2.getObject(4).toString());
                    string2 = yailList2.getObject(4).toString();
                }
                if (yailList2.size() >= 6) {
                    Log.i(f1003a, "Type: " + yailList2.getObject(5).getClass());
                    Log.i(f1003a, str + yailList2.getObject(5).toString());
                    if (yailList2.getObject(5) instanceof Boolean) {
                        zBooleanValue = ((Boolean) yailList2.getObject(5)).booleanValue();
                        fArr = fArr3;
                    } else {
                        fArr = fArr3;
                        zBooleanValue = z2;
                        z3 = false;
                    }
                } else {
                    fArr = fArr3;
                    zBooleanValue = z2;
                }
                Color.colorToHSV(iIntValue, fArr);
                if (z3) {
                    int iB = b();
                    arrayList.add(Integer.valueOf(iB));
                    a(dValueOf, dValueOf2, iB, fArr[0], string, string2, zBooleanValue);
                }
            } else {
                fArr = fArr2;
                this.f1015a.dispatchErrorOccurredEvent(this, "AddMarkers", ErrorMessages.ERROR_GOOGLE_MAP_INVALID_INPUT, "marker is not represented as list");
            }
            i2++;
            fArr2 = fArr;
            i = 0;
        }
        return YailList.makeList((List) arrayList);
    }

    private static int b() {
        return c.incrementAndGet();
    }

    private static int c() {
        return f1004a.incrementAndGet();
    }

    private int a(Double d, Double d2, int i, float f, String str, String str2, boolean z) {
        Log.i(f1003a, "@addMarkerToMap");
        LatLng latLng = new LatLng(d.doubleValue(), d2.doubleValue());
        if (this.f1021b == null) {
            m138a();
        }
        com.google.android.gms.maps.model.Marker markerAddMarker = this.f1021b.addMarker(new MarkerOptions().position(latLng).icon(BitmapDescriptorFactory.defaultMarker(f)));
        if (!str.isEmpty()) {
            markerAddMarker.setTitle(str);
        }
        if (!str2.isEmpty()) {
            markerAddMarker.setSnippet(str2);
        }
        markerAddMarker.setDraggable(z);
        this.f1017a.put(markerAddMarker, Integer.valueOf(i));
        return i;
    }

    @SimpleFunction(description = "Add a list of markers composed of name-value pairs. Name fields for a marker are: \"lat\" (type double) [required], \"lng\"(type double) [required], \"color\"(type int)[in hue value ranging from 0~360], \"title\"(type String), \"snippet\"(type String), \"draggable\"(type boolean)")
    public YailList GetMarkers() {
        return this.f1016a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0165 A[Catch: JsonSyntaxException -> 0x023c, TRY_ENTER, TryCatch #4 {JsonSyntaxException -> 0x023c, blocks: (B:56:0x0180, B:65:0x01a9, B:70:0x01bc, B:74:0x01cb, B:80:0x01e5, B:78:0x01da, B:73:0x01c3, B:69:0x01b4, B:64:0x01a3, B:59:0x018e, B:55:0x0165), top: B:115:0x01e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x018e A[Catch: JsonSyntaxException -> 0x023c, TryCatch #4 {JsonSyntaxException -> 0x023c, blocks: (B:56:0x0180, B:65:0x01a9, B:70:0x01bc, B:74:0x01cb, B:80:0x01e5, B:78:0x01da, B:73:0x01c3, B:69:0x01b4, B:64:0x01a3, B:59:0x018e, B:55:0x0165), top: B:115:0x01e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a3 A[Catch: JsonSyntaxException -> 0x023c, TryCatch #4 {JsonSyntaxException -> 0x023c, blocks: (B:56:0x0180, B:65:0x01a9, B:70:0x01bc, B:74:0x01cb, B:80:0x01e5, B:78:0x01da, B:73:0x01c3, B:69:0x01b4, B:64:0x01a3, B:59:0x018e, B:55:0x0165), top: B:115:0x01e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b4 A[Catch: JsonSyntaxException -> 0x023c, TRY_ENTER, TryCatch #4 {JsonSyntaxException -> 0x023c, blocks: (B:56:0x0180, B:65:0x01a9, B:70:0x01bc, B:74:0x01cb, B:80:0x01e5, B:78:0x01da, B:73:0x01c3, B:69:0x01b4, B:64:0x01a3, B:59:0x018e, B:55:0x0165), top: B:115:0x01e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01c3 A[Catch: JsonSyntaxException -> 0x023c, TryCatch #4 {JsonSyntaxException -> 0x023c, blocks: (B:56:0x0180, B:65:0x01a9, B:70:0x01bc, B:74:0x01cb, B:80:0x01e5, B:78:0x01da, B:73:0x01c3, B:69:0x01b4, B:64:0x01a3, B:59:0x018e, B:55:0x0165), top: B:115:0x01e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01d5 A[Catch: JsonSyntaxException -> 0x0130, TRY_ENTER, TRY_LEAVE, TryCatch #9 {JsonSyntaxException -> 0x0130, blocks: (B:30:0x00e5, B:76:0x01d5, B:38:0x0119, B:39:0x0121), top: B:124:0x00e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01da A[Catch: JsonSyntaxException -> 0x023c, TRY_ENTER, TryCatch #4 {JsonSyntaxException -> 0x023c, blocks: (B:56:0x0180, B:65:0x01a9, B:70:0x01bc, B:74:0x01cb, B:80:0x01e5, B:78:0x01da, B:73:0x01c3, B:69:0x01b4, B:64:0x01a3, B:59:0x018e, B:55:0x0165), top: B:115:0x01e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0240  */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v9 */
    @com.google.appinventor.components.annotations.SimpleFunction(description = "Adding a list of markers that are represented as JsonArray.  The inner JsonObject represents a markerand is composed of name-value pairs. Name fields for a marker are: \"lat\" (type double) [required], \"lng\"(type double) [required], \"color\"(type int)[in hue value ranging from 0~360], \"title\"(type String), \"snippet\"(type String), \"draggable\"(type boolean)")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void AddMarkersFromJson(java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.appinventor.components.runtime.NiotronGoogleMaps.AddMarkersFromJson(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x029e A[SYNTHETIC] */
    @com.google.appinventor.components.annotations.SimpleFunction(description = "Adding a list of YailList for markers. The inner YailList represents a marker and is composed of lat(Double) [required], long(Double) [required], color(int)[in hue value ranging from 0-360], title(String), snippet(String), draggable(boolean). Return a list of unique ids for the markers that are added")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.appinventor.components.runtime.util.YailList AddMarkersHue(com.google.appinventor.components.runtime.util.YailList r24) {
        /*
            Method dump skipped, instructions count: 704
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.appinventor.components.runtime.NiotronGoogleMaps.AddMarkersHue(com.google.appinventor.components.runtime.util.YailList):com.google.appinventor.components.runtime.util.YailList");
    }

    @SimpleFunction(description = "Set the property of a marker, note that the marker has to be added first or else will throw an exception! Properties include: \"color\"(hue value ranging from 0~360), \"title\", \"snippet\", \"draggable\"(give either true or false as the value).")
    public void UpdateMarker(int i, String str, Object obj) {
        String strTrim = str.trim();
        String strTrim2 = obj.toString().trim();
        Log.i(f1003a, "@UpdateMarker");
        Log.i(f1003a, "markerId:" + i);
        Log.i(f1003a, "prop:" + str);
        Log.i(f1003a, "value:" + obj);
        com.google.android.gms.maps.model.Marker markerA = a(i);
        Log.i(f1003a, "marker?:" + markerA);
        if (markerA != null) {
            if (strTrim.equals("color")) {
                Log.i(f1003a, "we are changing color");
                Float f = new Float(strTrim2);
                if (f.floatValue() < 0.0f || f.floatValue() > 360.0f) {
                    this.f1015a.dispatchErrorOccurredEvent(this, "UpdateMarker", ErrorMessages.ERROR_GOOGLE_MAP_INVALID_INPUT, f.toString());
                } else {
                    markerA.setIcon(BitmapDescriptorFactory.defaultMarker(new Float(strTrim2).floatValue()));
                }
            }
            if (strTrim.equals(OneSignalDbContract.NotificationTable.COLUMN_NAME_TITLE)) {
                Log.i(f1003a, "we are changing title");
                markerA.setTitle(strTrim2);
            }
            if (strTrim.equals("snippet")) {
                Log.i(f1003a, "we are changing snippet");
                markerA.setSnippet(strTrim2);
            }
            if (strTrim.equals("draggable")) {
                Log.i(f1003a, "we are changing draggable");
                markerA.setDraggable(new Boolean(strTrim2).booleanValue());
            }
        }
    }

    @SimpleFunction(description = "Get all the existing markers's Ids")
    public YailList GetAllMarkerID() {
        return YailList.makeList(this.f1017a.values());
    }

    private com.google.android.gms.maps.model.Marker a(int i) {
        com.google.android.gms.maps.model.Marker marker = (com.google.android.gms.maps.model.Marker) a(this.f1017a, (HashMap<com.google.android.gms.maps.model.Marker, Integer>) Integer.valueOf(i));
        if (marker.equals((Object) null)) {
            this.f1015a.dispatchErrorOccurredEvent(this, "getMarkerIfExisted", ErrorMessages.ERROR_GOOGLE_MAP_MARKER_NOT_EXIST, Integer.toString(i));
        }
        return marker;
    }

    @SimpleFunction(description = "Remove a marker from the map")
    public void RemoveMarker(int i) {
        com.google.android.gms.maps.model.Marker markerA = a(i);
        if (markerA != null) {
            this.f1017a.remove(markerA);
            markerA.remove();
        }
    }

    public void onMarkerDrag(com.google.android.gms.maps.model.Marker marker) {
        Log.i(f1003a, "Dragging M:" + marker);
        Integer num = this.f1017a.get(marker);
        if (num != null) {
            LatLng position = marker.getPosition();
            OnMarkerDrag(num.intValue(), position.latitude, position.longitude);
        }
        for (a aVar : this.f1018a) {
            if (aVar.getCenterMarker().equals(marker) || aVar.getRadiusMarker().equals(marker)) {
                aVar.onMarkerMoved(marker);
            }
        }
    }

    public void onMarkerDragEnd(com.google.android.gms.maps.model.Marker marker) {
        Integer num = this.f1017a.get(marker);
        if (num != null) {
            LatLng position = marker.getPosition();
            OnMarkerDragEnd(num.intValue(), position.latitude, position.longitude);
        }
        for (a aVar : this.f1018a) {
            if (aVar.getCenterMarker().equals(marker) || aVar.getRadiusMarker().equals(marker)) {
                aVar.onMarkerMoved(marker);
                int iIntValue = this.f1023b.get(aVar).intValue();
                LatLng position2 = aVar.getCenterMarker().getPosition();
                FinishedDraggingCircle(iIntValue, position2.latitude, position2.longitude, aVar.getRadius().doubleValue());
            }
        }
    }

    public void onMarkerDragStart(com.google.android.gms.maps.model.Marker marker) {
        Integer num = this.f1017a.get(marker);
        if (num != null) {
            LatLng position = marker.getPosition();
            OnMarkerDragStart(num.intValue(), position.latitude, position.longitude);
        }
        for (a aVar : this.f1018a) {
            if (aVar.getCenterMarker().equals(marker) || aVar.getRadiusMarker().equals(marker)) {
                aVar.onMarkerMoved(marker);
            }
        }
    }

    @SimpleEvent(description = "When a marker starts been dragged")
    public void OnMarkerDragStart(final int i, final double d, final double d2) {
        this.f1007a.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronGoogleMaps.6
            @Override // java.lang.Runnable
            public void run() {
                Log.i(NiotronGoogleMaps.f1003a, "a marker:" + i + "starts been dragged");
                EventDispatcher.dispatchEvent(NiotronGoogleMaps.this, "OnMarkerDragStart", Integer.valueOf(i), Double.valueOf(d), Double.valueOf(d2));
            }
        });
    }

    @SimpleEvent(description = "When a marker is been dragged")
    public void OnMarkerDrag(final int i, final double d, final double d2) {
        this.f1007a.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronGoogleMaps.7
            @Override // java.lang.Runnable
            public void run() {
                Log.i(NiotronGoogleMaps.f1003a, "a marker:" + i + "is been dragged");
                EventDispatcher.dispatchEvent(NiotronGoogleMaps.this, "OnMarkerDrag", Integer.valueOf(i), Double.valueOf(d), Double.valueOf(d2));
            }
        });
    }

    @SimpleEvent(description = "When the user drags a marker and finish the action, returning marker's id and it's latest position")
    public void OnMarkerDragEnd(final int i, final double d, final double d2) {
        this.f1007a.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronGoogleMaps.8
            @Override // java.lang.Runnable
            public void run() {
                Log.i(NiotronGoogleMaps.f1003a, "a marker:" + i + "finishes been dragged");
                EventDispatcher.dispatchEvent(NiotronGoogleMaps.this, "OnMarkerDragEnd", Integer.valueOf(i), Double.valueOf(d), Double.valueOf(d2));
            }
        });
    }

    @SimpleEvent(description = "When a marker is clicked")
    public void OnMarkerClick(final int i, final double d, final double d2) {
        this.f1007a.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronGoogleMaps.9
            @Override // java.lang.Runnable
            public void run() {
                Log.i(NiotronGoogleMaps.f1003a, "a marker:" + i + "is clicked");
                EventDispatcher.dispatchEvent(NiotronGoogleMaps.this, "OnMarkerClick", Integer.valueOf(i), Double.valueOf(d), Double.valueOf(d2));
            }
        });
    }

    @SimpleEvent(description = "When the marker's infowindow is clicked, returning marker's id")
    public void InfoWindowClicked(final int i) {
        this.f1007a.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronGoogleMaps.10
            @Override // java.lang.Runnable
            public void run() {
                Log.i(NiotronGoogleMaps.f1003a, "A marker: " + i + " its info window is clicked");
                EventDispatcher.dispatchEvent(NiotronGoogleMaps.this, "InfoWindowClicked", Integer.valueOf(i));
            }
        });
    }

    public void onInfoWindowClick(com.google.android.gms.maps.model.Marker marker) {
        InfoWindowClicked(this.f1017a.get(marker).intValue());
    }

    public boolean onMarkerClick(com.google.android.gms.maps.model.Marker marker) {
        Integer num = this.f1017a.get(marker);
        LatLng position = marker.getPosition();
        OnMarkerClick(num.intValue(), position.latitude, position.longitude);
        return false;
    }

    private <T, E> T a(java.util.Map<T, E> map, E e) {
        for (Map.Entry<T, E> entry : map.entrySet()) {
            if (e.equals(entry.getValue())) {
                return entry.getKey();
            }
        }
        return null;
    }

    public void onCameraChange(CameraPosition cameraPosition) {
        CameraPositionChanged(Double.valueOf(cameraPosition.target.latitude).doubleValue(), Double.valueOf(cameraPosition.target.longitude).doubleValue(), Float.valueOf(cameraPosition.bearing).floatValue(), Float.valueOf(cameraPosition.tilt).floatValue(), Float.valueOf(cameraPosition.zoom).floatValue());
    }

    @SimpleEvent(description = "Called after the camera position of a map has changed.")
    public void CameraPositionChanged(final double d, final double d2, final float f, final float f2, final float f3) {
        this.f1007a.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronGoogleMaps.11
            @Override // java.lang.Runnable
            public void run() {
                Log.i(NiotronGoogleMaps.f1003a, "Camera's position has changed:" + d + ", " + d2 + ", " + f + "," + f2 + ", " + f3);
                EventDispatcher.dispatchEvent(NiotronGoogleMaps.this, "CameraPositionChanged", Double.valueOf(d), Double.valueOf(d2), Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3));
            }
        });
    }

    public void onMapLongClick(LatLng latLng) {
        OnMapLongClick(latLng.latitude, latLng.longitude);
    }

    @SimpleEvent(description = "Called when the user makes a long-press gesture on the map")
    public void OnMapLongClick(final double d, final double d2) {
        this.f1007a.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronGoogleMaps.12
            @Override // java.lang.Runnable
            public void run() {
                Log.i(NiotronGoogleMaps.f1003a, "Map is longclicked at:" + d + ", " + d2);
                EventDispatcher.dispatchEvent(NiotronGoogleMaps.this, "OnMapLongClick", Double.valueOf(d), Double.valueOf(d2));
            }
        });
    }

    public void onMapClick(LatLng latLng) {
        Log.i(f1003a, "receive google maps's onMapClick");
        OnMapClick(latLng.latitude, latLng.longitude);
    }

    @SimpleEvent(description = "Called when the user makes a tap gesture on the map")
    public void OnMapClick(final double d, final double d2) {
        this.f1007a.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronGoogleMaps.2
            @Override // java.lang.Runnable
            public void run() {
                Log.i(NiotronGoogleMaps.f1003a, "map is clicked at:" + d + ", " + d2);
                EventDispatcher.dispatchEvent(NiotronGoogleMaps.this, "OnMapClick", Double.valueOf(d), Double.valueOf(d2));
            }
        });
    }

    @SimpleFunction(description = "Move the map's camera to the specified position and zoom level")
    public void MoveCamera(double d, double d2, float f) {
        GoogleMap googleMap = this.f1021b;
        if (googleMap != null) {
            googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(d, d2), f));
        }
    }

    @SimpleFunction(description = "Transforms the camera such that the specified latitude/longitude bounds are centered on screen at the greatest possible zoom level. Need to specify both latitudes and longitudes for both northeast location and southwest location of the bounding box")
    public void BoundCamera(double d, double d2, double d3, double d4) {
        this.f1021b.moveCamera(CameraUpdateFactory.newLatLngBounds(new LatLngBounds(new LatLng(d, d2), new LatLng(d3, d4)), 0));
    }

    private class a {
        private double a;

        /* renamed from: a, reason: collision with other field name */
        private final com.google.android.gms.maps.model.Circle f1048a;

        /* renamed from: a, reason: collision with other field name */
        private final com.google.android.gms.maps.model.Marker f1049a;
        private com.google.android.gms.maps.model.Marker b;

        public a(LatLng latLng, double d, float f, int i, int i2) {
            this.a = d;
            this.f1049a = NiotronGoogleMaps.this.f1021b.addMarker(new MarkerOptions().position(latLng).draggable(true));
            this.b = NiotronGoogleMaps.this.f1021b.addMarker(new MarkerOptions().position(NiotronGoogleMaps.b(latLng, d)).draggable(true).icon(BitmapDescriptorFactory.defaultMarker(210.0f)));
            this.f1048a = NiotronGoogleMaps.this.f1021b.addCircle(new CircleOptions().center(latLng).radius(d).strokeWidth(f).strokeColor(i).fillColor(i2));
        }

        public a(LatLng latLng, LatLng latLng2, float f, int i, int i2) {
            this.a = NiotronGoogleMaps.b(latLng, latLng2);
            this.f1049a = NiotronGoogleMaps.this.f1021b.addMarker(new MarkerOptions().position(latLng).draggable(true));
            this.b = NiotronGoogleMaps.this.f1021b.addMarker(new MarkerOptions().position(latLng2).draggable(true).icon(BitmapDescriptorFactory.defaultMarker(210.0f)));
            this.f1048a = NiotronGoogleMaps.this.f1021b.addCircle(new CircleOptions().center(latLng).radius(this.a).strokeWidth(f).strokeColor(i).fillColor(i2));
        }

        public a(com.google.android.gms.maps.model.Marker marker, com.google.android.gms.maps.model.Marker marker2, float f, int i, int i2) {
            this.a = NiotronGoogleMaps.b(marker.getPosition(), marker2.getPosition());
            this.f1049a = marker;
            this.b = marker2;
            this.f1048a = NiotronGoogleMaps.this.f1021b.addCircle(new CircleOptions().center(marker.getPosition()).radius(this.a).strokeWidth(f).strokeColor(i).fillColor(i2));
        }

        public boolean onMarkerMoved(com.google.android.gms.maps.model.Marker marker) {
            if (marker.equals(this.f1049a)) {
                this.f1048a.setCenter(marker.getPosition());
                this.b.setPosition(NiotronGoogleMaps.b(marker.getPosition(), this.a));
                return true;
            }
            if (!marker.equals(this.b)) {
                return false;
            }
            double dB = NiotronGoogleMaps.b(this.f1049a.getPosition(), this.b.getPosition());
            this.a = dB;
            this.f1048a.setRadius(dB);
            return true;
        }

        public void removeFromMap() {
            this.f1048a.remove();
            this.f1049a.remove();
            this.b.remove();
        }

        public com.google.android.gms.maps.model.Marker getCenterMarker() {
            return this.f1049a;
        }

        public com.google.android.gms.maps.model.Marker getRadiusMarker() {
            return this.b;
        }

        public com.google.android.gms.maps.model.Circle getCircle() {
            return this.f1048a;
        }

        public Double getRadius() {
            return Double.valueOf(this.a);
        }

        public void setRadiusMarker(com.google.android.gms.maps.model.Marker marker) {
            this.b = marker;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static LatLng b(LatLng latLng, double d) {
        return new LatLng(latLng.latitude, latLng.longitude + (Math.toDegrees(d / 6371009.0d) / Math.cos(Math.toRadians(latLng.latitude))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static double b(LatLng latLng, LatLng latLng2) {
        Location.distanceBetween(latLng.latitude, latLng.longitude, latLng2.latitude, latLng2.longitude, new float[1]);
        return r0[0];
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public void onConnected(Bundle bundle) {
        Log.i(f1003a, "onConnected to location listener.....");
        LocationServices.FusedLocationApi.requestLocationUpdates(this.f1011a, f1002a, this);
    }

    @Override // com.google.appinventor.components.runtime.OnPauseListener
    public void onPause() {
        GoogleApiClient googleApiClient = this.f1011a;
        if (googleApiClient != null) {
            googleApiClient.disconnect();
        }
        this.l = false;
    }

    @Override // com.google.android.gms.location.LocationListener
    public void onLocationChanged(Location location) {
        OnLocationChanged(location.getLatitude(), location.getLongitude());
    }

    @SimpleEvent(description = "Triggers this event when user location has changed. Only works when EnableMylocation is set to true")
    public void OnLocationChanged(final double d, final double d2) {
        this.f1007a.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronGoogleMaps.3
            @Override // java.lang.Runnable
            public void run() {
                Log.i(NiotronGoogleMaps.f1003a, "location changed" + d + d2);
                EventDispatcher.dispatchEvent(NiotronGoogleMaps.this, "OnLocationChanged", Double.valueOf(d), Double.valueOf(d2));
            }
        });
    }

    @SimpleFunction(description = "Adds polygon")
    public void addPolygon(double d, double d2, double d3, double d4) {
        this.f1026c.put(this.f1021b.addPolygon(new PolygonOptions().add(new LatLng[]{new LatLng(d, d4), new LatLng(d2, d4), new LatLng(d2, d3), new LatLng(d, d3), new LatLng(d, d4)})), 1);
    }

    @SimpleFunction(description = "Clears all the polygons")
    public void clearAllPolygons() {
        Iterator<com.google.android.gms.maps.model.Polygon> it = this.f1026c.keySet().iterator();
        while (it.hasNext()) {
            it.next().remove();
        }
    }

    @SimpleFunction(description = "Draw a central square")
    public void drawCentralSquare() {
        LatLngBounds latLngBounds = this.f1021b.getProjection().getVisibleRegion().latLngBounds;
        LatLng latLng = latLngBounds.northeast;
        LatLng latLng2 = latLngBounds.southwest;
        double d = latLng.latitude;
        double d2 = latLng.latitude;
        double d3 = latLng2.latitude;
        double d4 = latLng2.longitude;
        double d5 = this.f1021b.getCameraPosition().target.latitude;
        double d6 = this.f1021b.getCameraPosition().target.longitude;
        double d7 = (d5 - d3) * 0.5d;
        double d8 = (d6 - d4) * 0.5d;
        AddMarkersFromJson("[{lat:" + d5 + ",lng:" + d6 + "}]");
        double d9 = d5 + d7;
        double d10 = d6 + d8;
        double d11 = d5 - d7;
        double d12 = d6 - d8;
        this.f1026c.put(this.f1021b.addPolygon(new PolygonOptions().add(new LatLng[]{new LatLng(d9, d10), new LatLng(d11, d10), new LatLng(d11, d12), new LatLng(d9, d12), new LatLng(d9, d10)})), 1);
    }

    @SimpleFunction(description = "Gets blonding box")
    public String getBoundingBox(double d, double d2, double d3) {
        double radians = Math.toRadians(d);
        double radians2 = Math.toRadians(d2);
        double d4 = 1000.0d * d3;
        double dCos = 4.0680631590769E13d * Math.cos(radians);
        double dSin = 4.040829980355529E13d * Math.sin(radians);
        double dCos2 = Math.cos(radians) * 6378137.0d;
        double dSin2 = Math.sin(radians) * 6356752.3d;
        double dSqrt = Math.sqrt(((dCos * dCos) + (dSin * dSin)) / ((dCos2 * dCos2) + (dSin2 * dSin2)));
        double dCos3 = Math.cos(radians) * dSqrt;
        double d5 = d4 / dSqrt;
        double d6 = radians - d5;
        double d7 = radians + d5;
        double d8 = d4 / dCos3;
        return Math.toDegrees(d6) + "," + Math.toDegrees(radians2 - d8) + "," + Math.toDegrees(d7) + "," + Math.toDegrees(radians2 + d8);
    }

    @SimpleFunction(description = "Adds a overlay")
    public void addOverlay() {
        this.f1021b.addGroundOverlay(new GroundOverlayOptions().position(new LatLng(40.714086d, -74.228697d), 8600.0f, 6500.0f));
    }

    @SimpleFunction(description = "Add title overlay")
    public void addTileOverlay() {
        int i = 256;
        this.f1021b.addTileOverlay(new TileOverlayOptions().tileProvider(new UrlTileProvider(i, i) { // from class: com.google.appinventor.components.runtime.NiotronGoogleMaps.4
            private boolean a(int i2, int i3, int i4) {
                return i4 >= 12 && i4 <= 16;
            }

            public URL getTileUrl(int i2, int i3, int i4) {
                String str = String.format("http://my.image.server/images/%d/%d/%d.png", Integer.valueOf(i4), Integer.valueOf(i2), Integer.valueOf(i3));
                if (!a(i2, i3, i4)) {
                    return null;
                }
                try {
                    return new URL(str);
                } catch (MalformedURLException e) {
                    throw new AssertionError(e);
                }
            }
        }));
    }

    @SimpleFunction(description = "Gets map center")
    public String getMapCenter() {
        return this.f1021b.getCameraPosition().target.toString();
    }

    @SimpleFunction(description = "Gets zoom level info")
    public float getZoomLevelInfo() {
        return this.f1021b.getCameraPosition().zoom;
    }
}
