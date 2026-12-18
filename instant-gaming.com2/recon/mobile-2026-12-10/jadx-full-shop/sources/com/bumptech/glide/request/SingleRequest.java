package com.bumptech.glide.request;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.h;
import e3.i;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import l3.d;
import l3.f;
import p3.g;
import p3.l;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class SingleRequest implements l3.b, m3.c, f {
    private static final boolean E = Log.isLoggable("GlideRequest", 2);
    private int A;
    private int B;
    private boolean C;
    private RuntimeException D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q3.c f7077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f7078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f7079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RequestCoordinator f7080f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f7081g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.bumptech.glide.d f7082h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f7083i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Class f7084j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final a f7085k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f7086l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f7087m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Priority f7088n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final m3.d f7089o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List f7090p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final n3.c f7091q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Executor f7092r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private w2.c f7093s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private h.d f7094t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f7095u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile h f7096v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Status f7097w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Drawable f7098x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Drawable f7099y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Drawable f7100z;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private enum Status {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    private SingleRequest(Context context, com.bumptech.glide.d dVar, Object obj, Object obj2, Class cls, a aVar, int i10, int i11, Priority priority, m3.d dVar2, d dVar3, List list, RequestCoordinator requestCoordinator, h hVar, n3.c cVar, Executor executor) {
        this.f7076b = E ? String.valueOf(super.hashCode()) : null;
        this.f7077c = q3.c.a();
        this.f7078d = obj;
        this.f7081g = context;
        this.f7082h = dVar;
        this.f7083i = obj2;
        this.f7084j = cls;
        this.f7085k = aVar;
        this.f7086l = i10;
        this.f7087m = i11;
        this.f7088n = priority;
        this.f7089o = dVar2;
        this.f7079e = dVar3;
        this.f7090p = list;
        this.f7080f = requestCoordinator;
        this.f7096v = hVar;
        this.f7091q = cVar;
        this.f7092r = executor;
        this.f7097w = Status.PENDING;
        if (this.D == null && dVar.f().a(com.bumptech.glide.c.C0102c.class)) {
            this.D = new RuntimeException("Glide request origin trace");
        }
    }

    private void A(w2.c cVar, Object obj, DataSource dataSource, boolean z10) {
        boolean zF;
        boolean zS = s();
        this.f7097w = Status.COMPLETE;
        this.f7093s = cVar;
        if (this.f7082h.g() <= 3) {
            obj.getClass();
            Objects.toString(dataSource);
            Objects.toString(this.f7083i);
            g.a(this.f7095u);
        }
        x();
        boolean z11 = true;
        this.C = true;
        try {
            List list = this.f7090p;
            if (list != null) {
                Iterator it = list.iterator();
                zF = false;
                while (it.hasNext()) {
                    Object obj2 = obj;
                    DataSource dataSource2 = dataSource;
                    zF |= ((d) it.next()).f(obj2, this.f7083i, this.f7089o, dataSource2, zS);
                    obj = obj2;
                    dataSource = dataSource2;
                }
            } else {
                zF = false;
            }
            Object obj3 = obj;
            DataSource dataSource3 = dataSource;
            d dVar = this.f7079e;
            if (dVar == null || !dVar.f(obj3, this.f7083i, this.f7089o, dataSource3, zS)) {
                z11 = false;
            }
            if (!(z11 | zF)) {
                this.f7089o.g(obj3, this.f7091q.a(dataSource3, zS));
            }
            this.C = false;
            q3.b.f("GlideRequest", this.f7075a);
        } catch (Throwable th) {
            this.C = false;
            throw th;
        }
    }

    private void B() {
        if (l()) {
            Drawable drawableQ = this.f7083i == null ? q() : null;
            if (drawableQ == null) {
                drawableQ = p();
            }
            if (drawableQ == null) {
                drawableQ = r();
            }
            this.f7089o.d(drawableQ);
        }
    }

    private void f() {
        if (this.C) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    private boolean i() {
        RequestCoordinator requestCoordinator = this.f7080f;
        return requestCoordinator == null || requestCoordinator.f(this);
    }

    private boolean l() {
        RequestCoordinator requestCoordinator = this.f7080f;
        return requestCoordinator == null || requestCoordinator.d(this);
    }

    private boolean m() {
        RequestCoordinator requestCoordinator = this.f7080f;
        return requestCoordinator == null || requestCoordinator.e(this);
    }

    private void n() {
        f();
        this.f7077c.c();
        this.f7089o.a(this);
        h.d dVar = this.f7094t;
        if (dVar != null) {
            dVar.a();
            this.f7094t = null;
        }
    }

    private void o(Object obj) {
        List<d> list = this.f7090p;
        if (list == null) {
            return;
        }
        for (d dVar : list) {
        }
    }

    private Drawable p() {
        if (this.f7098x == null) {
            Drawable drawableK = this.f7085k.k();
            this.f7098x = drawableK;
            if (drawableK == null && this.f7085k.j() > 0) {
                this.f7098x = t(this.f7085k.j());
            }
        }
        return this.f7098x;
    }

    private Drawable q() {
        if (this.f7100z == null) {
            Drawable drawableL = this.f7085k.l();
            this.f7100z = drawableL;
            if (drawableL == null && this.f7085k.m() > 0) {
                this.f7100z = t(this.f7085k.m());
            }
        }
        return this.f7100z;
    }

    private Drawable r() {
        if (this.f7099y == null) {
            Drawable drawableR = this.f7085k.r();
            this.f7099y = drawableR;
            if (drawableR == null && this.f7085k.s() > 0) {
                this.f7099y = t(this.f7085k.s());
            }
        }
        return this.f7099y;
    }

    private boolean s() {
        RequestCoordinator requestCoordinator = this.f7080f;
        return requestCoordinator == null || !requestCoordinator.getRoot().b();
    }

    private Drawable t(int i10) {
        return i.a(this.f7081g, i10, this.f7085k.x() != null ? this.f7085k.x() : this.f7081g.getTheme());
    }

    private static int v(int i10, float f10) {
        return i10 == Integer.MIN_VALUE ? i10 : Math.round(f10 * i10);
    }

    private void w() {
        RequestCoordinator requestCoordinator = this.f7080f;
        if (requestCoordinator != null) {
            requestCoordinator.i(this);
        }
    }

    private void x() {
        RequestCoordinator requestCoordinator = this.f7080f;
        if (requestCoordinator != null) {
            requestCoordinator.c(this);
        }
    }

    public static SingleRequest y(Context context, com.bumptech.glide.d dVar, Object obj, Object obj2, Class cls, a aVar, int i10, int i11, Priority priority, m3.d dVar2, d dVar3, List list, RequestCoordinator requestCoordinator, h hVar, n3.c cVar, Executor executor) {
        return new SingleRequest(context, dVar, obj, obj2, cls, aVar, i10, i11, priority, dVar2, dVar3, list, requestCoordinator, hVar, cVar, executor);
    }

    private void z(GlideException glideException, int i10) {
        boolean zB;
        this.f7077c.c();
        synchronized (this.f7078d) {
            try {
                glideException.k(this.D);
                int iG = this.f7082h.g();
                if (iG <= i10) {
                    Objects.toString(this.f7083i);
                    if (iG <= 4) {
                        glideException.g("Glide");
                    }
                }
                this.f7094t = null;
                this.f7097w = Status.FAILED;
                w();
                boolean z10 = true;
                this.C = true;
                try {
                    List list = this.f7090p;
                    if (list != null) {
                        Iterator it = list.iterator();
                        zB = false;
                        while (it.hasNext()) {
                            zB |= ((d) it.next()).b(glideException, this.f7083i, this.f7089o, s());
                        }
                    } else {
                        zB = false;
                    }
                    d dVar = this.f7079e;
                    if (dVar == null || !dVar.b(glideException, this.f7083i, this.f7089o, s())) {
                        z10 = false;
                    }
                    if (!(zB | z10)) {
                        B();
                    }
                    this.C = false;
                    q3.b.f("GlideRequest", this.f7075a);
                } catch (Throwable th) {
                    this.C = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // l3.f
    public void a(GlideException glideException) {
        z(glideException, 5);
    }

    @Override // l3.b
    public boolean b() {
        boolean z10;
        synchronized (this.f7078d) {
            z10 = this.f7097w == Status.COMPLETE;
        }
        return z10;
    }

    @Override // l3.f
    public void c(w2.c cVar, DataSource dataSource, boolean z10) {
        this.f7077c.c();
        w2.c cVar2 = null;
        try {
            synchronized (this.f7078d) {
                try {
                    this.f7094t = null;
                    if (cVar == null) {
                        a(new GlideException("Expected to receive a Resource<R> with an object of " + this.f7084j + " inside, but instead got null."));
                        return;
                    }
                    Object obj = cVar.get();
                    try {
                        if (obj == null || !this.f7084j.isAssignableFrom(obj.getClass())) {
                            this.f7093s = null;
                            StringBuilder sb = new StringBuilder();
                            sb.append("Expected to receive an object of ");
                            sb.append(this.f7084j);
                            sb.append(" but instead got ");
                            sb.append(obj != null ? obj.getClass() : "");
                            sb.append("{");
                            sb.append(obj);
                            sb.append("} inside Resource{");
                            sb.append(cVar);
                            sb.append("}.");
                            sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            a(new GlideException(sb.toString()));
                        } else if (m()) {
                            A(cVar, obj, dataSource, z10);
                            return;
                        } else {
                            this.f7093s = null;
                            this.f7097w = Status.COMPLETE;
                            q3.b.f("GlideRequest", this.f7075a);
                        }
                        this.f7096v.k(cVar);
                    } catch (Throwable th) {
                        cVar2 = cVar;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (cVar2 != null) {
                this.f7096v.k(cVar2);
            }
            throw th3;
        }
    }

    @Override // l3.b
    public void clear() {
        synchronized (this.f7078d) {
            try {
                f();
                this.f7077c.c();
                Status status = this.f7097w;
                Status status2 = Status.CLEARED;
                if (status == status2) {
                    return;
                }
                n();
                w2.c cVar = this.f7093s;
                if (cVar != null) {
                    this.f7093s = null;
                } else {
                    cVar = null;
                }
                if (i()) {
                    this.f7089o.i(r());
                }
                q3.b.f("GlideRequest", this.f7075a);
                this.f7097w = status2;
                if (cVar != null) {
                    this.f7096v.k(cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // m3.c
    public void d(int i10, int i11) throws Throwable {
        Object obj;
        SingleRequest singleRequest = this;
        singleRequest.f7077c.c();
        Object obj2 = singleRequest.f7078d;
        synchronized (obj2) {
            try {
                try {
                    boolean z10 = E;
                    if (z10) {
                        singleRequest.u("Got onSizeReady in " + g.a(singleRequest.f7095u));
                    }
                    if (singleRequest.f7097w == Status.WAITING_FOR_SIZE) {
                        Status status = Status.RUNNING;
                        singleRequest.f7097w = status;
                        float fW = singleRequest.f7085k.w();
                        singleRequest.A = v(i10, fW);
                        singleRequest.B = v(i11, fW);
                        if (z10) {
                            singleRequest.u("finished setup for calling load in " + g.a(singleRequest.f7095u));
                        }
                        try {
                            h hVar = singleRequest.f7096v;
                            com.bumptech.glide.d dVar = singleRequest.f7082h;
                            try {
                                Object obj3 = singleRequest.f7083i;
                                u2.b bVarV = singleRequest.f7085k.v();
                                try {
                                    int i12 = singleRequest.A;
                                    int i13 = singleRequest.B;
                                    Class clsU = singleRequest.f7085k.u();
                                    Class cls = singleRequest.f7084j;
                                    try {
                                        Priority priority = singleRequest.f7088n;
                                        w2.a aVarI = singleRequest.f7085k.i();
                                        Map mapY = singleRequest.f7085k.y();
                                        boolean zI = singleRequest.f7085k.I();
                                        boolean zF = singleRequest.f7085k.F();
                                        u2.d dVarO = singleRequest.f7085k.o();
                                        boolean zD = singleRequest.f7085k.D();
                                        boolean zA = singleRequest.f7085k.A();
                                        boolean z11 = singleRequest.f7085k.z();
                                        boolean zN = singleRequest.f7085k.n();
                                        Executor executor = singleRequest.f7092r;
                                        Object obj4 = obj2;
                                        try {
                                            singleRequest.f7094t = hVar.f(dVar, obj3, bVarV, i12, i13, clsU, cls, priority, aVarI, mapY, zI, zF, dVarO, zD, zA, z11, zN, singleRequest, executor);
                                            if (singleRequest.f7097w != status) {
                                                singleRequest.f7094t = null;
                                            }
                                            if (z10) {
                                                singleRequest.u("finished onSizeReady in " + g.a(singleRequest.f7095u));
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            obj = obj4;
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        obj = obj2;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    obj = obj2;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                obj = obj2;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            obj = obj2;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    obj = obj2;
                }
            } catch (Throwable th7) {
                th = th7;
                obj = singleRequest;
            }
        }
    }

    @Override // l3.f
    public Object e() {
        this.f7077c.c();
        return this.f7078d;
    }

    @Override // l3.b
    public boolean g() {
        boolean z10;
        synchronized (this.f7078d) {
            z10 = this.f7097w == Status.CLEARED;
        }
        return z10;
    }

    @Override // l3.b
    public void h() {
        synchronized (this.f7078d) {
            try {
                f();
                this.f7077c.c();
                this.f7095u = g.b();
                Object obj = this.f7083i;
                if (obj == null) {
                    if (l.u(this.f7086l, this.f7087m)) {
                        this.A = this.f7086l;
                        this.B = this.f7087m;
                    }
                    z(new GlideException("Received null model"), q() == null ? 5 : 3);
                    return;
                }
                Status status = this.f7097w;
                Status status2 = Status.RUNNING;
                if (status == status2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (status == Status.COMPLETE) {
                    c(this.f7093s, DataSource.MEMORY_CACHE, false);
                    return;
                }
                o(obj);
                this.f7075a = q3.b.b("GlideRequest");
                Status status3 = Status.WAITING_FOR_SIZE;
                this.f7097w = status3;
                if (l.u(this.f7086l, this.f7087m)) {
                    d(this.f7086l, this.f7087m);
                } else {
                    this.f7089o.c(this);
                }
                Status status4 = this.f7097w;
                if ((status4 == status2 || status4 == status3) && l()) {
                    this.f7089o.e(r());
                }
                if (E) {
                    u("finished run method in " + g.a(this.f7095u));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // l3.b
    public boolean isRunning() {
        boolean z10;
        synchronized (this.f7078d) {
            try {
                Status status = this.f7097w;
                z10 = status == Status.RUNNING || status == Status.WAITING_FOR_SIZE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // l3.b
    public boolean j() {
        boolean z10;
        synchronized (this.f7078d) {
            z10 = this.f7097w == Status.COMPLETE;
        }
        return z10;
    }

    @Override // l3.b
    public boolean k(l3.b bVar) {
        int i10;
        int i11;
        Object obj;
        Class cls;
        a aVar;
        Priority priority;
        int size;
        int i12;
        int i13;
        Object obj2;
        Class cls2;
        a aVar2;
        Priority priority2;
        int size2;
        if (!(bVar instanceof SingleRequest)) {
            return false;
        }
        synchronized (this.f7078d) {
            try {
                i10 = this.f7086l;
                i11 = this.f7087m;
                obj = this.f7083i;
                cls = this.f7084j;
                aVar = this.f7085k;
                priority = this.f7088n;
                List list = this.f7090p;
                size = list != null ? list.size() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        SingleRequest singleRequest = (SingleRequest) bVar;
        synchronized (singleRequest.f7078d) {
            try {
                i12 = singleRequest.f7086l;
                i13 = singleRequest.f7087m;
                obj2 = singleRequest.f7083i;
                cls2 = singleRequest.f7084j;
                aVar2 = singleRequest.f7085k;
                priority2 = singleRequest.f7088n;
                List list2 = singleRequest.f7090p;
                size2 = list2 != null ? list2.size() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i10 == i12 && i11 == i13 && l.d(obj, obj2) && cls.equals(cls2) && l.c(aVar, aVar2) && priority == priority2 && size == size2;
    }

    @Override // l3.b
    public void pause() {
        synchronized (this.f7078d) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        Object obj;
        Class cls;
        synchronized (this.f7078d) {
            obj = this.f7083i;
            cls = this.f7084j;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }

    private void u(String str) {
    }
}
