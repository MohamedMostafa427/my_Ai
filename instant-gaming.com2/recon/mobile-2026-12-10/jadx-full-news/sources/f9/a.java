package f9;

import h9.x;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static final s8.c a(d dVar) {
        k.f(dVar, "<this>");
        if (dVar instanceof x) {
            return a(((x) dVar).k());
        }
        return null;
    }

    public static final d b(k9.b bVar, d descriptor) {
        d9.b bVarB;
        k.f(bVar, "<this>");
        k.f(descriptor, "descriptor");
        s8.c cVarA = a(descriptor);
        if (cVarA == null || (bVarB = k9.b.b(bVar, cVarA, null, 2, null)) == null) {
            return null;
        }
        return bVarB.getDescriptor();
    }
}
