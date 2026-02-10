package com.jerin.s2b;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.google.appinventor.components.runtime.AndroidNonvisibleComponent;
import com.google.appinventor.components.runtime.AndroidViewComponent;
import com.google.appinventor.components.runtime.Component;
import com.google.appinventor.components.runtime.ComponentContainer;
import com.google.appinventor.components.runtime.EventDispatcher;
import com.google.appinventor.components.runtime.Form;
import com.google.appinventor.components.runtime.HVArrangement;
import com.google.appinventor.components.runtime.util.QUtil;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes2.dex */
public class ComponentToImage extends AndroidNonvisibleComponent implements Component {
    private String a;
    private final Activity b;
    private Context c;

    public ComponentToImage(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.a = "ComponentToImage";
        this.c = componentContainer.$context();
        this.b = componentContainer.$context();
    }

    public void ConvertToImage(Object obj, String str) throws IOException {
        View view;
        int height;
        View view2;
        int width = 1;
        try {
            if (!(obj instanceof Form)) {
                if (obj instanceof HVArrangement) {
                    ViewGroup viewGroup = (ViewGroup) ((AndroidViewComponent) obj).getView();
                    width = viewGroup.getChildAt(0).getWidth();
                    height = viewGroup.getChildAt(0).getHeight();
                    view = viewGroup;
                } else if (obj instanceof AndroidViewComponent) {
                    view2 = ((AndroidViewComponent) obj).getView();
                } else {
                    view = null;
                    height = 1;
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                view.draw(new Canvas(bitmapCreateBitmap));
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                File file = new File(QUtil.getExternalStoragePath(this.c) + "/" + str);
                new FileOutputStream(file).write(byteArrayOutputStream.toByteArray());
                Created(file.getAbsolutePath());
                Log.d(this.a, "Image created".concat(String.valueOf(str)));
                return;
            }
            view2 = this.b.getWindow().getDecorView();
            File file2 = new File(QUtil.getExternalStoragePath(this.c) + "/" + str);
            new FileOutputStream(file2).write(byteArrayOutputStream.toByteArray());
            Created(file2.getAbsolutePath());
            Log.d(this.a, "Image created".concat(String.valueOf(str)));
            return;
        } catch (FileNotFoundException e) {
            Log.e(this.a, "File not found");
            e.printStackTrace();
            return;
        } catch (IOException e2) {
            e2.printStackTrace();
            return;
        }
        width = view2.getWidth();
        height = view2.getHeight();
        view = view2;
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(bitmapCreateBitmap2));
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        bitmapCreateBitmap2.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream2);
    }

    public void Created(String str) {
        EventDispatcher.dispatchEvent(this, "Created", str);
    }
}
