package x4;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class k implements z4.b {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final k f18246a = new k();
    }

    public static k a() {
        return a.f18246a;
    }

    public static Executor b() {
        return (Executor) z4.d.d(j.a());
    }

    @Override // y7.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Executor get() {
        return b();
    }
}
