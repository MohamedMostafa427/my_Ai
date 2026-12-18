package j4;

import com.facebook.internal.FeatureManager;
import com.facebook.z;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f14131a = new e();

    private e() {
    }

    public static final void d() {
        if (z.q()) {
            FeatureManager.a(FeatureManager.Feature.CrashReport, new FeatureManager.a() { // from class: j4.b
                @Override // com.facebook.internal.FeatureManager.a
                public final void a(boolean z10) {
                    e.e(z10);
                }
            });
            FeatureManager.a(FeatureManager.Feature.ErrorReport, new FeatureManager.a() { // from class: j4.c
                @Override // com.facebook.internal.FeatureManager.a
                public final void a(boolean z10) {
                    e.f(z10);
                }
            });
            FeatureManager.a(FeatureManager.Feature.AnrReport, new FeatureManager.a() { // from class: j4.d
                @Override // com.facebook.internal.FeatureManager.a
                public final void a(boolean z10) {
                    e.g(z10);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(boolean z10) {
        if (z10) {
            l4.c.f15470b.c();
            if (FeatureManager.g(FeatureManager.Feature.CrashShield)) {
                com.facebook.internal.instrument.a.b();
                m4.a.a();
            }
            if (FeatureManager.g(FeatureManager.Feature.ThreadCheck)) {
                o4.a.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(boolean z10) {
        if (z10) {
            n4.e.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(boolean z10) {
        if (z10) {
            k4.e.c();
        }
    }
}
