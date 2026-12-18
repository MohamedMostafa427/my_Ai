package androidx.work.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.work.ExistingWorkPolicy;
import androidx.work.WorkManager;
import androidx.work.impl.utils.ForceStopRunnable;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class e1 extends WorkManager {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f5670m = androidx.work.t.i("WorkManagerImpl");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static e1 f5671n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static e1 f5672o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Object f5673p = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f5674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.work.b f5675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WorkDatabase f5676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private o2.b f5677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List f5678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private s f5679g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private androidx.work.impl.utils.f0 f5680h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f5681i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private BroadcastReceiver.PendingResult f5682j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final l2.m f5683k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final kotlinx.coroutines.l0 f5684l;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a {
        static boolean a(Context context) {
            return context.isDeviceProtectedStorage();
        }
    }

    public e1(Context context, androidx.work.b bVar, o2.b bVar2, WorkDatabase workDatabase, List list, s sVar, l2.m mVar) {
        Context applicationContext = context.getApplicationContext();
        if (a.a(applicationContext)) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        androidx.work.t.h(new androidx.work.t.a(bVar.j()));
        this.f5674b = applicationContext;
        this.f5677e = bVar2;
        this.f5676d = workDatabase;
        this.f5679g = sVar;
        this.f5683k = mVar;
        this.f5675c = bVar;
        this.f5678f = list;
        kotlinx.coroutines.l0 l0VarF = WorkManagerImplExtKt.f(bVar2);
        this.f5684l = l0VarF;
        this.f5680h = new androidx.work.impl.utils.f0(this.f5676d);
        x.e(list, this.f5679g, bVar2.c(), this.f5676d, bVar);
        this.f5677e.d(new ForceStopRunnable(applicationContext, this));
        UnfinishedWorkListenerKt.c(l0VarF, this.f5674b, bVar, workDatabase);
    }

    public static void f(Context context, androidx.work.b bVar) {
        synchronized (f5673p) {
            try {
                e1 e1Var = f5671n;
                if (e1Var != null && f5672o != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (e1Var == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (f5672o == null) {
                        f5672o = WorkManagerImplExtKt.c(applicationContext, bVar);
                    }
                    f5671n = f5672o;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ z7.m g(e1 e1Var) {
        k2.k.a(e1Var.l());
        e1Var.t().X().C();
        x.f(e1Var.m(), e1Var.t(), e1Var.r());
        return z7.m.f18828a;
    }

    public static e1 n() {
        synchronized (f5673p) {
            try {
                e1 e1Var = f5671n;
                if (e1Var != null) {
                    return e1Var;
                }
                return f5672o;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static e1 o(Context context) {
        e1 e1VarN;
        synchronized (f5673p) {
            try {
                e1VarN = n();
                if (e1VarN == null) {
                    context.getApplicationContext();
                    throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return e1VarN;
    }

    @Override // androidx.work.WorkManager
    public androidx.work.w b(List list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        return new e0(this, list).b();
    }

    @Override // androidx.work.WorkManager
    public androidx.work.w d(String str, ExistingWorkPolicy existingWorkPolicy, List list) {
        return new e0(this, str, existingWorkPolicy, list).b();
    }

    public androidx.work.w h() {
        return androidx.work.impl.utils.j.j(this);
    }

    public androidx.work.w i(String str) {
        return androidx.work.impl.utils.j.t(str, this);
    }

    public androidx.work.w j(String str) {
        return androidx.work.impl.utils.j.p(str, this);
    }

    public androidx.work.w k(UUID uuid) {
        return androidx.work.impl.utils.j.m(uuid, this);
    }

    public Context l() {
        return this.f5674b;
    }

    public androidx.work.b m() {
        return this.f5675c;
    }

    public androidx.work.impl.utils.f0 p() {
        return this.f5680h;
    }

    public s q() {
        return this.f5679g;
    }

    public List r() {
        return this.f5678f;
    }

    public l2.m s() {
        return this.f5683k;
    }

    public WorkDatabase t() {
        return this.f5676d;
    }

    public ListenableFuture u(androidx.work.i0 i0Var) {
        return androidx.work.impl.utils.l0.c(this.f5676d, this.f5677e, i0Var);
    }

    public o2.b v() {
        return this.f5677e;
    }

    public void w() {
        synchronized (f5673p) {
            try {
                this.f5681i = true;
                BroadcastReceiver.PendingResult pendingResult = this.f5682j;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f5682j = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void x() {
        androidx.work.g0.a(m().o(), "ReschedulingWork", new m8.a() { // from class: androidx.work.impl.d1
            @Override // m8.a
            public final Object invoke() {
                return e1.g(this.f5658a);
            }
        });
    }

    public void y(BroadcastReceiver.PendingResult pendingResult) {
        synchronized (f5673p) {
            try {
                BroadcastReceiver.PendingResult pendingResult2 = this.f5682j;
                if (pendingResult2 != null) {
                    pendingResult2.finish();
                }
                this.f5682j = pendingResult;
                if (this.f5681i) {
                    pendingResult.finish();
                    this.f5682j = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void z(n2.z zVar, int i10) {
        this.f5677e.d(new androidx.work.impl.utils.m0(this.f5679g, new y(zVar), true, i10));
    }
}
