package androidx.window.layout;

import android.app.Activity;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class WindowInfoTrackerImpl implements u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f5339d = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z f5340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t f5341c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    public WindowInfoTrackerImpl(z windowMetricsCalculator, t windowBackend) {
        kotlin.jvm.internal.k.f(windowMetricsCalculator, "windowMetricsCalculator");
        kotlin.jvm.internal.k.f(windowBackend, "windowBackend");
        this.f5340b = windowMetricsCalculator;
        this.f5341c = windowBackend;
    }

    @Override // androidx.window.layout.u
    public kotlinx.coroutines.flow.b b(Activity activity) {
        kotlin.jvm.internal.k.f(activity, "activity");
        return kotlinx.coroutines.flow.d.p(new WindowInfoTrackerImpl$windowLayoutInfo$1(this, activity, null));
    }
}
