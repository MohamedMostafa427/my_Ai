package ca;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import org.greenrobot.eventbus.EventBusException;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static volatile c f6506s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final d f6507t = new d();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Map f6508u = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f6509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f6510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f6511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ThreadLocal f6512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g f6513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k f6514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ca.b f6515g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ca.a f6516h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final o f6517i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ExecutorService f6518j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f6519k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f6520l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f6521m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f6522n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f6523o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f6524p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f6525q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final f f6526r;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0100c initialValue() {
            return new C0100c();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6528a;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            f6528a = iArr;
            try {
                iArr[ThreadMode.POSTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6528a[ThreadMode.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6528a[ThreadMode.MAIN_ORDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6528a[ThreadMode.BACKGROUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6528a[ThreadMode.ASYNC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: ca.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class C0100c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List f6529a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f6530b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f6531c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        p f6532d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f6533e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f6534f;

        C0100c() {
        }
    }

    public c() {
        this(f6507t);
    }

    static void a(List list, Class[] clsArr) {
        for (Class cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                a(list, cls.getInterfaces());
            }
        }
    }

    private void b(p pVar, Object obj) {
        if (obj != null) {
            p(pVar, obj, j());
        }
    }

    public static c c() {
        c cVar;
        c cVar2 = f6506s;
        if (cVar2 != null) {
            return cVar2;
        }
        synchronized (c.class) {
            try {
                cVar = f6506s;
                if (cVar == null) {
                    cVar = new c();
                    f6506s = cVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    private void g(p pVar, Object obj, Throwable th) {
        if (!(obj instanceof m)) {
            if (this.f6519k) {
                throw new EventBusException("Invoking subscriber failed", th);
            }
            if (this.f6520l) {
                this.f6526r.b(Level.SEVERE, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + pVar.f6582a.getClass(), th);
            }
            if (this.f6522n) {
                l(new m(this, th, obj, pVar.f6582a));
                return;
            }
            return;
        }
        if (this.f6520l) {
            f fVar = this.f6526r;
            Level level = Level.SEVERE;
            fVar.b(level, "SubscriberExceptionEvent subscriber " + pVar.f6582a.getClass() + " threw an exception", th);
            m mVar = (m) obj;
            this.f6526r.b(level, "Initial event " + mVar.f6562c + " caused exception in " + mVar.f6563d, mVar.f6561b);
        }
    }

    private boolean j() {
        g gVar = this.f6513e;
        return gVar == null || gVar.a();
    }

    private static List k(Class cls) {
        List arrayList;
        Map map = f6508u;
        synchronized (map) {
            try {
                arrayList = (List) map.get(cls);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    for (Class superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                        arrayList.add(superclass);
                        a(arrayList, superclass.getInterfaces());
                    }
                    f6508u.put(cls, arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    private void m(Object obj, C0100c c0100c) {
        boolean zN;
        Class<?> cls = obj.getClass();
        if (this.f6524p) {
            List listK = k(cls);
            int size = listK.size();
            zN = false;
            for (int i10 = 0; i10 < size; i10++) {
                zN |= n(obj, c0100c, (Class) listK.get(i10));
            }
        } else {
            zN = n(obj, c0100c, cls);
        }
        if (zN) {
            return;
        }
        if (this.f6521m) {
            this.f6526r.a(Level.FINE, "No subscribers registered for event " + cls);
        }
        if (!this.f6523o || cls == h.class || cls == m.class) {
            return;
        }
        l(new h(this, obj));
    }

    private boolean n(Object obj, C0100c c0100c, Class cls) {
        CopyOnWriteArrayList<p> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = (CopyOnWriteArrayList) this.f6509a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        for (p pVar : copyOnWriteArrayList) {
            c0100c.f6533e = obj;
            c0100c.f6532d = pVar;
            try {
                p(pVar, obj, c0100c.f6531c);
                boolean z10 = c0100c.f6534f;
                c0100c.f6533e = null;
                c0100c.f6532d = null;
                c0100c.f6534f = false;
                if (z10) {
                    return true;
                }
            } catch (Throwable th) {
                c0100c.f6533e = null;
                c0100c.f6532d = null;
                c0100c.f6534f = false;
                throw th;
            }
        }
        return true;
    }

    private void p(p pVar, Object obj, boolean z10) {
        int i10 = b.f6528a[pVar.f6583b.f6565b.ordinal()];
        if (i10 == 1) {
            i(pVar, obj);
            return;
        }
        if (i10 == 2) {
            if (z10) {
                i(pVar, obj);
                return;
            } else {
                this.f6514f.a(pVar, obj);
                return;
            }
        }
        if (i10 == 3) {
            k kVar = this.f6514f;
            if (kVar != null) {
                kVar.a(pVar, obj);
                return;
            } else {
                i(pVar, obj);
                return;
            }
        }
        if (i10 == 4) {
            if (z10) {
                this.f6515g.a(pVar, obj);
                return;
            } else {
                i(pVar, obj);
                return;
            }
        }
        if (i10 == 5) {
            this.f6516h.a(pVar, obj);
            return;
        }
        throw new IllegalStateException("Unknown thread mode: " + pVar.f6583b.f6565b);
    }

    private void s(Object obj, n nVar) {
        Class cls = nVar.f6566c;
        p pVar = new p(obj, nVar);
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.f6509a.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            this.f6509a.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(pVar)) {
            throw new EventBusException("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i10 = 0; i10 <= size; i10++) {
            if (i10 == size || nVar.f6567d > ((p) copyOnWriteArrayList.get(i10)).f6583b.f6567d) {
                copyOnWriteArrayList.add(i10, pVar);
                break;
            }
        }
        List arrayList = (List) this.f6510b.get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f6510b.put(obj, arrayList);
        }
        arrayList.add(cls);
        if (nVar.f6568e) {
            if (!this.f6524p) {
                b(pVar, this.f6511c.get(cls));
                return;
            }
            for (Map.Entry entry : this.f6511c.entrySet()) {
                if (cls.isAssignableFrom((Class) entry.getKey())) {
                    b(pVar, entry.getValue());
                }
            }
        }
    }

    private void u(Object obj, Class cls) {
        List list = (List) this.f6509a.get(cls);
        if (list != null) {
            int size = list.size();
            int i10 = 0;
            while (i10 < size) {
                p pVar = (p) list.get(i10);
                if (pVar.f6582a == obj) {
                    pVar.f6584c = false;
                    list.remove(i10);
                    i10--;
                    size--;
                }
                i10++;
            }
        }
    }

    ExecutorService d() {
        return this.f6518j;
    }

    public f e() {
        return this.f6526r;
    }

    public Object f(Class cls) {
        Object objCast;
        synchronized (this.f6511c) {
            objCast = cls.cast(this.f6511c.get(cls));
        }
        return objCast;
    }

    void h(i iVar) {
        Object obj = iVar.f6555a;
        p pVar = iVar.f6556b;
        i.b(iVar);
        if (pVar.f6584c) {
            i(pVar, obj);
        }
    }

    void i(p pVar, Object obj) {
        try {
            pVar.f6583b.f6564a.invoke(pVar.f6582a, obj);
        } catch (IllegalAccessException e10) {
            throw new IllegalStateException("Unexpected exception", e10);
        } catch (InvocationTargetException e11) {
            g(pVar, obj, e11.getCause());
        }
    }

    public void l(Object obj) {
        C0100c c0100c = (C0100c) this.f6512d.get();
        List list = c0100c.f6529a;
        list.add(obj);
        if (c0100c.f6530b) {
            return;
        }
        c0100c.f6531c = j();
        c0100c.f6530b = true;
        if (c0100c.f6534f) {
            throw new EventBusException("Internal error. Abort state was not reset");
        }
        while (!list.isEmpty()) {
            try {
                m(list.remove(0), c0100c);
            } catch (Throwable th) {
                c0100c.f6530b = false;
                c0100c.f6531c = false;
                throw th;
            }
        }
        c0100c.f6530b = false;
        c0100c.f6531c = false;
    }

    public void o(Object obj) {
        synchronized (this.f6511c) {
            this.f6511c.put(obj.getClass(), obj);
        }
        l(obj);
    }

    public void q(Object obj) {
        if (da.b.c() && !da.b.a()) {
            throw new RuntimeException("It looks like you are using EventBus on Android, make sure to add the \"eventbus\" Android library to your dependencies.");
        }
        List listA = this.f6517i.a(obj.getClass());
        synchronized (this) {
            try {
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    s(obj, (n) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean r(Object obj) {
        synchronized (this.f6511c) {
            try {
                Class<?> cls = obj.getClass();
                if (!obj.equals(this.f6511c.get(cls))) {
                    return false;
                }
                this.f6511c.remove(cls);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void t(Object obj) {
        try {
            List list = (List) this.f6510b.get(obj);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    u(obj, (Class) it.next());
                }
                this.f6510b.remove(obj);
            } else {
                this.f6526r.a(Level.WARNING, "Subscriber to unregister was not registered before: " + obj.getClass());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public String toString() {
        return "EventBus[indexCount=" + this.f6525q + ", eventInheritance=" + this.f6524p + "]";
    }

    c(d dVar) {
        this.f6512d = new a();
        this.f6526r = dVar.a();
        this.f6509a = new HashMap();
        this.f6510b = new HashMap();
        this.f6511c = new ConcurrentHashMap();
        g gVarB = dVar.b();
        this.f6513e = gVarB;
        this.f6514f = gVarB != null ? gVarB.b(this) : null;
        this.f6515g = new ca.b(this);
        this.f6516h = new ca.a(this);
        List list = dVar.f6545j;
        this.f6525q = list != null ? list.size() : 0;
        this.f6517i = new o(dVar.f6545j, dVar.f6543h, dVar.f6542g);
        this.f6520l = dVar.f6536a;
        this.f6521m = dVar.f6537b;
        this.f6522n = dVar.f6538c;
        this.f6523o = dVar.f6539d;
        this.f6519k = dVar.f6540e;
        this.f6524p = dVar.f6541f;
        this.f6518j = dVar.f6544i;
    }
}
