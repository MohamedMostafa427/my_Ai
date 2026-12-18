package com.google.firebase.perf.injection.modules;

import com.google.firebase.perf.session.SessionManager;
import x7.b;
import x7.c;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
