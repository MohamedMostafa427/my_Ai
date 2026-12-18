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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class SingleRequest implements l3.b, m3.c, f {
    private static final boolean E = Log.isLoggable("GlideRequest", 2);
    private int A;
    private int B;
    private boolean C;
    private RuntimeException D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q3.c f7064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f7065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f7066e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RequestCoordinator f7067f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f7068g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.bumptech.glide.d f7069h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f7070i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Class f7071j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final a f7072k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f7073l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f7074m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Priority f7075n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final m3.d f7076o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List f7077p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final n3.c f7078q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Executor f7079r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private w2.c f7080s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private h.d f7081t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f7082u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile h f7083v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Status f7084w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Drawable f7085x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Drawable f7086y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Drawable f7087z;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private enum Status {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    private SingleRequest(Context context, com.bumptech.glide.d dVar, Object obj, Object obj2, Class cls, a aVar, int i10, int i11, Priority priority, m3.d dVar2, d dVar3, List list, RequestCoordinator requestCoordinator, h hVar, n3.c cVar, Executor executor) {
        this.f7063b = E ? String.valueOf(super.hashCode()) : null;
        this.f7064c = q3.c.a();
        this.f7065d = obj;
        this.f7068g = context;
        this.f7069h = dVar;
        this.f7070i = obj2;
        this.f7071j = cls;
        this.f7072k = aVar;
        this.f7073l = i10;
        this.f7074m = i11;
        this.f7075n = priority;
        this.f7076o = dVar2;
        this.f7066e = dVar3;
        this.f7077p = list;
        this.f7067f = requestCoordinator;
        this.f7083v = hVar;
        this.f7078q = cVar;
        this.f7079r = executor;
        this.f7084w = Status.PENDING;
        if (this.D == null && dVar.f().a(com.bumptech.glide.c.C0102c.class)) {
            this.D = new RuntimeException("Glide request origin trace");
        }
    }

    private void A(w2.c cVar, Object obj, DataSource dataSource, boolean z10) {
        boolean zF;
        boolean zS = s();
        this.f7084w = Status.COMPLETE;
        this.f7080s = cVar;
        if (this.f7069h.g() <= 3) {
            obj.getClass();
            Objects.toString(dataSource);
            Objects.toString(this.f7070i);
            g.a(this.f7082u);
        }
        x();
        boolean z11 = true;
        this.C = true;
        try {
            List list = this.f7077p;
            if (list != null) {
                Iterator it = list.iterator();
                zF = false;
                while (it.hasNext()) {
                    Object obj2 = obj;
                    DataSource dataSource2 = dataSource;
                    zF |= ((d) it.next()).f(obj2, this.f7070i, this.f7076o, dataSource2, zS);
                    obj = obj2;
                    dataSource = dataSource2;
                }
            } else {
                zF = false;
            }
            Object obj3 = obj;
            DataSource dataSource3 = dataSource;
            d dVar = this.f7066e;
            if (dVar == null || !dVar.f(obj3, this.f7070i, this.f7076o, dataSource3, zS)) {
                z11 = false;
            }
            if (!(z11 | zF)) {
                this.f7076o.g(obj3, this.f7078q.a(dataSource3, zS));
            }
            this.C = false;
            q3.b.f("GlideRequest", this.f7062a);
        } catch (Throwable th) {
            this.C = false;
            throw th;
        }
    }

    private void B() {
        if (l()) {
            Drawable drawableQ = this.f7070i == null ? q() : null;
            if (drawableQ == null) {
                drawableQ = p();
            }
            if (drawableQ == null) {
                drawableQ = r();
            }
            this.f7076o.d(drawableQ);
        }
    }

    private void f() {
        if (this.C) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    private boolean i() {
        RequestCoordinator requestCoordinator = this.f7067f;
        return requestCoordinator == null || requestCoordinator.f(this);
    }

    private boolean l() {
        RequestCoordinator requestCoordinator = this.f7067f;
        return requestCoordinator == null || requestCoordinator.d(this);
    }

    private boolean m() {
        RequestCoordinator requestCoordinator = this.f7067f;
        return requestCoordinator == null || requestCoordinator.e(this);
    }

    private void n() {
        f();
        this.f7064c.c();
        this.f7076o.a(this);
        h.d dVar = this.f7081t;
        if (dVar != null) {
            dVar.a();
            this.f7081t = null;
        }
    }

    private void o(Object obj) {
        List<d> list = this.f7077p;
        if (list == null) {
            return;
        }
        for (d dVar : list) {
        }
    }

    private Drawable p() {
        if (this.f7085x == null) {
            Drawable drawableK = this.f7072k.k();
            this.f7085x = drawableK;
            if (drawableK == null && this.f7072k.j() > 0) {
                this.f7085x = t(this.f7072k.j());
            }
        }
        return this.f7085x;
    }

    private Drawable q() {
        if (this.f7087z == null) {
            Drawable drawableL = this.f7072k.l();
            this.f7087z = drawableL;
            if (drawableL == null && this.f7072k.m() > 0) {
                this.f7087z = t(this.f7072k.m());
            }
        }
        return this.f7087z;
    }

    private Drawable r() {
        if (this.f7086y == null) {
            Drawable drawableR = this.f7072k.r();
            this.f7086y = drawableR;
            if (drawableR == null && this.f7072k.s() > 0) {
                this.f7086y = t(this.f7072k.s());
            }
        }
        return this.f7086y;
    }

    private boolean s() {
        RequestCoordinator requestCoordinator = this.f7067f;
        return requestCoordinator == null || !requestCoordinator.getRoot().b();
    }

    private Drawable t(int i10) {
        return i.a(this.f7068g, i10, this.f7072k.x() != null ? this.f7072k.x() : this.f7068g.getTheme());
    }

    private static int v(int i10, float f10) {
        return i10 == Integer.MIN_VALUE ? i10 : Math.round(f10 * i10);
    }

    private void w() {
        RequestCoordinator requestCoordinator = this.f7067f;
        if (requestCoordinator != null) {
            requestCoordinator.i(this);
        }
    }

    private void x() {
        RequestCoordinator requestCoordinator = this.f7067f;
        if (requestCoordinator != null) {
            requestCoordinator.c(this);
        }
    }

    public static SingleRequest y(Context context, com.bumptech.glide.d dVar, Object obj, Object obj2, Class cls, a aVar, int i10, int i11, Priority priority, m3.d dVar2, d dVar3, List list, RequestCoordinator requestCoordinator, h hVar, n3.c cVar, Executor executor) {
        return new SingleRequest(context, dVar, obj, obj2, cls, aVar, i10, i11, priority, dVar2, dVar3, list, requestCoordinator, hVar, cVar, executor);
    }

    private void z(GlideException glideException, int i10) {
        boolean zB;
        this.f7064c.c();
        synchronized (this.f7065d) {
            try {
                glideException.k(this.D);
                int iG = this.f7069h.g();
                if (iG <= i10) {
                    Objects.toString(this.f7070i);
                    if (iG <= 4) {
                        glideException.g("Glide");
                    }
                }
                this.f7081t = null;
                this.f7084w = Status.FAILED;
                w();
                boolean z10 = true;
                this.C = true;
                try {
                    List list = this.f7077p;
                    if (list != null) {
                        Iterator it = list.iterator();
                        zB = false;
                        while (it.hasNext()) {
                            zB |= ((d) it.next()).b(glideException, this.f7070i, this.f7076o, s());
                        }
                    } else {
                        zB = false;
                    }
                    d dVar = this.f7066e;
                    if (dVar == null || !dVar.b(glideException, this.f7070i, this.f7076o, s())) {
                        z10 = false;
                    }
                    if (!(zB | z10)) {
                        B();
                    }
                    this.C = false;
                    q3.b.f("GlideRequest", this.f7062a);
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
        synchronized (this.f7065d) {
            z10 = this.f7084w == Status.COMPLETE;
        }
        return z10;
    }

    @Override // l3.f
    public void c(w2.c cVar, DataSource dataSource, boolean z10) {
        this.f7064c.c();
        w2.c cVar2 = null;
        try {
            synchronized (this.f7065d) {
                try {
                    this.f7081t = null;
                    if (cVar == null) {
                        a(new GlideException("Expected to receive a Resource<R> with an object of " + this.f7071j + " inside, but instead got null."));
                        return;
                    }
                    Object obj = cVar.get();
                    try {
                        if (obj == null || !this.f7071j.isAssignableFrom(obj.getClass())) {
                            this.f7080s = null;
                            StringBuilder sb = new StringBuilder();
                            sb.append("Expected to receive an object of ");
                            sb.append(this.f7071j);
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
                            this.f7080s = null;
                            this.f7084w = Status.COMPLETE;
                            q3.b.f("GlideRequest", this.f7062a);
                        }
                        this.f7083v.k(cVar);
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
                this.f7083v.k(cVar2);
            }
            throw th3;
        }
    }

    @Override // l3.b
    public void clear() {
        synchronized (this.f7065d) {
            try {
                f();
                this.f7064c.c();
                Status status = this.f7084w;
                Status status2 = Status.CLEARED;
                if (status == status2) {
                    return;
                }
                n();
                w2.c cVar = this.f7080s;
                if (cVar != null) {
                    this.f7080s = null;
                } else {
                    cVar = null;
                }
                if (i()) {
                    this.f7076o.i(r());
                }
                q3.b.f("GlideRequest", this.f7062a);
                this.f7084w = status2;
                if (cVar != null) {
                    this.f7083v.k(cVar);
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
        singleRequest.f7064c.c();
        Object obj2 = singleRequest.f7065d;
        synchronized (obj2) {
            try {
                try {
                    boolean z10 = E;
                    if (z10) {
                        singleRequest.u("Got onSizeReady in " + g.a(singleRequest.f7082u));
                    }
                    if (singleRequest.f7084w == Status.WAITING_FOR_SIZE) {
                        Status status = Status.RUNNING;
                        singleRequest.f7084w = status;
                        float fW = singleRequest.f7072k.w();
                        singleRequest.A = v(i10, fW);
                        singleRequest.B = v(i11, fW);
                        if (z10) {
                            singleRequest.u("finished setup for calling load in " + g.a(singleRequest.f7082u));
                        }
                        try {
                            h hVar = singleRequest.f7083v;
                            com.bumptech.glide.d dVar = singleRequest.f7069h;
                            try {
                                Object obj3 = singleRequest.f7070i;
                                u2.b bVarV = singleRequest.f7072k.v();
                                try {
                                    int i12 = singleRequest.A;
                                    int i13 = singleRequest.B;
                                    Class clsU = singleRequest.f7072k.u();
                                    Class cls = singleRequest.f7071j;
                                    try {
                                        Priority priority = singleRequest.f7075n;
                                        w2.a aVarI = singleRequest.f7072k.i();
                                        Map mapY = singleRequest.f7072k.y();
                                        boolean zI = singleRequest.f7072k.I();
                                        boolean zF = singleRequest.f7072k.F();
                                        u2.d dVarO = singleRequest.f7072k.o();
                                        boolean zD = singleRequest.f7072k.D();
                                        boolean zA = singleRequest.f7072k.A();
                                        boolean z11 = singleRequest.f7072k.z();
                                        boolean zN = singleRequest.f7072k.n();
                                        Executor executor = singleRequest.f7079r;
                                        Object obj4 = obj2;
                                        try {
                                            singleRequest.f7081t = hVar.f(dVar, obj3, bVarV, i12, i13, clsU, cls, priority, aVarI, mapY, zI, zF, dVarO, zD, zA, z11, zN, singleRequest, executor);
                                            if (singleRequest.f7084w != status) {
                                                singleRequest.f7081t = null;
                                            }
                                            if (z10) {
                                                singleRequest.u("finished onSizeReady in " + g.a(singleRequest.f7082u));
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
        this.f7064c.c();
        return this.f7065d;
    }

    @Override // l3.b
    public boolean g() {
        boolean z10;
        synchronized (this.f7065d) {
            z10 = this.f7084w == Status.CLEARED;
        }
        return z10;
    }

    @Override // l3.b
    public void h() {
        synchronized (this.f7065d) {
            try {
                f();
                this.f7064c.c();
                this.f7082u = g.b();
                Object obj = this.f7070i;
                if (obj == null) {
                    if (l.u(this.f7073l, this.f7074m)) {
                        this.A = this.f7073l;
                        this.B = this.f7074m;
                    }
                    z(new GlideException("Received null model"), q() == null ? 5 : 3);
                    return;
                }
                Status status = this.f7084w;
                Status status2 = Status.RUNNING;
                if (status == status2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (status == Status.COMPLETE) {
                    c(this.f7080s, DataSource.MEMORY_CACHE, false);
                    return;
                }
                o(obj);
                this.f7062a = q3.b.b("GlideRequest");
                Status status3 = Status.WAITING_FOR_SIZE;
                this.f7084w = status3;
                if (l.u(this.f7073l, this.f7074m)) {
                    d(this.f7073l, this.f7074m);
                } else {
                    this.f7076o.c(this);
                }
                Status status4 = this.f7084w;
                if ((status4 == status2 || status4 == status3) && l()) {
                    this.f7076o.e(r());
                }
                if (E) {
                    u("finished run method in " + g.a(this.f7082u));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // l3.b
    public boolean isRunning() {
        boolean z10;
        synchronized (this.f7065d) {
            try {
                Status status = this.f7084w;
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
        synchronized (this.f7065d) {
            z10 = this.f7084w == Status.COMPLETE;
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
        synchronized (this.f7065d) {
            try {
                i10 = this.f7073l;
                i11 = this.f7074m;
                obj = this.f7070i;
                cls = this.f7071j;
                aVar = this.f7072k;
                priority = this.f7075n;
                List list = this.f7077p;
                size = list != null ? list.size() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        SingleRequest singleRequest = (SingleRequest) bVar;
        synchronized (singleRequest.f7065d) {
            try {
                i12 = singleRequest.f7073l;
                i13 = singleRequest.f7074m;
                obj2 = singleRequest.f7070i;
                cls2 = singleRequest.f7071j;
                aVar2 = singleRequest.f7072k;
                priority2 = singleRequest.f7075n;
                List list2 = singleRequest.f7077p;
                size2 = list2 != null ? list2.size() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i10 == i12 && i11 == i13 && l.d(obj, obj2) && cls.equals(cls2) && l.c(aVar, aVar2) && priority == priority2 && size == size2;
    }

    @Override // l3.b
    public void pause() {
        synchronized (this.f7065d) {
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
        synchronized (this.f7065d) {
            obj = this.f7070i;
            cls = this.f7071j;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }

    private void u(String str) {
    }
}
