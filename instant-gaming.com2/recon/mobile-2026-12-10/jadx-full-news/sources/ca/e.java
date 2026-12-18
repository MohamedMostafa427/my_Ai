package ca;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import org.greenrobot.eventbus.EventBusException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class e extends Handler implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f6548a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6549c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f6550e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6551h;

    public e(c cVar, Looper looper, int i10) {
        super(looper);
        this.f6550e = cVar;
        this.f6549c = i10;
        this.f6548a = new j();
    }

    @Override // ca.k
    public void a(p pVar, Object obj) {
        i iVarA = i.a(pVar, obj);
        synchronized (this) {
            try {
                this.f6548a.a(iVarA);
                if (!this.f6551h) {
                    this.f6551h = true;
                    if (!sendMessage(obtainMessage())) {
                        throw new EventBusException("Could not send handler message");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            do {
                i iVarB = this.f6548a.b();
                if (iVarB == null) {
                    synchronized (this) {
                        iVarB = this.f6548a.b();
                        if (iVarB == null) {
                            this.f6551h = false;
                            return;
                        }
                    }
                }
                this.f6550e.h(iVarB);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < this.f6549c);
            if (!sendMessage(obtainMessage())) {
                throw new EventBusException("Could not send handler message");
            }
            this.f6551h = true;
        } catch (Throwable th) {
            this.f6551h = false;
            throw th;
        }
    }
}
