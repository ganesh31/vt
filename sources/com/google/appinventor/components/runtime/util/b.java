package com.google.appinventor.components.runtime.util;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.caverock.androidsvg.SVG;
import com.google.appinventor.components.common.MapType;
import com.google.appinventor.components.common.ScaleUnits;
import com.google.appinventor.components.runtime.Form;
import com.google.appinventor.components.runtime.LocationSensor;
import com.google.appinventor.components.runtime.util.MapFactory;
import com.google.appinventor.components.runtime.view.ZoomControlView;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.osmdroid.api.IGeoPoint;
import org.osmdroid.config.Configuration;
import org.osmdroid.events.MapListener;
import org.osmdroid.events.ScrollEvent;
import org.osmdroid.events.ZoomEvent;
import org.osmdroid.tileprovider.MapTileProviderBase;
import org.osmdroid.tileprovider.constants.OpenStreetMapTileProviderConstants;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.CopyrightOverlay;
import org.osmdroid.views.overlay.Marker;
import org.osmdroid.views.overlay.Overlay;
import org.osmdroid.views.overlay.OverlayWithIW;
import org.osmdroid.views.overlay.OverlayWithIWVisitor;
import org.osmdroid.views.overlay.Polygon;
import org.osmdroid.views.overlay.Polyline;
import org.osmdroid.views.overlay.ScaleBarOverlay;
import org.osmdroid.views.overlay.compass.CompassOverlay;
import org.osmdroid.views.overlay.compass.IOrientationProvider;
import org.osmdroid.views.overlay.compass.InternalCompassOrientationProvider;
import org.osmdroid.views.overlay.gestures.RotationGestureOverlay;
import org.osmdroid.views.overlay.infowindow.OverlayInfoWindow;
import org.osmdroid.views.overlay.mylocation.IMyLocationConsumer;
import org.osmdroid.views.overlay.mylocation.IMyLocationProvider;
import org.osmdroid.views.overlay.mylocation.MyLocationNewOverlay;

/* loaded from: classes.dex */
class b implements MapFactory.MapController, MapListener {
    private static final long a = 1;
    private static final long b = 4;
    private static final long c = 8;
    private static final long d = 16;
    private static final long e = 32;

    /* renamed from: a, reason: collision with other field name */
    private RelativeLayout f2007a;

    /* renamed from: a, reason: collision with other field name */
    private MapType f2009a;

    /* renamed from: a, reason: collision with other field name */
    private final Form f2010a;

    /* renamed from: a, reason: collision with other field name */
    private final a f2011a;

    /* renamed from: a, reason: collision with other field name */
    private e f2012a;

    /* renamed from: a, reason: collision with other field name */
    private ZoomControlView f2013a;

    /* renamed from: a, reason: collision with other field name */
    private MapView f2016a;

    /* renamed from: a, reason: collision with other field name */
    private ScaleBarOverlay f2017a;

    /* renamed from: a, reason: collision with other field name */
    private OverlayInfoWindow f2020a;

    /* renamed from: a, reason: collision with other field name */
    private final MyLocationNewOverlay f2021a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f2022a;

    /* renamed from: b, reason: collision with other field name */
    private boolean f2024b;

    /* renamed from: c, reason: collision with other field name */
    private boolean f2026c;

    /* renamed from: a, reason: collision with other field name */
    private static final String f2003a = b.class.getSimpleName();

    /* renamed from: a, reason: collision with other field name */
    private static final float[] f2004a = {Float.NaN, 0.0f, 1.0f, 0.5f};

    /* renamed from: b, reason: collision with other field name */
    private static final float[] f2005b = {Float.NaN, 0.0f, 0.5f, 1.0f};

    /* renamed from: a, reason: collision with other field name */
    private CompassOverlay f2018a = null;

    /* renamed from: a, reason: collision with other field name */
    private RotationGestureOverlay f2019a = null;

    /* renamed from: a, reason: collision with other field name */
    private Set<MapFactory.MapEventListener> f2015a = new HashSet();

    /* renamed from: a, reason: collision with other field name */
    private Map<MapFactory.MapFeature, OverlayWithIW> f2014a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private SVG f2008a = null;

    /* renamed from: d, reason: collision with other field name */
    private boolean f2027d = false;

    /* renamed from: a, reason: collision with other field name */
    private float f2006a = Float.NaN;

    /* renamed from: b, reason: collision with other field name */
    private Set<MapFactory.MapFeatureCollection> f2023b = new HashSet();

    /* renamed from: c, reason: collision with other field name */
    private Set<MapFactory.MapFeature> f2025c = new HashSet();

    private static class a implements LocationSensor.LocationSensorListener, IMyLocationProvider {
        private Location a;

        /* renamed from: a, reason: collision with other field name */
        private LocationSensor f2042a;

        /* renamed from: a, reason: collision with other field name */
        private IMyLocationConsumer f2043a;

        /* renamed from: a, reason: collision with other field name */
        private boolean f2044a;

        @Override // com.google.appinventor.components.runtime.LocationSensor.LocationSensorListener
        public void onDistanceIntervalChanged(int i) {
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
        }

        @Override // com.google.appinventor.components.runtime.LocationSensor.LocationSensorListener
        public void onTimeIntervalChanged(int i) {
        }

        private a() {
            this.f2044a = false;
        }

        @Override // com.google.appinventor.components.runtime.LocationSensor.LocationSensorListener
        public void setSource(LocationSensor locationSensor) {
            LocationSensor locationSensor2 = this.f2042a;
            if (locationSensor2 == locationSensor) {
                return;
            }
            if (locationSensor2 != null) {
                locationSensor2.Enabled(false);
            }
            this.f2042a = locationSensor;
            if (locationSensor != null) {
                locationSensor.Enabled(this.f2044a);
            }
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            this.a = location;
            IMyLocationConsumer iMyLocationConsumer = this.f2043a;
            if (iMyLocationConsumer != null) {
                iMyLocationConsumer.onLocationChanged(location, this);
            }
        }

        public boolean startLocationProvider(IMyLocationConsumer iMyLocationConsumer) {
            this.f2043a = iMyLocationConsumer;
            LocationSensor locationSensor = this.f2042a;
            if (locationSensor != null) {
                locationSensor.Enabled(true);
                this.f2044a = true;
            }
            return this.f2044a;
        }

        public void stopLocationProvider() {
            LocationSensor locationSensor = this.f2042a;
            if (locationSensor != null) {
                locationSensor.Enabled(false);
            }
            this.f2044a = false;
        }

        public Location getLastKnownLocation() {
            return this.a;
        }

        public void destroy() {
            this.f2043a = null;
        }
    }

    private class e extends Overlay {

        /* renamed from: a, reason: collision with other field name */
        private boolean f2048a;

        public void draw(Canvas canvas, MapView mapView, boolean z) {
        }

