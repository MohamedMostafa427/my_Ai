package r3;

import com.facebook.appevents.FlushResult;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f17106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FlushResult f17107b = FlushResult.SUCCESS;

    public final int a() {
        return this.f17106a;
    }

    public final FlushResult b() {
        return this.f17107b;
    }

    public final void c(int i10) {
        this.f17106a = i10;
    }

    public final void d(FlushResult flushResult) {
        kotlin.jvm.internal.j.f(flushResult, "<set-?>");
        this.f17107b = flushResult;
    }
}
