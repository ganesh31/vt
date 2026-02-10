package com.pixplicity.sharp;

import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Picture;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Looper;
import android.text.TextPaint;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.firebase.messaging.Constants;
import com.onesignal.outcomes.OSOutcomeConstants;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Stack;
import java.util.zip.GZIPInputStream;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.DefaultHandler;

/* loaded from: classes2.dex */
public abstract class Sharp {
    public static final int LOG_LEVEL_ERROR = 1;
    public static final int LOG_LEVEL_INFO = 3;
    public static final int LOG_LEVEL_WARN = 2;
    private static String sAssumedUnit;
    private AssetManager mAssetManager;
    private OnSvgElementListener mOnElementListener;
    private final SvgHandler mSvgHandler;
    static final String TAG = Sharp.class.getSimpleName();
    static int LOG_LEVEL = 1;
    private static HashMap<String, String> sTextDynamic = null;
    private static final RectF arcRectf = new RectF();
    private static final Matrix arcMatrix = new Matrix();
    private static final Matrix arcMatrix2 = new Matrix();

    public interface DrawableCallback {
        void onDrawableReady(SharpDrawable sharpDrawable);
    }

    public @interface LogLevel {
    }

    public interface PictureCallback {
        void onPictureReady(SharpPicture sharpPicture);
    }

    protected abstract void close(InputStream inputStream) throws IOException;

    protected abstract InputStream getInputStream() throws IOException;

    enum Unit {
        PERCENT("%"),
        PT("pt"),
        PX("px"),
        MM("mm", 100.0f);

        public final String mAbbreviation;
        public final float mScaleFactor;

        Unit(String str) {
            this(str, 1.0f);
        }

        Unit(String str, float f) {
            this.mAbbreviation = str;
            this.mScaleFactor = f;
        }

        public static Unit matches(String str) {
            for (Unit unit : values()) {
                if (str.endsWith(unit.mAbbreviation)) {
                    return unit;
                }
            }
            return null;
        }
    }

    public static void setLogLevel(int i) {
        LOG_LEVEL = i;
    }

    public static void prepareTexts(HashMap<String, String> map) {
        sTextDynamic = map;
    }

