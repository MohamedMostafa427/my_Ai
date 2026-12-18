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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class WorkerWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n2.m0 f5558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f5559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WorkerParameters.a f5561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final androidx.work.s f5562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final o2.b f5563f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final androidx.work.b f5564g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final androidx.work.a f5565h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final m2.a f5566i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final WorkDatabase f5567j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final n2.n0 f5568k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final n2.b f5569l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List f5570m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f5571n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final kotlinx.coroutines.y f5572o;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.work.b f5573a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final o2.b f5574b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final m2.a f5575c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final WorkDatabase f5576d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final n2.m0 f5577e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final List f5578f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Context f5579g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private androidx.work.s f5580h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private WorkerParameters.a f5581i;

        public a(Context context, androidx.work.b configuration, o2.b workTaskExecutor, m2.a foregroundProcessor, WorkDatabase workDatabase, n2.m0 workSpec, List tags) {
            kotlin.jvm.internal.j.f(context, "context");
            kotlin.jvm.internal.j.f(configuration, "configuration");
            kotlin.jvm.internal.j.f(workTaskExecutor, "workTaskExecutor");
            kotlin.jvm.internal.j.f(foregroundProcessor, "foregroundProcessor");
            kotlin.jvm.internal.j.f(workDatabase, "workDatabase");
            kotlin.jvm.internal.j.f(workSpec, "workSpec");
            kotlin.jvm.internal.j.f(tags, "tags");
            this.f5573a = configuration;
            this.f5574b = workTaskExecutor;
            this.f5575c = foregroundProcessor;
            this.f5576d = workDatabase;
            this.f5577e = workSpec;
            this.f5578f = tags;
            Context applicationContext = context.getApplicationContext();
            kotlin.jvm.internal.j.e(applicationContext, "getApplicationContext(...)");
            this.f5579g = applicationContext;
            this.f5581i = new WorkerParameters.a();
        }

        public final WorkerWrapper a() {
            return new WorkerWrapper(this);
        }

        public final Context b() {
            return this.f5579g;
        }

        public final androidx.work.b c() {
            return this.f5573a;
        }

        public final m2.a d() {
            return this.f5575c;
        }

        public final WorkerParameters.a e() {
            return this.f5581i;
        }

        public final List f() {
            return this.f5578f;
        }

        public final WorkDatabase g() {
            return this.f5576d;
        }

        public final n2.m0 h() {
            return this.f5577e;
        }

        public final o2.b i() {
            return this.f5574b;
        }

        public final androidx.work.s j() {
            return this.f5580h;
        }

        public final a k(WorkerParameters.a aVar) {
            if (aVar != null) {
                this.f5581i = aVar;
            }
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static abstract class b {

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final androidx.work.s.a f5582a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(androidx.work.s.a result) {
                super(null);
                kotlin.jvm.internal.j.f(result, "result");
                this.f5582a = result;
            }

            public final androidx.work.s.a a() {
                return this.f5582a;
            }

            public /* synthetic */ a(androidx.work.s.a aVar, int i10, kotlin.jvm.internal.f fVar) {
                this((i10 & 1) != 0 ? new androidx.work.s.a.C0084a() : aVar);
            }
        }

        /* JADX INFO: renamed from: androidx.work.impl.WorkerWrapper$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class C0077b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final androidx.work.s.a f5583a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0077b(androidx.work.s.a result) {
                super(null);
                kotlin.jvm.internal.j.f(result, "result");
                this.f5583a = result;
            }

            public final androidx.work.s.a a() {
                return this.f5583a;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class c extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f5584a;

            public c(int i10) {
                super(null);
                this.f5584a = i10;
            }

            public final int a() {
                return this.f5584a;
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
        kotlin.jvm.internal.j.f(builder, "builder");
        n2.m0 m0VarH = builder.h();
        this.f5558a = m0VarH;
        this.f5559b = builder.b();
        this.f5560c = m0VarH.f15723a;
        this.f5561d = builder.e();
        this.f5562e = builder.j();
        this.f5563f = builder.i();
        androidx.work.b bVarC = builder.c();
        this.f5564g = bVarC;
        this.f5565h = bVarC.a();
        this.f5566i = builder.d();
        WorkDatabase workDatabaseG = builder.g();
        this.f5567j = workDatabaseG;
        this.f5568k = workDatabaseG.X();
        this.f5569l = workDatabaseG.R();
        List listF = builder.f();
        this.f5570m = listF;
        this.f5571n = k(listF);
        this.f5572o = JobKt__JobKt.b(null, 1, null);
    }

    private final boolean A() {
        Object objN = this.f5567j.N(new Callable() { // from class: androidx.work.impl.o1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return WorkerWrapper.B(this.f5734a);
            }
        });
        kotlin.jvm.internal.j.e(objN, "runInTransaction(...)");
        return ((Boolean) objN).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean B(WorkerWrapper workerWrapper) {
        boolean z10;
        if (workerWrapper.f5568k.s(workerWrapper.f5560c) == WorkInfo.State.ENQUEUED) {
            workerWrapper.f5568k.i(WorkInfo.State.RUNNING, workerWrapper.f5560c);
            workerWrapper.f5568k.y(workerWrapper.f5560c);
            workerWrapper.f5568k.h(workerWrapper.f5560c, -256);
            z10 = true;
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    private final String k(List list) {
        return "Work [ id=" + this.f5560c + ", tags={ " + kotlin.collections.k.U(list, ",", null, null, 0, null, null, 62, null) + " } ]";
    }

    private final boolean n(androidx.work.s.a aVar) {
        if (aVar instanceof androidx.work.s.a.c) {
            String str = q1.f5743a;
            androidx.work.t.e().f(str, "Worker result SUCCESS for " + this.f5571n);
            return this.f5558a.o() ? t() : z(aVar);
        }
        if (aVar instanceof androidx.work.s.a.b) {
            String str2 = q1.f5743a;
            androidx.work.t.e().f(str2, "Worker result RETRY for " + this.f5571n);
            return s(-256);
        }
        String str3 = q1.f5743a;
        androidx.work.t.e().f(str3, "Worker result FAILURE for " + this.f5571n);
        if (this.f5558a.o()) {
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
            if (this.f5568k.s(str2) != WorkInfo.State.CANCELLED) {
                this.f5568k.i(WorkInfo.State.FAILED, str2);
            }
            listR.addAll(this.f5569l.b(str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean r(androidx.work.s.a aVar) {
        WorkInfo.State stateS = this.f5568k.s(this.f5560c);
        this.f5567j.W().a(this.f5560c);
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
        this.f5568k.i(WorkInfo.State.ENQUEUED, this.f5560c);
        this.f5568k.m(this.f5560c, this.f5565h.currentTimeMillis());
        this.f5568k.A(this.f5560c, this.f5558a.i());
        this.f5568k.c(this.f5560c, -1L);
        this.f5568k.h(this.f5560c, i10);
        return true;
    }

    private final boolean t() {
        this.f5568k.m(this.f5560c, this.f5565h.currentTimeMillis());
        this.f5568k.i(WorkInfo.State.ENQUEUED, this.f5560c);
        this.f5568k.u(this.f5560c);
        this.f5568k.A(this.f5560c, this.f5558a.i());
        this.f5568k.b(this.f5560c);
        this.f5568k.c(this.f5560c, -1L);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean u(int i10) {
        if (kotlin.jvm.internal.j.a(this.f5558a.f(), Boolean.TRUE)) {
            String str = q1.f5743a;
            androidx.work.t.e().a(str, "Worker " + this.f5558a.f15725c + " was interrupted. Backing off.");
            s(i10);
            return true;
        }
        WorkInfo.State stateS = this.f5568k.s(this.f5560c);
        if (stateS == null || stateS.b()) {
            String str2 = q1.f5743a;
            androidx.work.t.e().a(str2, "Status for " + this.f5560c + " is " + stateS + " ; not doing any work");
            return false;
        }
        String str3 = q1.f5743a;
        androidx.work.t.e().a(str3, "Status for " + this.f5560c + " is " + stateS + "; not doing any work and rescheduling for later execution");
        this.f5568k.i(WorkInfo.State.ENQUEUED, this.f5560c);
        this.f5568k.h(this.f5560c, i10);
        this.f5568k.c(this.f5560c, -1L);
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
                final boolean zIsEnabled = this.f5564g.o().isEnabled();
                final String strL = this.f5558a.l();
                if (zIsEnabled && strL != null) {
                    this.f5564g.o().d(strL, this.f5558a.hashCode());
                }
                int i13 = 0;
                if (((Boolean) this.f5567j.N(new Callable() { // from class: androidx.work.impl.m1
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return WorkerWrapper.w(this.f5726a);
                    }
                })).booleanValue()) {
                    return new b.c(i13, i12, fVar);
                }
                if (this.f5558a.o()) {
                    fVarA = this.f5558a.f15727e;
                } else {
                    androidx.work.k kVarB = this.f5564g.f().b(this.f5558a.f15726d);
                    if (kVarB == null) {
                        String str = q1.f5743a;
                        androidx.work.t.e().c(str, "Could not create Input Merger " + this.f5558a.f15726d);
                        return new b.a(objArr2 == true ? 1 : 0, i12, objArr == true ? 1 : 0);
                    }
                    fVarA = kVarB.a(kotlin.collections.k.Z(kotlin.collections.k.e(this.f5558a.f15727e), this.f5568k.x(this.f5560c)));
                }
                androidx.work.f fVar2 = fVarA;
                UUID uuidFromString = UUID.fromString(this.f5560c);
                List list = this.f5570m;
                WorkerParameters.a aVar = this.f5561d;
                n2.m0 m0Var = this.f5558a;
                WorkerParameters workerParameters2 = new WorkerParameters(uuidFromString, fVar2, list, aVar, m0Var.f15733k, m0Var.g(), this.f5564g.d(), this.f5564g.p(), this.f5563f, this.f5564g.r(), new androidx.work.impl.utils.s0(this.f5567j, this.f5563f), new androidx.work.impl.utils.q0(this.f5567j, this.f5566i, this.f5563f));
                final androidx.work.s sVarB = this.f5562e;
                if (sVarB == null) {
                    try {
                        sVarB = this.f5564g.r().b(this.f5559b, this.f5558a.f15725c, workerParameters2);
                    } catch (Throwable th) {
                        String str2 = q1.f5743a;
                        androidx.work.t.e().c(str2, "Could not create Worker " + this.f5558a.f15725c);
                        p0.a aVarS = this.f5564g.s();
                        if (aVarS != null) {
                            androidx.work.impl.utils.t0.a(aVarS, new androidx.work.m0(this.f5558a.f15725c, workerParameters2, th), q1.f5743a);
                        }
                        return new b.a(null, 1, 0 == true ? 1 : 0);
                    }
                }
                sVarB.i();
                kotlin.coroutines.d.b bVarA = workerWrapper$runWorker$1.getContext().a(u1.f15361f);
                kotlin.jvm.internal.j.c(bVarA);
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
                kotlin.jvm.internal.j.e(jVarB, "getForegroundUpdater(...)");
                Executor executorB = this.f5563f.b();
                kotlin.jvm.internal.j.e(executorB, "getMainThreadExecutor(...)");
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
                    String str3 = q1.f5743a;
                    androidx.work.t.e().d(str3, this.f5571n + " failed because it threw an exception/error", th);
                    aVarQ = this.f5564g.q();
                    if (aVarQ != null) {
                        androidx.work.impl.utils.t0.a(aVarQ, new androidx.work.m0(this.f5558a.f15725c, workerParameters, th), q1.f5743a);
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
                    String str4 = q1.f5743a;
                    androidx.work.t.e().d(str4, this.f5571n + " failed because it threw an exception/error", th);
                    aVarQ = this.f5564g.q();
                    if (aVarQ != null) {
                        androidx.work.impl.utils.t0.a(aVarQ, new androidx.work.m0(this.f5558a.f15725c, workerParameters, th), q1.f5743a);
                    }
                    return new b.a(null, 1, 0 == true ? 1 : 0);
                }
            }
            androidx.work.s.a aVar2 = (androidx.work.s.a) objG;
            kotlin.jvm.internal.j.c(aVar2);
            return new b.C0077b(aVar2);
        } catch (CancellationException e10) {
            String str5 = q1.f5743a;
            androidx.work.t.e().g(str5, this.f5571n + " was cancelled", e10);
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean w(WorkerWrapper workerWrapper) {
        n2.m0 m0Var = workerWrapper.f5558a;
        if (m0Var.f15724b != WorkInfo.State.ENQUEUED) {
            String str = q1.f5743a;
            androidx.work.t.e().a(str, workerWrapper.f5558a.f15725c + " is not in ENQUEUED state. Nothing more to do");
            return Boolean.TRUE;
        }
        if ((!m0Var.o() && !workerWrapper.f5558a.n()) || workerWrapper.f5565h.currentTimeMillis() >= workerWrapper.f5558a.c()) {
            return Boolean.FALSE;
        }
        androidx.work.t.e().a(q1.f5743a, "Delaying execution for " + workerWrapper.f5558a.f15725c + " because it is being executed before schedule.");
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m x(androidx.work.s sVar, boolean z10, String str, WorkerWrapper workerWrapper, Throwable th) {
        if (th instanceof WorkerStoppedException) {
            sVar.k(((WorkerStoppedException) th).a());
        }
        if (z10 && str != null) {
            workerWrapper.f5564g.o().c(str, workerWrapper.f5558a.hashCode());
        }
        return z7.m.f18844a;
    }

    private final boolean z(androidx.work.s.a aVar) {
        this.f5568k.i(WorkInfo.State.SUCCEEDED, this.f5560c);
        kotlin.jvm.internal.j.d(aVar, "null cannot be cast to non-null type androidx.work.ListenableWorker.Result.Success");
        androidx.work.f fVarC = ((androidx.work.s.a.c) aVar).c();
        kotlin.jvm.internal.j.e(fVarC, "getOutputData(...)");
        this.f5568k.k(this.f5560c, fVarC);
        long jCurrentTimeMillis = this.f5565h.currentTimeMillis();
        for (String str : this.f5569l.b(this.f5560c)) {
            if (this.f5568k.s(str) == WorkInfo.State.BLOCKED && this.f5569l.c(str)) {
                String str2 = q1.f5743a;
                androidx.work.t.e().f(str2, "Setting status to enqueued for " + str);
                this.f5568k.i(WorkInfo.State.ENQUEUED, str);
                this.f5568k.m(str, jCurrentTimeMillis);
            }
        }
        return false;
    }

    public final n2.z l() {
        return s1.a(this.f5558a);
    }

    public final n2.m0 m() {
        return this.f5558a;
    }

    public final void o(int i10) {
        this.f5572o.d(new WorkerStoppedException(i10));
    }

    public final ListenableFuture q() {
        return ListenableFutureKt.k(this.f5563f.a().f(JobKt__JobKt.b(null, 1, null)), null, new WorkerWrapper$launch$1(this, null), 2, null);
    }

    public final boolean y(androidx.work.s.a result) {
        kotlin.jvm.internal.j.f(result, "result");
        p(this.f5560c);
        androidx.work.f fVarC = ((androidx.work.s.a.C0084a) result).c();
        kotlin.jvm.internal.j.e(fVarC, "getOutputData(...)");
        this.f5568k.A(this.f5560c, this.f5558a.i());
        this.f5568k.k(this.f5560c, fVarC);
        return false;
    }
}
