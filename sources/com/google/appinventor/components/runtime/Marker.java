package com.google.appinventor.components.runtime;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.appinventor.components.annotations.Asset;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.Options;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.HorizontalAlignment;
import com.google.appinventor.components.common.MapFeature;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.common.VerticalAlignment;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.GeometryUtil;
import com.google.appinventor.components.runtime.util.MapFactory;
import org.locationtech.jts.geom.Geometry;
import org.osmdroid.api.IGeoPoint;
import org.osmdroid.util.GeoPoint;

@DesignerComponent(category = ComponentCategory.MAPS, description = "<p>An icon positioned at a point to indicate information on a map. Markers can be used to provide an info window, custom fill and stroke colors, and custom images to convey information to the user.</p>", version = 4)
@UsesLibraries(libraries = "osmdroid.aar, androidsvg.jar")
@SimpleObject
/* loaded from: classes.dex */
public class Marker extends MapFeatureBaseWithFill implements MapFactory.MapMarker {

    /* renamed from: a, reason: collision with other field name */
    private int f781a;

    /* renamed from: a, reason: collision with other field name */
    private final Handler f782a;

    /* renamed from: a, reason: collision with other field name */
    private HorizontalAlignment f783a;

    /* renamed from: a, reason: collision with other field name */
    private VerticalAlignment f784a;

    /* renamed from: a, reason: collision with other field name */
    private GeoPoint f785a;

    /* renamed from: a, reason: collision with other field name */
    private volatile boolean f786a;

    /* renamed from: b, reason: collision with other field name */
    private int f787b;

    /* renamed from: b, reason: collision with other field name */
    private String f788b;

