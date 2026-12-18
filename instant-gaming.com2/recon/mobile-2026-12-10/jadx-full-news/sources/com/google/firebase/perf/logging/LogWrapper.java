package com.google.firebase.perf.logging;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
