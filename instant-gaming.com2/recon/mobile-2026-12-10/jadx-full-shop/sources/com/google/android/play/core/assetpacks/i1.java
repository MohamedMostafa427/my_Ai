package com.google.android.play.core.assetpacks;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private j4 f10935a;

    /* synthetic */ i1(j1 j1Var) {
    }

    public final c a() {
        j4 j4Var = this.f10935a;
        if (j4Var != null) {
            return new h1(j4Var, null);
        }
        throw new IllegalStateException(String.valueOf(j4.class.getCanonicalName()).concat(" must be set"));
    }

    public final i1 b(j4 j4Var) {
        this.f10935a = j4Var;
        return this;
    }
}
