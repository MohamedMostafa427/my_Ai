package e3;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j implements w2.c, w2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Drawable f13093a;

    public j(Drawable drawable) {
        this.f13093a = (Drawable) p3.k.e(drawable);
    }

    @Override // w2.b
    public void b() {
        Drawable drawable = this.f13093a;
        if (drawable instanceof BitmapDrawable) {
            ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
        } else if (drawable instanceof g3.c) {
            ((g3.c) drawable).e().prepareToDraw();
        }
    }

    @Override // w2.c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final Drawable get() {
        Drawable.ConstantState constantState = this.f13093a.getConstantState();
        return constantState == null ? this.f13093a : constantState.newDrawable();
    }
}
