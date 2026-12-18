package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public interface u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f5386a = a.f5387a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f5387a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String f5388b = kotlin.jvm.internal.m.b(u.class).b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static v f5389c = l.f5348a;

        private a() {
        }

        public final u a(Context context) {
            kotlin.jvm.internal.k.f(context, "context");
            return f5389c.a(new WindowInfoTrackerImpl(c0.f5343a, b(context)));
        }

        public final t b(Context context) {
            kotlin.jvm.internal.k.f(context, "context");
            n nVar = null;
            try {
                WindowLayoutComponent windowLayoutComponentM = SafeWindowLayoutComponentProvider.f5310a.m();
                if (windowLayoutComponentM != null) {
                    nVar = new n(windowLayoutComponentM);
                }
            } catch (Throwable unused) {
            }
            return nVar == null ? r.f5374c.a(context) : nVar;
        }
    }

    static u a(Context context) {
        return f5386a.a(context);
    }

    kotlinx.coroutines.flow.b b(Activity activity);
}
