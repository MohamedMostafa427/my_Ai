package com.google.android.play.core.appupdate;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private n f10721a;

    /* synthetic */ g(f fVar) {
    }

    public final e a() {
        n nVar = this.f10721a;
        if (nVar != null) {
            return new e0(nVar, null);
        }
        throw new IllegalStateException(String.valueOf(n.class.getCanonicalName()).concat(" must be set"));
    }

    public final g b(n nVar) {
        this.f10721a = nVar;
        return this;
    }
}
