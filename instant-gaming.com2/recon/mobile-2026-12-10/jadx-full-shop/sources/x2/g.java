package x2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f18142a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f18143b = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f18144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f18145b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        a f18146c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        a f18147d;

        a() {
            this(null);
        }

        public void a(Object obj) {
            if (this.f18145b == null) {
                this.f18145b = new ArrayList();
            }
            this.f18145b.add(obj);
        }

        public Object b() {
            int iC = c();
            if (iC > 0) {
                return this.f18145b.remove(iC - 1);
            }
            return null;
        }

        public int c() {
            List list = this.f18145b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        a(Object obj) {
            this.f18147d = this;
            this.f18146c = this;
            this.f18144a = obj;
        }
    }

    g() {
    }

    private void b(a aVar) {
        e(aVar);
        a aVar2 = this.f18142a;
        aVar.f18147d = aVar2;
        aVar.f18146c = aVar2.f18146c;
        g(aVar);
    }

    private void c(a aVar) {
        e(aVar);
        a aVar2 = this.f18142a;
        aVar.f18147d = aVar2.f18147d;
        aVar.f18146c = aVar2;
        g(aVar);
    }

    private static void e(a aVar) {
        a aVar2 = aVar.f18147d;
        aVar2.f18146c = aVar.f18146c;
        aVar.f18146c.f18147d = aVar2;
    }

    private static void g(a aVar) {
        aVar.f18146c.f18147d = aVar;
        aVar.f18147d.f18146c = aVar;
    }

    public Object a(l lVar) {
        a aVar = (a) this.f18143b.get(lVar);
        if (aVar == null) {
            aVar = new a(lVar);
            this.f18143b.put(lVar, aVar);
        } else {
            lVar.a();
        }
        b(aVar);
        return aVar.b();
    }

    public void d(l lVar, Object obj) {
        a aVar = (a) this.f18143b.get(lVar);
        if (aVar == null) {
            aVar = new a(lVar);
            c(aVar);
            this.f18143b.put(lVar, aVar);
        } else {
            lVar.a();
        }
        aVar.a(obj);
    }

    public Object f() {
        for (a aVar = this.f18142a.f18147d; !aVar.equals(this.f18142a); aVar = aVar.f18147d) {
            Object objB = aVar.b();
            if (objB != null) {
                return objB;
            }
            e(aVar);
            this.f18143b.remove(aVar.f18144a);
            ((l) aVar.f18144a).a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        a aVar = this.f18142a.f18146c;
        boolean z10 = false;
        while (!aVar.equals(this.f18142a)) {
            sb.append('{');
            sb.append(aVar.f18144a);
            sb.append(':');
            sb.append(aVar.c());
            sb.append("}, ");
            aVar = aVar.f18146c;
            z10 = true;
        }
        if (z10) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }
}
