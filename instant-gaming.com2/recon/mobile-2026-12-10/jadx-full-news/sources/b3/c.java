package b3;

import a3.n;
import a3.o;
import a3.r;
import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class c implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6107a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f6108a;

        public a(Context context) {
            this.f6108a = context;
        }

        @Override // a3.o
        public n d(r rVar) {
            return new c(this.f6108a);
        }
    }

    public c(Context context) {
        this.f6107a = context.getApplicationContext();
    }

    private boolean e(u2.d dVar) {
        Long l10 = (Long) dVar.c(VideoDecoder.f6981d);
        return l10 != null && l10.longValue() == -1;
    }

    @Override // a3.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a b(Uri uri, int i10, int i11, u2.d dVar) {
        if (v2.c.f(i10, i11) && e(dVar)) {
            return new n.a(new o3.b(uri), v2.d.g(this.f6107a, uri));
        }
        return null;
    }

    @Override // a3.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return v2.c.e(uri);
    }
}
