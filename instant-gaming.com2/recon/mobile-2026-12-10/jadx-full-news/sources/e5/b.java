package e5;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.zip.Adler32;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class b implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f13113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f5.d f13114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SchedulerConfig f13115c;

    public b(Context context, f5.d dVar, SchedulerConfig schedulerConfig) {
        this.f13113a = context;
        this.f13114b = dVar;
        this.f13115c = schedulerConfig;
    }

    private boolean d(JobScheduler jobScheduler, int i10, int i11) {
        for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
            int i12 = jobInfo.getExtras().getInt("attemptNumber");
            if (jobInfo.getId() == i10) {
                if (i12 >= i11) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // e5.u
    public void a(x4.p pVar, int i10) {
        b(pVar, i10, false);
    }

    @Override // e5.u
    public void b(x4.p pVar, int i10, boolean z10) {
        ComponentName componentName = new ComponentName(this.f13113a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f13113a.getSystemService("jobscheduler");
        int iC = c(pVar);
        if (!z10 && d(jobScheduler, iC, i10)) {
            b5.a.a("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", pVar);
            return;
        }
        long jM0 = this.f13114b.m0(pVar);
        JobInfo.Builder builderC = this.f13115c.c(new JobInfo.Builder(iC, componentName), pVar.d(), jM0, i10);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i10);
        persistableBundle.putString("backendName", pVar.b());
        persistableBundle.putInt("priority", i5.a.a(pVar.d()));
        if (pVar.c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(pVar.c(), 0));
        }
        builderC.setExtras(persistableBundle);
        b5.a.b("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", pVar, Integer.valueOf(iC), Long.valueOf(this.f13115c.g(pVar.d(), jM0, i10)), Long.valueOf(jM0), Integer.valueOf(i10));
        jobScheduler.schedule(builderC.build());
    }

    int c(x4.p pVar) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f13113a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(pVar.b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(i5.a.a(pVar.d())).array());
        if (pVar.c() != null) {
            adler32.update(pVar.c());
        }
        return (int) adler32.getValue();
    }
}
