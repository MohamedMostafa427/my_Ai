package k2;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.impl.u;
import androidx.work.impl.utils.r;
import androidx.work.t;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import n2.m0;
import n2.n0;
import n2.s1;
import n2.y;
import n2.z;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class k implements u {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f14320j = t.i("SystemJobScheduler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f14321a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final JobScheduler f14322c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f14323e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final WorkDatabase f14324h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final androidx.work.b f14325i;

    public k(Context context, WorkDatabase workDatabase, androidx.work.b bVar) {
        this(context, workDatabase, bVar, d.c(context), new i(context, bVar.a(), bVar.t()));
    }

    public static void a(Context context) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.c(context).cancelAll();
        }
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List listG = g(context, jobScheduler);
        if (listG == null || listG.isEmpty()) {
            return;
        }
        Iterator it = listG.iterator();
        while (it.hasNext()) {
            c(jobScheduler, ((JobInfo) it.next()).getId());
        }
    }

    private static void c(JobScheduler jobScheduler, int i10) {
        try {
            jobScheduler.cancel(i10);
        } catch (Throwable th) {
            t.e().d(f14320j, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i10)), th);
        }
    }

    private static List f(Context context, JobScheduler jobScheduler, String str) {
        List<JobInfo> listG = g(context, jobScheduler);
        if (listG == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : listG) {
            z zVarH = h(jobInfo);
            if (zVarH != null && str.equals(zVarH.b())) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    static List g(Context context, JobScheduler jobScheduler) {
        List<JobInfo> listB = d.b(jobScheduler);
        if (listB == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(listB.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : listB) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    private static z h(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new z(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public static boolean i(Context context, WorkDatabase workDatabase) {
        JobScheduler jobSchedulerC = d.c(context);
        List<JobInfo> listG = g(context, jobSchedulerC);
        List listA = workDatabase.U().a();
        boolean z10 = false;
        HashSet hashSet = new HashSet(listG != null ? listG.size() : 0);
        if (listG != null && !listG.isEmpty()) {
            for (JobInfo jobInfo : listG) {
                z zVarH = h(jobInfo);
                if (zVarH != null) {
                    hashSet.add(zVarH.b());
                } else {
                    c(jobSchedulerC, jobInfo.getId());
                }
            }
        }
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            if (!hashSet.contains((String) it.next())) {
                t.e().a(f14320j, "Reconciling jobs");
                z10 = true;
                break;
            }
        }
        if (!z10) {
            return z10;
        }
        workDatabase.h();
        try {
            n0 n0VarX = workDatabase.X();
            Iterator it2 = listA.iterator();
            while (it2.hasNext()) {
                n0VarX.c((String) it2.next(), -1L);
            }
            workDatabase.P();
            return z10;
        } finally {
            workDatabase.p();
        }
    }

    @Override // androidx.work.impl.u
    public void b(m0... m0VarArr) {
        r rVar = new r(this.f14324h);
        for (m0 m0Var : m0VarArr) {
            this.f14324h.h();
            try {
                m0 m0VarT = this.f14324h.X().t(m0Var.f15723a);
                if (m0VarT == null) {
                    t.e().k(f14320j, "Skipping scheduling " + m0Var.f15723a + " because it's no longer in the DB");
                    this.f14324h.P();
                } else if (m0VarT.f15724b != WorkInfo.State.ENQUEUED) {
                    t.e().k(f14320j, "Skipping scheduling " + m0Var.f15723a + " because it is no longer enqueued");
                    this.f14324h.P();
                } else {
                    z zVarA = s1.a(m0Var);
                    n2.r rVarC = this.f14324h.U().c(zVarA);
                    int iB = rVarC != null ? rVarC.f15791c : rVar.b(this.f14325i.i(), this.f14325i.g());
                    if (rVarC == null) {
                        this.f14324h.U().b(y.a(zVarA, iB));
                    }
                    j(m0Var, iB);
                    this.f14324h.P();
                }
                this.f14324h.p();
            } catch (Throwable th) {
                this.f14324h.p();
                throw th;
            }
        }
    }

    @Override // androidx.work.impl.u
    public boolean d() {
        return true;
    }

    @Override // androidx.work.impl.u
    public void e(String str) {
        List listF = f(this.f14321a, this.f14322c, str);
        if (listF == null || listF.isEmpty()) {
            return;
        }
        Iterator it = listF.iterator();
        while (it.hasNext()) {
            c(this.f14322c, ((Integer) it.next()).intValue());
        }
        this.f14324h.U().d(str);
    }

    public void j(m0 m0Var, int i10) {
        JobInfo jobInfoA = this.f14323e.a(m0Var, i10);
        t tVarE = t.e();
        String str = f14320j;
        tVarE.a(str, "Scheduling work ID " + m0Var.f15723a + "Job ID " + i10);
        try {
            if (this.f14322c.schedule(jobInfoA) == 0) {
                t.e().k(str, "Unable to schedule work ID " + m0Var.f15723a);
                if (m0Var.f15739q && m0Var.f15740r == OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    m0Var.f15739q = false;
                    t.e().a(str, String.format("Scheduling a non-expedited job (work ID %s)", m0Var.f15723a));
                    j(m0Var, i10);
                }
            }
        } catch (IllegalStateException e10) {
            String strA = d.a(this.f14321a, this.f14324h, this.f14325i);
            t.e().c(f14320j, strA);
            IllegalStateException illegalStateException = new IllegalStateException(strA, e10);
            p0.a aVarM = this.f14325i.m();
            if (aVarM == null) {
                throw illegalStateException;
            }
            aVarM.accept(illegalStateException);
        } catch (Throwable th) {
            t.e().d(f14320j, "Unable to schedule " + m0Var, th);
        }
    }

    public k(Context context, WorkDatabase workDatabase, androidx.work.b bVar, JobScheduler jobScheduler, i iVar) {
        this.f14321a = context;
        this.f14322c = jobScheduler;
        this.f14323e = iVar;
        this.f14324h = workDatabase;
        this.f14325i = bVar;
    }
}
