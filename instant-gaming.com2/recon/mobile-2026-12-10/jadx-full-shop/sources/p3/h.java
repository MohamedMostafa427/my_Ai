package p3;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f16595a = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f16596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f16597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f16598d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f16599a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f16600b;

        a(Object obj, int i10) {
            this.f16599a = obj;
            this.f16600b = i10;
        }
    }

    public h(long j10) {
        this.f16596b = j10;
        this.f16597c = j10;
    }

    private void f() {
        m(this.f16597c);
    }

    public void b() {
        m(0L);
    }

    public synchronized Object g(Object obj) {
        a aVar;
        aVar = (a) this.f16595a.get(obj);
        return aVar != null ? aVar.f16599a : null;
    }

    public synchronized long h() {
        return this.f16597c;
    }

    protected int i(Object obj) {
        return 1;
    }

    public synchronized Object k(Object obj, Object obj2) {
        int i10 = i(obj2);
        long j10 = i10;
        if (j10 >= this.f16597c) {
            j(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.f16598d += j10;
        }
        a aVar = (a) this.f16595a.put(obj, obj2 == null ? null : new a(obj2, i10));
        if (aVar != null) {
            this.f16598d -= (long) aVar.f16600b;
            if (!aVar.f16599a.equals(obj2)) {
                j(obj, aVar.f16599a);
            }
        }
        f();
        return aVar != null ? aVar.f16599a : null;
    }

    public synchronized Object l(Object obj) {
        a aVar = (a) this.f16595a.remove(obj);
        if (aVar == null) {
            return null;
        }
        this.f16598d -= (long) aVar.f16600b;
        return aVar.f16599a;
    }

    protected synchronized void m(long j10) {
        while (this.f16598d > j10) {
            Iterator it = this.f16595a.entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            a aVar = (a) entry.getValue();
            this.f16598d -= (long) aVar.f16600b;
            Object key = entry.getKey();
            it.remove();
            j(key, aVar.f16599a);
        }
    }

    protected void j(Object obj, Object obj2) {
    }
}
