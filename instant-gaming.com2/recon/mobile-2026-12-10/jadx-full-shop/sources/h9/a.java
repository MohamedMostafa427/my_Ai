package h9;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements d9.b {
    public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
        this();
    }

    public static /* synthetic */ void i(a aVar, g9.c cVar, int i10, Object obj, boolean z10, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readElement");
        }
        if ((i11 & 8) != 0) {
            z10 = true;
        }
        aVar.h(cVar, i10, obj, z10);
    }

    private final int j(g9.c cVar, Object obj) {
        int iG = cVar.g(getDescriptor());
        c(obj, iG);
        return iG;
    }

    protected abstract Object a();

    protected abstract int b(Object obj);

    protected abstract void c(Object obj, int i10);

    protected abstract Iterator d(Object obj);

    @Override // d9.a
    public Object deserialize(g9.e decoder) {
        kotlin.jvm.internal.j.f(decoder, "decoder");
        return f(decoder, null);
    }

    protected abstract int e(Object obj);

    public final Object f(g9.e decoder, Object obj) {
        Object objA;
        kotlin.jvm.internal.j.f(decoder, "decoder");
        if (obj == null || (objA = k(obj)) == null) {
            objA = a();
        }
        Object obj2 = objA;
        int iB = b(obj2);
        g9.c cVarA = decoder.a(getDescriptor());
        if (!cVarA.o()) {
            while (true) {
                int iD = cVarA.d(getDescriptor());
                if (iD == -1) {
                    break;
                }
                i(this, cVarA, iB + iD, obj2, false, 8, null);
            }
        } else {
            g(cVarA, obj2, iB, j(cVarA, obj2));
        }
        cVarA.b(getDescriptor());
        return l(obj2);
    }

    protected abstract void g(g9.c cVar, Object obj, int i10, int i11);

    protected abstract void h(g9.c cVar, int i10, Object obj, boolean z10);

    protected abstract Object k(Object obj);

    protected abstract Object l(Object obj);

    private a() {
    }
}