    /* renamed from: a, reason: collision with other field name */
    private static final String f780a = Marker.class.getSimpleName();
    private static final MapFactory.MapFeatureVisitor<Double> a = new MapFactory.MapFeatureVisitor<Double>() { // from class: com.google.appinventor.components.runtime.Marker.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeatureVisitor
        public Double visit(MapFactory.MapMarker mapMarker, Object... objArr) {
            return Double.valueOf(GeometryUtil.distanceBetween((Marker) objArr[0], mapMarker));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeatureVisitor
        public Double visit(MapFactory.MapLineString mapLineString, Object... objArr) {
            if (((Boolean) objArr[1]).booleanValue()) {
                return Double.valueOf(GeometryUtil.distanceBetweenCentroids((Marker) objArr[0], mapLineString));
            }
            return Double.valueOf(GeometryUtil.distanceBetweenEdges((Marker) objArr[0], mapLineString));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeatureVisitor
        public Double visit(MapFactory.MapPolygon mapPolygon, Object... objArr) {
            if (((Boolean) objArr[1]).booleanValue()) {
                return Double.valueOf(GeometryUtil.distanceBetweenCentroids((Marker) objArr[0], mapPolygon));
            }
            return Double.valueOf(GeometryUtil.distanceBetweenEdges((Marker) objArr[0], mapPolygon));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeatureVisitor
        public Double visit(MapFactory.MapCircle mapCircle, Object... objArr) {
            if (((Boolean) objArr[1]).booleanValue()) {
                return Double.valueOf(GeometryUtil.distanceBetweenCentroids((Marker) objArr[0], mapCircle));
            }
            return Double.valueOf(GeometryUtil.distanceBetweenEdges((Marker) objArr[0], mapCircle));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeatureVisitor
        public Double visit(MapFactory.MapRectangle mapRectangle, Object... objArr) {
            if (((Boolean) objArr[1]).booleanValue()) {
                return Double.valueOf(GeometryUtil.distanceBetweenCentroids((Marker) objArr[0], mapRectangle));
            }
            return Double.valueOf(GeometryUtil.distanceBetweenEdges((Marker) objArr[0], mapRectangle));
        }
    };
    private static final MapFactory.MapFeatureVisitor<Double> b = new MapFactory.MapFeatureVisitor<Double>() { // from class: com.google.appinventor.components.runtime.Marker.2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeatureVisitor
        public Double visit(MapFactory.MapMarker mapMarker, Object... objArr) {
            return Double.valueOf(GeometryUtil.bearingTo((Marker) objArr[0], mapMarker));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeatureVisitor
        public Double visit(MapFactory.MapLineString mapLineString, Object... objArr) {
            if (((Boolean) objArr[1]).booleanValue()) {
                return Double.valueOf(GeometryUtil.bearingToCentroid((MapFactory.MapMarker) objArr[0], mapLineString));
            }
            return Double.valueOf(GeometryUtil.bearingToEdge((MapFactory.MapMarker) objArr[0], mapLineString));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeatureVisitor
        public Double visit(MapFactory.MapPolygon mapPolygon, Object... objArr) {
            if (((Boolean) objArr[1]).booleanValue()) {
                return Double.valueOf(GeometryUtil.bearingToCentroid((MapFactory.MapMarker) objArr[0], mapPolygon));
            }
            return Double.valueOf(GeometryUtil.bearingToEdge((MapFactory.MapMarker) objArr[0], mapPolygon));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeatureVisitor
        public Double visit(MapFactory.MapCircle mapCircle, Object... objArr) {
            if (((Boolean) objArr[1]).booleanValue()) {
                return Double.valueOf(GeometryUtil.bearingToCentroid((MapFactory.MapMarker) objArr[0], mapCircle));
            }
            return Double.valueOf(GeometryUtil.bearingToEdge((MapFactory.MapMarker) objArr[0], mapCircle));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeatureVisitor
        public Double visit(MapFactory.MapRectangle mapRectangle, Object... objArr) {
            if (((Boolean) objArr[1]).booleanValue()) {
                return Double.valueOf(GeometryUtil.bearingToCentroid((MapFactory.MapMarker) objArr[0], mapRectangle));
            }
            return Double.valueOf(GeometryUtil.bearingToEdge((MapFactory.MapMarker) objArr[0], mapRectangle));
        }
    };

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapMarker
    @SimpleProperty(userVisible = false)
    public void ShowShadow(boolean z) {
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapMarker
    @SimpleProperty(description = "Gets whether or not the shadow of the Marker is shown.")
    public boolean ShowShadow() {
        return false;
    }

    public Marker(MapFactory.MapFeatureContainer mapFeatureContainer) {
        super(mapFeatureContainer, a);
        this.f788b = "";
        this.f783a = HorizontalAlignment.Center;
        this.f784a = VerticalAlignment.Bottom;
        this.f785a = new GeoPoint(0.0d, 0.0d);
        this.f781a = -1;
        this.f787b = -1;
        this.f786a = false;
        this.f782a = new Handler(Looper.getMainLooper());
        mapFeatureContainer.addFeature(this);
        ShowShadow(false);
        AnchorHorizontal(3);
        AnchorVertical(3);
        ImageAsset("");
        Width(-1);
        Height(-1);
        Latitude(0.0d);
        Longitude(0.0d);
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeature
    @SimpleProperty(description = "Returns the type of the feature. For Markers, this returns MapFeature.Marker (\"Marker\").")
    @Options(MapFeature.class)
    public String Type() {
        return TypeAbstract().toUnderlyingValue();
    }

    public MapFeature TypeAbstract() {
        return MapFeature.Marker;
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapMarker
    @SimpleProperty
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_LATITUDE)
    public void Latitude(double d) {
        Log.d(f780a, "Latitude");
        if (d < -90.0d || d > 90.0d) {
            this.container.$form().dispatchErrorOccurredEvent(this, "Latitude", ErrorMessages.ERROR_INVALID_LATITUDE, Double.valueOf(d));
            return;
        }
        this.f785a.setLatitude(d);
        clearGeometry();
        this.map.getController().updateFeaturePosition(this);
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapMarker
    @SimpleProperty
    public double Latitude() {
        return this.f785a.getLatitude();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapMarker
    @SimpleProperty
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_LONGITUDE)
    public void Longitude(double d) {
        Log.d(f780a, "Longitude");
        if (d < -180.0d || d > 180.0d) {
            this.container.$form().dispatchErrorOccurredEvent(this, "Longitude", ErrorMessages.ERROR_INVALID_LONGITUDE, Double.valueOf(d));
            return;
        }
        this.f785a.setLongitude(d);
        clearGeometry();
        this.map.getController().updateFeaturePosition(this);
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapMarker
    @SimpleProperty
    public double Longitude() {
        return this.f785a.getLongitude();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapMarker
    @SimpleProperty
    @DesignerProperty(editorType = PropertyTypeConstants.PROPERTY_TYPE_ASSET)
    public void ImageAsset(@Asset String str) {
        Log.d(f780a, "ImageAsset");
        this.f788b = str;
        a();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapMarker
    @SimpleProperty(description = "The ImageAsset property is used to provide an alternative image for the Marker.")
    public String ImageAsset() {
        return this.f788b;
    }

    @Override // com.google.appinventor.components.runtime.MapFeatureBase, com.google.appinventor.components.runtime.util.MapFactory.HasStroke
    @SimpleProperty
    public void StrokeColor(int i) {
        super.StrokeColor(i);
        this.map.getController().updateFeatureStroke(this);
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapMarker
    @SimpleProperty
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_ENTRY, editorType = PropertyTypeConstants.PROPERTY_TYPE_HORIZONTAL_ALIGNMENT)
    public void AnchorHorizontal(@Options(HorizontalAlignment.class) int i) {
        HorizontalAlignment horizontalAlignmentFromUnderlyingValue = HorizontalAlignment.fromUnderlyingValue(Integer.valueOf(i));
        if (horizontalAlignmentFromUnderlyingValue == null) {
            this.container.$form().dispatchErrorOccurredEvent(this, "AnchorHorizontal", ErrorMessages.ERROR_INVALID_ANCHOR_HORIZONTAL, Integer.valueOf(i));
        } else {
            AnchorHorizontalAbstract(horizontalAlignmentFromUnderlyingValue);
        }
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapMarker
    @SimpleProperty(description = "The horizontal alignment property controls where the Marker's anchor is located relative to its width. The choices are: 1 = left aligned, 3 = horizontally centered, 2 = right aligned.")
    @Options(HorizontalAlignment.class)
    public int AnchorHorizontal() {
        return AnchorHorizontalAbstract().toUnderlyingValue().intValue();
    }

    public HorizontalAlignment AnchorHorizontalAbstract() {
        return this.f783a;
    }

    public void AnchorHorizontalAbstract(HorizontalAlignment horizontalAlignment) {
        if (horizontalAlignment != this.f783a) {
            this.f783a = horizontalAlignment;
            this.map.getController().updateFeaturePosition(this);
        }
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapMarker
    @SimpleProperty
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_ENTRY, editorType = PropertyTypeConstants.PROPERTY_TYPE_VERTICAL_ALIGNMENT)
    public void AnchorVertical(@Options(VerticalAlignment.class) int i) {
        VerticalAlignment verticalAlignmentFromUnderlyingValue = VerticalAlignment.fromUnderlyingValue(Integer.valueOf(i));
        if (verticalAlignmentFromUnderlyingValue == null) {
            this.container.$form().dispatchErrorOccurredEvent(this, "AnchorVertical", ErrorMessages.ERROR_INVALID_ANCHOR_VERTICAL, Integer.valueOf(i));
        } else {
            AnchorVerticalAbstract(verticalAlignmentFromUnderlyingValue);
        }
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapMarker
    @SimpleProperty(description = "The vertical alignment property controls where the Marker's anchor is located relative to its height. The choices are: 1 = aligned at the top, 2 = vertically centered, 3 = aligned at the bottom.")
    @Options(VerticalAlignment.class)
    public int AnchorVertical() {
        return AnchorVerticalAbstract().toUnderlyingValue().intValue();
    }

    public VerticalAlignment AnchorVerticalAbstract() {
        return this.f784a;
    }

    public void AnchorVerticalAbstract(VerticalAlignment verticalAlignment) {
        if (verticalAlignment != null) {
            this.f784a = verticalAlignment;
            this.map.getController().updateFeaturePosition(this);
        }
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapMarker
    @SimpleProperty
    public void Width(int i) {
        this.f781a = i;
        a();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapMarker
    @SimpleProperty
    public int Width() {
        int i = this.f781a;
        if (i == -2) {
            return this.map.getView().getWidth();
        }
        if (i >= -1000) {
            return i;
        }
        double d = -i;
        Double.isNaN(d);
        double width = this.map.getView().getWidth();
        Double.isNaN(width);
        return (int) (((d - 1000.0d) / 100.0d) * width);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    public void WidthPercent(int i) {
        this.f781a = (-1000) - i;
        a();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapMarker
    @SimpleProperty
    public void Height(int i) {
        this.f787b = i;
        a();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapMarker
    @SimpleProperty
    public int Height() {
        int i = this.f787b;
        if (i == -2) {
            return this.map.getView().getHeight();
        }
        if (i >= -1000) {
            return i;
        }
        double d = -i;
        Double.isNaN(d);
        double height = this.map.getView().getHeight();
        Double.isNaN(height);
        return (int) (((d - 1000.0d) / 100.0d) * height);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    public void HeightPercent(int i) {
        this.f787b = (-1000) - i;
        a();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapMarker
    @SimpleFunction(description = "Set the location of the marker.")
    public void SetLocation(double d, double d2) {
        Log.d(f780a, "SetLocation");
        this.f785a.setCoords(d, d2);
        clearGeometry();
        this.map.getController().updateFeaturePosition(this);
    }

    @Override // com.google.appinventor.components.runtime.MapFeatureBase
    public double DistanceToPoint(double d, double d2, boolean z) {
        return DistanceToPoint(d, d2);
    }

    @SimpleFunction(description = "Compute the distance, in meters, between a Marker and a latitude, longitude point.")
    public double DistanceToPoint(double d, double d2) {
        return GeometryUtil.distanceBetween(this, new GeoPoint(d, d2));
    }

    @SimpleFunction(description = "Returns the bearing from the Marker to the given latitude and longitude, in degrees from due north.")
    public double BearingToPoint(double d, double d2) {
        return this.f785a.bearingTo(new GeoPoint(d, d2));
    }

    @SimpleFunction(description = "Returns the bearing from the Marker to the given map feature, in degrees from due north. If the centroids parameter is true, the bearing will be to the center of the map feature. Otherwise, the bearing will be computed to the point in the feature nearest the Marker.")
    public double BearingToFeature(MapFactory.MapFeature mapFeature, boolean z) {
        if (mapFeature == null) {
            return -1.0d;
        }
        return ((Double) mapFeature.accept(b, this, Boolean.valueOf(z))).doubleValue();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapMarker
    public IGeoPoint getLocation() {
        return this.f785a;
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapMarker
    public void updateLocation(double d, double d2) {
        this.f785a = new GeoPoint(d, d2);
        clearGeometry();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeature
    public <T> T accept(MapFactory.MapFeatureVisitor<T> mapFeatureVisitor, Object... objArr) {
        return mapFeatureVisitor.visit(this, objArr);
    }

    @Override // com.google.appinventor.components.runtime.MapFeatureBase
    protected Geometry computeGeometry() {
        return GeometryUtil.createGeometry(this.f785a);
    }

    private void a() {
        synchronized (this) {
            if (this.f786a) {
                return;
            }
            this.f786a = true;
            this.f782a.postDelayed(new Runnable() { // from class: com.google.appinventor.components.runtime.Marker.3
                @Override // java.lang.Runnable
                public void run() {
                    Marker.this.map.getController().updateFeatureImage(Marker.this);
                    synchronized (Marker.this) {
                        Marker.this.f786a = false;
                    }
                }
            }, 1L);
        }
    }
}
