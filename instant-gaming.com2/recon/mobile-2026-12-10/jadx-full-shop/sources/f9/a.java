package f9;

import h9.x;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static final s8.c a(d dVar) {
        j.f(dVar, "<this>");
        if (dVar instanceof x) {
            return a(((x) dVar).k());
        }
        return null;
    }

    public static final d b(k9.b bVar, d descriptor) {
        d9.b bVarB;
        j.f(bVar, "<this>");
        j.f(descriptor, "descriptor");
        s8.c cVarA = a(descriptor);
        if (cVarA == null || (bVarB = k9.b.b(bVar, cVarA, null, 2, null)) == null) {
            return null;
        }
        return bVarB.getDescriptor();
    }
}
