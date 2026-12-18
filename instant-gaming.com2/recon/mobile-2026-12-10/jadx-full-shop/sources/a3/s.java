package a3;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class s implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f203b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f204a;

        public a(Resources resources) {
            this.f204a = resources;
        }

        @Override // a3.o
        public n d(r rVar) {
            return new s(this.f204a, rVar.d(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class b implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f205a;

        public b(Resources resources) {
            this.f205a = resources;
        }

        @Override // a3.o
        public n d(r rVar) {
            return new s(this.f205a, rVar.d(Uri.class, InputStream.class));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class c implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f206a;

        public c(Resources resources) {
            this.f206a = resources;
        }

        @Override // a3.o
        public n d(r rVar) {
            return new s(this.f206a, w.c());
        }
    }

    public s(Resources resources, n nVar) {
        this.f203b = resources;
        this.f202a = nVar;
    }

    private Uri d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f203b.getResourcePackageName(num.intValue()) + '/' + num);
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
        return this.f202a.b(uriD, i10, i11, dVar);
    }

    @Override // a3.n
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean a(Integer num) {
        return true;
    }
}
