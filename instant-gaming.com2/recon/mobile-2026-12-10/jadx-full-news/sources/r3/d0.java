package r3;

import com.facebook.appevents.FlushResult;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f17090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FlushResult f17091b = FlushResult.SUCCESS;

    public final int a() {
        return this.f17090a;
    }

    public final FlushResult b() {
        return this.f17091b;
    }

    public final void c(int i10) {
        this.f17090a = i10;
    }

    public final void d(FlushResult flushResult) {
        kotlin.jvm.internal.k.f(flushResult, "<set-?>");
        this.f17091b = flushResult;
    }
}
