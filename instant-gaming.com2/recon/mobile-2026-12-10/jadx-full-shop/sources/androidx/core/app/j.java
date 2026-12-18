package androidx.core.app;

import android.content.res.Configuration;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f2738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Configuration f2739b;

    public j(boolean z10) {
        this.f2738a = z10;
    }

    public final boolean a() {
        return this.f2738a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j(boolean z10, Configuration newConfig) {
        this(z10);
        kotlin.jvm.internal.j.f(newConfig, "newConfig");
        this.f2739b = newConfig;
    }
}
