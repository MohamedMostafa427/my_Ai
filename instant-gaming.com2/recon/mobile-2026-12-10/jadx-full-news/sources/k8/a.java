package k8;

import p1.d;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static final void a(AutoCloseable autoCloseable, Throwable th) throws Exception {
        if (autoCloseable != null) {
            if (th == null) {
                d.a(autoCloseable);
                return;
            }
            try {
                d.a(autoCloseable);
            } catch (Throwable th2) {
                z7.a.a(th, th2);
            }
        }
    }
}
