package p3;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f16579a = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f16580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f16581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f16582d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f16583a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f16584b;

        a(Object obj, int i10) {
            this.f16583a = obj;
            this.f16584b = i10;
        }
    }

    public h(long j10) {
        this.f16580b = j10;
        this.f16581c = j10;
    }

    private void f() {
        m(this.f16581c);
    }

    public void b() {
        m(0L);
    }

    public synchronized Object g(Object obj) {
        a aVar;
        aVar = (a) this.f16579a.get(obj);
        return aVar != null ? aVar.f16583a : null;
    }

    public synchronized long h() {
        return this.f16581c;
    }

    protected int i(Object obj) {
        return 1;
    }

    public synchronized Object k(Object obj, Object obj2) {
        int i10 = i(obj2);
        long j10 = i10;
        if (j10 >= this.f16581c) {
            j(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.f16582d += j10;
        }
        a aVar = (a) this.f16579a.put(obj, obj2 == null ? null : new a(obj2, i10));
        if (aVar != null) {
            this.f16582d -= (long) aVar.f16584b;
            if (!aVar.f16583a.equals(obj2)) {
                j(obj, aVar.f16583a);
            }
        }
        f();
        return aVar != null ? aVar.f16583a : null;
    }

    public synchronized Object l(Object obj) {
        a aVar = (a) this.f16579a.remove(obj);
        if (aVar == null) {
            return null;
        }
        this.f16582d -= (long) aVar.f16584b;
        return aVar.f16583a;
    }

    protected synchronized void m(long j10) {
        while (this.f16582d > j10) {
            Iterator it = this.f16579a.entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            a aVar = (a) entry.getValue();
            this.f16582d -= (long) aVar.f16584b;
            Object key = entry.getKey();
            it.remove();
            j(key, aVar.f16583a);
        }
    }

    protected void j(Object obj, Object obj2) {
    }
}
