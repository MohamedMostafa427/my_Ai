package androidx.core.app;

import android.content.res.Configuration;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f2743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Configuration f2744b;

    public j(boolean z10) {
        this.f2743a = z10;
    }

    public final boolean a() {
        return this.f2743a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j(boolean z10, Configuration newConfig) {
        this(z10);
        kotlin.jvm.internal.k.f(newConfig, "newConfig");
        this.f2744b = newConfig;
    }
}
