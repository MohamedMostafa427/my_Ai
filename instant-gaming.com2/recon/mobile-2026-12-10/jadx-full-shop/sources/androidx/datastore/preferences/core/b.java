package androidx.datastore.preferences.core;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f3061a;

    public b(boolean z10) {
        this.f3061a = new AtomicBoolean(z10);
    }

    public final boolean a() {
        return this.f3061a.get();
    }

    public final void b(boolean z10) {
        this.f3061a.set(z10);
    }
}
