package com.google.appinventor.components.runtime;

import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.runtime.util.GeometryUtil;
import com.google.appinventor.components.runtime.util.MapFactory;
import com.google.appinventor.components.runtime.util.YailList;
import com.pnikosis.materialishprogress.BuildConfig;
import org.locationtech.jts.geom.Geometry;
import org.osmdroid.util.GeoPoint;

@SimpleObject
/* loaded from: classes.dex */
public abstract class MapFeatureBase implements MapFactory.HasStroke, MapFactory.MapFeature {

    /* renamed from: a, reason: collision with other field name */
    private final MapFactory.MapFeatureVisitor<Double> f758a;
    protected MapFactory.MapFeatureContainer container;
    protected Map map;

    /* renamed from: a, reason: collision with other field name */
    private boolean f762a = true;

    /* renamed from: a, reason: collision with other field name */
    private int f757a = -16777216;
    private float a = 1.0f;
    private int b = 1;

    /* renamed from: a, reason: collision with other field name */
    private String f759a = "";

    /* renamed from: b, reason: collision with other field name */
    private String f764b = "";

    /* renamed from: b, reason: collision with other field name */
    private boolean f765b = false;
    private boolean c = false;

    /* renamed from: a, reason: collision with other field name */
    private GeoPoint f761a = null;

