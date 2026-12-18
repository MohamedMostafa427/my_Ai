package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public interface u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f5381a = a.f5382a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f5382a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String f5383b = kotlin.jvm.internal.l.b(u.class).b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static v f5384c = l.f5343a;

        private a() {
        }

        public final u a(Context context) {
            kotlin.jvm.internal.j.f(context, "context");
            return f5384c.a(new WindowInfoTrackerImpl(c0.f5338a, b(context)));
        }

        public final t b(Context context) {
            kotlin.jvm.internal.j.f(context, "context");
            n nVar = null;
            try {
                WindowLayoutComponent windowLayoutComponentM = SafeWindowLayoutComponentProvider.f5305a.m();
                if (windowLayoutComponentM != null) {
                    nVar = new n(windowLayoutComponentM);
                }
            } catch (Throwable unused) {
            }
            return nVar == null ? r.f5369c.a(context) : nVar;
        }
    }

    static u a(Context context) {
        return f5381a.a(context);
    }

    kotlinx.coroutines.flow.b b(Activity activity);
}
