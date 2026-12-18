package androidx.work.impl;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.ListenableFutureKt;
import androidx.work.WorkInfo;
import androidx.work.WorkerParameters;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.u1;
import n2.s1;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class WorkerWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n2.m0 f5563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f5564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WorkerParameters.a f5566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final androidx.work.s f5567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final o2.b f5568f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final androidx.work.b f5569g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final androidx.work.a f5570h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final m2.a f5571i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final WorkDatabase f5572j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final n2.n0 f5573k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final n2.b f5574l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List f5575m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f5576n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final kotlinx.coroutines.y f5577o;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.work.b f5578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final o2.b f5579b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final m2.a f5580c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final WorkDatabase f5581d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final n2.m0 f5582e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final List f5583f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Context f5584g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private androidx.work.s f5585h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private WorkerParameters.a f5586i;

        public a(Context context, androidx.work.b configuration, o2.b workTaskExecutor, m2.a foregroundProcessor, WorkDatabase workDatabase, n2.m0 workSpec, List tags) {
            kotlin.jvm.internal.k.f(context, "context");
            kotlin.jvm.internal.k.f(configuration, "configuration");
            kotlin.jvm.internal.k.f(workTaskExecutor, "workTaskExecutor");
            kotlin.jvm.internal.k.f(foregroundProcessor, "foregroundProcessor");
            kotlin.jvm.internal.k.f(workDatabase, "workDatabase");
            kotlin.jvm.internal.k.f(workSpec, "workSpec");
            kotlin.jvm.internal.k.f(tags, "tags");
            this.f5578a = configuration;
            this.f5579b = workTaskExecutor;
            this.f5580c = foregroundProcessor;
            this.f5581d = workDatabase;
            this.f5582e = workSpec;
            this.f5583f = tags;
            Context applicationContext = context.getApplicationContext();
            kotlin.jvm.internal.k.e(applicationContext, "getApplicationContext(...)");
            this.f5584g = applicationContext;
            this.f5586i = new WorkerParameters.a();
        }

        public final WorkerWrapper a() {
            return new WorkerWrapper(this);
        }

        public final Context b() {
            return this.f5584g;
        }

        public final androidx.work.b c() {
            return this.f5578a;
        }

        public final m2.a d() {
            return this.f5580c;
        }

        public final WorkerParameters.a e() {
            return this.f5586i;
        }

        public final List f() {
            return this.f5583f;
        }

        public final WorkDatabase g() {
            return this.f5581d;
        }

        public final n2.m0 h() {
            return this.f5582e;
        }

        public final o2.b i() {
            return this.f5579b;
        }

        public final androidx.work.s j() {
            return this.f5585h;
        }

        public final a k(WorkerParameters.a aVar) {
            if (aVar != null) {
                this.f5586i = aVar;
            }
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static abstract class b {

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final androidx.work.s.a f5587a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(androidx.work.s.a result) {
                super(null);
                kotlin.jvm.internal.k.f(result, "result");
                this.f5587a = result;
            }

            public final androidx.work.s.a a() {
                return this.f5587a;
            }

            public /* synthetic */ a(androidx.work.s.a aVar, int i10, kotlin.jvm.internal.f fVar) {
                this((i10 & 1) != 0 ? new androidx.work.s.a.C0084a() : aVar);
            }
        }

        /* JADX INFO: renamed from: androidx.work.impl.WorkerWrapper$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class C0077b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final androidx.work.s.a f5588a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0077b(androidx.work.s.a result) {
                super(null);
                kotlin.jvm.internal.k.f(result, "result");
                this.f5588a = result;
            }

            public final androidx.work.s.a a() {
                return this.f5588a;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class c extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f5589a;

            public c(int i10) {
                super(null);
                this.f5589a = i10;
            }

            public final int a() {
                return this.f5589a;
            }

            public /* synthetic */ c(int i10, int i11, kotlin.jvm.internal.f fVar) {
                this((i11 & 1) != 0 ? -256 : i10);
            }
        }

        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        private b() {
        }
    }

    public WorkerWrapper(a builder) {
        kotlin.jvm.internal.k.f(builder, "builder");
        n2.m0 m0VarH = builder.h();
        this.f5563a = m0VarH;
        this.f5564b = builder.b();
        this.f5565c = m0VarH.f15707a;
        this.f5566d = builder.e();
        this.f5567e = builder.j();
        this.f5568f = builder.i();
        androidx.work.b bVarC = builder.c();
        this.f5569g = bVarC;
        this.f5570h = bVarC.a();
        this.f5571i = builder.d();
        WorkDatabase workDatabaseG = builder.g();
        this.f5572j = workDatabaseG;
        this.f5573k = workDatabaseG.X();
        this.f5574l = workDatabaseG.R();
        List listF = builder.f();
        this.f5575m = listF;
        this.f5576n = k(listF);
        this.f5577o = JobKt__JobKt.b(null, 1, null);
    }

    private final boolean A() {
        Object objN = this.f5572j.N(new Callable() { // from class: androidx.work.impl.o1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return WorkerWrapper.B(this.f5739a);
            }
        });
        kotlin.jvm.internal.k.e(objN, "runInTransaction(...)");
        return ((Boolean) objN).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean B(WorkerWrapper workerWrapper) {
        boolean z10;
        if (workerWrapper.f5573k.s(workerWrapper.f5565c) == WorkInfo.State.ENQUEUED) {
            workerWrapper.f5573k.i(WorkInfo.State.RUNNING, workerWrapper.f5565c);
            workerWrapper.f5573k.y(workerWrapper.f5565c);
            workerWrapper.f5573k.h(workerWrapper.f5565c, -256);
            z10 = true;
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    private final String k(List list) {
        return "Work [ id=" + this.f5565c + ", tags={ " + kotlin.collections.k.U(list, ",", null, null, 0, null, null, 62, null) + " } ]";
    }

    private final boolean n(androidx.work.s.a aVar) {
        if (aVar instanceof androidx.work.s.a.c) {
            String str = q1.f5748a;
            androidx.work.t.e().f(str, "Worker result SUCCESS for " + this.f5576n);
            return this.f5563a.o() ? t() : z(aVar);
        }
        if (aVar instanceof androidx.work.s.a.b) {
            String str2 = q1.f5748a;
            androidx.work.t.e().f(str2, "Worker result RETRY for " + this.f5576n);
            return s(-256);
        }
        String str3 = q1.f5748a;
        androidx.work.t.e().f(str3, "Worker result FAILURE for " + this.f5576n);
        if (this.f5563a.o()) {
            return t();
        }
        if (aVar == null) {
            aVar = new androidx.work.s.a.C0084a();
        }
        return y(aVar);
    }

    private final void p(String str) {
        List listR = kotlin.collections.k.r(str);
        while (!listR.isEmpty()) {
            String str2 = (String) kotlin.collections.k.C(listR);
            if (this.f5573k.s(str2) != WorkInfo.State.CANCELLED) {
                this.f5573k.i(WorkInfo.State.FAILED, str2);
            }
            listR.addAll(this.f5574l.b(str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean r(androidx.work.s.a aVar) {
        WorkInfo.State stateS = this.f5573k.s(this.f5565c);
        this.f5572j.W().a(this.f5565c);
        if (stateS == null) {
            return false;
        }
        if (stateS == WorkInfo.State.RUNNING) {
            return n(aVar);
        }
        if (stateS.b()) {
            return false;
        }
        return s(-512);
    }

    private final boolean s(int i10) {
        this.f5573k.i(WorkInfo.State.ENQUEUED, this.f5565c);
        this.f5573k.m(this.f5565c, this.f5570h.currentTimeMillis());
        this.f5573k.A(this.f5565c, this.f5563a.i());
        this.f5573k.c(this.f5565c, -1L);
        this.f5573k.h(this.f5565c, i10);
        return true;
    }

    private final boolean t() {
        this.f5573k.m(this.f5565c, this.f5570h.currentTimeMillis());
        this.f5573k.i(WorkInfo.State.ENQUEUED, this.f5565c);
        this.f5573k.u(this.f5565c);
        this.f5573k.A(this.f5565c, this.f5563a.i());
        this.f5573k.b(this.f5565c);
        this.f5573k.c(this.f5565c, -1L);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean u(int i10) {
        if (kotlin.jvm.internal.k.a(this.f5563a.f(), Boolean.TRUE)) {
            String str = q1.f5748a;
            androidx.work.t.e().a(str, "Worker " + this.f5563a.f15709c + " was interrupted. Backing off.");
            s(i10);
            return true;
        }
        WorkInfo.State stateS = this.f5573k.s(this.f5565c);
        if (stateS == null || stateS.b()) {
            String str2 = q1.f5748a;
            androidx.work.t.e().a(str2, "Status for " + this.f5565c + " is " + stateS + " ; not doing any work");
            return false;
        }
        String str3 = q1.f5748a;
        androidx.work.t.e().a(str3, "Status for " + this.f5565c + " is " + stateS + "; not doing any work and rescheduling for later execution");
        this.f5573k.i(WorkInfo.State.ENQUEUED, this.f5565c);
        this.f5573k.h(this.f5565c, i10);
        this.f5573k.c(this.f5565c, -1L);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:66:0x020f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object v(e8.c cVar) throws Throwable {
        WorkerWrapper$runWorker$1 workerWrapper$runWorker$1;
        androidx.work.f fVarA;
        WorkerParameters workerParameters;
        p0.a aVarQ;
        if (cVar instanceof WorkerWrapper$runWorker$1) {
            workerWrapper$runWorker$1 = (WorkerWrapper$runWorker$1) cVar;
            int i10 = workerWrapper$runWorker$1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                workerWrapper$runWorker$1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                workerWrapper$runWorker$1 = new WorkerWrapper$runWorker$1(this, cVar);
            }
        } else {
            workerWrapper$runWorker$1 = new WorkerWrapper$runWorker$1(this, cVar);
        }
        Object objG = workerWrapper$runWorker$1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = workerWrapper$runWorker$1.label;
        int i12 = 1;
        kotlin.jvm.internal.f fVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        try {
            if (i11 == 0) {
                kotlin.d.b(objG);
                final boolean zIsEnabled = this.f5569g.o().isEnabled();
                final String strL = this.f5563a.l();
                if (zIsEnabled && strL != null) {
                    this.f5569g.o().d(strL, this.f5563a.hashCode());
                }
                int i13 = 0;
                if (((Boolean) this.f5572j.N(new Callable() { // from class: androidx.work.impl.m1
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return WorkerWrapper.w(this.f5731a);
                    }
                })).booleanValue()) {
                    return new b.c(i13, i12, fVar);
                }
                if (this.f5563a.o()) {
                    fVarA = this.f5563a.f15711e;
                } else {
                    androidx.work.k kVarB = this.f5569g.f().b(this.f5563a.f15710d);
                    if (kVarB == null) {
                        String str = q1.f5748a;
                        androidx.work.t.e().c(str, "Could not create Input Merger " + this.f5563a.f15710d);
                        return new b.a(objArr2 == true ? 1 : 0, i12, objArr == true ? 1 : 0);
                    }
                    fVarA = kVarB.a(kotlin.collections.k.Z(kotlin.collections.k.e(this.f5563a.f15711e), this.f5573k.x(this.f5565c)));
                }
                androidx.work.f fVar2 = fVarA;
                UUID uuidFromString = UUID.fromString(this.f5565c);
                List list = this.f5575m;
                WorkerParameters.a aVar = this.f5566d;
                n2.m0 m0Var = this.f5563a;
                WorkerParameters workerParameters2 = new WorkerParameters(uuidFromString, fVar2, list, aVar, m0Var.f15717k, m0Var.g(), this.f5569g.d(), this.f5569g.p(), this.f5568f, this.f5569g.r(), new androidx.work.impl.utils.s0(this.f5572j, this.f5568f), new androidx.work.impl.utils.q0(this.f5572j, this.f5571i, this.f5568f));
                final androidx.work.s sVarB = this.f5567e;
                if (sVarB == null) {
                    try {
                        sVarB = this.f5569g.r().b(this.f5564b, this.f5563a.f15709c, workerParameters2);
                    } catch (Throwable th) {
                        String str2 = q1.f5748a;
                        androidx.work.t.e().c(str2, "Could not create Worker " + this.f5563a.f15709c);
                        p0.a aVarS = this.f5569g.s();
                        if (aVarS != null) {
                            androidx.work.impl.utils.t0.a(aVarS, new androidx.work.m0(this.f5563a.f15709c, workerParameters2, th), q1.f5748a);
                        }
                        return new b.a(null, 1, 0 == true ? 1 : 0);
                    }
                }
                sVarB.i();
                kotlin.coroutines.d.b bVarA = workerWrapper$runWorker$1.getContext().a(u1.f15345f);
                kotlin.jvm.internal.k.c(bVarA);
                u1 u1Var = (u1) bVarA;
                u1Var.n(new m8.l() { // from class: androidx.work.impl.n1
                    @Override // m8.l
                    public final Object invoke(Object obj) {
                        return WorkerWrapper.x(sVarB, zIsEnabled, strL, this, (Throwable) obj);
                    }
                });
                if (!A()) {
                    return new b.c(0, 1, null);
                }
                int i14 = 0;
                int i15 = 1;
                kotlin.jvm.internal.f fVar3 = null;
                if (u1Var.isCancelled()) {
                    return new b.c(i14, i15, fVar3);
                }
                androidx.work.j jVarB = workerParameters2.b();
                kotlin.jvm.internal.k.e(jVarB, "getForegroundUpdater(...)");
                Executor executorB = this.f5568f.b();
                kotlin.jvm.internal.k.e(executorB, "getMainThreadExecutor(...)");
                kotlinx.coroutines.h0 h0VarB = kotlinx.coroutines.n1.b(executorB);
                try {
                    WorkerWrapper$runWorker$result$1 workerWrapper$runWorker$result$1 = new WorkerWrapper$runWorker$result$1(this, sVarB, jVarB, null);
                    workerWrapper$runWorker$1.L$0 = workerParameters2;
                    workerWrapper$runWorker$1.label = 1;
                    objG = kotlinx.coroutines.g.g(h0VarB, workerWrapper$runWorker$result$1, workerWrapper$runWorker$1);
                    if (objG == objF) {
                        return objF;
                    }
                    workerParameters = workerParameters2;
                } catch (Throwable th2) {
                    th = th2;
                    workerParameters = workerParameters2;
                    String str3 = q1.f5748a;
                    androidx.work.t.e().d(str3, this.f5576n + " failed because it threw an exception/error", th);
                    aVarQ = this.f5569g.q();
                    if (aVarQ != null) {
                        androidx.work.impl.utils.t0.a(aVarQ, new androidx.work.m0(this.f5563a.f15709c, workerParameters, th), q1.f5748a);
                    }
                    return new b.a(null, 1, 0 == true ? 1 : 0);
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                workerParameters = (WorkerParameters) workerWrapper$runWorker$1.L$0;
                try {
                    kotlin.d.b(objG);
                } catch (Throwable th3) {
                    th = th3;
                    String str4 = q1.f5748a;
                    androidx.work.t.e().d(str4, this.f5576n + " failed because it threw an exception/error", th);
                    aVarQ = this.f5569g.q();
                    if (aVarQ != null) {
                        androidx.work.impl.utils.t0.a(aVarQ, new androidx.work.m0(this.f5563a.f15709c, workerParameters, th), q1.f5748a);
                    }
                    return new b.a(null, 1, 0 == true ? 1 : 0);
                }
            }
            androidx.work.s.a aVar2 = (androidx.work.s.a) objG;
            kotlin.jvm.internal.k.c(aVar2);
            return new b.C0077b(aVar2);
        } catch (CancellationException e10) {
            String str5 = q1.f5748a;
            androidx.work.t.e().g(str5, this.f5576n + " was cancelled", e10);
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean w(WorkerWrapper workerWrapper) {
        n2.m0 m0Var = workerWrapper.f5563a;
        if (m0Var.f15708b != WorkInfo.State.ENQUEUED) {
            String str = q1.f5748a;
            androidx.work.t.e().a(str, workerWrapper.f5563a.f15709c + " is not in ENQUEUED state. Nothing more to do");
            return Boolean.TRUE;
        }
        if ((!m0Var.o() && !workerWrapper.f5563a.n()) || workerWrapper.f5570h.currentTimeMillis() >= workerWrapper.f5563a.c()) {
            return Boolean.FALSE;
        }
        androidx.work.t.e().a(q1.f5748a, "Delaying execution for " + workerWrapper.f5563a.f15709c + " because it is being executed before schedule.");
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m x(androidx.work.s sVar, boolean z10, String str, WorkerWrapper workerWrapper, Throwable th) {
        if (th instanceof WorkerStoppedException) {
            sVar.k(((WorkerStoppedException) th).a());
        }
        if (z10 && str != null) {
            workerWrapper.f5569g.o().c(str, workerWrapper.f5563a.hashCode());
        }
        return z7.m.f18828a;
    }

    private final boolean z(androidx.work.s.a aVar) {
        this.f5573k.i(WorkInfo.State.SUCCEEDED, this.f5565c);
        kotlin.jvm.internal.k.d(aVar, "null cannot be cast to non-null type androidx.work.ListenableWorker.Result.Success");
        androidx.work.f fVarC = ((androidx.work.s.a.c) aVar).c();
        kotlin.jvm.internal.k.e(fVarC, "getOutputData(...)");
        this.f5573k.k(this.f5565c, fVarC);
        long jCurrentTimeMillis = this.f5570h.currentTimeMillis();
        for (String str : this.f5574l.b(this.f5565c)) {
            if (this.f5573k.s(str) == WorkInfo.State.BLOCKED && this.f5574l.c(str)) {
                String str2 = q1.f5748a;
                androidx.work.t.e().f(str2, "Setting status to enqueued for " + str);
                this.f5573k.i(WorkInfo.State.ENQUEUED, str);
                this.f5573k.m(str, jCurrentTimeMillis);
            }
        }
        return false;
    }

    public final n2.z l() {
        return s1.a(this.f5563a);
    }

    public final n2.m0 m() {
        return this.f5563a;
    }

    public final void o(int i10) {
        this.f5577o.d(new WorkerStoppedException(i10));
    }

    public final ListenableFuture q() {
        return ListenableFutureKt.k(this.f5568f.a().f(JobKt__JobKt.b(null, 1, null)), null, new WorkerWrapper$launch$1(this, null), 2, null);
    }

    public final boolean y(androidx.work.s.a result) {
        kotlin.jvm.internal.k.f(result, "result");
        p(this.f5565c);
        androidx.work.f fVarC = ((androidx.work.s.a.C0084a) result).c();
        kotlin.jvm.internal.k.e(fVarC, "getOutputData(...)");
        this.f5573k.A(this.f5565c, this.f5563a.i());
        this.f5573k.k(this.f5565c, fVarC);
        return false;
    }
}
