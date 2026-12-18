package k2;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f14312a = new a();

    private a() {
    }

    public final List a(JobScheduler jobScheduler) {
        kotlin.jvm.internal.j.f(jobScheduler, "jobScheduler");
        List<JobInfo> allPendingJobs = jobScheduler.getAllPendingJobs();
        kotlin.jvm.internal.j.e(allPendingJobs, "getAllPendingJobs(...)");
        return allPendingJobs;
    }
}
