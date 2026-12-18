package androidx.work;

import android.content.Context;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class WorkManagerInitializer implements d2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f5442a = t.i("WrkMgrInitializer");

    @Override // d2.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public WorkManager a(Context context) {
        t.e().a(f5442a, "Initializing WorkManager with default configuration.");
        WorkManager.f(context, new b.a().a());
        return WorkManager.e(context);
    }

    @Override // d2.a
    public List dependencies() {
        return Collections.EMPTY_LIST;
    }
}
