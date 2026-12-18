package p;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class a extends b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final HashMap f16534i = new HashMap();

    public boolean contains(Object obj) {
        return this.f16534i.containsKey(obj);
    }

    @Override // p.b
    protected b.c e(Object obj) {
        return (b.c) this.f16534i.get(obj);
    }

    @Override // p.b
    public Object i(Object obj, Object obj2) {
        b.c cVarE = e(obj);
        if (cVarE != null) {
            return cVarE.f16540c;
        }
        this.f16534i.put(obj, h(obj, obj2));
        return null;
    }

    @Override // p.b
    public Object j(Object obj) {
        Object objJ = super.j(obj);
        this.f16534i.remove(obj);
        return objJ;
    }

    public Map.Entry l(Object obj) {
        if (contains(obj)) {
            return ((b.c) this.f16534i.get(obj)).f16542h;
        }
        return null;
    }
}
