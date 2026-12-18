package com.facebook.internal;

import android.os.RemoteException;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i0 f8144a = new i0();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface a {
        void a(String str);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b implements InstallReferrerStateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InstallReferrerClient f8145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f8146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CountDownLatch f8147c;

        b(InstallReferrerClient installReferrerClient, a aVar, CountDownLatch countDownLatch) {
            this.f8145a = installReferrerClient;
            this.f8146b = aVar;
            this.f8147c = countDownLatch;
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void a(int i10) {
            CountDownLatch countDownLatch;
            if (m4.a.c(this)) {
                return;
            }
            try {
                try {
                    if (i10 == 0) {
                        try {
                            ReferrerDetails referrerDetailsB = this.f8145a.b();
                            kotlin.jvm.internal.k.e(referrerDetailsB, "{\n                      …r\n                      }");
                            String strA = referrerDetailsB.a();
                            if (strA != null && (kotlin.text.f.R(strA, "fb", false, 2, null) || kotlin.text.f.R(strA, "facebook", false, 2, null))) {
                                this.f8146b.a(strA);
                            }
                            i0.f8144a.f();
                        } catch (RemoteException unused) {
                            countDownLatch = this.f8147c;
                            if (countDownLatch == null) {
                                return;
                            }
                        }
                    } else if (i10 == 2) {
                        i0.f8144a.f();
                    }
                    try {
                        this.f8145a.a();
                    } catch (Exception unused2) {
                    }
                    countDownLatch = this.f8147c;
                    if (countDownLatch == null) {
                        return;
                    }
                    countDownLatch.countDown();
                } catch (Throwable th) {
                    CountDownLatch countDownLatch2 = this.f8147c;
                    if (countDownLatch2 != null) {
                        countDownLatch2.countDown();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                m4.a.b(th2, this);
            }
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void b() {
            CountDownLatch countDownLatch = this.f8147c;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    private i0() {
    }

    private final boolean b() {
        return com.facebook.z.m().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("is_referrer_updated", false);
    }

    private final void c(a aVar, CountDownLatch countDownLatch) {
        InstallReferrerClient installReferrerClientA = InstallReferrerClient.c(com.facebook.z.m()).a();
        try {
            installReferrerClientA.d(new b(installReferrerClientA, aVar, countDownLatch));
        } catch (Exception unused) {
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    static /* synthetic */ void d(i0 i0Var, a aVar, CountDownLatch countDownLatch, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            countDownLatch = null;
        }
        i0Var.c(aVar, countDownLatch);
    }

    public static final void e(a callback) {
        kotlin.jvm.internal.k.f(callback, "callback");
        i0 i0Var = f8144a;
        if (i0Var.b()) {
            return;
        }
        d(i0Var, callback, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        com.facebook.z.m().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
    }
}