    /* renamed from: b, reason: collision with other field name */
    private MapFactory.MapFeatureVisitor<Double> f763b = new MapFactory.MapFeatureVisitor<Double>() { // from class: com.google.appinventor.components.runtime.MapFeatureBase.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeatureVisitor
        public Double visit(MapFactory.MapMarker mapMarker, Object... objArr) {
            return Double.valueOf(GeometryUtil.distanceBetween(mapMarker, (GeoPoint) objArr[0]));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeatureVisitor
        public Double visit(MapFactory.MapLineString mapLineString, Object... objArr) {
            if (((Boolean) objArr[1]).booleanValue()) {
                return Double.valueOf(GeometryUtil.distanceBetweenCentroids(mapLineString, (GeoPoint) objArr[0]));
            }
            return Double.valueOf(GeometryUtil.distanceBetweenEdges(mapLineString, (GeoPoint) objArr[0]));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeatureVisitor
        public Double visit(MapFactory.MapPolygon mapPolygon, Object... objArr) {
            if (((Boolean) objArr[1]).booleanValue()) {
                return Double.valueOf(GeometryUtil.distanceBetweenCentroids(mapPolygon, (GeoPoint) objArr[0]));
            }
            return Double.valueOf(GeometryUtil.distanceBetweenEdges(mapPolygon, (GeoPoint) objArr[0]));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeatureVisitor
        public Double visit(MapFactory.MapCircle mapCircle, Object... objArr) {
            if (((Boolean) objArr[1]).booleanValue()) {
                return Double.valueOf(GeometryUtil.distanceBetweenCentroids(mapCircle, (GeoPoint) objArr[0]));
            }
            return Double.valueOf(GeometryUtil.distanceBetweenEdges(mapCircle, (GeoPoint) objArr[0]));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeatureVisitor
        public Double visit(MapFactory.MapRectangle mapRectangle, Object... objArr) {
            if (((Boolean) objArr[1]).booleanValue()) {
                return Double.valueOf(GeometryUtil.distanceBetweenCentroids(mapRectangle, (GeoPoint) objArr[0]));
            }
            return Double.valueOf(GeometryUtil.distanceBetweenEdges(mapRectangle, (GeoPoint) objArr[0]));
        }
    };

    /* renamed from: a, reason: collision with other field name */
    private Geometry f760a = null;

    protected abstract Geometry computeGeometry();

    protected MapFeatureBase(MapFactory.MapFeatureContainer mapFeatureContainer, MapFactory.MapFeatureVisitor<Double> mapFeatureVisitor) {
        this.container = null;
        this.map = null;
        this.container = mapFeatureContainer;
        this.map = mapFeatureContainer.getMap();
        this.f758a = mapFeatureVisitor;
        Description("");
        Draggable(false);
        EnableInfobox(false);
        StrokeColor(-16777216);
        StrokeOpacity(1.0f);
        StrokeWidth(1);
        Title("");
        Visible(true);
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeature
    public void setMap(MapFactory.MapFeatureContainer mapFeatureContainer) {
        this.map = mapFeatureContainer.getMap();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeature
    public void removeFromMap() {
        this.map.getController().removeFeature(this);
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeature
    @SimpleProperty
    @DesignerProperty(defaultValue = "True", editorType = "visibility")
    public void Visible(boolean z) {
        if (this.f762a == z) {
            return;
        }
        this.f762a = z;
        if (z) {
            this.map.getController().showFeature(this);
        } else {
            this.map.getController().hideFeature(this);
        }
        this.map.getView().invalidate();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeature
    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Specifies whether the %type% should be visible on the screen. Value is true if the component is showing and false if hidden.")
    public boolean Visible() {
        return this.f762a;
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.HasStroke
    @SimpleProperty
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_BLACK, editorType = "color")
    public void StrokeColor(int i) {
        this.f757a = i;
        this.map.getController().updateFeatureStroke(this);
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.HasStroke
    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "The paint color used to outline the %type%.")
    public int StrokeColor() {
        return this.f757a;
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.HasStroke
    @SimpleProperty
    @DesignerProperty(defaultValue = BuildConfig.VERSION_NAME, editorType = "float")
    public void StrokeOpacity(float f) {
        this.a = f;
        this.f757a = (Math.round(f * 255.0f) << 24) | (this.f757a & 16777215);
        this.map.getController().updateFeatureStroke(this);
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.HasStroke
    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "The opacity of the stroke used to outline the map feature.")
    public float StrokeOpacity() {
        return this.a;
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.HasStroke
    @SimpleProperty
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_ACTION, editorType = "integer")
    public void StrokeWidth(int i) {
        this.b = i;
        this.map.getController().updateFeatureStroke(this);
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.HasStroke
    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "The width of the stroke used to outline the %type%.")
    public int StrokeWidth() {
        return this.b;
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeature
    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void Draggable(boolean z) {
        this.f765b = z;
        this.map.getController().updateFeatureDraggable(this);
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeature
    @SimpleProperty(description = "The Draggable property is used to set whether or not the user can drag the %type% by long-pressing and then dragging the %type% to a new location.")
    public boolean Draggable() {
        return this.f765b;
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeature
    @SimpleProperty
    @DesignerProperty
    public void Title(String str) {
        this.f759a = str;
        this.map.getController().updateFeatureText(this);
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeature
    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "The title displayed in the info window that appears when the user clicks on the %type%.")
    public String Title() {
        return this.f759a;
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeature
    @SimpleProperty
    @DesignerProperty
    public void Description(String str) {
        this.f764b = str;
        this.map.getController().updateFeatureText(this);
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeature
    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "The description displayed in the info window that appears when the user clicks on the %type%.")
    public String Description() {
        return this.f764b;
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeature
    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void EnableInfobox(boolean z) {
        this.c = z;
        this.map.getController().updateFeatureText(this);
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeature
    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Enable or disable the infobox window display when the user taps the %type%.")
    public boolean EnableInfobox() {
        return this.c;
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeature
    @SimpleFunction(description = "Show the infobox for the %type%. This will show the infobox even if EnableInfobox is set to false.")
    public void ShowInfobox() {
        this.map.getController().showInfobox(this);
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeature
    @SimpleFunction(description = "Hide the infobox if it is shown. If the infobox is not visible this function has no effect.")
    public void HideInfobox() {
        this.map.getController().hideInfobox(this);
    }

    public YailList Centroid() {
        return GeometryUtil.asYailList(getCentroid());
    }

    @SimpleFunction(description = "Compute the distance, in meters, between a %type% and a latitude, longitude point.")
    public double DistanceToPoint(double d, double d2, boolean z) {
        return ((Double) accept(this.f763b, new GeoPoint(d, d2), Boolean.valueOf(z))).doubleValue();
    }

    @SimpleFunction(description = "Compute the distance, in meters, between two map features.")
    public double DistanceToFeature(MapFactory.MapFeature mapFeature, boolean z) {
        if (mapFeature == null) {
            return -1.0d;
        }
        return ((Double) mapFeature.accept(this.f758a, this, Boolean.valueOf(z))).doubleValue();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeature
    @SimpleEvent(description = "The user clicked on the %type%.")
    public void Click() {
        EventDispatcher.dispatchEvent(this, "Click", new Object[0]);
        this.container.FeatureClick(this);
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeature
    @SimpleEvent(description = "The user long-pressed on the %type%. This event will only trigger if Draggable is false.")
    public void LongClick() {
        EventDispatcher.dispatchEvent(this, "LongClick", new Object[0]);
        this.container.FeatureLongClick(this);
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeature
    @SimpleEvent(description = "The user started a drag operation.")
    public void StartDrag() {
        EventDispatcher.dispatchEvent(this, "StartDrag", new Object[0]);
        this.container.FeatureStartDrag(this);
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeature
    @SimpleEvent(description = "The user dragged the %type%.")
    public void Drag() {
        EventDispatcher.dispatchEvent(this, "Drag", new Object[0]);
        this.container.FeatureDrag(this);
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeature
    @SimpleEvent(description = "The user stopped a drag operation.")
    public void StopDrag() {
        EventDispatcher.dispatchEvent(this, "StopDrag", new Object[0]);
        this.container.FeatureStopDrag(this);
    }

    @Override // com.google.appinventor.components.runtime.Component
    public HandlesEventDispatching getDispatchDelegate() {
        return this.map.getDispatchDelegate();
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeature
    public final synchronized GeoPoint getCentroid() {
        if (this.f761a == null) {
            this.f761a = GeometryUtil.jtsPointToGeoPoint(getGeometry().getCentroid());
        }
        return this.f761a;
    }

    @Override // com.google.appinventor.components.runtime.util.MapFactory.MapFeature
    public final synchronized Geometry getGeometry() {
        if (this.f760a == null) {
            this.f760a = computeGeometry();
        }
        return this.f760a;
    }

    protected final synchronized void clearGeometry() {
        this.f761a = null;
        this.f760a = null;
    }
}
