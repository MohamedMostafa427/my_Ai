package a3;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public interface n {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final u2.b f177a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List f178b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.bumptech.glide.load.data.d f179c;

        public a(u2.b bVar, com.bumptech.glide.load.data.d dVar) {
            this(bVar, Collections.EMPTY_LIST, dVar);
        }

        public a(u2.b bVar, List list, com.bumptech.glide.load.data.d dVar) {
            this.f177a = (u2.b) p3.k.e(bVar);
            this.f178b = (List) p3.k.e(list);
            this.f179c = (com.bumptech.glide.load.data.d) p3.k.e(dVar);
        }
    }

    boolean a(Object obj);

    a b(Object obj, int i10, int i11, u2.d dVar);
}
