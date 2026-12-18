package b3;

import a3.n;
import a3.o;
import a3.r;
import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class c implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6102a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f6103a;

        public a(Context context) {
            this.f6103a = context;
        }

        @Override // a3.o
        public n d(r rVar) {
            return new c(this.f6103a);
        }
    }

    public c(Context context) {
        this.f6102a = context.getApplicationContext();
    }

    private boolean e(u2.d dVar) {
        Long l10 = (Long) dVar.c(VideoDecoder.f6994d);
        return l10 != null && l10.longValue() == -1;
    }

    @Override // a3.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a b(Uri uri, int i10, int i11, u2.d dVar) {
        if (v2.c.f(i10, i11) && e(dVar)) {
            return new n.a(new o3.b(uri), v2.d.g(this.f6102a, uri));
        }
        return null;
    }

    @Override // a3.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return v2.c.e(uri);
    }
}
