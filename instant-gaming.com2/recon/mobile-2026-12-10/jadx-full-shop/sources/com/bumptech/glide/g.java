package com.bumptech.glide;

import android.content.Context;
import android.widget.ImageView;
import com.bumptech.glide.request.RequestCoordinator;
import com.bumptech.glide.request.SingleRequest;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import p3.k;
import p3.l;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class g extends com.bumptech.glide.request.a implements Cloneable {
    protected static final l3.e S = (l3.e) ((l3.e) ((l3.e) new l3.e().h(w2.a.f17926c)).M(Priority.LOW)).R(true);
    private final Context E;
    private final h F;
    private final Class G;
    private final b H;
    private final d I;
    private i J;
    private Object K;
    private List L;
    private g M;
    private g N;
    private Float O;
    private boolean P = true;
    private boolean Q;
    private boolean R;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f6677b;

        static {
            int[] iArr = new int[Priority.values().length];
            f6677b = iArr;
            try {
                iArr[Priority.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6677b[Priority.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6677b[Priority.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6677b[Priority.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f6676a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6676a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6676a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6676a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6676a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6676a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f6676a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f6676a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    protected g(b bVar, h hVar, Class cls, Context context) {
        this.H = bVar;
        this.F = hVar;
        this.G = cls;
        this.E = context;
        this.J = hVar.o(cls);
        this.I = bVar.i();
        d0(hVar.m());
        d(hVar.n());
    }

    private l3.b Y(m3.d dVar, l3.d dVar2, com.bumptech.glide.request.a aVar, Executor executor) {
        return Z(new Object(), dVar, dVar2, null, this.J, aVar.t(), aVar.q(), aVar.p(), aVar, executor);
    }

    private l3.b Z(Object obj, m3.d dVar, l3.d dVar2, RequestCoordinator requestCoordinator, i iVar, Priority priority, int i10, int i11, com.bumptech.glide.request.a aVar, Executor executor) {
        com.bumptech.glide.request.b bVar;
        RequestCoordinator requestCoordinator2;
        if (this.N != null) {
            bVar = new com.bumptech.glide.request.b(obj, requestCoordinator);
            requestCoordinator2 = bVar;
        } else {
            bVar = null;
            requestCoordinator2 = requestCoordinator;
        }
        l3.b bVarA0 = a0(obj, dVar, dVar2, requestCoordinator2, iVar, priority, i10, i11, aVar, executor);
        if (bVar == null) {
            return bVarA0;
        }
        int iQ = this.N.q();
        int iP = this.N.p();
        if (l.u(i10, i11) && !this.N.J()) {
            iQ = aVar.q();
            iP = aVar.p();
        }
        g gVar = this.N;
        com.bumptech.glide.request.b bVar2 = bVar;
        bVar2.o(bVarA0, gVar.Z(obj, dVar, dVar2, bVar2, gVar.J, gVar.t(), iQ, iP, this.N, executor));
        return bVar2;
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
    private l3.b a0(Object obj, m3.d dVar, l3.d dVar2, RequestCoordinator requestCoordinator, i iVar, Priority priority, int i10, int i11, com.bumptech.glide.request.a aVar, Executor executor) {
        g gVar = this.M;
        if (gVar == null) {
            if (this.O == null) {
                return m0(obj, dVar, dVar2, aVar, requestCoordinator, iVar, priority, i10, i11, executor);
            }
            com.bumptech.glide.request.c cVar = new com.bumptech.glide.request.c(obj, requestCoordinator);
            cVar.n(m0(obj, dVar, dVar2, aVar, cVar, iVar, priority, i10, i11, executor), m0(obj, dVar, dVar2, aVar.clone().Q(this.O.floatValue()), cVar, iVar, c0(priority), i10, i11, executor));
            return cVar;
        }
        if (this.R) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        i iVar2 = gVar.P ? iVar : gVar.J;
        Priority priorityT = gVar.E() ? this.M.t() : c0(priority);
        int iQ = this.M.q();
        int iP = this.M.p();
        if (l.u(i10, i11) && !this.M.J()) {
            iQ = aVar.q();
            iP = aVar.p();
        }
        com.bumptech.glide.request.c cVar2 = new com.bumptech.glide.request.c(obj, requestCoordinator);
        l3.b bVarM0 = m0(obj, dVar, dVar2, aVar, cVar2, iVar, priority, i10, i11, executor);
        this.R = true;
        g gVar2 = this.M;
        l3.b bVarZ = gVar2.Z(obj, dVar, dVar2, cVar2, iVar2, priorityT, iQ, iP, gVar2, executor);
        this.R = false;
        cVar2.n(bVarM0, bVarZ);
        return cVar2;
    }

    private Priority c0(Priority priority) {
        int i10 = a.f6677b[priority.ordinal()];
        if (i10 == 1) {
            return Priority.NORMAL;
        }
        if (i10 == 2) {
            return Priority.HIGH;
        }
        if (i10 == 3 || i10 == 4) {
            return Priority.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + t());
    }

    private void d0(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            W((l3.d) it.next());
        }
    }

    private m3.d f0(m3.d dVar, l3.d dVar2, com.bumptech.glide.request.a aVar, Executor executor) {
        k.e(dVar);
        if (!this.Q) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        l3.b bVarY = Y(dVar, dVar2, aVar, executor);
        l3.b bVarH = dVar.h();
        if (bVarY.k(bVarH) && !h0(aVar, bVarH)) {
            if (!((l3.b) k.e(bVarH)).isRunning()) {
                bVarH.h();
            }
            return dVar;
        }
        this.F.k(dVar);
        dVar.j(bVarY);
        this.F.u(dVar, bVarY);
        return dVar;
    }

    private boolean h0(com.bumptech.glide.request.a aVar, l3.b bVar) {
        return !aVar.D() && bVar.j();
    }

    private g l0(Object obj) {
        if (B()) {
            return clone().l0(obj);
        }
        this.K = obj;
        this.Q = true;
        return (g) O();
    }

    private l3.b m0(Object obj, m3.d dVar, l3.d dVar2, com.bumptech.glide.request.a aVar, RequestCoordinator requestCoordinator, i iVar, Priority priority, int i10, int i11, Executor executor) {
        Context context = this.E;
        d dVar3 = this.I;
        return SingleRequest.y(context, dVar3, obj, this.K, this.G, aVar, i10, i11, priority, dVar, dVar2, this.L, requestCoordinator, dVar3.e(), iVar.e(), executor);
    }

    public g W(l3.d dVar) {
        if (B()) {
            return clone().W(dVar);
        }
        if (dVar != null) {
            if (this.L == null) {
                this.L = new ArrayList();
            }
            this.L.add(dVar);
        }
        return (g) O();
    }

    @Override // com.bumptech.glide.request.a
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public g d(com.bumptech.glide.request.a aVar) {
        k.e(aVar);
        return (g) super.d(aVar);
    }

    @Override // com.bumptech.glide.request.a
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public g clone() {
        g gVar = (g) super.clone();
        gVar.J = gVar.J.clone();
        if (gVar.L != null) {
            gVar.L = new ArrayList(gVar.L);
        }
        g gVar2 = gVar.M;
        if (gVar2 != null) {
            gVar.M = gVar2.clone();
        }
        g gVar3 = gVar.N;
        if (gVar3 != null) {
            gVar.N = gVar3.clone();
        }
        return gVar;
    }

    public m3.d e0(m3.d dVar) {
        return g0(dVar, null, p3.e.b());
    }

    @Override // com.bumptech.glide.request.a
    public boolean equals(Object obj) {
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (super.equals(gVar) && Objects.equals(this.G, gVar.G) && this.J.equals(gVar.J) && Objects.equals(this.K, gVar.K) && Objects.equals(this.L, gVar.L) && Objects.equals(this.M, gVar.M) && Objects.equals(this.N, gVar.N) && Objects.equals(this.O, gVar.O) && this.P == gVar.P && this.Q == gVar.Q) {
                return true;
            }
        }
        return false;
    }

    public m3.d g0(m3.d dVar, l3.d dVar2, Executor executor) {
        return f0(dVar, dVar2, this, executor);
    }

    @Override // com.bumptech.glide.request.a
    public int hashCode() {
        return l.q(this.Q, l.q(this.P, l.p(this.O, l.p(this.N, l.p(this.M, l.p(this.L, l.p(this.K, l.p(this.J, l.p(this.G, super.hashCode())))))))));
    }

    public g i0(File file) {
        return l0(file);
    }

    public g j0(Object obj) {
        return l0(obj);
    }

    public g k0(String str) {
        return l0(str);
    }

    public l3.a n0(int i10, int i11) {
        l3.c cVar = new l3.c(i10, i11);
        return (l3.a) g0(cVar, cVar, p3.e.a());
    }
}
