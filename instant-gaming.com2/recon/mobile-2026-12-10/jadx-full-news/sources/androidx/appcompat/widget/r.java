package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import com.google.android.gms.common.api.Api;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class r {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final RectF f1296l = new RectF();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static ConcurrentHashMap f1297m = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1298a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1299b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f1300c = -1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f1301d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f1302e = -1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f1303f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1304g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextPaint f1305h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final TextView f1306i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Context f1307j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final d f1308k;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a {
        static StaticLayout a(CharSequence charSequence, Layout.Alignment alignment, int i10, int i11, TextView textView, TextPaint textPaint, d dVar) {
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i10);
            StaticLayout.Builder hyphenationFrequency = builderObtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            if (i11 == -1) {
                i11 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            }
            hyphenationFrequency.setMaxLines(i11);
            try {
                dVar.a(builderObtain, textView);
            } catch (ClassCastException unused) {
            }
            return builderObtain.build();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class b extends d {
        b() {
        }

        @Override // androidx.appcompat.widget.r.d
        void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) r.m(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class c extends b {
        c() {
        }

        @Override // androidx.appcompat.widget.r.b, androidx.appcompat.widget.r.d
        void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // androidx.appcompat.widget.r.d
        boolean b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class d {
        d() {
        }

        abstract void a(StaticLayout.Builder builder, TextView textView);

        boolean b(TextView textView) {
            return ((Boolean) r.m(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    r(TextView textView) {
        this.f1306i = textView;
        this.f1307j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f1308k = new c();
        } else {
            this.f1308k = new b();
        }
    }

    private int[] b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i10 : iArr) {
                if (i10 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i10)) < 0) {
                    arrayList.add(Integer.valueOf(i10));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i11 = 0; i11 < size; i11++) {
                    iArr2[i11] = ((Integer) arrayList.get(i11)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    private void c() {
        this.f1298a = 0;
        this.f1301d = -1.0f;
        this.f1302e = -1.0f;
        this.f1300c = -1.0f;
        this.f1303f = new int[0];
        this.f1299b = false;
    }

    private int e(RectF rectF) {
        int length = this.f1303f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i10 = 1;
        int i11 = length - 1;
        int i12 = 0;
        while (i10 <= i11) {
            int i13 = (i10 + i11) / 2;
            if (x(this.f1303f[i13], rectF)) {
                int i14 = i13 + 1;
                i12 = i10;
                i10 = i14;
            } else {
                i12 = i13 - 1;
                i11 = i12;
            }
        }
        return this.f1303f[i12];
    }

    private static Method k(String str) {
        try {
            Method declaredMethod = (Method) f1297m.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, null)) != null) {
                declaredMethod.setAccessible(true);
                f1297m.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception unused) {
            return null;
        }
    }

    static Object m(Object obj, String str, Object obj2) {
        try {
            return k(str).invoke(obj, null);
        } catch (Exception unused) {
            return obj2;
        }
    }

    private void s(float f10) {
        if (f10 != this.f1306i.getPaint().getTextSize()) {
            this.f1306i.getPaint().setTextSize(f10);
            boolean zIsInLayout = this.f1306i.isInLayout();
            if (this.f1306i.getLayout() != null) {
                this.f1299b = false;
                try {
                    Method methodK = k("nullLayouts");
                    if (methodK != null) {
                        methodK.invoke(this.f1306i, null);
                    }
                } catch (Exception unused) {
                }
                if (zIsInLayout) {
                    this.f1306i.forceLayout();
                } else {
                    this.f1306i.requestLayout();
                }
                this.f1306i.invalidate();
            }
        }
    }

    private boolean u() {
        if (y() && this.f1298a == 1) {
            if (!this.f1304g || this.f1303f.length == 0) {
                int iFloor = ((int) Math.floor((this.f1302e - this.f1301d) / this.f1300c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i10 = 0; i10 < iFloor; i10++) {
                    iArr[i10] = Math.round(this.f1301d + (i10 * this.f1300c));
                }
                this.f1303f = b(iArr);
            }
            this.f1299b = true;
        } else {
            this.f1299b = false;
        }
        return this.f1299b;
    }

    private void v(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i10 = 0; i10 < length; i10++) {
                iArr[i10] = typedArray.getDimensionPixelSize(i10, -1);
            }
            this.f1303f = b(iArr);
            w();
        }
    }

    private boolean w() {
        int[] iArr = this.f1303f;
        int length = iArr.length;
        boolean z10 = length > 0;
        this.f1304g = z10;
        if (z10) {
            this.f1298a = 1;
            this.f1301d = iArr[0];
            this.f1302e = iArr[length - 1];
            this.f1300c = -1.0f;
        }
        return z10;
    }

    private boolean x(int i10, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f1306i.getText();
        TransformationMethod transformationMethod = this.f1306i.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f1306i)) != null) {
            text = transformation;
        }
        int maxLines = this.f1306i.getMaxLines();
        l(i10);
        StaticLayout staticLayoutD = d(text, (Layout.Alignment) m(this.f1306i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines);
        return (maxLines == -1 || (staticLayoutD.getLineCount() <= maxLines && staticLayoutD.getLineEnd(staticLayoutD.getLineCount() - 1) == text.length())) && ((float) staticLayoutD.getHeight()) <= rectF.bottom;
    }

    private boolean y() {
        return !(this.f1306i instanceof AppCompatEditText);
    }

    private void z(float f10, float f11, float f12) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f10 + "px) is less or equal to (0px)");
        }
        if (f11 <= f10) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f11 + "px) is less or equal to minimum auto-size text size (" + f10 + "px)");
        }
        if (f12 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f12 + "px) is less or equal to (0px)");
        }
        this.f1298a = 1;
        this.f1301d = f10;
        this.f1302e = f11;
        this.f1300c = f12;
        this.f1304g = false;
    }

    void a() {
        if (n()) {
            if (this.f1299b) {
                if (this.f1306i.getMeasuredHeight() <= 0 || this.f1306i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f1308k.b(this.f1306i) ? 1048576 : (this.f1306i.getMeasuredWidth() - this.f1306i.getTotalPaddingLeft()) - this.f1306i.getTotalPaddingRight();
                int height = (this.f1306i.getHeight() - this.f1306i.getCompoundPaddingBottom()) - this.f1306i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f1296l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fE = e(rectF);
                        if (fE != this.f1306i.getTextSize()) {
                            t(0, fE);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.f1299b = true;
        }
    }

    StaticLayout d(CharSequence charSequence, Layout.Alignment alignment, int i10, int i11) {
        return a.a(charSequence, alignment, i10, i11, this.f1306i, this.f1305h, this.f1308k);
    }

    int f() {
        return Math.round(this.f1302e);
    }

    int g() {
        return Math.round(this.f1301d);
    }

    int h() {
        return Math.round(this.f1300c);
    }

    int[] i() {
        return this.f1303f;
    }

    int j() {
        return this.f1298a;
    }

    void l(int i10) {
        TextPaint textPaint = this.f1305h;
        if (textPaint == null) {
            this.f1305h = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f1305h.set(this.f1306i.getPaint());
        this.f1305h.setTextSize(i10);
    }

    boolean n() {
        return y() && this.f1298a != 0;
    }

    void o(AttributeSet attributeSet, int i10) {
        int resourceId;
        Context context = this.f1307j;
        int[] iArr = j.j.f14007i0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        TextView textView = this.f1306i;
        y0.h0(textView, textView.getContext(), iArr, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        int i11 = j.j.f14032n0;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            this.f1298a = typedArrayObtainStyledAttributes.getInt(i11, 0);
        }
        int i12 = j.j.f14027m0;
        float dimension = typedArrayObtainStyledAttributes.hasValue(i12) ? typedArrayObtainStyledAttributes.getDimension(i12, -1.0f) : -1.0f;
        int i13 = j.j.f14017k0;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(i13) ? typedArrayObtainStyledAttributes.getDimension(i13, -1.0f) : -1.0f;
        int i14 = j.j.f14012j0;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(i14) ? typedArrayObtainStyledAttributes.getDimension(i14, -1.0f) : -1.0f;
        int i15 = j.j.f14022l0;
        if (typedArrayObtainStyledAttributes.hasValue(i15) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(i15, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            v(typedArrayObtainTypedArray);
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!y()) {
            this.f1298a = 0;
            return;
        }
        if (this.f1298a == 1) {
            if (!this.f1304g) {
                DisplayMetrics displayMetrics = this.f1307j.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                z(dimension2, dimension3, dimension);
            }
            u();
        }
    }

    void p(int i10, int i11, int i12, int i13) {
        if (y()) {
            DisplayMetrics displayMetrics = this.f1307j.getResources().getDisplayMetrics();
            z(TypedValue.applyDimension(i13, i10, displayMetrics), TypedValue.applyDimension(i13, i11, displayMetrics), TypedValue.applyDimension(i13, i12, displayMetrics));
            if (u()) {
                a();
            }
        }
    }

    void q(int[] iArr, int i10) {
        if (y()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i10 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f1307j.getResources().getDisplayMetrics();
                    for (int i11 = 0; i11 < length; i11++) {
                        iArrCopyOf[i11] = Math.round(TypedValue.applyDimension(i10, iArr[i11], displayMetrics));
                    }
                }
                this.f1303f = b(iArrCopyOf);
                if (!w()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f1304g = false;
            }
            if (u()) {
                a();
            }
        }
    }

    void r(int i10) {
        if (y()) {
            if (i10 == 0) {
                c();
                return;
            }
            if (i10 != 1) {
                throw new IllegalArgumentException("Unknown auto-size text type: " + i10);
            }
            DisplayMetrics displayMetrics = this.f1307j.getResources().getDisplayMetrics();
            z(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (u()) {
                a();
            }
        }
    }

    void t(int i10, float f10) {
        Context context = this.f1307j;
        s(TypedValue.applyDimension(i10, f10, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }
}
