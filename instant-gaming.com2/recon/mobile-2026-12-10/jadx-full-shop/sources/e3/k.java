package e3;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class k extends j {
    private k(Drawable drawable) {
        super(drawable);
    }

    static w2.c f(Drawable drawable) {
        if (drawable != null) {
            return new k(drawable);
        }
        return null;
    }

    @Override // w2.c
    public int c() {
        return Math.max(1, this.f13093a.getIntrinsicWidth() * this.f13093a.getIntrinsicHeight() * 4);
    }

    @Override // w2.c
    public Class d() {
        return this.f13093a.getClass();
    }

    @Override // w2.c
    public void a() {
    }
}
