package com.google.firebase.perf.injection.modules;

import com.google.firebase.perf.session.SessionManager;
import x7.b;
import x7.c;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class FirebasePerformanceModule_ProvidesSessionManagerFactory implements c {
    private final FirebasePerformanceModule module;

    private FirebasePerformanceModule_ProvidesSessionManagerFactory(FirebasePerformanceModule firebasePerformanceModule) {
        this.module = firebasePerformanceModule;
    }

    public static FirebasePerformanceModule_ProvidesSessionManagerFactory create(FirebasePerformanceModule firebasePerformanceModule) {
        return new FirebasePerformanceModule_ProvidesSessionManagerFactory(firebasePerformanceModule);
    }

    public static SessionManager providesSessionManager(FirebasePerformanceModule firebasePerformanceModule) {
        return (SessionManager) b.c(firebasePerformanceModule.providesSessionManager());
    }

    @Override // y7.a
    public SessionManager get() {
        return providesSessionManager(this.module);
    }
}