    public static Sharp loadInputStream(final InputStream inputStream) {
        return new Sharp() { // from class: com.pixplicity.sharp.Sharp.1
            @Override // com.pixplicity.sharp.Sharp
            protected void close(InputStream inputStream2) {
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.pixplicity.sharp.Sharp
            protected InputStream getInputStream() {
                return inputStream;
            }
        };
    }

    public static Sharp loadString(final String str) {
        return new Sharp() { // from class: com.pixplicity.sharp.Sharp.2
            @Override // com.pixplicity.sharp.Sharp
            protected void close(InputStream inputStream) {
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.pixplicity.sharp.Sharp
            protected InputStream getInputStream() {
                return new ByteArrayInputStream(str.getBytes());
            }
        };
    }

    public static Sharp loadResource(final Resources resources, final int i) {
        return new Sharp() { // from class: com.pixplicity.sharp.Sharp.3
            @Override // com.pixplicity.sharp.Sharp
            protected void close(InputStream inputStream) {
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.pixplicity.sharp.Sharp
            protected InputStream getInputStream() throws Resources.NotFoundException {
                InputStream inputStreamOpenRawResource = resources.openRawResource(i);
                return Looper.myLooper() != Looper.getMainLooper() ? Sharp.readInputStream(inputStreamOpenRawResource) : inputStreamOpenRawResource;
            }
        };
    }

    public static Sharp loadAsset(final AssetManager assetManager, final String str) {
        return new Sharp() { // from class: com.pixplicity.sharp.Sharp.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.pixplicity.sharp.Sharp
            protected InputStream getInputStream() throws IOException {
                InputStream inputStreamOpen = assetManager.open(str);
                return Looper.myLooper() != Looper.getMainLooper() ? Sharp.readInputStream(inputStreamOpen) : inputStreamOpen;
            }

            @Override // com.pixplicity.sharp.Sharp
            protected void close(InputStream inputStream) throws IOException {
                inputStream.close();
            }
        };
    }

    public static Sharp loadFile(final File file) {
        return new Sharp() { // from class: com.pixplicity.sharp.Sharp.5
            private FileInputStream mFis;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.pixplicity.sharp.Sharp
            protected InputStream getInputStream() throws FileNotFoundException {
                FileInputStream fileInputStream = new FileInputStream(file);
                this.mFis = fileInputStream;
                return fileInputStream;
            }

            @Override // com.pixplicity.sharp.Sharp
            protected void close(InputStream inputStream) throws IOException {
                inputStream.close();
                this.mFis.close();
            }
        };
    }

    public static Path loadPath(String str) {
        return doPath(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static InputStream readInputStream(InputStream inputStream) {
        StringBuilder sb = new StringBuilder();
        Scanner scanner = new Scanner(inputStream);
        String property = System.getProperty("line.separator");
        while (scanner.hasNextLine()) {
            try {
                sb.append(scanner.nextLine());
                sb.append(property);
            } catch (Throwable th) {
                scanner.close();
                throw th;
            }
        }
        scanner.close();
        return new ByteArrayInputStream(sb.toString().getBytes());
    }

    private Sharp() {
        sAssumedUnit = null;
        this.mSvgHandler = new SvgHandler();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AssetManager getAssetManager() {
        return this.mAssetManager;
    }

    public Sharp setOnElementListener(OnSvgElementListener onSvgElementListener) {
        this.mOnElementListener = onSvgElementListener;
        return this;
    }

    public Sharp withAssets(AssetManager assetManager) {
        this.mAssetManager = assetManager;
        return this;
    }

    public void into(final View view) {
        SharpDrawable.prepareView(view);
        if (view instanceof ImageView) {
            final SharpDrawable drawable = getDrawable();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                ((ImageView) view).setImageDrawable(drawable);
                return;
            } else {
                view.post(new Runnable() { // from class: com.pixplicity.sharp.Sharp.6
                    @Override // java.lang.Runnable
                    public void run() {
                        ((ImageView) view).setImageDrawable(drawable);
                    }
                });
                return;
            }
        }
        intoBackground(view);
    }

    private void intoBackground(final View view) {
        final SharpDrawable drawable = getDrawable(view);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (Build.VERSION.SDK_INT < 16) {
                view.setBackgroundDrawable(drawable);
                return;
            } else {
                view.setBackground(drawable);
                return;
            }
        }
        view.post(new Runnable() { // from class: com.pixplicity.sharp.Sharp.7
            @Override // java.lang.Runnable
            public void run() {
                if (Build.VERSION.SDK_INT < 16) {
                    view.setBackgroundDrawable(drawable);
                } else {
                    view.setBackground(drawable);
                }
            }
        });
    }

    public SharpDrawable getDrawable() {
        return getSharpPicture().getDrawable();
    }

    @Deprecated
    public SharpDrawable getDrawable(View view) {
        return getSharpPicture().getDrawable(view);
    }

    public void getDrawable(final View view, final DrawableCallback drawableCallback) {
        getSharpPicture(new PictureCallback() { // from class: com.pixplicity.sharp.Sharp.8
            @Override // com.pixplicity.sharp.Sharp.PictureCallback
            public void onPictureReady(SharpPicture sharpPicture) {
                drawableCallback.onDrawableReady(sharpPicture.getDrawable(view));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SharpPicture getSharpPicture(InputStream inputStream) throws SvgParseException {
        if (inputStream == null) {
            throw new NullPointerException("An InputStream must be provided");
        }
        try {
            this.mSvgHandler.read(inputStream);
            try {
                close(inputStream);
                SharpPicture sharpPicture = new SharpPicture(this.mSvgHandler.mPicture, this.mSvgHandler.mBounds);
                if (!Float.isInfinite(this.mSvgHandler.mLimits.top)) {
                    sharpPicture.setLimits(this.mSvgHandler.mLimits);
                }
                return sharpPicture;
            } catch (IOException e) {
                throw new SvgParseException(e);
            }
        } catch (Throwable th) {
            try {
                close(inputStream);
                throw th;
            } catch (IOException e2) {
                throw new SvgParseException(e2);
            }
        }
    }

    public SharpPicture getSharpPicture() throws SvgParseException {
        InputStream inputStream = null;
        try {
            try {
                inputStream = getInputStream();
                SharpPicture sharpPicture = getSharpPicture(inputStream);
                if (inputStream != null) {
                    try {
                        close(inputStream);
                    } catch (IOException e) {
                        throw new SvgParseException(e);
                    }
                }
                return sharpPicture;
            } catch (IOException e2) {
                throw new SvgParseException(e2);
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    close(inputStream);
                } catch (IOException e3) {
                    throw new SvgParseException(e3);
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.pixplicity.sharp.Sharp$9] */
    public void getSharpPicture(final PictureCallback pictureCallback) {
        new AsyncTask<Void, Void, SharpPicture>() { // from class: com.pixplicity.sharp.Sharp.9
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public SharpPicture doInBackground(Void... voidArr) {
                InputStream inputStream = null;
                try {
                    try {
                        inputStream = Sharp.this.getInputStream();
                        SharpPicture sharpPicture = Sharp.this.getSharpPicture(inputStream);
                        if (inputStream != null) {
                            try {
                                Sharp.this.close(inputStream);
                            } catch (IOException e) {
                                throw new SvgParseException(e);
                            }
                        }
                        return sharpPicture;
                    } catch (IOException e2) {
                        throw new SvgParseException(e2);
                    }
                } catch (Throwable th) {
                    if (inputStream != null) {
                        try {
                            Sharp.this.close(inputStream);
                        } catch (IOException e3) {
                            throw new SvgParseException(e3);
                        }
                    }
                    throw th;
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public void onPostExecute(SharpPicture sharpPicture) {
                pictureCallback.onPictureReady(sharpPicture);
            }
        }.execute(new Void[0]);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static ArrayList<Float> parseNumbers(String str) {
        int length = str.length();
        ArrayList<Float> arrayList = new ArrayList<>();
        int i = 0;
        boolean z = false;
        for (int i2 = 1; i2 < length; i2++) {
            if (!z) {
                char cCharAt = str.charAt(i2);
                switch (cCharAt) {
                    case '\t':
                    case '\n':
                    case ' ':
                    case ',':
                    case '-':
                        String strSubstring = str.substring(i, i2);
                        if (strSubstring.trim().length() > 0) {
                            arrayList.add(Float.valueOf(Float.parseFloat(strSubstring)));
                            if (cCharAt == '-') {
                                i = i2;
                                break;
                            } else {
                                i = i2 + 1;
                                z = true;
                                break;
                            }
                        } else {
                            i++;
                            break;
                        }
                    case ')':
                    case 'A':
                    case 'C':
                    case 'H':
                    case 'L':
                    case 'M':
                    case 'Q':
                    case 'S':
                    case 'T':
                    case 'V':
                    case 'Z':
                    case 'a':
                    case 'c':
                    case 'h':
                    case 'l':
                    case 'm':
                    case 'q':
                    case 's':
                    case 't':
                    case 'v':
                    case 'z':
                        String strSubstring2 = str.substring(i, i2);
                        if (strSubstring2.trim().length() > 0) {
                            arrayList.add(Float.valueOf(Float.parseFloat(strSubstring2)));
                            break;
                        }
                        break;
                    case 'E':
                    case 'e':
                        z = true;
                        break;
                }
                return arrayList;
            }
            z = false;
        }
        String strSubstring3 = str.substring(i);
        if (strSubstring3.length() > 0) {
            try {
                arrayList.add(Float.valueOf(Float.parseFloat(strSubstring3)));
            } catch (NumberFormatException unused) {
            }
        }
        return arrayList;
    }

    private static ArrayList<Float> readTransform(String str, String str2) {
        int length;
        int iIndexOf;
        int iIndexOf2 = str.indexOf(str2 + "(");
        if (iIndexOf2 <= -1 || (iIndexOf = str.indexOf(")", (length = iIndexOf2 + str2.length() + 1))) <= -1) {
            return null;
        }
        ArrayList<Float> numbers = parseNumbers(str.substring(length, iIndexOf));
        if (numbers.size() > 0) {
            return numbers;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Matrix parseTransform(java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pixplicity.sharp.Sharp.parseTransform(java.lang.String):android.graphics.Matrix");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Path doPath(String str) {
        char c;
        float fNextFloat;
        float fNextFloat2;
        int length = str.length();
        SvgParserHelper svgParserHelper = new SvgParserHelper(str, 0);
        svgParserHelper.skipWhitespace();
        Path path = new Path();
        char c2 = 0;
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        while (svgParserHelper.pos < length) {
            char cCharAt = str.charAt(svgParserHelper.pos);
            switch (cCharAt) {
                case '+':
                case '-':
                case '.':
                case '0':
                case '1':
                case '2':
                case '3':
                case '4':
                case '5':
                case '6':
                case '7':
                case '8':
                case '9':
                    if (c2 != 'm' && c2 != 'M') {
                        if ("lhvcsqta".indexOf(Character.toLowerCase(c2)) < 0) {
                        }
                        c = c2;
                        break;
                    } else {
                        c = c2;
                        c2 = (char) (c2 - 1);
                        break;
                    }
                case ',':
                case '/':
                default:
                    svgParserHelper.advance();
                    c2 = cCharAt;
                    c = c2;
                    break;
            }
            boolean z = true;
            switch (c2) {
                case 'A':
                case 'a':
                    float fNextFloat3 = svgParserHelper.nextFloat();
                    float fNextFloat4 = svgParserHelper.nextFloat();
                    float fNextFloat5 = svgParserHelper.nextFloat();
                    int iNextFlag = svgParserHelper.nextFlag();
                    int iNextFlag2 = svgParserHelper.nextFlag();
                    float fNextFloat6 = svgParserHelper.nextFloat();
                    float fNextFloat7 = svgParserHelper.nextFloat();
                    if (Character.isLowerCase(c2)) {
                        fNextFloat6 += f;
                        fNextFloat7 += f2;
                    }
                    float f7 = fNextFloat6;
                    float f8 = fNextFloat7;
                    drawArc(path, f, f2, f7, f8, fNextFloat3, fNextFloat4, fNextFloat5, iNextFlag, iNextFlag2);
                    f4 = f4;
                    f = f7;
                    f2 = f8;
                    f3 = f3;
                    z = false;
                    break;
                case 'C':
                case 'c':
                    float fNextFloat8 = svgParserHelper.nextFloat();
                    float fNextFloat9 = svgParserHelper.nextFloat();
                    float fNextFloat10 = svgParserHelper.nextFloat();
                    float fNextFloat11 = svgParserHelper.nextFloat();
                    float fNextFloat12 = svgParserHelper.nextFloat();
                    float fNextFloat13 = svgParserHelper.nextFloat();
                    if (Character.isLowerCase(c2)) {
                        fNextFloat8 += f;
                        fNextFloat10 += f;
                        fNextFloat12 += f;
                        fNextFloat9 += f2;
                        fNextFloat11 += f2;
                        fNextFloat13 += f2;
                    }
                    float f9 = fNextFloat10;
                    float f10 = fNextFloat11;
                    path.cubicTo(fNextFloat8, fNextFloat9, f9, f10, fNextFloat12, fNextFloat13);
                    f = fNextFloat12;
                    f2 = fNextFloat13;
                    f5 = f9;
                    f6 = f10;
                    break;
                case 'H':
                case 'h':
                    float fNextFloat14 = svgParserHelper.nextFloat();
                    if (Character.isLowerCase(c2)) {
                        path.rLineTo(fNextFloat14, 0.0f);
                        f += fNextFloat14;
                    } else {
                        path.lineTo(fNextFloat14, f2);
                        f = fNextFloat14;
                    }
                    z = false;
                    break;
                case 'L':
                case 'l':
                    fNextFloat = svgParserHelper.nextFloat();
                    fNextFloat2 = svgParserHelper.nextFloat();
                    if (Character.isLowerCase(c2)) {
                        path.rLineTo(fNextFloat, fNextFloat2);
                        f += fNextFloat;
                        f2 += fNextFloat2;
                        z = false;
                        break;
                    } else {
                        path.lineTo(fNextFloat, fNextFloat2);
                        f = fNextFloat;
                        f2 = fNextFloat2;
                        z = false;
                    }
                case 'M':
                case 'm':
                    fNextFloat = svgParserHelper.nextFloat();
                    fNextFloat2 = svgParserHelper.nextFloat();
                    if (Character.isLowerCase(c2)) {
                        f4 += fNextFloat;
                        f3 += fNextFloat2;
                        path.rMoveTo(fNextFloat, fNextFloat2);
                        f += fNextFloat;
                        f2 += fNextFloat2;
                        z = false;
                        break;
                    } else {
                        path.moveTo(fNextFloat, fNextFloat2);
                        f = fNextFloat;
                        f4 = f;
                        f2 = fNextFloat2;
                        f3 = f2;
                        z = false;
                    }
                case 'Q':
                case 'q':
                    float fNextFloat15 = svgParserHelper.nextFloat();
                    float fNextFloat16 = svgParserHelper.nextFloat();
                    float fNextFloat17 = svgParserHelper.nextFloat();
                    float fNextFloat18 = svgParserHelper.nextFloat();
                    if (Character.isLowerCase(c2)) {
                        fNextFloat15 += f;
                        fNextFloat17 += f;
                        fNextFloat16 += f2;
                        fNextFloat18 += f2;
                    }
                    f = fNextFloat17;
                    f2 = fNextFloat18;
                    path.quadTo(fNextFloat15, fNextFloat16, f, f2);
                    f5 = fNextFloat15;
                    f6 = fNextFloat16;
                    break;
                case 'S':
                case 's':
                    float fNextFloat19 = svgParserHelper.nextFloat();
                    float fNextFloat20 = svgParserHelper.nextFloat();
                    float fNextFloat21 = svgParserHelper.nextFloat();
                    float fNextFloat22 = svgParserHelper.nextFloat();
                    if (Character.isLowerCase(c2)) {
                        fNextFloat19 += f;
                        fNextFloat21 += f;
                        fNextFloat20 += f2;
                        fNextFloat22 += f2;
                    }
                    float f11 = fNextFloat20;
                    float f12 = fNextFloat21;
                    float f13 = fNextFloat22;
                    float f14 = fNextFloat19;
                    path.cubicTo((f * 2.0f) - f5, (f2 * 2.0f) - f6, f14, f11, f12, f13);
                    f5 = f14;
                    f6 = f11;
                    f = f12;
                    f2 = f13;
                    break;
                case 'T':
                case 't':
                    float fNextFloat23 = svgParserHelper.nextFloat();
                    float fNextFloat24 = svgParserHelper.nextFloat();
                    if (Character.isLowerCase(c2)) {
                        fNextFloat23 += f;
                        fNextFloat24 += f2;
                    }
                    float f15 = (f * 2.0f) - f5;
                    float f16 = (f2 * 2.0f) - f6;
                    path.quadTo(f15, f16, fNextFloat23, fNextFloat24);
                    f5 = f15;
                    f6 = f16;
                    f = fNextFloat23;
                    f2 = fNextFloat24;
                    break;
                case 'V':
                case 'v':
                    float fNextFloat25 = svgParserHelper.nextFloat();
                    if (Character.isLowerCase(c2)) {
                        path.rLineTo(0.0f, fNextFloat25);
                        f2 += fNextFloat25;
                    } else {
                        path.lineTo(f, fNextFloat25);
                        f2 = fNextFloat25;
                    }
                    z = false;
                    break;
                case 'Z':
                case 'z':
                    path.close();
                    path.moveTo(f4, f3);
                    f2 = f3;
                    f6 = f2;
                    f = f4;
                    f5 = f;
                    break;
                default:
                    z = false;
                    break;
            }
            if (!z) {
                f5 = f;
                f6 = f2;
            }
            svgParserHelper.skipWhitespace();
            c2 = c;
        }
        return path;
    }

    private static float angle(float f, float f2, float f3, float f4) {
        return ((float) Math.toDegrees(Math.atan2(f, f2) - Math.atan2(f3, f4))) % 360.0f;
    }

    private static void drawArc(Path path, float f, float f2, float f3, float f4, float f5, float f6, float f7, int i, int i2) {
        if (f5 == 0.0f || f6 == 0.0f) {
            path.lineTo(f3, f4);
            return;
        }
        if (f3 == f && f4 == f2) {
            return;
        }
        float fAbs = Math.abs(f5);
        float fAbs2 = Math.abs(f6);
        double d = (3.1415927f * f7) / 180.0f;
        float fSin = (float) Math.sin(d);
        float fCos = (float) Math.cos(d);
        float f8 = (f - f3) / 2.0f;
        float f9 = (f2 - f4) / 2.0f;
        float f10 = (fCos * f8) + (fSin * f9);
        float f11 = ((-fSin) * f8) + (f9 * fCos);
        float f12 = f10 * f10;
        float f13 = f11 * f11;
        float f14 = fAbs * fAbs;
        float f15 = fAbs2 * fAbs2;
        float f16 = ((f12 / f14) + (f13 / f15)) * 1.001f;
        if (f16 > 1.0f) {
            float fSqrt = (float) Math.sqrt(f16);
            fAbs *= fSqrt;
            fAbs2 *= fSqrt;
            f14 = fAbs * fAbs;
            f15 = fAbs2 * fAbs2;
        }
        float f17 = f14 * f15;
        float f18 = f14 * f13;
        float f19 = f15 * f12;
        float fSqrt2 = ((float) Math.sqrt(((f17 - f18) - f19) / (f18 + f19))) * (i == i2 ? -1 : 1);
        float f20 = ((fSqrt2 * fAbs) * f11) / fAbs2;
        float f21 = (((-fSqrt2) * fAbs2) * f10) / fAbs;
        float f22 = ((fCos * f20) - (fSin * f21)) + ((f + f3) / 2.0f);
        float f23 = (fSin * f20) + (fCos * f21) + ((f2 + f4) / 2.0f);
        float f24 = (f10 - f20) / fAbs;
        float f25 = (f11 - f21) / fAbs2;
        float fAngle = angle(1.0f, 0.0f, f24, f25);
        float fAngle2 = angle(f24, f25, ((-f10) - f20) / fAbs, ((-f11) - f21) / fAbs2);
        if (i2 == 0 && fAngle2 > 0.0f) {
            fAngle2 -= 360.0f;
        } else if (i2 != 0 && fAngle2 < 0.0f) {
            fAngle2 += 360.0f;
        }
        if (f7 % 360.0f == 0.0f) {
            arcRectf.set(f22 - fAbs, f23 - fAbs2, f22 + fAbs, f23 + fAbs2);
            path.arcTo(arcRectf, fAngle, fAngle2);
            return;
        }
        arcRectf.set(-fAbs, -fAbs2, fAbs, fAbs2);
        arcMatrix.reset();
        arcMatrix.postRotate(f7);
        arcMatrix.postTranslate(f22, f23);
        arcMatrix.invert(arcMatrix2);
        path.transform(arcMatrix2);
        path.arcTo(arcRectf, fAngle, fAngle2);
        path.transform(arcMatrix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ArrayList<Float> getNumberParseAttr(String str, Attributes attributes) {
        int length = attributes.getLength();
        for (int i = 0; i < length; i++) {
            if (attributes.getLocalName(i).equals(str)) {
                return parseNumbers(attributes.getValue(i));
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getStringAttr(String str, Attributes attributes) {
        int length = attributes.getLength();
        for (int i = 0; i < length; i++) {
            if (attributes.getLocalName(i).equals(str)) {
                return attributes.getValue(i);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Float getFloatAttr(String str, Attributes attributes) {
        return getFloatAttr(str, attributes, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Float getFloatAttr(String str, Attributes attributes, Float f) {
        return parseFloat(getStringAttr(str, attributes), f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Float parseFloat(String str, Float f) throws NumberFormatException {
        if (str == null) {
            return f;
        }
        float f2 = 1.0f;
        Unit unitMatches = Unit.matches(str);
        if (unitMatches != null) {
            str = str.substring(0, str.length() - unitMatches.mAbbreviation.length());
        }
        float f3 = Float.parseFloat(str);
        if (unitMatches != null) {
            int i = AnonymousClass10.$SwitchMap$com$pixplicity$sharp$Sharp$Unit[unitMatches.ordinal()];
            if (i == 1) {
                f3 += 0.5f;
            } else if (i == 2) {
                f3 /= 100.0f;
            }
            checkAssumedUnits(unitMatches.mAbbreviation);
            f2 = unitMatches.mScaleFactor;
        }
        return Float.valueOf(f3 * f2);
    }

    /* renamed from: com.pixplicity.sharp.Sharp$10, reason: invalid class name */
    static /* synthetic */ class AnonymousClass10 {
        static final /* synthetic */ int[] $SwitchMap$com$pixplicity$sharp$Sharp$Unit;

        static {
            int[] iArr = new int[Unit.values().length];
            $SwitchMap$com$pixplicity$sharp$Sharp$Unit = iArr;
            try {
                iArr[Unit.PT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$pixplicity$sharp$Sharp$Unit[Unit.PERCENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSvgStart(Canvas canvas, RectF rectF) {
        OnSvgElementListener onSvgElementListener = this.mOnElementListener;
        if (onSvgElementListener != null) {
            onSvgElementListener.onSvgStart(canvas, rectF);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSvgEnd(Canvas canvas, RectF rectF) {
        OnSvgElementListener onSvgElementListener = this.mOnElementListener;
        if (onSvgElementListener != null) {
            onSvgElementListener.onSvgEnd(canvas, rectF);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> T onSvgElement(String str, T t, RectF rectF, Canvas canvas, RectF rectF2, Paint paint) {
        OnSvgElementListener onSvgElementListener = this.mOnElementListener;
        return onSvgElementListener != null ? (T) onSvgElementListener.onSvgElement(str, t, rectF, canvas, rectF2, paint) : t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> void onSvgElementDrawn(String str, T t, Canvas canvas, Paint paint) {
        OnSvgElementListener onSvgElementListener = this.mOnElementListener;
        if (onSvgElementListener != null) {
            onSvgElementListener.onSvgElementDrawn(str, t, canvas, paint);
        }
    }

    private static class Gradient {
        public boolean mBoundingBox;
        private ArrayList<Integer> mColors;
        private String mId;
        private boolean mIsLinear;
        private Matrix mMatrix;
        private ArrayList<Float> mPositions;
        private float mRadius;
        public Shader mShader;
        public Shader.TileMode mTileMode;
        private float mX;
        private float mX1;
        private float mX2;
        private String mXlink;
        private float mY;
        private float mY1;
        private float mY2;

        private Gradient() {
            this.mPositions = new ArrayList<>();
            this.mColors = new ArrayList<>();
            this.mMatrix = null;
            this.mShader = null;
            this.mBoundingBox = false;
        }

        public void inherit(Gradient gradient) {
            this.mXlink = gradient.mId;
            this.mPositions = gradient.mPositions;
            this.mColors = gradient.mColors;
            if (this.mMatrix == null) {
                this.mMatrix = gradient.mMatrix;
            } else if (gradient.mMatrix != null) {
                Matrix matrix = new Matrix(gradient.mMatrix);
                matrix.preConcat(this.mMatrix);
                this.mMatrix = matrix;
            }
        }
    }

    private static class StyleSet {
        HashMap<String, String> styleMap;

        private StyleSet(String str) {
            this.styleMap = new HashMap<>();
            for (String str2 : str.split(";")) {
                String[] strArrSplit = str2.split(":");
                if (strArrSplit.length == 2) {
                    this.styleMap.put(strArrSplit[0], strArrSplit[1]);
                }
            }
        }

        public String getStyle(String str) {
            return this.styleMap.get(str);
        }
    }

    private static class Properties {
        Attributes mAttrs;
        StyleSet mStyles;

        private int hex3Tohex6(int i) {
            int i2 = i & 3840;
            int i3 = i & 240;
            int i4 = i & 15;
            return i4 | (i2 << 12) | (i2 << 8) | (i3 << 4) | (i3 << 8) | (i4 << 4);
        }

        private Properties(Attributes attributes) {
            this.mStyles = null;
            this.mAttrs = attributes;
            String stringAttr = Sharp.getStringAttr("style", attributes);
            if (stringAttr != null) {
                this.mStyles = new StyleSet(stringAttr);
            }
        }

        public String getAttr(String str) {
            StyleSet styleSet = this.mStyles;
            String style = styleSet != null ? styleSet.getStyle(str) : null;
            return style == null ? Sharp.getStringAttr(str, this.mAttrs) : style;
        }

        public String getString(String str) {
            return getAttr(str);
        }

        private Integer rgb(int i, int i2, int i3) {
            return Integer.valueOf(((i & 255) << 16) | ((i2 & 255) << 8) | (i3 & 255));
        }

        private int parseNum(String str) throws NumberFormatException {
            if (str.endsWith("%")) {
                return Math.round((Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f) * 255.0f);
            }
            return Integer.parseInt(str);
        }

        public Integer getColor(String str) throws NumberFormatException {
            String attr = getAttr(str);
            if (attr == null) {
                return null;
            }
            if (attr.startsWith("#")) {
                try {
                    int iHex3Tohex6 = Integer.parseInt(attr.substring(1), 16);
                    if (attr.length() == 4) {
                        iHex3Tohex6 = hex3Tohex6(iHex3Tohex6);
                    }
                    return Integer.valueOf(iHex3Tohex6);
                } catch (NumberFormatException unused) {
                    return null;
                }
            }
            if (attr.startsWith("rgb(") && attr.endsWith(")")) {
                String[] strArrSplit = attr.substring(4, attr.length() - 1).split(",");
                try {
                    return rgb(parseNum(strArrSplit[0]), parseNum(strArrSplit[1]), parseNum(strArrSplit[2]));
                } catch (ArrayIndexOutOfBoundsException | NumberFormatException unused2) {
                    return null;
                }
            }
            return SvgColors.mapColor(attr);
        }

        public Float getFloat(String str, float f) {
            Float f2 = getFloat(str);
            return f2 == null ? Float.valueOf(f) : f2;
        }

        public Float getFloat(String str) {
            String attr = getAttr(str);
            if (attr == null) {
                return null;
            }
            try {
                return Float.valueOf(Float.parseFloat(attr));
            } catch (NumberFormatException unused) {
                return null;
            }
        }
    }

    public static class SvgHandler extends DefaultHandler {
        private boolean boundsMode;
        private final Matrix gradMatrix;
        private boolean hidden;
        private int hiddenLevel;
        private final RectF limitRect;
        private RectF mBounds;
        private Canvas mCanvas;
        private HashMap<String, String> mDefs;
        private Paint mFillPaint;
        private Stack<Paint> mFillPaintStack;
        private boolean mFillSet;
        private Stack<Boolean> mFillSetStack;
        private Gradient mGradient;
        private HashMap<String, Gradient> mGradientMap;
        private final Stack<SvgGroup> mGroupStack;
        private RectF mLimits;
        private RectF mLine;
        private Stack<Matrix> mMatrixStack;
        private Picture mPicture;
        private Stack<String> mReadIgnoreStack;
        private boolean mReadingDefs;
        private RectF mRect;
        private final Sharp mSharp;
        private Paint mStrokePaint;
        private Stack<Paint> mStrokePaintStack;
        private boolean mStrokeSet;
        private Stack<Boolean> mStrokeSetStack;
        private final Stack<SvgText> mTextStack;
        private Stack<Boolean> mTransformStack;

        private SvgHandler(Sharp sharp) {
            this.mStrokeSet = false;
            this.mStrokePaintStack = new Stack<>();
            this.mStrokeSetStack = new Stack<>();
            this.mFillSet = false;
            this.mFillPaintStack = new Stack<>();
            this.mFillSetStack = new Stack<>();
            this.mLine = new RectF();
            this.mRect = new RectF();
            this.mBounds = null;
            this.mLimits = new RectF(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
            this.mTransformStack = new Stack<>();
            this.mMatrixStack = new Stack<>();
            this.mGradientMap = new HashMap<>();
            this.mGradient = null;
            this.mTextStack = new Stack<>();
            this.mGroupStack = new Stack<>();
            this.mDefs = new HashMap<>();
            this.mReadingDefs = false;
            this.mReadIgnoreStack = new Stack<>();
            this.gradMatrix = new Matrix();
            this.hidden = false;
            this.hiddenLevel = 0;
            this.boundsMode = false;
            this.limitRect = new RectF();
            this.mSharp = sharp;
        }

        private void onSvgStart() {
            this.mSharp.onSvgStart(this.mCanvas, this.mBounds);
        }

        private void onSvgEnd() {
            this.mSharp.onSvgEnd(this.mCanvas, this.mBounds);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public <T> T onSvgElement(String str, T t, RectF rectF, Paint paint) {
            return (T) this.mSharp.onSvgElement(str, t, rectF, this.mCanvas, this.mBounds, paint);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public <T> void onSvgElementDrawn(String str, T t, Paint paint) {
            this.mSharp.onSvgElementDrawn(str, t, this.mCanvas, paint);
        }

        public void read(InputStream inputStream) throws SAXException, IOException {
            this.mPicture = new Picture();
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (inputStream.markSupported()) {
                    inputStream.mark(4);
                    byte[] bArr = new byte[2];
                    int i = inputStream.read(bArr, 0, 2);
                    int i2 = 65535 & (bArr[0] + (bArr[1] << 8));
                    inputStream.reset();
                    if (i == 2 && i2 == 35615) {
                        if (Sharp.LOG_LEVEL >= 3) {
                            Log.d(Sharp.TAG, "SVG is gzipped");
                        }
                        inputStream = new GZIPInputStream(inputStream);
                    }
                }
                XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
                xMLReader.setContentHandler(this);
                xMLReader.parse(new InputSource(inputStream));
                if (Sharp.sTextDynamic != null) {
                    Sharp.sTextDynamic.clear();
                    HashMap unused = Sharp.sTextDynamic = null;
                }
                if (Sharp.LOG_LEVEL >= 3) {
                    Log.v(Sharp.TAG, "Parsing complete in " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms.");
                }
            } catch (IOException | ParserConfigurationException | SAXException e) {
                Log.e(Sharp.TAG, "Failed parsing SVG", e);
                throw new SvgParseException(e);
            }
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startDocument() throws SAXException {
            Paint paint = new Paint();
            this.mStrokePaint = paint;
            paint.setAntiAlias(true);
            this.mStrokePaint.setStyle(Paint.Style.STROKE);
            Paint paint2 = new Paint();
            this.mFillPaint = paint2;
            paint2.setAntiAlias(true);
            this.mFillPaint.setStyle(Paint.Style.FILL);
            this.mMatrixStack.push(new Matrix());
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endDocument() throws SAXException {
            this.mDefs.clear();
            this.mMatrixStack.clear();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean doFill(Properties properties, RectF rectF) throws NumberFormatException {
            if ("none".equals(properties.getString(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION))) {
                return false;
            }
            String string = properties.getString("fill");
            if (string != null) {
                if (string.startsWith("url(#")) {
                    Gradient gradient = this.mGradientMap.get(string.substring(5, string.length() - 1));
                    Shader shader = gradient != null ? gradient.mShader : null;
                    if (shader != null) {
                        this.mFillPaint.setShader(shader);
                        if (rectF != null) {
                            this.gradMatrix.set(gradient.mMatrix);
                            if (gradient.mBoundingBox) {
                                this.gradMatrix.preTranslate(rectF.left, rectF.top);
                                this.gradMatrix.preScale(rectF.width(), rectF.height());
                            }
                            shader.setLocalMatrix(this.gradMatrix);
                        }
                        return true;
                    }
                    this.mFillPaint.setShader(null);
                    doColor(properties, -16777216, true, this.mFillPaint);
                    return true;
                }
                if (string.equalsIgnoreCase("none")) {
                    this.mFillPaint.setShader(null);
                    this.mFillPaint.setColor(0);
                    return false;
                }
                this.mFillPaint.setShader(null);
                Integer color = properties.getColor("fill");
                if (color != null) {
                    doColor(properties, color, true, this.mFillPaint);
                    return true;
                }
                if (Sharp.LOG_LEVEL >= 2) {
                    Log.w(Sharp.TAG, "Unrecognized fill color, using black: " + string);
                }
                doColor(properties, -16777216, true, this.mFillPaint);
                return true;
            }
            if (this.mFillSet) {
                return this.mFillPaint.getColor() != 0;
            }
            this.mFillPaint.setShader(null);
            this.mFillPaint.setColor(-16777216);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean doText(Attributes attributes, Properties properties, Paint paint) throws NumberFormatException, IOException {
            if ("none".equals(attributes.getValue(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION))) {
                return false;
            }
            Float floatAttr = Sharp.getFloatAttr("font-size", attributes);
            if (floatAttr == null) {
                floatAttr = Sharp.parseFloat(properties.getString("font-size"), null);
            }
            if (floatAttr != null) {
                paint.setTextSize(floatAttr.floatValue());
            }
            Typeface typeface = setTypeface(attributes, properties, this.mSharp.getAssetManager(), paint.getTypeface());
            if (typeface != null) {
                paint.setTypeface(typeface);
            }
            if (getTextAlign(attributes) == null) {
                return true;
            }
            paint.setTextAlign(getTextAlign(attributes));
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean doStroke(Properties properties, RectF rectF) throws NumberFormatException {
            if ("none".equals(properties.getString(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION))) {
                return false;
            }
            String string = properties.getString("stroke");
            if (string != null) {
                if (string.equalsIgnoreCase("none")) {
                    this.mStrokePaint.setShader(null);
                    this.mStrokePaint.setColor(0);
                    return false;
                }
                Float f = properties.getFloat("stroke-width");
                if (f != null) {
                    this.mStrokePaint.setStrokeWidth(f.floatValue());
                }
                String string2 = properties.getString("stroke-dasharray");
                if (string2 != null && !string2.equalsIgnoreCase("none")) {
                    String[] strArrSplit = string2.split(", ?");
                    float[] fArr = new float[strArrSplit.length];
                    for (int i = 0; i < strArrSplit.length; i++) {
                        fArr[i] = Float.parseFloat(strArrSplit[i]);
                    }
                    this.mStrokePaint.setPathEffect(new DashPathEffect(fArr, 0.0f));
                }
                String string3 = properties.getString("stroke-linecap");
                if ("round".equals(string3)) {
                    this.mStrokePaint.setStrokeCap(Paint.Cap.ROUND);
                } else if ("square".equals(string3)) {
                    this.mStrokePaint.setStrokeCap(Paint.Cap.SQUARE);
                } else if ("butt".equals(string3)) {
                    this.mStrokePaint.setStrokeCap(Paint.Cap.BUTT);
                }
                String string4 = properties.getString("stroke-linejoin");
                if ("miter".equals(string4)) {
                    this.mStrokePaint.setStrokeJoin(Paint.Join.MITER);
                } else if ("round".equals(string4)) {
                    this.mStrokePaint.setStrokeJoin(Paint.Join.ROUND);
                } else if ("bevel".equals(string4)) {
                    this.mStrokePaint.setStrokeJoin(Paint.Join.BEVEL);
                }
                this.mStrokePaint.setStyle(Paint.Style.STROKE);
                if (string.startsWith("url(#")) {
                    String strSubstring = string.substring(5, string.length() - 1);
                    Gradient gradient = this.mGradientMap.get(strSubstring);
                    Shader shader = gradient != null ? gradient.mShader : null;
                    if (shader != null) {
                        this.mStrokePaint.setShader(shader);
                        if (rectF != null) {
                            this.gradMatrix.set(gradient.mMatrix);
                            if (gradient.mBoundingBox) {
                                this.gradMatrix.preTranslate(rectF.left, rectF.top);
                                this.gradMatrix.preScale(rectF.width(), rectF.height());
                            }
                            shader.setLocalMatrix(this.gradMatrix);
                        }
                        return true;
                    }
                    if (Sharp.LOG_LEVEL >= 2) {
                        Log.w(Sharp.TAG, "Didn't find shader, using black: " + strSubstring);
                    }
                    this.mStrokePaint.setShader(null);
                    doColor(properties, -16777216, true, this.mStrokePaint);
                    return true;
                }
                Integer color = properties.getColor("stroke");
                if (color != null) {
                    doColor(properties, color, false, this.mStrokePaint);
                    return true;
                }
                if (Sharp.LOG_LEVEL >= 2) {
                    Log.w(Sharp.TAG, "Unrecognized stroke color, using black: " + string);
                }
                doColor(properties, -16777216, true, this.mStrokePaint);
                return true;
            }
            if (this.mStrokeSet) {
                return this.mStrokePaint.getColor() != 0;
            }
            this.mStrokePaint.setShader(null);
            this.mStrokePaint.setColor(0);
            return false;
        }

        private Gradient doGradient(boolean z, Attributes attributes) {
            Shader.TileMode tileMode;
            Gradient gradient = new Gradient();
            gradient.mId = Sharp.getStringAttr(OSOutcomeConstants.OUTCOME_ID, attributes);
            gradient.mIsLinear = z;
            Float fValueOf = Float.valueOf(0.0f);
            if (z) {
                gradient.mX1 = Sharp.getFloatAttr("x1", attributes, fValueOf).floatValue();
                gradient.mX2 = Sharp.getFloatAttr("x2", attributes, Float.valueOf(1.0f)).floatValue();
                gradient.mY1 = Sharp.getFloatAttr("y1", attributes, fValueOf).floatValue();
                gradient.mY2 = Sharp.getFloatAttr("y2", attributes, fValueOf).floatValue();
            } else {
                gradient.mX = Sharp.getFloatAttr("cx", attributes, fValueOf).floatValue();
                gradient.mY = Sharp.getFloatAttr("cy", attributes, fValueOf).floatValue();
                gradient.mRadius = Sharp.getFloatAttr("r", attributes, fValueOf).floatValue();
            }
            String stringAttr = Sharp.getStringAttr("gradientTransform", attributes);
            if (stringAttr != null) {
                gradient.mMatrix = Sharp.parseTransform(stringAttr);
            }
            String stringAttr2 = Sharp.getStringAttr("spreadMethod", attributes);
            if (stringAttr2 == null) {
                stringAttr2 = "pad";
            }
            if (stringAttr2.equals("reflect")) {
                tileMode = Shader.TileMode.MIRROR;
            } else {
                tileMode = stringAttr2.equals("repeat") ? Shader.TileMode.REPEAT : Shader.TileMode.CLAMP;
            }
            gradient.mTileMode = tileMode;
            String stringAttr3 = Sharp.getStringAttr("gradientUnits", attributes);
            if (stringAttr3 == null) {
                stringAttr3 = "objectBoundingBox";
            }
            gradient.mBoundingBox = !stringAttr3.equals("userSpaceOnUse");
            String stringAttr4 = Sharp.getStringAttr("href", attributes);
            if (stringAttr4 != null) {
                if (stringAttr4.startsWith("#")) {
                    stringAttr4 = stringAttr4.substring(1);
                }
                gradient.mXlink = stringAttr4;
            }
            return gradient;
        }

        private void finishGradients() {
            Gradient gradient;
            for (Gradient gradient2 : this.mGradientMap.values()) {
                if (gradient2.mXlink != null && (gradient = this.mGradientMap.get(gradient2.mXlink)) != null) {
                    gradient2.inherit(gradient);
                }
                int size = gradient2.mColors.size();
                int[] iArr = new int[size];
                for (int i = 0; i < size; i++) {
                    iArr[i] = ((Integer) gradient2.mColors.get(i)).intValue();
                }
                int size2 = gradient2.mPositions.size();
                float[] fArr = new float[size2];
                for (int i2 = 0; i2 < size2; i2++) {
                    fArr[i2] = ((Float) gradient2.mPositions.get(i2)).floatValue();
                }
                if (size == 0 && Sharp.LOG_LEVEL >= 2) {
                    Log.w(Sharp.TAG, "Failed to parse gradient for id " + gradient2.mId);
                }
                if (gradient2.mIsLinear) {
                    gradient2.mShader = new LinearGradient(gradient2.mX1, gradient2.mY1, gradient2.mX2, gradient2.mY2, iArr, fArr, gradient2.mTileMode);
                } else {
                    gradient2.mShader = new RadialGradient(gradient2.mX, gradient2.mY, gradient2.mRadius, iArr, fArr, gradient2.mTileMode);
                }
            }
        }

        private void doColor(Properties properties, Integer num, boolean z, Paint paint) {
            int iIntValue = (num.intValue() & 16777215) | (-16777216);
            paint.setShader(null);
            paint.setColor(iIntValue);
            Float fValueOf = properties.getFloat("opacity");
            Float f = properties.getFloat(z ? "fill-opacity" : "stroke-opacity");
            if (fValueOf == null) {
                fValueOf = f;
            } else if (f != null) {
                fValueOf = Float.valueOf(fValueOf.floatValue() * f.floatValue());
            }
            if (fValueOf == null) {
                paint.setAlpha(255);
            } else {
                paint.setAlpha((int) (fValueOf.floatValue() * 255.0f));
            }
        }

        private void doLimits(float f, float f2) {
            if (f < this.mLimits.left) {
                this.mLimits.left = f;
            }
            if (f > this.mLimits.right) {
                this.mLimits.right = f;
            }
            if (f2 < this.mLimits.top) {
                this.mLimits.top = f2;
            }
            if (f2 > this.mLimits.bottom) {
                this.mLimits.bottom = f2;
            }
        }

        private void doLimits(RectF rectF, Paint paint) {
            this.mMatrixStack.peek().mapRect(this.limitRect, rectF);
            float strokeWidth = paint == null ? 0.0f : this.mStrokePaint.getStrokeWidth() / 2.0f;
            doLimits(this.limitRect.left - strokeWidth, this.limitRect.top - strokeWidth);
            doLimits(this.limitRect.right + strokeWidth, this.limitRect.bottom + strokeWidth);
        }

        private void doLimits(RectF rectF) {
            doLimits(rectF, (Paint) null);
        }

        private void pushTransform(Attributes attributes) {
            String stringAttr = Sharp.getStringAttr("transform", attributes);
            boolean z = stringAttr != null;
            this.mTransformStack.push(Boolean.valueOf(z));
            if (z) {
                this.mCanvas.save();
                Matrix transform = Sharp.parseTransform(stringAttr);
                if (transform != null) {
                    this.mCanvas.concat(transform);
                    transform.postConcat(this.mMatrixStack.peek());
                    this.mMatrixStack.push(transform);
                }
            }
        }

        private void popTransform() {
            if (this.mTransformStack.pop().booleanValue()) {
                this.mCanvas.restore();
                this.mMatrixStack.pop();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0111  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0115  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0119  */
        /* JADX WARN: Type inference failed for: r13v1, types: [com.pixplicity.sharp.Sharp$1] */
        /* JADX WARN: Type inference failed for: r13v12 */
        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void startElement(java.lang.String r17, java.lang.String r18, java.lang.String r19, org.xml.sax.Attributes r20) throws org.xml.sax.SAXException, java.lang.NumberFormatException {
            /*
                Method dump skipped, instructions count: 1921
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pixplicity.sharp.Sharp.SvgHandler.startElement(java.lang.String, java.lang.String, java.lang.String, org.xml.sax.Attributes):void");
        }

        private void hide() {
            if (!this.hidden) {
                this.hidden = true;
                this.hiddenLevel = 1;
            } else {
                this.hiddenLevel++;
            }
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void characters(char[] cArr, int i, int i2) {
            if (this.mTextStack.isEmpty()) {
                return;
            }
            this.mTextStack.peek().setText(cArr, i, i2);
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endElement(String str, String str2, String str3) throws SAXException, NumberFormatException {
            SvgText svgTextPop;
            if (!this.mReadIgnoreStack.empty() && str2.equals(this.mReadIgnoreStack.peek())) {
                this.mReadIgnoreStack.pop();
            }
            switch (str2) {
                case "svg":
                    onSvgEnd();
                    this.mPicture.endRecording();
                    break;
                case "text":
                case "tspan":
                    if (!this.mTextStack.isEmpty() && (svgTextPop = this.mTextStack.pop()) != null) {
                        svgTextPop.render(this.mCanvas);
                    }
                    if (str2.equals(PropertyTypeConstants.PROPERTY_TYPE_TEXT)) {
                        popTransform();
                        break;
                    }
                    break;
                case "linearGradient":
                case "radialGradient":
                    if (this.mGradient.mId != null) {
                        this.mGradientMap.put(this.mGradient.mId, this.mGradient);
                        break;
                    }
                    break;
                case "defs":
                    finishGradients();
                    this.mReadingDefs = false;
                    break;
                case "g":
                    SvgGroup svgGroupPop = this.mGroupStack.pop();
                    onSvgElementDrawn(svgGroupPop.id, svgGroupPop, null);
                    if (this.boundsMode) {
                        this.boundsMode = false;
                    }
                    unhide();
                    popTransform();
                    this.mFillPaint = this.mFillPaintStack.pop();
                    this.mFillSet = this.mFillSetStack.pop().booleanValue();
                    this.mStrokePaint = this.mStrokePaintStack.pop();
                    this.mStrokeSet = this.mStrokeSetStack.pop().booleanValue();
                    this.mCanvas.restore();
                    break;
                case "clipPath":
                    unhide();
                    break;
            }
        }

        private void unhide() {
            if (this.hidden) {
                int i = this.hiddenLevel - 1;
                this.hiddenLevel = i;
                if (i == 0) {
                    this.hidden = false;
                }
            }
        }

        public class SvgGroup {
            private final String id;

            public SvgGroup(String str) {
                this.id = str;
            }
        }

        public class SvgText {
            private static final int BOTTOM = 0;
            private static final int CENTER = 1;
            private static final int LEFT = 0;
            private static final int MIDDLE = 1;
            private static final int RIGHT = 2;
            private static final int TOP = 2;
            private RectF bounds = new RectF();
            private TextPaint fill;
            private int hAlign;
            private final String id;
            private TextPaint stroke;
            private String text;
            private int vAlign;
            private final float x;
            private final String[] xCoords;
            private float xOffset;
            private final float y;
            private float yOffset;

            public SvgText(Attributes attributes, SvgText svgText) throws NumberFormatException, IOException {
                Paint paint;
                Paint paint2;
                this.stroke = null;
                this.fill = null;
                this.hAlign = 0;
                this.vAlign = 0;
                this.id = Sharp.getStringAttr(OSOutcomeConstants.OUTCOME_ID, attributes);
                String stringAttr = Sharp.getStringAttr("x", attributes);
                if (stringAttr == null || (!stringAttr.contains(",") && !stringAttr.contains(" "))) {
                    this.x = Sharp.parseFloat(stringAttr, Float.valueOf(svgText != null ? svgText.x : 0.0f)).floatValue();
                    this.xCoords = svgText != null ? svgText.xCoords : null;
                } else {
                    this.x = svgText != null ? svgText.x : 0.0f;
                    this.xCoords = stringAttr.split("[, ]");
                }
                this.y = Sharp.getFloatAttr("y", attributes, Float.valueOf(svgText != null ? svgText.y : 0.0f)).floatValue();
                this.text = null;
                Properties properties = new Properties(attributes);
                if (SvgHandler.this.doFill(properties, null)) {
                    TextPaint textPaint = new TextPaint((svgText == null || (paint2 = svgText.fill) == null) ? SvgHandler.this.mFillPaint : paint2);
                    this.fill = textPaint;
                    textPaint.setLinearText(true);
                    SvgHandler.this.doText(attributes, properties, this.fill);
                }
                if (SvgHandler.this.doStroke(properties, null)) {
                    TextPaint textPaint2 = new TextPaint((svgText == null || (paint = svgText.stroke) == null) ? SvgHandler.this.mStrokePaint : paint);
                    this.stroke = textPaint2;
                    textPaint2.setLinearText(true);
                    SvgHandler.this.doText(attributes, properties, this.stroke);
                }
                String stringAttr2 = Sharp.getStringAttr("text-align", attributes);
                stringAttr2 = stringAttr2 == null ? properties.getString("text-align") : stringAttr2;
                if (stringAttr2 == null && svgText != null) {
                    this.hAlign = svgText.hAlign;
                } else if ("center".equals(stringAttr2)) {
                    this.hAlign = 1;
                } else if ("right".equals(stringAttr2)) {
                    this.hAlign = 2;
                }
                String stringAttr3 = Sharp.getStringAttr("alignment-baseline", attributes);
                stringAttr3 = stringAttr3 == null ? properties.getString("alignment-baseline") : stringAttr3;
                if (stringAttr3 == null && svgText != null) {
                    this.vAlign = svgText.vAlign;
                } else if ("middle".equals(stringAttr3)) {
                    this.vAlign = 1;
                } else if ("top".equals(stringAttr3)) {
                    this.vAlign = 2;
                }
            }

            public void setText(char[] cArr, int i, int i2) {
                if (this.text == null) {
                    this.text = new String(cArr, i, i2);
                } else {
                    this.text += new String(cArr, i, i2);
                }
                if (Sharp.sTextDynamic == null || !Sharp.sTextDynamic.containsKey(this.text)) {
                    return;
                }
                this.text = (String) Sharp.sTextDynamic.get(this.text);
            }

            public void render(Canvas canvas) throws NumberFormatException {
                if (this.text == null) {
                    return;
                }
                Rect rect = new Rect();
                TextPaint textPaint = this.stroke;
                if (textPaint == null) {
                    textPaint = this.fill;
                }
                String str = this.text;
                textPaint.getTextBounds(str, 0, str.length(), rect);
                int i = this.vAlign;
                if (i == 1) {
                    this.yOffset = -rect.centerY();
                } else if (i == 2) {
                    this.yOffset = rect.height();
                }
                float fMeasureText = textPaint.measureText(this.text);
                int i2 = this.hAlign;
                if (i2 == 1) {
                    this.xOffset = (-fMeasureText) / 2.0f;
                } else if (i2 == 2) {
                    this.xOffset = -fMeasureText;
                }
                RectF rectF = this.bounds;
                float f = this.x;
                float f2 = this.y;
                rectF.set(f, f2, fMeasureText + f, rect.height() + f2);
                if (this.text != null) {
                    if (this.fill != null) {
                        drawText(canvas, this, true);
                    }
                    if (this.stroke != null) {
                        drawText(canvas, this, false);
                    }
                }
            }

            private void drawText(Canvas canvas, SvgText svgText, boolean z) throws NumberFormatException {
                int i;
                TextPaint textPaint = z ? svgText.fill : svgText.stroke;
                SvgText svgText2 = (SvgText) SvgHandler.this.onSvgElement(this.id, svgText, svgText.bounds, textPaint);
                if (svgText2 != null) {
                    String[] strArr = svgText2.xCoords;
                    if (strArr != null && strArr.length > 0) {
                        int i2 = 0;
                        Float f = Sharp.parseFloat(strArr[0], null);
                        Float fValueOf = Float.valueOf(0.0f);
                        if (f != null) {
                            float fFloatValue = f.floatValue();
                            int i3 = 0;
                            while (i3 < svgText2.text.length()) {
                                String[] strArr2 = svgText2.xCoords;
                                if (i3 >= strArr2.length || ((i = i3 + 1) < strArr2.length && (fValueOf = Sharp.parseFloat(strArr2[i], null)) == null)) {
                                    i2 = i3 - 1;
                                    break;
                                } else {
                                    canvas.drawText(new String(new char[]{svgText2.text.charAt(i3)}), fFloatValue + svgText2.xOffset, svgText2.y + svgText2.yOffset, textPaint);
                                    fFloatValue = fValueOf.floatValue();
                                    i3 = i;
                                }
                            }
                            i2 = i3;
                        }
                        if (i2 < svgText2.text.length()) {
                            canvas.drawText(svgText2.text.substring(i2), this.x + svgText2.xOffset, svgText2.y + svgText2.yOffset, textPaint);
                        }
                    } else {
                        canvas.drawText(svgText2.text, svgText2.x + svgText2.xOffset, svgText2.y + svgText2.yOffset, textPaint);
                    }
                    SvgHandler.this.onSvgElementDrawn(svgText2.id, svgText2, textPaint);
                }
            }
        }

        private Paint.Align getTextAlign(Attributes attributes) {
            String stringAttr = Sharp.getStringAttr("text-anchor", attributes);
            if (stringAttr == null) {
                return null;
            }
            if ("middle".equals(stringAttr)) {
                return Paint.Align.CENTER;
            }
            if ("end".equals(stringAttr)) {
                return Paint.Align.RIGHT;
            }
            return Paint.Align.LEFT;
        }

        /* JADX WARN: Removed duplicated region for block: B:52:0x00c2  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x00dd  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x00fa  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x0126  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x012b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private android.graphics.Typeface setTypeface(org.xml.sax.Attributes r9, com.pixplicity.sharp.Sharp.Properties r10, android.content.res.AssetManager r11, android.graphics.Typeface r12) throws java.io.IOException {
            /*
                Method dump skipped, instructions count: 304
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pixplicity.sharp.Sharp.SvgHandler.setTypeface(org.xml.sax.Attributes, com.pixplicity.sharp.Sharp$Properties, android.content.res.AssetManager, android.graphics.Typeface):android.graphics.Typeface");
        }
    }

    public static void checkAssumedUnits(String str) {
        if (sAssumedUnit == null) {
            sAssumedUnit = str;
        }
        if (sAssumedUnit.equals(str)) {
            return;
        }
        throw new IllegalStateException("Mixing units; SVG contains both " + sAssumedUnit + " and " + str);
    }
}
