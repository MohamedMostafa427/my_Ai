package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypedArray f1269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TypedValue f1270c;

    private o0(Context context, TypedArray typedArray) {
        this.f1268a = context;
        this.f1269b = typedArray;
    }

    public static o0 t(Context context, int i10, int[] iArr) {
        return new o0(context, context.obtainStyledAttributes(i10, iArr));
    }

    public static o0 u(Context context, AttributeSet attributeSet, int[] iArr) {
        return new o0(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static o0 v(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11) {
        return new o0(context, context.obtainStyledAttributes(attributeSet, iArr, i10, i11));
    }

    public boolean a(int i10, boolean z10) {
        return this.f1269b.getBoolean(i10, z10);
    }

    public int b(int i10, int i11) {
        return this.f1269b.getColor(i10, i11);
    }

    public ColorStateList c(int i10) {
        int resourceId;
        ColorStateList colorStateListA;
        return (!this.f1269b.hasValue(i10) || (resourceId = this.f1269b.getResourceId(i10, 0)) == 0 || (colorStateListA = k.a.a(this.f1268a, resourceId)) == null) ? this.f1269b.getColorStateList(i10) : colorStateListA;
    }

    public float d(int i10, float f10) {
        return this.f1269b.getDimension(i10, f10);
    }

    public int e(int i10, int i11) {
        return this.f1269b.getDimensionPixelOffset(i10, i11);
    }

    public int f(int i10, int i11) {
        return this.f1269b.getDimensionPixelSize(i10, i11);
    }

    public Drawable g(int i10) {
        int resourceId;
        return (!this.f1269b.hasValue(i10) || (resourceId = this.f1269b.getResourceId(i10, 0)) == 0) ? this.f1269b.getDrawable(i10) : k.a.b(this.f1268a, resourceId);
    }

    public Drawable h(int i10) {
        int resourceId;
        if (!this.f1269b.hasValue(i10) || (resourceId = this.f1269b.getResourceId(i10, 0)) == 0) {
            return null;
        }
        return g.b().d(this.f1268a, resourceId, true);
    }

    public float i(int i10, float f10) {
        return this.f1269b.getFloat(i10, f10);
    }

    public Typeface j(int i10, int i11, f0.h.e eVar) {
        int resourceId = this.f1269b.getResourceId(i10, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f1270c == null) {
            this.f1270c = new TypedValue();
        }
        return f0.h.h(this.f1268a, resourceId, this.f1270c, i11, eVar);
    }

    public int k(int i10, int i11) {
        return this.f1269b.getInt(i10, i11);
    }

    public int l(int i10, int i11) {
        return this.f1269b.getInteger(i10, i11);
    }

    public int m(int i10, int i11) {
        return this.f1269b.getLayoutDimension(i10, i11);
    }

    public int n(int i10, int i11) {
        return this.f1269b.getResourceId(i10, i11);
    }

    public String o(int i10) {
        return this.f1269b.getString(i10);
    }

    public CharSequence p(int i10) {
        return this.f1269b.getText(i10);
    }

    public CharSequence[] q(int i10) {
        return this.f1269b.getTextArray(i10);
    }

    public TypedArray r() {
        return this.f1269b;
    }

    public boolean s(int i10) {
        return this.f1269b.hasValue(i10);
    }

    public TypedValue w(int i10) {
        return this.f1269b.peekValue(i10);
    }

    public void x() {
        this.f1269b.recycle();
    }
}
