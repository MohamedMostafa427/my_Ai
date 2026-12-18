package androidx.work;

import android.content.Context;
import androidx.work.impl.e1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class WorkManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f5436a = new a(null);

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public enum UpdateResult {
        NOT_APPLIED,
        APPLIED_IMMEDIATELY,
        APPLIED_FOR_NEXT_RUN;


        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final /* synthetic */ f8.a f5441i = kotlin.enums.a.a(a());
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public WorkManager a(Context context) {
            kotlin.jvm.internal.j.f(context, "context");
            e1 e1VarO = e1.o(context);
            kotlin.jvm.internal.j.e(e1VarO, "getInstance(...)");
            return e1VarO;
        }

        public void b(Context context, b configuration) {
            kotlin.jvm.internal.j.f(context, "context");
            kotlin.jvm.internal.j.f(configuration, "configuration");
            e1.f(context, configuration);
        }

        private a() {
        }
    }

    public static WorkManager e(Context context) {
        return f5436a.a(context);
    }

    public static void f(Context context, b bVar) {
        f5436a.b(context, bVar);
    }

    public final w a(j0 request) {
        kotlin.jvm.internal.j.f(request, "request");
        return b(kotlin.collections.k.e(request));
    }

    public abstract w b(List list);

    public w c(String uniqueWorkName, ExistingWorkPolicy existingWorkPolicy, v request) {
        kotlin.jvm.internal.j.f(uniqueWorkName, "uniqueWorkName");
        kotlin.jvm.internal.j.f(existingWorkPolicy, "existingWorkPolicy");
        kotlin.jvm.internal.j.f(request, "request");
        return d(uniqueWorkName, existingWorkPolicy, kotlin.collections.k.e(request));
    }

    public abstract w d(String str, ExistingWorkPolicy existingWorkPolicy, List list);
}
