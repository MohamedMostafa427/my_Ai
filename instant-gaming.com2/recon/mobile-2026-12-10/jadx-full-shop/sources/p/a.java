package p;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class a extends b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final HashMap f16550i = new HashMap();

    public boolean contains(Object obj) {
        return this.f16550i.containsKey(obj);
    }

    @Override // p.b
    protected b.c e(Object obj) {
        return (b.c) this.f16550i.get(obj);
    }

    @Override // p.b
    public Object i(Object obj, Object obj2) {
        b.c cVarE = e(obj);
        if (cVarE != null) {
            return cVarE.f16556c;
        }
        this.f16550i.put(obj, h(obj, obj2));
        return null;
    }

    @Override // p.b
    public Object j(Object obj) {
        Object objJ = super.j(obj);
        this.f16550i.remove(obj);
        return objJ;
    }

    public Map.Entry l(Object obj) {
        if (contains(obj)) {
            return ((b.c) this.f16550i.get(obj)).f16558h;
        }
        return null;
    }
}
