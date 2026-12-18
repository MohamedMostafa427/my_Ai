package a3;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class s implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f207b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f208a;

        public a(Resources resources) {
            this.f208a = resources;
        }

        @Override // a3.o
        public n d(r rVar) {
            return new s(this.f208a, rVar.d(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class b implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f209a;

        public b(Resources resources) {
            this.f209a = resources;
        }

        @Override // a3.o
        public n d(r rVar) {
            return new s(this.f209a, rVar.d(Uri.class, InputStream.class));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class c implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f210a;

        public c(Resources resources) {
            this.f210a = resources;
        }

        @Override // a3.o
        public n d(r rVar) {
            return new s(this.f210a, w.c());
        }
    }

    public s(Resources resources, n nVar) {
        this.f207b = resources;
        this.f206a = nVar;
    }

    private Uri d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f207b.getResourcePackageName(num.intValue()) + '/' + num);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    @Override // a3.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a b(Integer num, int i10, int i11, u2.d dVar) {
        Uri uriD = d(num);
        if (uriD == null) {
            return null;
        }
        return this.f206a.b(uriD, i10, i11, dVar);
    }

    @Override // a3.n
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean a(Integer num) {
        return true;
    }
}
