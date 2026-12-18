package e3;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
        return Math.max(1, this.f13076a.getIntrinsicWidth() * this.f13076a.getIntrinsicHeight() * 4);
    }

    @Override // w2.c
    public Class d() {
        return this.f13076a.getClass();
    }

    @Override // w2.c
    public void a() {
    }
}
