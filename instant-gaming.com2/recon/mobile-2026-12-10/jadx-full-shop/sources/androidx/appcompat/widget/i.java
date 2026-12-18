package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f1199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h1.f f1200b;

    i(TextView textView) {
        this.f1199a = textView;
        this.f1200b = new h1.f(textView, false);
    }

    InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f1200b.a(inputFilterArr);
    }

    public boolean b() {
        return this.f1200b.b();
    }

    void c(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = this.f1199a.getContext().obtainStyledAttributes(attributeSet, j.j.f14024i0, i10, 0);
        try {
            int i11 = j.j.f14094w0;
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(i11) ? typedArrayObtainStyledAttributes.getBoolean(i11, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            e(z10);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    void d(boolean z10) {
        this.f1200b.c(z10);
    }

    void e(boolean z10) {
        this.f1200b.d(z10);
    }

    public TransformationMethod f(TransformationMethod transformationMethod) {
        return this.f1200b.e(transformationMethod);
    }
}
