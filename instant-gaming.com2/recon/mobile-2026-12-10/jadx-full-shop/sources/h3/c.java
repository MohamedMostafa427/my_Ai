package h3;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x2.d f13582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f13583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f13584c;

    public c(x2.d dVar, e eVar, e eVar2) {
        this.f13582a = dVar;
        this.f13583b = eVar;
        this.f13584c = eVar2;
    }

    @Override // h3.e
    public w2.c a(w2.c cVar, u2.d dVar) {
        Drawable drawable = (Drawable) cVar.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f13583b.a(com.bumptech.glide.load.resource.bitmap.g.f(((BitmapDrawable) drawable).getBitmap(), this.f13582a), dVar);
        }
        if (drawable instanceof g3.c) {
            return this.f13584c.a(b(cVar), dVar);
        }
        return null;
    }

    private static w2.c b(w2.c cVar) {
        return cVar;
    }
}
