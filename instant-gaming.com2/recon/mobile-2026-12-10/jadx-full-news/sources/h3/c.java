package h3;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x2.d f13565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f13566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f13567c;

    public c(x2.d dVar, e eVar, e eVar2) {
        this.f13565a = dVar;
        this.f13566b = eVar;
        this.f13567c = eVar2;
    }

    @Override // h3.e
    public w2.c a(w2.c cVar, u2.d dVar) {
        Drawable drawable = (Drawable) cVar.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f13566b.a(com.bumptech.glide.load.resource.bitmap.g.f(((BitmapDrawable) drawable).getBitmap(), this.f13565a), dVar);
        }
        if (drawable instanceof g3.c) {
            return this.f13567c.a(b(cVar), dVar);
        }
        return null;
    }

    private static w2.c b(w2.c cVar) {
        return cVar;
    }
}
