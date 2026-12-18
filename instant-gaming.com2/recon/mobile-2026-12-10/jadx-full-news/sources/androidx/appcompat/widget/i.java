package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f1204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h1.f f1205b;

    i(TextView textView) {
        this.f1204a = textView;
        this.f1205b = new h1.f(textView, false);
    }

    InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f1205b.a(inputFilterArr);
    }

    public boolean b() {
        return this.f1205b.b();
    }

    void c(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = this.f1204a.getContext().obtainStyledAttributes(attributeSet, j.j.f14007i0, i10, 0);
        try {
            int i11 = j.j.f14077w0;
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(i11) ? typedArrayObtainStyledAttributes.getBoolean(i11, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            e(z10);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    void d(boolean z10) {
        this.f1205b.c(z10);
    }

    void e(boolean z10) {
        this.f1205b.d(z10);
    }

    public TransformationMethod f(TransformationMethod transformationMethod) {
        return this.f1205b.e(transformationMethod);
    }
}