        private e() {
            this.f2048a = true;
        }

        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2, MapView mapView) {
            return !this.f2048a;
        }

        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2, MapView mapView) {
            return !this.f2048a;
        }

        public boolean onLongPress(MotionEvent motionEvent, MapView mapView) {
            IGeoPoint iGeoPointFromPixels = mapView.getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY());
            double latitude = iGeoPointFromPixels.getLatitude();
            double longitude = iGeoPointFromPixels.getLongitude();
            Iterator it = b.this.f2015a.iterator();
            while (it.hasNext()) {
                ((MapFactory.MapEventListener) it.next()).onLongPress(latitude, longitude);
            }
            return false;
        }
    }

    private class c extends Handler {
        private c() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 0) {
                return;
            }
            if (!b.this.f2027d && b.this.f2010a.canDispatchEvent(null, "MapReady")) {
                b.this.f2027d = true;
                b.this.f2010a.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.util.b.c.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it = b.this.f2015a.iterator();
                        while (it.hasNext()) {
                            ((MapFactory.MapEventListener) it.next()).onReady(b.this);
                        }
                    }
                });
            }
            b.this.f2016a.invalidate();
        }
    }

    /* renamed from: com.google.appinventor.components.runtime.util.b$b, reason: collision with other inner class name */
    private class C0055b extends MapView {
        public void onDetach() {
        }

        public C0055b(Context context) {
            super(context, (MapTileProviderBase) null, new c());
        }

        protected void onSizeChanged(int i, int i2, int i3, int i4) {
            scrollTo(getScrollX() + ((i3 - i) / 2), getScrollY() + ((i4 - i2) / 2));
            super.onSizeChanged(i, i2, i3, i4);
        }
    }

    b(Form form) {
        this.f2012a = null;
        this.f2020a = null;
        this.f2013a = null;
        OpenStreetMapTileProviderConstants.setUserAgentValue(form.getApplication().getPackageName());
        File file = new File(form.getCacheDir(), "osmdroid");
        if (file.exists() || file.mkdirs()) {
            Configuration.getInstance().setOsmdroidBasePath(file);
            File file2 = new File(file, "tiles");
            if (file2.exists() || file2.mkdirs()) {
                Configuration.getInstance().setOsmdroidTileCache(file2);
                this.f2022a = true;
            }
        }
        this.f2010a = form;
        this.f2012a = new e();
        this.f2016a = new C0055b(form.getApplicationContext());
        this.f2011a = new a();
        this.f2020a = new OverlayInfoWindow(this.f2016a);
        this.f2016a.setTilesScaledToDpi(true);
        this.f2016a.setMapListener(this);
        this.f2016a.getOverlayManager().add(new CopyrightOverlay(form));
        this.f2016a.getOverlayManager().add(this.f2012a);
        this.f2016a.addOnTapListener(new MapView.OnTapListener() { // from class: com.google.appinventor.components.runtime.util.b.1
            public void onSingleTap(MapView mapView, double d2, double d3) {
                Iterator it = b.this.f2015a.iterator();
                while (it.hasNext()) {
                    ((MapFactory.MapEventListener) it.next()).onSingleTap(d2, d3);
                }
            }

            public void onDoubleTap(MapView mapView, double d2, double d3) {
                Iterator it = b.this.f2015a.iterator();
                while (it.hasNext()) {
                    ((MapFactory.MapEventListener) it.next()).onDoubleTap(d2, d3);
                }
            }
        });
        this.f2013a = new ZoomControlView(this.f2016a);
        this.f2021a = new MyLocationNewOverlay(this.f2011a, this.f2016a);
        ScaleBarOverlay scaleBarOverlay = new ScaleBarOverlay(this.f2016a);
        this.f2017a = scaleBarOverlay;
        scaleBarOverlay.setAlignBottom(true);
        this.f2017a.setAlignRight(true);
        this.f2017a.disableScaleBar();
        this.f2016a.getOverlayManager().add(this.f2017a);
        RelativeLayout relativeLayout = new RelativeLayout(form);
        this.f2007a = relativeLayout;
        relativeLayout.setClipChildren(true);
        this.f2007a.addView((View) this.f2016a, (ViewGroup.LayoutParams) new RelativeLayout.LayoutParams(-1, -1));
        this.f2007a.addView(this.f2013a);
        this.f2013a.setVisibility(8);
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public View getView() {
        return this.f2007a;
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public double getLatitude() {
        return this.f2016a.getMapCenter().getLatitude();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public double getLongitude() {
        return this.f2016a.getMapCenter().getLongitude();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void setCenter(double d2, double d3) {
        this.f2016a.getController().setCenter(new GeoPoint(d2, d3));
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void setZoom(int i) {
        this.f2016a.getController().setZoom(i);
        this.f2013a.updateButtons();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public int getZoom() {
        return (int) this.f2016a.getZoomLevel(true);
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void setZoomEnabled(boolean z) {
        this.f2024b = z;
        this.f2016a.setMultiTouchControls(z);
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public boolean isZoomEnabled() {
        return this.f2024b;
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void setMapType(MapFactory.MapType mapType) {
        MapType mapTypeFromUnderlyingValue = MapType.fromUnderlyingValue(Integer.valueOf(mapType.ordinal()));
        if (mapTypeFromUnderlyingValue != null) {
            setMapTypeAbstract(mapTypeFromUnderlyingValue);
        }
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public MapFactory.MapType getMapType() {
        return MapFactory.MapType.values()[this.f2009a.toUnderlyingValue().intValue()];
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void setMapTypeAbstract(MapType mapType) {
        this.f2009a = mapType;
        int i = AnonymousClass6.a[mapType.ordinal()];
        if (i == 1) {
            this.f2016a.setTileSource(TileSourceFactory.MAPNIK);
        } else if (i == 2) {
            this.f2016a.setTileSource(TileSourceFactory.USGS_SAT);
        } else {
            if (i != 3) {
                return;
            }
            this.f2016a.setTileSource(TileSourceFactory.USGS_TOPO);
        }
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public MapType getMapTypeAbstract() {
        return this.f2009a;
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void setCompassEnabled(boolean z) {
        if (z && this.f2018a == null) {
            this.f2018a = new CompassOverlay(this.f2016a.getContext(), this.f2016a);
            this.f2016a.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.google.appinventor.components.runtime.util.b.7
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    b.this.f2018a.setCompassCenter((b.this.f2016a.getMeasuredWidth() / b.this.f2016a.getContext().getResources().getDisplayMetrics().density) - 35.0f, 35.0f);
                    return true;
                }
            });
            this.f2016a.getOverlayManager().add(this.f2018a);
        }
        CompassOverlay compassOverlay = this.f2018a;
        if (compassOverlay != null) {
            if (z) {
                if (compassOverlay.getOrientationProvider() != null) {
                    this.f2018a.enableCompass();
                } else {
                    this.f2018a.enableCompass(new InternalCompassOrientationProvider(this.f2016a.getContext()));
                }
                this.f2018a.onOrientationChanged(this.f2006a, (IOrientationProvider) null);
                return;
            }
            this.f2006a = compassOverlay.getOrientation();
            this.f2018a.disableCompass();
        }
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public boolean isCompassEnabled() {
        CompassOverlay compassOverlay = this.f2018a;
        return compassOverlay != null && compassOverlay.isCompassEnabled();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void setZoomControlEnabled(boolean z) {
        if (this.f2026c != z) {
            this.f2013a.setVisibility(z ? 0 : 8);
            this.f2026c = z;
            this.f2007a.invalidate();
        }
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public boolean isZoomControlEnabled() {
        return this.f2026c;
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void setShowUserEnabled(boolean z) {
        this.f2021a.setEnabled(z);
        if (z) {
            this.f2021a.enableMyLocation();
            this.f2016a.getOverlayManager().add(this.f2021a);
        } else {
            this.f2021a.disableMyLocation();
            this.f2016a.getOverlayManager().remove(this.f2021a);
        }
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public boolean isShowUserEnabled() {
        MyLocationNewOverlay myLocationNewOverlay = this.f2021a;
        return myLocationNewOverlay != null && myLocationNewOverlay.isEnabled();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void setRotationEnabled(boolean z) {
        if (z && this.f2019a == null) {
            this.f2019a = new RotationGestureOverlay(this.f2016a);
        }
        RotationGestureOverlay rotationGestureOverlay = this.f2019a;
        if (rotationGestureOverlay != null) {
            rotationGestureOverlay.setEnabled(z);
            if (z) {
                this.f2016a.getOverlayManager().add(this.f2019a);
            } else {
                this.f2016a.getOverlayManager().remove(this.f2019a);
            }
        }
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public boolean isRotationEnabled() {
        RotationGestureOverlay rotationGestureOverlay = this.f2019a;
        return rotationGestureOverlay != null && rotationGestureOverlay.isEnabled();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void setPanEnabled(boolean z) {
        this.f2012a.f2048a = z;
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public boolean isPanEnabled() {
        return this.f2012a.f2048a;
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void panTo(double d2, double d3, int i, double d4) {
        Animation animation;
        this.f2016a.getController().animateTo(new GeoPoint(d2, d3));
        if (!this.f2016a.getController().zoomTo(i) || (animation = this.f2016a.getAnimation()) == null) {
            return;
        }
        animation.setDuration((long) (d4 * 1000.0d));
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void addEventListener(MapFactory.MapEventListener mapEventListener) {
        this.f2015a.add(mapEventListener);
        if ((this.f2027d || ViewCompat.isAttachedToWindow(this.f2016a)) && this.f2010a.canDispatchEvent(null, "MapReady")) {
            this.f2027d = true;
            mapEventListener.onReady(this);
        }
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void addFeature(final MapFactory.MapMarker mapMarker) throws IOException {
        d(mapMarker, new AsyncCallbackPair<Marker>() { // from class: com.google.appinventor.components.runtime.util.b.8
            @Override // com.google.appinventor.components.runtime.util.AsyncCallbackPair
            public void onFailure(String str) {
                Log.e(b.f2003a, "Unable to create marker: " + str);
            }

            @Override // com.google.appinventor.components.runtime.util.AsyncCallbackPair
            public void onSuccess(Marker marker) {
                marker.setOnMarkerClickListener(new Marker.OnMarkerClickListener() { // from class: com.google.appinventor.components.runtime.util.b.8.1
                    public boolean onMarkerClick(Marker marker2, MapView mapView) {
                        Iterator it = b.this.f2015a.iterator();
                        while (it.hasNext()) {
                            ((MapFactory.MapEventListener) it.next()).onFeatureClick(mapMarker);
                        }
                        if (!mapMarker.EnableInfobox()) {
                            return false;
                        }
                        marker2.showInfoWindow();
                        return false;
                    }

                    public boolean onMarkerLongPress(Marker marker2, MapView mapView) {
                        Iterator it = b.this.f2015a.iterator();
                        while (it.hasNext()) {
                            ((MapFactory.MapEventListener) it.next()).onFeatureLongPress(mapMarker);
                        }
                        return false;
                    }
                });
                marker.setOnMarkerDragListener(new Marker.OnMarkerDragListener() { // from class: com.google.appinventor.components.runtime.util.b.8.2
                    public void onMarkerDrag(Marker marker2) {
                        Iterator it = b.this.f2015a.iterator();
                        while (it.hasNext()) {
                            ((MapFactory.MapEventListener) it.next()).onFeatureDrag(mapMarker);
                        }
                    }

                    public void onMarkerDragEnd(Marker marker2) {
                        GeoPoint position = marker2.getPosition();
                        mapMarker.updateLocation(position.getLatitude(), position.getLongitude());
                        Iterator it = b.this.f2015a.iterator();
                        while (it.hasNext()) {
                            ((MapFactory.MapEventListener) it.next()).onFeatureStopDrag(mapMarker);
                        }
                    }

                    public void onMarkerDragStart(Marker marker2) {
                        Iterator it = b.this.f2015a.iterator();
                        while (it.hasNext()) {
                            ((MapFactory.MapEventListener) it.next()).onFeatureStartDrag(mapMarker);
                        }
                    }
                });
                if (mapMarker.Visible()) {
                    b.this.showOverlay(marker);
                } else {
                    b.this.hideOverlay(marker);
                }
            }
        });
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void addFeature(final MapFactory.MapLineString mapLineString) {
        OverlayWithIW overlayWithIWA = a(mapLineString);
        this.f2014a.put(mapLineString, overlayWithIWA);
        overlayWithIWA.setOnClickListener(new Polyline.OnClickListener() { // from class: com.google.appinventor.components.runtime.util.b.9
            public boolean onClick(Polyline polyline, MapView mapView, GeoPoint geoPoint) {
                Iterator it = b.this.f2015a.iterator();
                while (it.hasNext()) {
                    ((MapFactory.MapEventListener) it.next()).onFeatureClick(mapLineString);
                }
                if (!mapLineString.EnableInfobox()) {
                    return true;
                }
                polyline.showInfoWindow(geoPoint);
                return true;
            }

            public boolean onLongClick(Polyline polyline, MapView mapView, GeoPoint geoPoint) {
                Iterator it = b.this.f2015a.iterator();
                while (it.hasNext()) {
                    ((MapFactory.MapEventListener) it.next()).onFeatureLongPress(mapLineString);
                }
                return true;
            }
        });
        overlayWithIWA.setOnDragListener(new Polyline.OnDragListener() { // from class: com.google.appinventor.components.runtime.util.b.10
            public void onDragStart(Polyline polyline) {
                Iterator it = b.this.f2015a.iterator();
                while (it.hasNext()) {
                    ((MapFactory.MapEventListener) it.next()).onFeatureStartDrag(mapLineString);
                }
            }

            public void onDrag(Polyline polyline) {
                Iterator it = b.this.f2015a.iterator();
                while (it.hasNext()) {
                    ((MapFactory.MapEventListener) it.next()).onFeatureDrag(mapLineString);
                }
            }

            public void onDragEnd(Polyline polyline) {
                mapLineString.updatePoints(polyline.getPoints());
                Iterator it = b.this.f2015a.iterator();
                while (it.hasNext()) {
                    ((MapFactory.MapEventListener) it.next()).onFeatureStopDrag(mapLineString);
                }
            }
        });
        if (mapLineString.Visible()) {
            showOverlay(overlayWithIWA);
        } else {
            hideOverlay(overlayWithIWA);
        }
    }

    private void a(final MapFactory.MapFeature mapFeature, Polygon polygon) {
        this.f2014a.put(mapFeature, polygon);
        polygon.setOnClickListener(new Polygon.OnClickListener() { // from class: com.google.appinventor.components.runtime.util.b.11
            public boolean onLongClick(Polygon polygon2, MapView mapView, GeoPoint geoPoint) {
                Iterator it = b.this.f2015a.iterator();
                while (it.hasNext()) {
                    ((MapFactory.MapEventListener) it.next()).onFeatureLongPress(mapFeature);
                }
                return true;
            }

            public boolean onClick(Polygon polygon2, MapView mapView, GeoPoint geoPoint) {
                Iterator it = b.this.f2015a.iterator();
                while (it.hasNext()) {
                    ((MapFactory.MapEventListener) it.next()).onFeatureClick(mapFeature);
                }
                if (!mapFeature.EnableInfobox()) {
                    return true;
                }
                polygon2.showInfoWindow(geoPoint);
                return true;
            }
        });
        polygon.setOnDragListener(new Polygon.OnDragListener() { // from class: com.google.appinventor.components.runtime.util.b.12
            public void onDragStart(Polygon polygon2) {
                Iterator it = b.this.f2015a.iterator();
                while (it.hasNext()) {
                    ((MapFactory.MapEventListener) it.next()).onFeatureStartDrag(mapFeature);
                }
            }

            public void onDrag(Polygon polygon2) {
                Iterator it = b.this.f2015a.iterator();
                while (it.hasNext()) {
                    ((MapFactory.MapEventListener) it.next()).onFeatureDrag(mapFeature);
                }
            }

            public void onDragEnd(Polygon polygon2) {
                MapFactory.MapFeature mapFeature2 = mapFeature;
                if (mapFeature2 instanceof MapFactory.MapCircle) {
                    int size = polygon2.getPoints().size();
                    double latitude = 0.0d;
                    double longitude = 0.0d;
                    for (GeoPoint geoPoint : polygon2.getPoints()) {
                        latitude += geoPoint.getLatitude();
                        longitude += geoPoint.getLongitude();
                    }
                    if (size > 0) {
                        MapFactory.MapCircle mapCircle = (MapFactory.MapCircle) mapFeature;
                        double d2 = size;
                        Double.isNaN(d2);
                        Double.isNaN(d2);
                        mapCircle.updateCenter(latitude / d2, longitude / d2);
                    } else {
                        ((MapFactory.MapCircle) mapFeature).updateCenter(0.0d, 0.0d);
                    }
                } else if (mapFeature2 instanceof MapFactory.MapRectangle) {
                    double dMax = -180.0d;
                    double dMin = 90.0d;
                    double dMax2 = -90.0d;
                    double dMin2 = 180.0d;
                    for (GeoPoint geoPoint2 : polygon2.getPoints()) {
                        double latitude2 = geoPoint2.getLatitude();
                        double longitude2 = geoPoint2.getLongitude();
                        dMax2 = Math.max(dMax2, latitude2);
                        dMin = Math.min(dMin, latitude2);
                        dMax = Math.max(dMax, longitude2);
                        dMin2 = Math.min(dMin2, longitude2);
                    }
                    ((MapFactory.MapRectangle) mapFeature).updateBounds(dMax2, dMin2, dMin, dMax);
                } else {
                    d dVar = (d) polygon2;
                    ((MapFactory.MapPolygon) mapFeature2).updatePoints(dVar.getMultiPoints());
                    ((MapFactory.MapPolygon) mapFeature).updateHolePoints(dVar.getMultiHoles());
                }
                Iterator it = b.this.f2015a.iterator();
                while (it.hasNext()) {
                    ((MapFactory.MapEventListener) it.next()).onFeatureStopDrag(mapFeature);
                }
            }
        });
        if (mapFeature.Visible()) {
            showOverlay(polygon);
        } else {
            hideOverlay(polygon);
        }
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void addFeature(MapFactory.MapPolygon mapPolygon) {
        a(mapPolygon, a(mapPolygon));
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void addFeature(MapFactory.MapCircle mapCircle) {
        a(mapCircle, a(mapCircle));
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void addFeature(MapFactory.MapRectangle mapRectangle) {
        a(mapRectangle, a(mapRectangle));
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void removeFeature(MapFactory.MapFeature mapFeature) {
        this.f2016a.getOverlayManager().remove(this.f2014a.get(mapFeature));
        this.f2014a.remove(mapFeature);
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void updateFeaturePosition(MapFactory.MapMarker mapMarker) {
        Marker marker = this.f2014a.get(mapMarker);
        if (marker != null) {
            marker.setAnchor(f2004a[mapMarker.AnchorHorizontal()], f2005b[mapMarker.AnchorVertical()]);
            marker.setPosition(new GeoPoint(mapMarker.Latitude(), mapMarker.Longitude()));
            this.f2016a.invalidate();
        }
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void updateFeaturePosition(MapFactory.MapLineString mapLineString) {
        Polyline polyline = this.f2014a.get(mapLineString);
        if (polyline != null) {
            polyline.setPoints(mapLineString.getPoints());
            this.f2016a.invalidate();
        }
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void updateFeaturePosition(MapFactory.MapPolygon mapPolygon) {
        d dVar = this.f2014a.get(mapPolygon);
        if (dVar != null) {
            dVar.setMultiPoints(mapPolygon.getPoints());
            this.f2016a.invalidate();
        }
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void updateFeatureHoles(MapFactory.MapPolygon mapPolygon) {
        d dVar = this.f2014a.get(mapPolygon);
        if (dVar != null) {
            dVar.setMultiHoles(mapPolygon.getHolePoints());
            this.f2016a.invalidate();
        }
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void updateFeaturePosition(MapFactory.MapCircle mapCircle) {
        GeoPoint geoPoint = new GeoPoint(mapCircle.Latitude(), mapCircle.Longitude());
        Polygon polygon = this.f2014a.get(mapCircle);
        if (polygon != null) {
            polygon.setPoints(Polygon.pointsAsCircle(geoPoint, mapCircle.Radius()));
            this.f2016a.invalidate();
        }
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void updateFeaturePosition(MapFactory.MapRectangle mapRectangle) {
        Polygon polygon = this.f2014a.get(mapRectangle);
        if (polygon != null) {
            polygon.setPoints(Polygon.pointsAsRect(new org.osmdroid.util.BoundingBox(mapRectangle.NorthLatitude(), mapRectangle.EastLongitude(), mapRectangle.SouthLatitude(), mapRectangle.WestLongitude())));
            this.f2016a.invalidate();
        }
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void updateFeatureFill(final MapFactory.HasFill hasFill) {
        OverlayWithIW overlayWithIW = this.f2014a.get(hasFill);
        if (overlayWithIW == null) {
            return;
        }
        overlayWithIW.accept(new OverlayWithIWVisitor() { // from class: com.google.appinventor.components.runtime.util.b.13
            public void visit(Polyline polyline) {
            }

            public void visit(final Marker marker) throws IOException {
                b.this.a((MapFactory.MapMarker) hasFill, new AsyncCallbackPair<Drawable>() { // from class: com.google.appinventor.components.runtime.util.b.13.1
                    @Override // com.google.appinventor.components.runtime.util.AsyncCallbackPair
                    public void onFailure(String str) {
                        Log.e(b.f2003a, "Unable to update fill color for marker: " + str);
                    }

                    @Override // com.google.appinventor.components.runtime.util.AsyncCallbackPair
                    public void onSuccess(Drawable drawable) {
                        marker.setIcon(drawable);
                        b.this.f2016a.invalidate();
                    }
                });
            }

            public void visit(Polygon polygon) {
                polygon.setFillColor(hasFill.FillColor());
                b.this.f2016a.invalidate();
            }
        });
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void updateFeatureStroke(final MapFactory.HasStroke hasStroke) {
        OverlayWithIW overlayWithIW = this.f2014a.get(hasStroke);
        if (overlayWithIW == null) {
            return;
        }
        overlayWithIW.accept(new OverlayWithIWVisitor() { // from class: com.google.appinventor.components.runtime.util.b.14
            public void visit(final Marker marker) throws IOException {
                b.this.a((MapFactory.MapMarker) hasStroke, new AsyncCallbackPair<Drawable>() { // from class: com.google.appinventor.components.runtime.util.b.14.1
                    @Override // com.google.appinventor.components.runtime.util.AsyncCallbackPair
                    public void onFailure(String str) {
                        Log.e(b.f2003a, "Unable to update stroke color for marker: " + str);
                    }

                    @Override // com.google.appinventor.components.runtime.util.AsyncCallbackPair
                    public void onSuccess(Drawable drawable) {
                        marker.setIcon(drawable);
                        b.this.f2016a.invalidate();
                    }
                });
            }

            public void visit(Polyline polyline) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                b.this.f2010a.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                polyline.setColor(hasStroke.StrokeColor());
                polyline.setWidth(hasStroke.StrokeWidth() * displayMetrics.density);
                b.this.f2016a.invalidate();
            }

            public void visit(Polygon polygon) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                b.this.f2010a.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                polygon.setStrokeColor(hasStroke.StrokeColor());
                polygon.setStrokeWidth(hasStroke.StrokeWidth() * displayMetrics.density);
                b.this.f2016a.invalidate();
            }
        });
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void updateFeatureText(MapFactory.MapFeature mapFeature) {
        OverlayWithIW overlayWithIW = this.f2014a.get(mapFeature);
        if (overlayWithIW != null) {
            overlayWithIW.setTitle(mapFeature.Title());
            overlayWithIW.setSnippet(mapFeature.Description());
        }
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void updateFeatureDraggable(MapFactory.MapFeature mapFeature) {
        OverlayWithIW overlayWithIW = this.f2014a.get(mapFeature);
        if (overlayWithIW != null) {
            overlayWithIW.setDraggable(mapFeature.Draggable());
        }
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void updateFeatureImage(MapFactory.MapMarker mapMarker) throws IOException {
        final Marker marker = this.f2014a.get(mapMarker);
        if (marker == null) {
            return;
        }
        a(mapMarker, new AsyncCallbackPair<Drawable>() { // from class: com.google.appinventor.components.runtime.util.b.2
            @Override // com.google.appinventor.components.runtime.util.AsyncCallbackPair
            public void onFailure(String str) {
                Log.e(b.f2003a, "Unable to update feature image: " + str);
            }

            @Override // com.google.appinventor.components.runtime.util.AsyncCallbackPair
            public void onSuccess(Drawable drawable) {
                marker.setIcon(drawable);
                b.this.f2016a.invalidate();
            }
        });
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void updateFeatureSize(MapFactory.MapMarker mapMarker) throws IOException {
        final Marker marker = this.f2014a.get(mapMarker);
        if (marker == null) {
            return;
        }
        a(mapMarker, new AsyncCallbackPair<Drawable>() { // from class: com.google.appinventor.components.runtime.util.b.3
            @Override // com.google.appinventor.components.runtime.util.AsyncCallbackPair
            public void onFailure(String str) {
                Log.wtf(b.f2003a, "Cannot find default marker");
            }

            @Override // com.google.appinventor.components.runtime.util.AsyncCallbackPair
            public void onSuccess(Drawable drawable) {
                marker.setIcon(drawable);
                b.this.f2016a.invalidate();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(MapFactory.MapMarker mapMarker, AsyncCallbackPair<Drawable> asyncCallbackPair) throws IOException {
        String strImageAsset = mapMarker.ImageAsset();
        if (strImageAsset == null || strImageAsset.length() == 0 || strImageAsset.endsWith(".svg")) {
            b(mapMarker, asyncCallbackPair);
        } else {
            c(mapMarker, asyncCallbackPair);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void b(com.google.appinventor.components.runtime.util.MapFactory.MapMarker r7, com.google.appinventor.components.runtime.util.AsyncCallbackPair<android.graphics.drawable.Drawable> r8) throws java.io.IOException {
        /*
            r6 = this;
            com.caverock.androidsvg.SVG r0 = r6.f2008a
            java.lang.String r1 = "Unable to read Marker asset"
            java.lang.String r2 = "Invalid SVG in Marker asset"
            if (r0 != 0) goto L3b
            org.osmdroid.views.MapView r0 = r6.f2016a     // Catch: java.io.IOException -> L1b com.caverock.androidsvg.SVGParseException -> L22
            android.content.Context r0 = r0.getContext()     // Catch: java.io.IOException -> L1b com.caverock.androidsvg.SVGParseException -> L22
            android.content.res.AssetManager r0 = r0.getAssets()     // Catch: java.io.IOException -> L1b com.caverock.androidsvg.SVGParseException -> L22
            java.lang.String r3 = "marker.svg"
            com.caverock.androidsvg.SVG r0 = com.caverock.androidsvg.SVG.getFromAsset(r0, r3)     // Catch: java.io.IOException -> L1b com.caverock.androidsvg.SVGParseException -> L22
            r6.f2008a = r0     // Catch: java.io.IOException -> L1b com.caverock.androidsvg.SVGParseException -> L22
            goto L28
        L1b:
            r0 = move-exception
            java.lang.String r3 = com.google.appinventor.components.runtime.util.b.f2003a
            android.util.Log.e(r3, r1, r0)
            goto L28
        L22:
            r0 = move-exception
            java.lang.String r3 = com.google.appinventor.components.runtime.util.b.f2003a
            android.util.Log.e(r3, r2, r0)
        L28:
            com.caverock.androidsvg.SVG r0 = r6.f2008a
            if (r0 == 0) goto L33
            com.caverock.androidsvg.SVG$Svg r0 = r0.getRootElement()
            if (r0 == 0) goto L33
            goto L3b
        L33:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Unable to load SVG from assets"
            r7.<init>(r8)
            throw r7
        L3b:
            java.lang.String r0 = r7.ImageAsset()
            r3 = 0
            if (r0 == 0) goto L94
            int r4 = r0.length()
            if (r4 == 0) goto L94
            org.osmdroid.views.MapView r4 = r6.f2016a     // Catch: java.io.IOException -> L57 com.caverock.androidsvg.SVGParseException -> L5e
            android.content.Context r4 = r4.getContext()     // Catch: java.io.IOException -> L57 com.caverock.androidsvg.SVGParseException -> L5e
            android.content.res.AssetManager r4 = r4.getAssets()     // Catch: java.io.IOException -> L57 com.caverock.androidsvg.SVGParseException -> L5e
            com.caverock.androidsvg.SVG r4 = com.caverock.androidsvg.SVG.getFromAsset(r4, r0)     // Catch: java.io.IOException -> L57 com.caverock.androidsvg.SVGParseException -> L5e
            goto L65
        L57:
            r4 = move-exception
            java.lang.String r5 = com.google.appinventor.components.runtime.util.b.f2003a
            android.util.Log.e(r5, r1, r4)
            goto L64
        L5e:
            r4 = move-exception
            java.lang.String r5 = com.google.appinventor.components.runtime.util.b.f2003a
            android.util.Log.e(r5, r2, r4)
        L64:
            r4 = r3
        L65:
            if (r4 != 0) goto L93
            com.google.appinventor.components.runtime.Form r5 = r6.f2010a     // Catch: java.lang.Throwable -> L78 java.io.IOException -> L7a com.caverock.androidsvg.SVGParseException -> L81
            java.io.InputStream r3 = com.google.appinventor.components.runtime.util.MediaUtil.openMedia(r5, r0)     // Catch: java.lang.Throwable -> L78 java.io.IOException -> L7a com.caverock.androidsvg.SVGParseException -> L81
            com.caverock.androidsvg.SVG r0 = com.caverock.androidsvg.SVG.getFromInputStream(r3)     // Catch: java.lang.Throwable -> L78 java.io.IOException -> L7a com.caverock.androidsvg.SVGParseException -> L81
            java.lang.String r1 = com.google.appinventor.components.runtime.util.b.f2003a
            com.google.appinventor.components.runtime.util.IOUtils.closeQuietly(r1, r3)
            r3 = r0
            goto L94
        L78:
            r7 = move-exception
            goto L8d
        L7a:
            r0 = move-exception
            java.lang.String r2 = com.google.appinventor.components.runtime.util.b.f2003a     // Catch: java.lang.Throwable -> L78
            android.util.Log.e(r2, r1, r0)     // Catch: java.lang.Throwable -> L78
            goto L87
        L81:
            r0 = move-exception
            java.lang.String r1 = com.google.appinventor.components.runtime.util.b.f2003a     // Catch: java.lang.Throwable -> L78
            android.util.Log.e(r1, r2, r0)     // Catch: java.lang.Throwable -> L78
        L87:
            java.lang.String r0 = com.google.appinventor.components.runtime.util.b.f2003a
            com.google.appinventor.components.runtime.util.IOUtils.closeQuietly(r0, r3)
            goto L93
        L8d:
            java.lang.String r8 = com.google.appinventor.components.runtime.util.b.f2003a
            com.google.appinventor.components.runtime.util.IOUtils.closeQuietly(r8, r3)
            throw r7
        L93:
            r3 = r4
        L94:
            if (r3 != 0) goto L98
            com.caverock.androidsvg.SVG r3 = r6.f2008a
        L98:
            android.graphics.drawable.Drawable r7 = r6.a(r7, r3)     // Catch: java.lang.Exception -> La0
            r8.onSuccess(r7)     // Catch: java.lang.Exception -> La0
            goto La8
        La0:
            r7 = move-exception
            java.lang.String r7 = r7.getMessage()
            r8.onFailure(r7)
        La8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.appinventor.components.runtime.util.b.b(com.google.appinventor.components.runtime.util.MapFactory$MapMarker, com.google.appinventor.components.runtime.util.AsyncCallbackPair):void");
    }

    private void c(final MapFactory.MapMarker mapMarker, final AsyncCallbackPair<Drawable> asyncCallbackPair) {
        MediaUtil.getBitmapDrawableAsync(this.f2010a, mapMarker.ImageAsset(), mapMarker.Width(), mapMarker.Height(), new AsyncCallbackPair<BitmapDrawable>() { // from class: com.google.appinventor.components.runtime.util.b.4
            @Override // com.google.appinventor.components.runtime.util.AsyncCallbackPair
            public void onFailure(String str) {
                asyncCallbackPair.onSuccess(b.this.a(mapMarker));
            }

            @Override // com.google.appinventor.components.runtime.util.AsyncCallbackPair
            public void onSuccess(BitmapDrawable bitmapDrawable) {
                bitmapDrawable.setAlpha(Math.round(mapMarker.FillOpacity() * 255.0f));
                asyncCallbackPair.onSuccess(bitmapDrawable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Drawable a(MapFactory.MapMarker mapMarker) {
        return a(mapMarker, this.f2008a);
    }

    private static float a(SVG.Svg svg) {
        if (svg.width != null) {
            return svg.width.floatValue();
        }
        if (svg.viewBox != null) {
            return svg.viewBox.width;
        }
        return 30.0f;
    }

    private static float b(SVG.Svg svg) {
        if (svg.height != null) {
            return svg.height.floatValue();
        }
        if (svg.viewBox != null) {
            return svg.viewBox.height;
        }
        return 50.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.graphics.drawable.Drawable a(com.google.appinventor.components.runtime.util.MapFactory.MapMarker r20, com.caverock.androidsvg.SVG r21) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.appinventor.components.runtime.util.b.a(com.google.appinventor.components.runtime.util.MapFactory$MapMarker, com.caverock.androidsvg.SVG):android.graphics.drawable.Drawable");
    }

    private void d(MapFactory.MapMarker mapMarker, AsyncCallbackPair<Marker> asyncCallbackPair) throws IOException {
        final OverlayWithIW marker = new Marker(this.f2016a);
        this.f2014a.put(mapMarker, marker);
        marker.setDraggable(mapMarker.Draggable());
        marker.setTitle(mapMarker.Title());
        marker.setSnippet(mapMarker.Description());
        marker.setPosition(new GeoPoint(mapMarker.Latitude(), mapMarker.Longitude()));
        marker.setAnchor(0.5f, 1.0f);
        a(mapMarker, new AsyncCallbackFacade<Drawable, Marker>(asyncCallbackPair) { // from class: com.google.appinventor.components.runtime.util.b.5
            @Override // com.google.appinventor.components.runtime.util.AsyncCallbackFacade, com.google.appinventor.components.runtime.util.AsyncCallbackPair
            public void onFailure(String str) {
                this.callback.onFailure(str);
            }

            @Override // com.google.appinventor.components.runtime.util.AsyncCallbackPair
            public void onSuccess(Drawable drawable) {
                marker.setIcon(drawable);
                this.callback.onSuccess(marker);
            }
        });
    }

    private Polyline a(MapFactory.MapLineString mapLineString) {
        Polyline polyline = new Polyline();
        polyline.setDraggable(mapLineString.Draggable());
        polyline.setTitle(mapLineString.Title());
        polyline.setSnippet(mapLineString.Description());
        polyline.setPoints(mapLineString.getPoints());
        polyline.setColor(mapLineString.StrokeColor());
        polyline.setWidth(mapLineString.StrokeWidth());
        polyline.setInfoWindow(this.f2020a);
        return polyline;
    }

    private void a(Polygon polygon, MapFactory.MapFeature mapFeature) {
        polygon.setDraggable(mapFeature.Draggable());
        polygon.setTitle(mapFeature.Title());
        polygon.setSnippet(mapFeature.Description());
        polygon.setStrokeColor(((MapFactory.HasStroke) mapFeature).StrokeColor());
        polygon.setStrokeWidth(r0.StrokeWidth());
        polygon.setFillColor(((MapFactory.HasFill) mapFeature).FillColor());
        polygon.setInfoWindow(this.f2020a);
    }

    private d a(MapFactory.MapPolygon mapPolygon) {
        d dVar = new d();
        a(dVar, mapPolygon);
        dVar.setMultiPoints(mapPolygon.getPoints());
        dVar.setMultiHoles(mapPolygon.getHolePoints());
        return dVar;
    }

    private Polygon a(MapFactory.MapCircle mapCircle) {
        Polygon polygon = new Polygon();
        a(polygon, mapCircle);
        polygon.setPoints(Polygon.pointsAsCircle(new GeoPoint(mapCircle.Latitude(), mapCircle.Longitude()), mapCircle.Radius()));
        return polygon;
    }

    private Polygon a(MapFactory.MapRectangle mapRectangle) {
        org.osmdroid.util.BoundingBox boundingBox = new org.osmdroid.util.BoundingBox(mapRectangle.NorthLatitude(), mapRectangle.EastLongitude(), mapRectangle.SouthLatitude(), mapRectangle.WestLongitude());
        Polygon polygon = new Polygon();
        a(polygon, mapRectangle);
        polygon.setPoints(new ArrayList(Polygon.pointsAsRect(boundingBox)));
        return polygon;
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void showFeature(MapFactory.MapFeature mapFeature) {
        if (this.f2025c.contains(mapFeature)) {
            return;
        }
        showOverlay(this.f2014a.get(mapFeature));
    }

    protected void showOverlay(OverlayWithIW overlayWithIW) {
        this.f2016a.getOverlayManager().add(overlayWithIW);
        this.f2016a.invalidate();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void hideFeature(MapFactory.MapFeature mapFeature) {
        hideOverlay(this.f2014a.get(mapFeature));
    }

    protected void hideOverlay(OverlayWithIW overlayWithIW) {
        this.f2016a.getOverlayManager().remove(overlayWithIW);
        this.f2016a.invalidate();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public boolean isFeatureVisible(MapFactory.MapFeature mapFeature) {
        OverlayWithIW overlayWithIW = this.f2014a.get(mapFeature);
        return overlayWithIW != null && this.f2016a.getOverlayManager().contains(overlayWithIW);
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public boolean isFeatureCollectionVisible(MapFactory.MapFeatureCollection mapFeatureCollection) {
        return !this.f2023b.contains(mapFeatureCollection);
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void setFeatureCollectionVisible(MapFactory.MapFeatureCollection mapFeatureCollection, boolean z) {
        if (z || !this.f2023b.contains(mapFeatureCollection)) {
            if (!z || this.f2023b.contains(mapFeatureCollection)) {
                if (z) {
                    this.f2023b.remove(mapFeatureCollection);
                    for (MapFactory.MapFeature mapFeature : mapFeatureCollection) {
                        this.f2025c.remove(mapFeature);
                        if (mapFeature.Visible()) {
                            showFeature(mapFeature);
                        }
                    }
                    return;
                }
                this.f2023b.add(mapFeatureCollection);
                for (MapFactory.MapFeature mapFeature2 : mapFeatureCollection) {
                    this.f2025c.add(mapFeature2);
                    hideFeature(mapFeature2);
                }
            }
        }
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void showInfobox(MapFactory.MapFeature mapFeature) {
        Polyline polyline = (OverlayWithIW) this.f2014a.get(mapFeature);
        if (polyline instanceof Marker) {
            polyline.showInfoWindow();
        } else if (polyline instanceof Polyline) {
            polyline.showInfoWindow(mapFeature.getCentroid());
        } else {
            ((Polygon) polyline).showInfoWindow(mapFeature.getCentroid());
        }
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void hideInfobox(MapFactory.MapFeature mapFeature) {
        this.f2014a.get(mapFeature).closeInfoWindow();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public boolean isInfoboxVisible(MapFactory.MapFeature mapFeature) {
        OverlayWithIW overlayWithIW = this.f2014a.get(mapFeature);
        return overlayWithIW != null && overlayWithIW.isInfoWindowOpen();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public org.osmdroid.util.BoundingBox getBoundingBox() {
        return this.f2016a.getBoundingBox();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void setBoundingBox(org.osmdroid.util.BoundingBox boundingBox) {
        this.f2016a.getController().setCenter(boundingBox.getCenter());
        this.f2016a.getController().zoomToSpan(boundingBox.getLatitudeSpan(), boundingBox.getLongitudeSpan());
    }

    public boolean onScroll(ScrollEvent scrollEvent) {
        Iterator<MapFactory.MapEventListener> it = this.f2015a.iterator();
        while (it.hasNext()) {
            it.next().onBoundsChanged();
        }
        return true;
    }

    public boolean onZoom(ZoomEvent zoomEvent) {
        this.f2013a.updateButtons();
        Iterator<MapFactory.MapEventListener> it = this.f2015a.iterator();
        while (it.hasNext()) {
            it.next().onZoom();
        }
        return true;
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public LocationSensor.LocationSensorListener getLocationListener() {
        return this.f2011a;
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public int getOverlayCount() {
        System.err.println(this.f2016a.getOverlays());
        return this.f2016a.getOverlays().size();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void setRotation(float f) {
        this.f2016a.setMapOrientation(f);
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public float getRotation() {
        return this.f2016a.getMapOrientation();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void setScaleVisible(boolean z) {
        this.f2017a.setEnabled(z);
        this.f2016a.invalidate();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public boolean isScaleVisible() {
        return this.f2017a.isEnabled();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void setScaleUnits(MapFactory.MapScaleUnits mapScaleUnits) {
        int i = AnonymousClass6.b[mapScaleUnits.ordinal()];
        if (i == 1) {
            this.f2017a.setUnitsOfMeasure(ScaleBarOverlay.UnitsOfMeasure.metric);
        } else if (i == 2) {
            this.f2017a.setUnitsOfMeasure(ScaleBarOverlay.UnitsOfMeasure.imperial);
        } else {
            throw new IllegalArgumentException("Unallowable unit system: " + mapScaleUnits);
        }
        this.f2016a.invalidate();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public MapFactory.MapScaleUnits getScaleUnits() {
        int i = AnonymousClass6.c[this.f2017a.getUnitsOfMeasure().ordinal()];
        if (i == 1) {
            return MapFactory.MapScaleUnits.IMPERIAL;
        }
        if (i == 2) {
            return MapFactory.MapScaleUnits.METRIC;
        }
        throw new IllegalStateException("Somehow we have an unallowed unit system");
    }

    /* renamed from: com.google.appinventor.components.runtime.util.b$6, reason: invalid class name */
    static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;
        static final /* synthetic */ int[] c;
        static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[ScaleUnits.values().length];
            d = iArr;
            try {
                iArr[ScaleUnits.Metric.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                d[ScaleUnits.Imperial.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[ScaleBarOverlay.UnitsOfMeasure.values().length];
            c = iArr2;
            try {
                iArr2[ScaleBarOverlay.UnitsOfMeasure.imperial.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                c[ScaleBarOverlay.UnitsOfMeasure.metric.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr3 = new int[MapFactory.MapScaleUnits.values().length];
            b = iArr3;
            try {
                iArr3[MapFactory.MapScaleUnits.METRIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[MapFactory.MapScaleUnits.IMPERIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr4 = new int[MapType.values().length];
            a = iArr4;
            try {
                iArr4[MapType.Road.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[MapType.Aerial.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[MapType.Terrain.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public void setScaleUnitsAbstract(ScaleUnits scaleUnits) {
        int i = AnonymousClass6.d[scaleUnits.ordinal()];
        if (i == 1) {
            this.f2017a.setUnitsOfMeasure(ScaleBarOverlay.UnitsOfMeasure.metric);
        } else if (i == 2) {
            this.f2017a.setUnitsOfMeasure(ScaleBarOverlay.UnitsOfMeasure.imperial);
        }
        this.f2016a.invalidate();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapController
    public ScaleUnits getScaleUnitsAbstract() {
        int i = AnonymousClass6.c[this.f2017a.getUnitsOfMeasure().ordinal()];
        if (i == 1) {
            return ScaleUnits.Imperial;
        }
        if (i == 2) {
            return ScaleUnits.Metric;
        }
        throw new IllegalStateException("Somehow we have an unallowed unit system");
    }

    static class d extends Polygon {
        private List<Polygon> a = new ArrayList();

        /* renamed from: a, reason: collision with other field name */
        private Polygon.OnClickListener f2045a;

        /* renamed from: a, reason: collision with other field name */
        private Polygon.OnDragListener f2046a;

        /* renamed from: a, reason: collision with other field name */
        private boolean f2047a;

        d() {
        }

        public void showInfoWindow() {
            if (this.a.size() > 0) {
                this.a.get(0).showInfoWindow();
            }
        }

        public void draw(Canvas canvas, MapView mapView, boolean z) {
            Iterator<Polygon> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().draw(canvas, mapView, z);
            }
        }

        public List<List<GeoPoint>> getMultiPoints() {
            ArrayList arrayList = new ArrayList();
            Iterator<Polygon> it = this.a.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getPoints());
            }
            return arrayList;
        }

        public void setMultiPoints(List<List<GeoPoint>> list) {
            Iterator<Polygon> it = this.a.iterator();
            Iterator<List<GeoPoint>> it2 = list.iterator();
            while (it.hasNext() && it2.hasNext()) {
                it.next().setPoints(it2.next());
            }
            while (it.hasNext()) {
                it.next();
                it.remove();
            }
            while (it2.hasNext()) {
                Polygon polygon = new Polygon();
                polygon.setPoints(it2.next());
                polygon.setStrokeColor(getStrokeColor());
                polygon.setFillColor(getFillColor());
                polygon.setStrokeWidth(getStrokeWidth());
                polygon.setInfoWindow(getInfoWindow());
                polygon.setDraggable(this.f2047a);
                polygon.setOnClickListener(this.f2045a);
                polygon.setOnDragListener(this.f2046a);
                this.a.add(polygon);
            }
        }

        public List<List<List<GeoPoint>>> getMultiHoles() {
            ArrayList arrayList = new ArrayList();
            Iterator<Polygon> it = this.a.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getHoles());
            }
            return arrayList;
        }

        public void setMultiHoles(List<List<List<GeoPoint>>> list) {
            if (list == null || list.isEmpty()) {
                Iterator<Polygon> it = this.a.iterator();
                while (it.hasNext()) {
                    it.next().setHoles(Collections.emptyList());
                }
            } else {
                if (list.size() != this.a.size()) {
                    throw new IllegalArgumentException("Holes and points are not of the same arity.");
                }
                Iterator<Polygon> it2 = this.a.iterator();
                Iterator<List<List<GeoPoint>>> it3 = list.iterator();
                while (it2.hasNext() && it3.hasNext()) {
                    it2.next().setHoles(it3.next());
                }
            }
        }

        public void setDraggable(boolean z) {
            super.setDraggable(z);
            this.f2047a = z;
            Iterator<Polygon> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().setDraggable(z);
            }
        }

        public void setOnClickListener(Polygon.OnClickListener onClickListener) {
            super.setOnClickListener(onClickListener);
            this.f2045a = onClickListener;
            Iterator<Polygon> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().setOnClickListener(onClickListener);
            }
        }

        public void setOnDragListener(Polygon.OnDragListener onDragListener) {
            super.setOnDragListener(onDragListener);
            this.f2046a = onDragListener;
            Iterator<Polygon> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().setOnDragListener(onDragListener);
            }
        }

        public void setStrokeWidth(float f) {
            super.setStrokeWidth(f);
            Iterator<Polygon> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().setStrokeWidth(f);
            }
        }

        public void setStrokeColor(int i) {
            super.setStrokeColor(i);
            Iterator<Polygon> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().setStrokeColor(i);
            }
        }

        public void setFillColor(int i) {
            super.setFillColor(i);
            Iterator<Polygon> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().setFillColor(i);
            }
        }

        public void setTitle(String str) {
            super.setTitle(str);
            Iterator<Polygon> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().setTitle(str);
            }
        }

        public void setSnippet(String str) {
            super.setSnippet(str);
            Iterator<Polygon> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().setSnippet(str);
            }
        }

        public boolean onSingleTapConfirmed(MotionEvent motionEvent, MapView mapView) {
            Iterator<Polygon> it = this.a.iterator();
            while (it.hasNext()) {
                if (it.next().onSingleTapConfirmed(motionEvent, mapView)) {
                    return true;
                }
            }
            return false;
        }

        public boolean contains(MotionEvent motionEvent) {
            Iterator<Polygon> it = this.a.iterator();
            while (it.hasNext()) {
                if (it.next().contains(motionEvent)) {
                    return true;
                }
            }
            return false;
        }

        public boolean onLongPress(MotionEvent motionEvent, MapView mapView) {
            boolean zContains = contains(motionEvent);
            if (zContains) {
                if (this.mDraggable) {
                    this.mIsDragged = true;
                    closeInfoWindow();
                    this.mDragStartPoint = motionEvent;
                    if (this.mOnDragListener != null) {
                        this.mOnDragListener.onDragStart(this);
                    }
                    moveToEventPosition(motionEvent, this.mDragStartPoint, mapView);
                } else if (this.mOnClickListener != null) {
                    this.mOnClickListener.onLongClick(this, mapView, mapView.getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY()));
                }
            }
            return zContains;
        }

        public void moveToEventPosition(MotionEvent motionEvent, MotionEvent motionEvent2, MapView mapView) {
            Iterator<Polygon> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().moveToEventPosition(motionEvent, motionEvent2, mapView);
            }
        }

        public void finishMove(MotionEvent motionEvent, MotionEvent motionEvent2, MapView mapView) {
            Iterator<Polygon> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().finishMove(motionEvent, motionEvent2, mapView);
            }
        }

        public boolean onTouchEvent(MotionEvent motionEvent, MapView mapView) {
            if (this.mDraggable && this.mIsDragged) {
                if (motionEvent.getAction() == 1) {
                    this.mIsDragged = false;
                    finishMove(this.mDragStartPoint, motionEvent, mapView);
                    if (this.mOnDragListener != null) {
                        this.mOnDragListener.onDragEnd(this);
                    }
                    return true;
                }
                if (motionEvent.getAction() == 2) {
                    moveToEventPosition(motionEvent, this.mDragStartPoint, mapView);
                    if (this.mOnDragListener != null) {
                        this.mOnDragListener.onDrag(this);
                    }
                    return true;
                }
            }
            return false;
        }
    }
}
