package androidx.activity;

import android.window.BackEvent;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f442a = new a();

    private a() {
    }

    public final float a(BackEvent backEvent) {
        kotlin.jvm.internal.j.f(backEvent, "backEvent");
        return backEvent.getProgress();
    }

    public final int b(BackEvent backEvent) {
        kotlin.jvm.internal.j.f(backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    public final float c(BackEvent backEvent) {
        kotlin.jvm.internal.j.f(backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    public final float d(BackEvent backEvent) {
        kotlin.jvm.internal.j.f(backEvent, "backEvent");
        return backEvent.getTouchY();
    }
}
