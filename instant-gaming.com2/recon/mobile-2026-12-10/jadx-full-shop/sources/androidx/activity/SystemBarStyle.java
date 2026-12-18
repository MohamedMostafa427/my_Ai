package androidx.activity;

import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class SystemBarStyle {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Companion f436e = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m8.l f440d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
                        kotlin.jvm.internal.j.f(resources, "resources");
                        return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
                    }
                };
            }
            return companion.a(i10, i11, lVar);
        }

        public final SystemBarStyle a(int i10, int i11, m8.l detectDarkMode) {
            kotlin.jvm.internal.j.f(detectDarkMode, "detectDarkMode");
            return new SystemBarStyle(i10, i11, 0, detectDarkMode, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ SystemBarStyle(int i10, int i11, int i12, m8.l lVar, kotlin.jvm.internal.f fVar) {
        this(i10, i11, i12, lVar);
    }

    public final m8.l a() {
        return this.f440d;
    }

    public final int b() {
        return this.f439c;
    }

    public final int c(boolean z10) {
        return z10 ? this.f438b : this.f437a;
    }

    public final int d(boolean z10) {
        if (this.f439c == 0) {
            return 0;
        }
        return z10 ? this.f438b : this.f437a;
    }

    private SystemBarStyle(int i10, int i11, int i12, m8.l lVar) {
        this.f437a = i10;
        this.f438b = i11;
        this.f439c = i12;
        this.f440d = lVar;
    }
}
