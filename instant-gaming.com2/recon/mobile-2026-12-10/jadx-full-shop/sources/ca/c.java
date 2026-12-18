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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static volatile c f6519s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final d f6520t = new d();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Map f6521u = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f6522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f6523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f6524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ThreadLocal f6525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g f6526e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k f6527f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ca.b f6528g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ca.a f6529h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final o f6530i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ExecutorService f6531j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f6532k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f6533l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f6534m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f6535n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f6536o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f6537p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f6538q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final f f6539r;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6541a;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            f6541a = iArr;
            try {
                iArr[ThreadMode.POSTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6541a[ThreadMode.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6541a[ThreadMode.MAIN_ORDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6541a[ThreadMode.BACKGROUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6541a[ThreadMode.ASYNC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: ca.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class C0100c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List f6542a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f6543b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f6544c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        p f6545d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f6546e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f6547f;

        C0100c() {
        }
    }

    public c() {
        this(f6520t);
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
        c cVar2 = f6519s;
        if (cVar2 != null) {
            return cVar2;
        }
        synchronized (c.class) {
            try {
                cVar = f6519s;
                if (cVar == null) {
                    cVar = new c();
                    f6519s = cVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    private void g(p pVar, Object obj, Throwable th) {
        if (!(obj instanceof m)) {
            if (this.f6532k) {
                throw new EventBusException("Invoking subscriber failed", th);
            }
            if (this.f6533l) {
                this.f6539r.b(Level.SEVERE, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + pVar.f6595a.getClass(), th);
            }
            if (this.f6535n) {
                l(new m(this, th, obj, pVar.f6595a));
                return;
            }
            return;
        }
        if (this.f6533l) {
            f fVar = this.f6539r;
            Level level = Level.SEVERE;
            fVar.b(level, "SubscriberExceptionEvent subscriber " + pVar.f6595a.getClass() + " threw an exception", th);
            m mVar = (m) obj;
            this.f6539r.b(level, "Initial event " + mVar.f6575c + " caused exception in " + mVar.f6576d, mVar.f6574b);
        }
    }

    private boolean j() {
        g gVar = this.f6526e;
        return gVar == null || gVar.a();
    }

    private static List k(Class cls) {
        List arrayList;
        Map map = f6521u;
        synchronized (map) {
            try {
                arrayList = (List) map.get(cls);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    for (Class superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                        arrayList.add(superclass);
                        a(arrayList, superclass.getInterfaces());
                    }
                    f6521u.put(cls, arrayList);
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
        if (this.f6537p) {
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
        if (this.f6534m) {
            this.f6539r.a(Level.FINE, "No subscribers registered for event " + cls);
        }
        if (!this.f6536o || cls == h.class || cls == m.class) {
            return;
        }
        l(new h(this, obj));
    }

    private boolean n(Object obj, C0100c c0100c, Class cls) {
        CopyOnWriteArrayList<p> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = (CopyOnWriteArrayList) this.f6522a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        for (p pVar : copyOnWriteArrayList) {
            c0100c.f6546e = obj;
            c0100c.f6545d = pVar;
            try {
                p(pVar, obj, c0100c.f6544c);
                boolean z10 = c0100c.f6547f;
                c0100c.f6546e = null;
                c0100c.f6545d = null;
                c0100c.f6547f = false;
                if (z10) {
                    return true;
                }
            } catch (Throwable th) {
                c0100c.f6546e = null;
                c0100c.f6545d = null;
                c0100c.f6547f = false;
                throw th;
            }
        }
        return true;
    }

    private void p(p pVar, Object obj, boolean z10) {
        int i10 = b.f6541a[pVar.f6596b.f6578b.ordinal()];
        if (i10 == 1) {
            i(pVar, obj);
            return;
        }
        if (i10 == 2) {
            if (z10) {
                i(pVar, obj);
                return;
            } else {
                this.f6527f.a(pVar, obj);
                return;
            }
        }
        if (i10 == 3) {
            k kVar = this.f6527f;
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
                this.f6528g.a(pVar, obj);
                return;
            } else {
                i(pVar, obj);
                return;
            }
        }
        if (i10 == 5) {
            this.f6529h.a(pVar, obj);
            return;
        }
        throw new IllegalStateException("Unknown thread mode: " + pVar.f6596b.f6578b);
    }

    private void s(Object obj, n nVar) {
        Class cls = nVar.f6579c;
        p pVar = new p(obj, nVar);
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.f6522a.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            this.f6522a.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(pVar)) {
            throw new EventBusException("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i10 = 0; i10 <= size; i10++) {
            if (i10 == size || nVar.f6580d > ((p) copyOnWriteArrayList.get(i10)).f6596b.f6580d) {
                copyOnWriteArrayList.add(i10, pVar);
                break;
            }
        }
        List arrayList = (List) this.f6523b.get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f6523b.put(obj, arrayList);
        }
        arrayList.add(cls);
        if (nVar.f6581e) {
            if (!this.f6537p) {
                b(pVar, this.f6524c.get(cls));
                return;
            }
            for (Map.Entry entry : this.f6524c.entrySet()) {
                if (cls.isAssignableFrom((Class) entry.getKey())) {
                    b(pVar, entry.getValue());
                }
            }
        }
    }

    private void u(Object obj, Class cls) {
        List list = (List) this.f6522a.get(cls);
        if (list != null) {
            int size = list.size();
            int i10 = 0;
            while (i10 < size) {
                p pVar = (p) list.get(i10);
                if (pVar.f6595a == obj) {
                    pVar.f6597c = false;
                    list.remove(i10);
                    i10--;
                    size--;
                }
                i10++;
            }
        }
    }

    ExecutorService d() {
        return this.f6531j;
    }

    public f e() {
        return this.f6539r;
    }

    public Object f(Class cls) {
        Object objCast;
        synchronized (this.f6524c) {
            objCast = cls.cast(this.f6524c.get(cls));
        }
        return objCast;
    }

    void h(i iVar) {
        Object obj = iVar.f6568a;
        p pVar = iVar.f6569b;
        i.b(iVar);
        if (pVar.f6597c) {
            i(pVar, obj);
        }
    }

    void i(p pVar, Object obj) {
        try {
            pVar.f6596b.f6577a.invoke(pVar.f6595a, obj);
        } catch (IllegalAccessException e10) {
            throw new IllegalStateException("Unexpected exception", e10);
        } catch (InvocationTargetException e11) {
            g(pVar, obj, e11.getCause());
        }
    }

    public void l(Object obj) {
        C0100c c0100c = (C0100c) this.f6525d.get();
        List list = c0100c.f6542a;
        list.add(obj);
        if (c0100c.f6543b) {
            return;
        }
        c0100c.f6544c = j();
        c0100c.f6543b = true;
        if (c0100c.f6547f) {
            throw new EventBusException("Internal error. Abort state was not reset");
        }
        while (!list.isEmpty()) {
            try {
                m(list.remove(0), c0100c);
            } catch (Throwable th) {
                c0100c.f6543b = false;
                c0100c.f6544c = false;
                throw th;
            }
        }
        c0100c.f6543b = false;
        c0100c.f6544c = false;
    }

    public void o(Object obj) {
        synchronized (this.f6524c) {
            this.f6524c.put(obj.getClass(), obj);
        }
        l(obj);
    }

    public void q(Object obj) {
        if (da.b.c() && !da.b.a()) {
            throw new RuntimeException("It looks like you are using EventBus on Android, make sure to add the \"eventbus\" Android library to your dependencies.");
        }
        List listA = this.f6530i.a(obj.getClass());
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
        synchronized (this.f6524c) {
            try {
                Class<?> cls = obj.getClass();
                if (!obj.equals(this.f6524c.get(cls))) {
                    return false;
                }
                this.f6524c.remove(cls);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void t(Object obj) {
        try {
            List list = (List) this.f6523b.get(obj);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    u(obj, (Class) it.next());
                }
                this.f6523b.remove(obj);
            } else {
                this.f6539r.a(Level.WARNING, "Subscriber to unregister was not registered before: " + obj.getClass());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public String toString() {
        return "EventBus[indexCount=" + this.f6538q + ", eventInheritance=" + this.f6537p + "]";
    }

    c(d dVar) {
        this.f6525d = new a();
        this.f6539r = dVar.a();
        this.f6522a = new HashMap();
        this.f6523b = new HashMap();
        this.f6524c = new ConcurrentHashMap();
        g gVarB = dVar.b();
        this.f6526e = gVarB;
        this.f6527f = gVarB != null ? gVarB.b(this) : null;
        this.f6528g = new ca.b(this);
        this.f6529h = new ca.a(this);
        List list = dVar.f6558j;
        this.f6538q = list != null ? list.size() : 0;
        this.f6530i = new o(dVar.f6558j, dVar.f6556h, dVar.f6555g);
        this.f6533l = dVar.f6549a;
        this.f6534m = dVar.f6550b;
        this.f6535n = dVar.f6551c;
        this.f6536o = dVar.f6552d;
        this.f6532k = dVar.f6553e;
        this.f6537p = dVar.f6554f;
        this.f6531j = dVar.f6557i;
    }
}
