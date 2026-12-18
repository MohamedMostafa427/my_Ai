package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.net.Network;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.PersistableBundle;
import androidx.work.WorkerParameters;
import androidx.work.impl.a1;
import androidx.work.impl.c1;
import androidx.work.impl.e;
import androidx.work.impl.e1;
import androidx.work.impl.s;
import androidx.work.impl.y;
import androidx.work.impl.z;
import androidx.work.t;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class SystemJobService extends JobService implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f5597i = t.i("SystemJobService");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e1 f5598a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f5599c = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final z f5600e = z.d(false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a1 f5601h;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a {
        static String[] a(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentAuthorities();
        }

        static Uri[] b(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentUris();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class b {
        static Network a(JobParameters jobParameters) {
            return jobParameters.getNetwork();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class c {
        static int a(JobParameters jobParameters) {
            return SystemJobService.b(jobParameters.getStopReason());
        }
    }

    private static void a(String str) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    static int b(int i10) {
        switch (i10) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return i10;
            default:
                return -512;
        }
    }

    private static n2.z d(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new n2.z(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // androidx.work.impl.e
    public void c(n2.z zVar, boolean z10) {
        a("onExecuted");
        t.e().a(f5597i, zVar.b() + " executed on JobScheduler");
        JobParameters jobParameters = (JobParameters) this.f5599c.remove(zVar);
        this.f5600e.c(zVar);
        if (jobParameters != null) {
            jobFinished(jobParameters, z10);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            e1 e1VarO = e1.o(getApplicationContext());
            this.f5598a = e1VarO;
            s sVarQ = e1VarO.q();
            this.f5601h = new c1(sVarQ, this.f5598a.v());
            sVarQ.e(this);
        } catch (IllegalStateException e10) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e10);
            }
            t.e().k(f5597i, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        e1 e1Var = this.f5598a;
        if (e1Var != null) {
            e1Var.q().m(this);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        a("onStartJob");
        if (this.f5598a == null) {
            t.e().a(f5597i, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        n2.z zVarD = d(jobParameters);
        if (zVarD == null) {
            t.e().c(f5597i, "WorkSpec id not found!");
            return false;
        }
        if (this.f5599c.containsKey(zVarD)) {
            t.e().a(f5597i, "Job is already being executed by SystemJobService: " + zVarD);
            return false;
        }
        t.e().a(f5597i, "onStartJob for " + zVarD);
        this.f5599c.put(zVarD, jobParameters);
        int i10 = Build.VERSION.SDK_INT;
        WorkerParameters.a aVar = new WorkerParameters.a();
        if (a.b(jobParameters) != null) {
            aVar.f5461b = Arrays.asList(a.b(jobParameters));
        }
        if (a.a(jobParameters) != null) {
            aVar.f5460a = Arrays.asList(a.a(jobParameters));
        }
        if (i10 >= 28) {
            aVar.f5462c = b.a(jobParameters);
        }
        this.f5601h.a(this.f5600e.b(zVarD), aVar);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        a("onStopJob");
        if (this.f5598a == null) {
            t.e().a(f5597i, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        n2.z zVarD = d(jobParameters);
        if (zVarD == null) {
            t.e().c(f5597i, "WorkSpec id not found!");
            return false;
        }
        t.e().a(f5597i, "onStopJob for " + zVarD);
        this.f5599c.remove(zVarD);
        y yVarC = this.f5600e.c(zVarD);
        if (yVarC != null) {
            this.f5601h.d(yVarC, Build.VERSION.SDK_INT >= 31 ? c.a(jobParameters) : -512);
        }
        return !this.f5598a.q().j(zVarD.b());
    }
}
