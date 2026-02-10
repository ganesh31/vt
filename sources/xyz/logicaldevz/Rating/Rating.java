package xyz.logicaldevz.Rating;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.LayerDrawable;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.runtime.AndroidNonvisibleComponent;
import com.google.appinventor.components.runtime.AndroidViewComponent;
import com.google.appinventor.components.runtime.ComponentContainer;
import com.google.appinventor.components.runtime.EventDispatcher;

@DesignerComponent(category = ComponentCategory.EXTENSION, description = "", iconName = "", nonVisible = true, version = 1)
@SimpleObject(external = true)
/* loaded from: classes2.dex */
public class Rating extends AndroidNonvisibleComponent {
    private Context context;
    private int progressColor;
    private RatingBar ratingBar;

    public Rating(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.context = componentContainer.$context();
        this.ratingBar = new RatingBar(this.context);
    }

    @SimpleFunction(description = "Create rating bar programmatically")
    public void CreateRatingBar(AndroidViewComponent androidViewComponent, int i) {
        LinearLayout linearLayout = new LinearLayout(this.context);
        this.ratingBar.setNumStars(i);
        linearLayout.addView(this.ratingBar);
        ((ViewGroup) androidViewComponent.getView()).addView(linearLayout);
        this.ratingBar.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() { // from class: xyz.logicaldevz.Rating.Rating.1
            @Override // android.widget.RatingBar.OnRatingBarChangeListener
            public void onRatingChanged(RatingBar ratingBar, float f, boolean z) {
                Rating.this.RatingChanged(f, z);
            }
        });
    }

    @SimpleProperty(description = "Get number of stars")
    public int GetNumStars() {
        return this.ratingBar.getNumStars();
    }

    @SimpleProperty(description = "Get rating bar value")
    public float GetRating() {
        return this.ratingBar.getRating();
    }

    @SimpleProperty(description = "Get step size of the rating bar")
    public float GetStepSize() {
        return this.ratingBar.getStepSize();
    }

    @SimpleProperty
    public boolean IsIndicator() {
        return this.ratingBar.isIndicator();
    }

    @SimpleEvent
    public void RatingChanged(float f, boolean z) {
        EventDispatcher.dispatchEvent(this, "OnRatingChanged", Float.valueOf(f), Boolean.valueOf(z));
    }

    @SimpleProperty(description = "To set if rating bar is indicator or not")
    public void SetIndicator(boolean z) {
        this.ratingBar.setIsIndicator(z);
    }

    @SimpleProperty(description = "Set the upper range of the progress bar max value")
    public void SetMax(int i) {
        this.ratingBar.setMax(i);
    }

    @SimpleProperty(description = "To set the color of progress of rating bar")
    public void SetProgressColor(int i) {
        this.progressColor = i;
        try {
            LayerDrawable layerDrawable = (LayerDrawable) this.ratingBar.getProgressDrawable();
            if (layerDrawable != null) {
                layerDrawable.getDrawable(2).setColorFilter(i, PorterDuff.Mode.SRC_IN);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SimpleProperty(description = "To set rating bar value")
    public void SetRating(float f) {
        this.ratingBar.setRating(f);
    }

    @SimpleProperty(description = "To set the step size of the rating bar")
    public void SetStepSize(float f) {
        this.ratingBar.setStepSize(f);
    }
}
