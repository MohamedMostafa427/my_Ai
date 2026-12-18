package com.google.android.play.core.assetpacks;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private j4 f10921a;

    /* synthetic */ i1(j1 j1Var) {
    }

    public final c a() {
        j4 j4Var = this.f10921a;
        if (j4Var != null) {
            return new h1(j4Var, null);
        }
        throw new IllegalStateException(String.valueOf(j4.class.getCanonicalName()).concat(" must be set"));
    }

    public final i1 b(j4 j4Var) {
        this.f10921a = j4Var;
        return this;
    }
}
