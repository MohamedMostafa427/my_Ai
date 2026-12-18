package androidx.activity;

import android.window.BackEvent;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f447a = new a();

    private a() {
    }

    public final float a(BackEvent backEvent) {
        kotlin.jvm.internal.k.f(backEvent, "backEvent");
        return backEvent.getProgress();
    }

    public final int b(BackEvent backEvent) {
        kotlin.jvm.internal.k.f(backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    public final float c(BackEvent backEvent) {
        kotlin.jvm.internal.k.f(backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    public final float d(BackEvent backEvent) {
        kotlin.jvm.internal.k.f(backEvent, "backEvent");
        return backEvent.getTouchY();
    }
}
