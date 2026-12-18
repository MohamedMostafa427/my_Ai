package k2;

import android.app.job.JobInfo;
import android.net.NetworkRequest;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static final void a(JobInfo.Builder builder, NetworkRequest networkRequest) {
        kotlin.jvm.internal.k.f(builder, "builder");
        builder.setRequiredNetwork(networkRequest);
    }
}
