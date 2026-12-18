package k2;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f14295a = new a();

    private a() {
    }

    public final List a(JobScheduler jobScheduler) {
        kotlin.jvm.internal.k.f(jobScheduler, "jobScheduler");
        List<JobInfo> allPendingJobs = jobScheduler.getAllPendingJobs();
        kotlin.jvm.internal.k.e(allPendingJobs, "getAllPendingJobs(...)");
        return allPendingJobs;
    }
}
