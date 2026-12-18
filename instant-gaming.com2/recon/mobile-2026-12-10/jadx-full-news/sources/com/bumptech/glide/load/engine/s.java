package com.bumptech.glide.load.engine;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f6946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f6947b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((w2.c) message.obj).a();
            return true;
        }
    }

    s() {
    }

    synchronized void a(w2.c cVar, boolean z10) {
        try {
            if (this.f6946a || z10) {
                this.f6947b.obtainMessage(1, cVar).sendToTarget();
            } else {
                this.f6946a = true;
                cVar.a();
                this.f6946a = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
