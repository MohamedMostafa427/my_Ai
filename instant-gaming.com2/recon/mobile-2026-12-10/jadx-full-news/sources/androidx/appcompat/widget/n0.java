package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class n0 extends h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference f1261b;

    public n0(Context context, Resources resources) {
        super(resources);
        this.f1261b = new WeakReference(context);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i10) {
        Drawable drawableA = a(i10);
        Context context = (Context) this.f1261b.get();
        if (drawableA != null && context != null) {
            g0.g().w(context, i10, drawableA);
        }
        return drawableA;
    }
}
