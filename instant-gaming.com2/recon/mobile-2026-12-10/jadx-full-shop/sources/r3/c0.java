package r3;

import com.facebook.appevents.gps.ara.GpsAraTriggersManager;
import com.facebook.appevents.gps.topics.GpsTopicsManager;
import com.facebook.appevents.integrity.ProtectedModeManager;
import com.facebook.appevents.ml.ModelManager;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.FetchedAppSettingsManager;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c0 f17104a = new c0();

    private c0() {
    }

    public static final void a() {
        if (m4.a.c(c0.class)) {
            return;
        }
        try {
            FetchedAppSettingsManager.d(new a());
        } catch (Throwable th) {
            m4.a.b(th, c0.class);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements FetchedAppSettingsManager.a {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void A(boolean z10) {
            if (z10) {
                GpsTopicsManager.a();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void B(boolean z10) {
            if (z10) {
                z3.h.b();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void C(boolean z10) {
            if (z10) {
                ModelManager.f();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void D(boolean z10) {
            if (z10) {
                v3.a.a();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void E(boolean z10) {
            if (z10) {
                z3.a.a();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void F(boolean z10) {
            if (z10) {
                com.facebook.appevents.iap.j.a();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void G(boolean z10) {
            if (z10) {
                z3.g.b();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void H(boolean z10) {
            if (z10) {
                ProtectedModeManager.b();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void I(boolean z10) {
            if (z10) {
                z3.d.a();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void J(boolean z10) {
            if (z10) {
                z3.b.a();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void t(boolean z10) {
            if (z10) {
                s3.b.b();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void u(boolean z10) {
            if (z10) {
                d4.a.a();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void v(boolean z10) {
            if (z10) {
                z3.e.a();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void w(boolean z10) {
            if (z10) {
                z3.f.a();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void x(boolean z10) {
            if (z10) {
                com.facebook.appevents.cloudbridge.b.b();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void y(boolean z10) {
            if (z10) {
                GpsAraTriggersManager.e();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void z(boolean z10) {
            if (z10) {
                x3.c0.c();
            }
        }

        @Override // com.facebook.internal.FetchedAppSettingsManager.a
        public void b(com.facebook.internal.s sVar) {
            FeatureManager.a(FeatureManager.Feature.AAM, new FeatureManager.a() { // from class: r3.l
                @Override // com.facebook.internal.FeatureManager.a
                public final void a(boolean z10) {
                    c0.a.t(z10);
                }
            });
            FeatureManager.a(FeatureManager.Feature.RestrictiveDataFiltering, new FeatureManager.a() { // from class: r3.a0
                @Override // com.facebook.internal.FeatureManager.a
                public final void a(boolean z10) {
                    c0.a.u(z10);
                }
            });
            FeatureManager.a(FeatureManager.Feature.PrivacyProtection, new FeatureManager.a() { // from class: r3.b0
                @Override // com.facebook.internal.FeatureManager.a
                public final void a(boolean z10) {
                    c0.a.C(z10);
                }
            });
            FeatureManager.a(FeatureManager.Feature.EventDeactivation, new FeatureManager.a() { // from class: r3.m
                @Override // com.facebook.internal.FeatureManager.a
                public final void a(boolean z10) {
                    c0.a.D(z10);
                }
            });
            FeatureManager.a(FeatureManager.Feature.BannedParamFiltering, new FeatureManager.a() { // from class: r3.n
                @Override // com.facebook.internal.FeatureManager.a
                public final void a(boolean z10) {
                    c0.a.E(z10);
                }
            });
            FeatureManager.a(FeatureManager.Feature.IapLogging, new FeatureManager.a() { // from class: r3.o
                @Override // com.facebook.internal.FeatureManager.a
                public final void a(boolean z10) {
                    c0.a.F(z10);
                }
            });
            FeatureManager.a(FeatureManager.Feature.StdParamEnforcement, new FeatureManager.a() { // from class: r3.p
                @Override // com.facebook.internal.FeatureManager.a
                public final void a(boolean z10) {
                    c0.a.G(z10);
                }
            });
            FeatureManager.a(FeatureManager.Feature.ProtectedMode, new FeatureManager.a() { // from class: r3.q
                @Override // com.facebook.internal.FeatureManager.a
                public final void a(boolean z10) {
                    c0.a.H(z10);
                }
            });
            FeatureManager.a(FeatureManager.Feature.MACARuleMatching, new FeatureManager.a() { // from class: r3.r
                @Override // com.facebook.internal.FeatureManager.a
                public final void a(boolean z10) {
                    c0.a.I(z10);
                }
            });
            FeatureManager.a(FeatureManager.Feature.BlocklistEvents, new FeatureManager.a() { // from class: r3.s
                @Override // com.facebook.internal.FeatureManager.a
                public final void a(boolean z10) {
                    c0.a.J(z10);
                }
            });
            FeatureManager.a(FeatureManager.Feature.FilterRedactedEvents, new FeatureManager.a() { // from class: r3.t
                @Override // com.facebook.internal.FeatureManager.a
                public final void a(boolean z10) {
                    c0.a.v(z10);
                }
            });
            FeatureManager.a(FeatureManager.Feature.FilterSensitiveParams, new FeatureManager.a() { // from class: r3.u
                @Override // com.facebook.internal.FeatureManager.a
                public final void a(boolean z10) {
                    c0.a.w(z10);
                }
            });
            FeatureManager.a(FeatureManager.Feature.CloudBridge, new FeatureManager.a() { // from class: r3.v
                @Override // com.facebook.internal.FeatureManager.a
                public final void a(boolean z10) {
                    c0.a.x(z10);
                }
            });
            FeatureManager.a(FeatureManager.Feature.GPSARATriggers, new FeatureManager.a() { // from class: r3.w
                @Override // com.facebook.internal.FeatureManager.a
                public final void a(boolean z10) {
                    c0.a.y(z10);
                }
            });
            FeatureManager.a(FeatureManager.Feature.GPSPACAProcessing, new FeatureManager.a() { // from class: r3.x
                @Override // com.facebook.internal.FeatureManager.a
                public final void a(boolean z10) {
                    c0.a.z(z10);
                }
            });
            FeatureManager.a(FeatureManager.Feature.GPSTopicsObservation, new FeatureManager.a() { // from class: r3.y
                @Override // com.facebook.internal.FeatureManager.a
                public final void a(boolean z10) {
                    c0.a.A(z10);
                }
            });
            FeatureManager.a(FeatureManager.Feature.VVP, new FeatureManager.a() { // from class: r3.z
                @Override // com.facebook.internal.FeatureManager.a
                public final void a(boolean z10) {
                    c0.a.B(z10);
                }
            });
        }

        @Override // com.facebook.internal.FetchedAppSettingsManager.a
        public void a() {
        }
    }
}
