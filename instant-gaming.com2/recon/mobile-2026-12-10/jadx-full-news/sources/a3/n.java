package a3;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public interface n {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final u2.b f181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List f182b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.bumptech.glide.load.data.d f183c;

        public a(u2.b bVar, com.bumptech.glide.load.data.d dVar) {
            this(bVar, Collections.EMPTY_LIST, dVar);
        }

        public a(u2.b bVar, List list, com.bumptech.glide.load.data.d dVar) {
            this.f181a = (u2.b) p3.k.e(bVar);
            this.f182b = (List) p3.k.e(list);
            this.f183c = (com.bumptech.glide.load.data.d) p3.k.e(dVar);
        }
    }

    boolean a(Object obj);

    a b(Object obj, int i10, int i11, u2.d dVar);
}
