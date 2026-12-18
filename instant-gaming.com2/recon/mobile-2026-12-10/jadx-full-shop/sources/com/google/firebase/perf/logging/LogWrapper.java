package com.google.firebase.perf.logging;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
class LogWrapper {
    private static final String LOG_TAG = "FirebasePerformance";
    private static LogWrapper instance;

    private LogWrapper() {
    }

    public static synchronized LogWrapper getInstance() {
        try {
            if (instance == null) {
                instance = new LogWrapper();
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    void d(String str) {
    }

    void e(String str) {
    }

    void i(String str) {
    }

    void v(String str) {
    }

    void w(String str) {
    }
}
