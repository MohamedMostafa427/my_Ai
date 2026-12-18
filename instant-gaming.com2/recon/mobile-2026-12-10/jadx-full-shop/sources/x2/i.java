package x2;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements x2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f18148a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f18149b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f18150c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f18151d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f18152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f18153f;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f18154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f18155b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Class f18156c;

        a(b bVar) {
            this.f18154a = bVar;
        }

        @Override // x2.l
        public void a() {
            this.f18154a.c(this);
        }

        void b(int i10, Class cls) {
            this.f18155b = i10;
            this.f18156c = cls;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f18155b == aVar.f18155b && this.f18156c == aVar.f18156c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i10 = this.f18155b * 31;
            Class cls = this.f18156c;
            return i10 + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.f18155b + "array=" + this.f18156c + '}';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class b extends c {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // x2.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this);
        }

        a e(int i10, Class cls) {
            a aVar = (a) b();
            aVar.b(i10, cls);
            return aVar;
        }
    }

    public i(int i10) {
        this.f18152e = i10;
    }

    private void e(int i10, Class cls) {
        NavigableMap navigableMapL = l(cls);
        Integer num = (Integer) navigableMapL.get(Integer.valueOf(i10));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapL.remove(Integer.valueOf(i10));
                return;
            } else {
                navigableMapL.put(Integer.valueOf(i10), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i10 + ", this: " + this);
    }

    private void f() {
        g(this.f18152e);
    }

    private void g(int i10) {
        while (this.f18153f > i10) {
            Object objF = this.f18148a.f();
            p3.k.e(objF);
            x2.a aVarH = h(objF);
            this.f18153f -= aVarH.c(objF) * aVarH.b();
            e(aVarH.c(objF), objF.getClass());
            if (Log.isLoggable(aVarH.a(), 2)) {
                aVarH.a();
                aVarH.c(objF);
            }
        }
    }

    private x2.a h(Object obj) {
        return i(obj.getClass());
    }

    private x2.a i(Class cls) {
        x2.a fVar;
        x2.a aVar = (x2.a) this.f18151d.get(cls);
        if (aVar != null) {
            return aVar;
        }
        if (cls.equals(int[].class)) {
            fVar = new h();
        } else {
            if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            }
            fVar = new f();
        }
        this.f18151d.put(cls, fVar);
        return fVar;
    }

    private Object j(a aVar) {
        return this.f18148a.a(aVar);
    }

    private Object k(a aVar, Class cls) {
        x2.a aVarI = i(cls);
        Object objJ = j(aVar);
        if (objJ != null) {
            this.f18153f -= aVarI.c(objJ) * aVarI.b();
            e(aVarI.c(objJ), cls);
        }
        if (objJ != null) {
            return objJ;
        }
        if (Log.isLoggable(aVarI.a(), 2)) {
            aVarI.a();
            int i10 = aVar.f18155b;
        }
        return aVarI.newArray(aVar.f18155b);
    }

    private NavigableMap l(Class cls) {
        NavigableMap navigableMap = (NavigableMap) this.f18150c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f18150c.put(cls, treeMap);
        return treeMap;
    }

    private boolean m() {
        int i10 = this.f18153f;
        return i10 == 0 || this.f18152e / i10 >= 2;
    }

    private boolean n(int i10) {
        return i10 <= this.f18152e / 2;
    }

    private boolean o(int i10, Integer num) {
        if (num != null) {
            return m() || num.intValue() <= i10 * 8;
        }
        return false;
    }

    @Override // x2.b
    public synchronized void a(int i10) {
        try {
            if (i10 >= 40) {
                b();
            } else if (i10 >= 20 || i10 == 15) {
                g(this.f18152e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // x2.b
    public synchronized void b() {
        g(0);
    }

    @Override // x2.b
    public synchronized Object c(int i10, Class cls) {
        return k(this.f18149b.e(i10, cls), cls);
    }

    @Override // x2.b
    public synchronized Object d(int i10, Class cls) {
        Integer num;
        try {
            num = (Integer) l(cls).ceilingKey(Integer.valueOf(i10));
        } catch (Throwable th) {
            throw th;
        }
        return k(o(i10, num) ? this.f18149b.e(num.intValue(), cls) : this.f18149b.e(i10, cls), cls);
    }

    @Override // x2.b
    public synchronized void put(Object obj) {
        Class<?> cls = obj.getClass();
        x2.a aVarI = i(cls);
        int iC = aVarI.c(obj);
        int iB = aVarI.b() * iC;
        if (n(iB)) {
            a aVarE = this.f18149b.e(iC, cls);
            this.f18148a.d(aVarE, obj);
            NavigableMap navigableMapL = l(cls);
            Integer num = (Integer) navigableMapL.get(Integer.valueOf(aVarE.f18155b));
            Integer numValueOf = Integer.valueOf(aVarE.f18155b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapL.put(numValueOf, Integer.valueOf(iIntValue));
            this.f18153f += iB;
            f();
        }
    }
}
