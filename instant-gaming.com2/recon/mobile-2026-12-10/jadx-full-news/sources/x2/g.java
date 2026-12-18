package x2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f18126a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f18127b = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f18128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f18129b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        a f18130c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        a f18131d;

        a() {
            this(null);
        }

        public void a(Object obj) {
            if (this.f18129b == null) {
                this.f18129b = new ArrayList();
            }
            this.f18129b.add(obj);
        }

        public Object b() {
            int iC = c();
            if (iC > 0) {
                return this.f18129b.remove(iC - 1);
            }
            return null;
        }

        public int c() {
            List list = this.f18129b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        a(Object obj) {
            this.f18131d = this;
            this.f18130c = this;
            this.f18128a = obj;
        }
    }

    g() {
    }

    private void b(a aVar) {
        e(aVar);
        a aVar2 = this.f18126a;
        aVar.f18131d = aVar2;
        aVar.f18130c = aVar2.f18130c;
        g(aVar);
    }

    private void c(a aVar) {
        e(aVar);
        a aVar2 = this.f18126a;
        aVar.f18131d = aVar2.f18131d;
        aVar.f18130c = aVar2;
        g(aVar);
    }

    private static void e(a aVar) {
        a aVar2 = aVar.f18131d;
        aVar2.f18130c = aVar.f18130c;
        aVar.f18130c.f18131d = aVar2;
    }

    private static void g(a aVar) {
        aVar.f18130c.f18131d = aVar;
        aVar.f18131d.f18130c = aVar;
    }

    public Object a(l lVar) {
        a aVar = (a) this.f18127b.get(lVar);
        if (aVar == null) {
            aVar = new a(lVar);
            this.f18127b.put(lVar, aVar);
        } else {
            lVar.a();
        }
        b(aVar);
        return aVar.b();
    }

    public void d(l lVar, Object obj) {
        a aVar = (a) this.f18127b.get(lVar);
        if (aVar == null) {
            aVar = new a(lVar);
            c(aVar);
            this.f18127b.put(lVar, aVar);
        } else {
            lVar.a();
        }
        aVar.a(obj);
    }

    public Object f() {
        for (a aVar = this.f18126a.f18131d; !aVar.equals(this.f18126a); aVar = aVar.f18131d) {
            Object objB = aVar.b();
            if (objB != null) {
                return objB;
            }
            e(aVar);
            this.f18127b.remove(aVar.f18128a);
            ((l) aVar.f18128a).a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        a aVar = this.f18126a.f18130c;
        boolean z10 = false;
        while (!aVar.equals(this.f18126a)) {
            sb.append('{');
            sb.append(aVar.f18128a);
            sb.append(':');
            sb.append(aVar.c());
            sb.append("}, ");
            aVar = aVar.f18130c;
            z10 = true;
        }
        if (z10) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }
}
