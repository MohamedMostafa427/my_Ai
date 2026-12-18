package com.google.android.play.core.appupdate;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class a {
        public abstract d a();

        public abstract a b(boolean z10);
    }

    public static d c(int i10) {
        return d(i10).a();
    }

    public static a d(int i10) {
        a0 a0Var = new a0();
        a0Var.c(i10);
        a0Var.b(false);
        return a0Var;
    }

    public abstract boolean a();

    public abstract int b();
}
