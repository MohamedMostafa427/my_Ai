package com.google.android.play.core.appupdate;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private n f10735a;

    /* synthetic */ g(f fVar) {
    }

    public final e a() {
        n nVar = this.f10735a;
        if (nVar != null) {
            return new e0(nVar, null);
        }
        throw new IllegalStateException(String.valueOf(n.class.getCanonicalName()).concat(" must be set"));
    }

    public final g b(n nVar) {
        this.f10735a = nVar;
        return this;
    }
}
