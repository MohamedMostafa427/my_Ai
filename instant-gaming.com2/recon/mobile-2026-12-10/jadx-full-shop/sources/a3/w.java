package a3;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class w implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final w f213a = new w();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f214a = new a();

        public static a a() {
            return f214a;
        }

        @Override // a3.o
        public n d(r rVar) {
            return w.c();
        }
    }

    public static w c() {
        return f213a;
    }

    @Override // a3.n
    public boolean a(Object obj) {
        return true;
    }

    @Override // a3.n
    public n.a b(Object obj, int i10, int i11, u2.d dVar) {
        return new n.a(new o3.b(obj), new b(obj));
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class b implements com.bumptech.glide.load.data.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f215a;

        b(Object obj) {
            this.f215a = obj;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class a() {
            return this.f215a.getClass();
        }

        @Override // com.bumptech.glide.load.data.d
        public DataSource d() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(Priority priority, com.bumptech.glide.load.data.d.a aVar) {
            aVar.f(this.f215a);
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }
}
