package androidx.activity;

import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class SystemBarStyle {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Companion f441e = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m8.l f445d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public static /* synthetic */ SystemBarStyle b(Companion companion, int i10, int i11, m8.l lVar, int i12, Object obj) {
            if ((i12 & 4) != 0) {
                lVar = new m8.l() { // from class: androidx.activity.SystemBarStyle$Companion$auto$1
                    @Override // m8.l
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(Resources resources) {
                        kotlin.jvm.internal.k.f(resources, "resources");
                        return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
                    }
                };
            }
            return companion.a(i10, i11, lVar);
        }

        public final SystemBarStyle a(int i10, int i11, m8.l detectDarkMode) {
            kotlin.jvm.internal.k.f(detectDarkMode, "detectDarkMode");
            return new SystemBarStyle(i10, i11, 0, detectDarkMode, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ SystemBarStyle(int i10, int i11, int i12, m8.l lVar, kotlin.jvm.internal.f fVar) {
        this(i10, i11, i12, lVar);
    }

    public final m8.l a() {
        return this.f445d;
    }

    public final int b() {
        return this.f444c;
    }

    public final int c(boolean z10) {
        return z10 ? this.f443b : this.f442a;
    }

    public final int d(boolean z10) {
        if (this.f444c == 0) {
            return 0;
        }
        return z10 ? this.f443b : this.f442a;
    }

    private SystemBarStyle(int i10, int i11, int i12, m8.l lVar) {
        this.f442a = i10;
        this.f443b = i11;
        this.f444c = i12;
        this.f445d = lVar;
    }
}
