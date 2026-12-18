package androidx.work;

import android.content.Context;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class WorkManagerInitializer implements d2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f5447a = t.i("WrkMgrInitializer");

    @Override // d2.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public WorkManager a(Context context) {
        t.e().a(f5447a, "Initializing WorkManager with default configuration.");
        WorkManager.f(context, new b.a().a());
        return WorkManager.e(context);
    }

    @Override // d2.a
    public List dependencies() {
        return Collections.EMPTY_LIST;
    }
}
