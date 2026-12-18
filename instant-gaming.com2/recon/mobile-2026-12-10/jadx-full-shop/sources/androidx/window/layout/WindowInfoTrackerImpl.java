package androidx.window.layout;

import android.app.Activity;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class WindowInfoTrackerImpl implements u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f5334d = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z f5335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t f5336c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    public WindowInfoTrackerImpl(z windowMetricsCalculator, t windowBackend) {
        kotlin.jvm.internal.j.f(windowMetricsCalculator, "windowMetricsCalculator");
        kotlin.jvm.internal.j.f(windowBackend, "windowBackend");
        this.f5335b = windowMetricsCalculator;
        this.f5336c = windowBackend;
    }

    @Override // androidx.window.layout.u
    public kotlinx.coroutines.flow.b b(Activity activity) {
        kotlin.jvm.internal.j.f(activity, "activity");
        return kotlinx.coroutines.flow.d.p(new WindowInfoTrackerImpl$windowLayoutInfo$1(this, activity, null));
    }
}
