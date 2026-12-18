package e3;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class j implements w2.c, w2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Drawable f13076a;

    public j(Drawable drawable) {
        this.f13076a = (Drawable) p3.k.e(drawable);
    }

    @Override // w2.b
    public void b() {
        Drawable drawable = this.f13076a;
        if (drawable instanceof BitmapDrawable) {
            ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
        } else if (drawable instanceof g3.c) {
            ((g3.c) drawable).e().prepareToDraw();
        }
    }

    @Override // w2.c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final Drawable get() {
        Drawable.ConstantState constantState = this.f13076a.getConstantState();
        return constantState == null ? this.f13076a : constantState.newDrawable();
    }
}
