package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class n0 extends h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference f1256b;

    public n0(Context context, Resources resources) {
        super(resources);
        this.f1256b = new WeakReference(context);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i10) {
        Drawable drawableA = a(i10);
        Context context = (Context) this.f1256b.get();
        if (drawableA != null && context != null) {
            g0.g().w(context, i10, drawableA);
        }
        return drawableA;
    }
}
