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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class r {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final RectF f1291l = new RectF();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static ConcurrentHashMap f1292m = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1293a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1294b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f1295c = -1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f1296d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f1297e = -1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f1298f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1299g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextPaint f1300h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final TextView f1301i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Context f1302j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final d f1303k;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class b extends d {
        b() {
        }

        @Override // androidx.appcompat.widget.r.d
        void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) r.m(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class d {
        d() {
        }

        abstract void a(StaticLayout.Builder builder, TextView textView);

        boolean b(TextView textView) {
            return ((Boolean) r.m(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    r(TextView textView) {
        this.f1301i = textView;
        this.f1302j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f1303k = new c();
        } else {
            this.f1303k = new b();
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
        this.f1293a = 0;
        this.f1296d = -1.0f;
        this.f1297e = -1.0f;
        this.f1295c = -1.0f;
        this.f1298f = new int[0];
        this.f1294b = false;
    }

    private int e(RectF rectF) {
        int length = this.f1298f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i10 = 1;
        int i11 = length - 1;
        int i12 = 0;
        while (i10 <= i11) {
            int i13 = (i10 + i11) / 2;
            if (x(this.f1298f[i13], rectF)) {
                int i14 = i13 + 1;
                i12 = i10;
                i10 = i14;
            } else {
                i12 = i13 - 1;
                i11 = i12;
            }
        }
        return this.f1298f[i12];
    }

    private static Method k(String str) {
        try {
            Method declaredMethod = (Method) f1292m.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, null)) != null) {
                declaredMethod.setAccessible(true);
                f1292m.put(str, declaredMethod);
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
        if (f10 != this.f1301i.getPaint().getTextSize()) {
            this.f1301i.getPaint().setTextSize(f10);
            boolean zIsInLayout = this.f1301i.isInLayout();
            if (this.f1301i.getLayout() != null) {
                this.f1294b = false;
                try {
                    Method methodK = k("nullLayouts");
                    if (methodK != null) {
                        methodK.invoke(this.f1301i, null);
                    }
                } catch (Exception unused) {
                }
                if (zIsInLayout) {
                    this.f1301i.forceLayout();
                } else {
                    this.f1301i.requestLayout();
                }
                this.f1301i.invalidate();
            }
        }
    }

    private boolean u() {
        if (y() && this.f1293a == 1) {
            if (!this.f1299g || this.f1298f.length == 0) {
                int iFloor = ((int) Math.floor((this.f1297e - this.f1296d) / this.f1295c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i10 = 0; i10 < iFloor; i10++) {
                    iArr[i10] = Math.round(this.f1296d + (i10 * this.f1295c));
                }
                this.f1298f = b(iArr);
            }
            this.f1294b = true;
        } else {
            this.f1294b = false;
        }
        return this.f1294b;
    }

    private void v(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i10 = 0; i10 < length; i10++) {
                iArr[i10] = typedArray.getDimensionPixelSize(i10, -1);
            }
            this.f1298f = b(iArr);
            w();
        }
    }

    private boolean w() {
        int[] iArr = this.f1298f;
        int length = iArr.length;
        boolean z10 = length > 0;
        this.f1299g = z10;
        if (z10) {
            this.f1293a = 1;
            this.f1296d = iArr[0];
            this.f1297e = iArr[length - 1];
            this.f1295c = -1.0f;
        }
        return z10;
    }

    private boolean x(int i10, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f1301i.getText();
        TransformationMethod transformationMethod = this.f1301i.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f1301i)) != null) {
            text = transformation;
        }
        int maxLines = this.f1301i.getMaxLines();
        l(i10);
        StaticLayout staticLayoutD = d(text, (Layout.Alignment) m(this.f1301i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines);
        return (maxLines == -1 || (staticLayoutD.getLineCount() <= maxLines && staticLayoutD.getLineEnd(staticLayoutD.getLineCount() - 1) == text.length())) && ((float) staticLayoutD.getHeight()) <= rectF.bottom;
    }

    private boolean y() {
        return !(this.f1301i instanceof AppCompatEditText);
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
        this.f1293a = 1;
        this.f1296d = f10;
        this.f1297e = f11;
        this.f1295c = f12;
        this.f1299g = false;
    }

    void a() {
        if (n()) {
            if (this.f1294b) {
                if (this.f1301i.getMeasuredHeight() <= 0 || this.f1301i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f1303k.b(this.f1301i) ? 1048576 : (this.f1301i.getMeasuredWidth() - this.f1301i.getTotalPaddingLeft()) - this.f1301i.getTotalPaddingRight();
                int height = (this.f1301i.getHeight() - this.f1301i.getCompoundPaddingBottom()) - this.f1301i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f1291l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fE = e(rectF);
                        if (fE != this.f1301i.getTextSize()) {
                            t(0, fE);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.f1294b = true;
        }
    }

    StaticLayout d(CharSequence charSequence, Layout.Alignment alignment, int i10, int i11) {
        return a.a(charSequence, alignment, i10, i11, this.f1301i, this.f1300h, this.f1303k);
    }

    int f() {
        return Math.round(this.f1297e);
    }

    int g() {
        return Math.round(this.f1296d);
    }

    int h() {
        return Math.round(this.f1295c);
    }

    int[] i() {
        return this.f1298f;
    }

    int j() {
        return this.f1293a;
    }

    void l(int i10) {
        TextPaint textPaint = this.f1300h;
        if (textPaint == null) {
            this.f1300h = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f1300h.set(this.f1301i.getPaint());
        this.f1300h.setTextSize(i10);
    }

    boolean n() {
        return y() && this.f1293a != 0;
    }

    void o(AttributeSet attributeSet, int i10) {
        int resourceId;
        Context context = this.f1302j;
        int[] iArr = j.j.f14024i0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        TextView textView = this.f1301i;
        y0.h0(textView, textView.getContext(), iArr, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        int i11 = j.j.f14049n0;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            this.f1293a = typedArrayObtainStyledAttributes.getInt(i11, 0);
        }
        int i12 = j.j.f14044m0;
        float dimension = typedArrayObtainStyledAttributes.hasValue(i12) ? typedArrayObtainStyledAttributes.getDimension(i12, -1.0f) : -1.0f;
        int i13 = j.j.f14034k0;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(i13) ? typedArrayObtainStyledAttributes.getDimension(i13, -1.0f) : -1.0f;
        int i14 = j.j.f14029j0;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(i14) ? typedArrayObtainStyledAttributes.getDimension(i14, -1.0f) : -1.0f;
        int i15 = j.j.f14039l0;
        if (typedArrayObtainStyledAttributes.hasValue(i15) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(i15, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            v(typedArrayObtainTypedArray);
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!y()) {
            this.f1293a = 0;
            return;
        }
        if (this.f1293a == 1) {
            if (!this.f1299g) {
                DisplayMetrics displayMetrics = this.f1302j.getResources().getDisplayMetrics();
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
            DisplayMetrics displayMetrics = this.f1302j.getResources().getDisplayMetrics();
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
                    DisplayMetrics displayMetrics = this.f1302j.getResources().getDisplayMetrics();
                    for (int i11 = 0; i11 < length; i11++) {
                        iArrCopyOf[i11] = Math.round(TypedValue.applyDimension(i10, iArr[i11], displayMetrics));
                    }
                }
                this.f1298f = b(iArrCopyOf);
                if (!w()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f1299g = false;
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
            DisplayMetrics displayMetrics = this.f1302j.getResources().getDisplayMetrics();
            z(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (u()) {
                a();
            }
        }
    }

    void t(int i10, float f10) {
        Context context = this.f1302j;
        s(TypedValue.applyDimension(i10, f10, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }
}
