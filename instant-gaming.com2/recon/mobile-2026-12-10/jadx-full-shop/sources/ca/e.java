package ca;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import org.greenrobot.eventbus.EventBusException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class e extends Handler implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f6561a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6562c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f6563e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6564h;

    public e(c cVar, Looper looper, int i10) {
        super(looper);
        this.f6563e = cVar;
        this.f6562c = i10;
        this.f6561a = new j();
    }

    @Override // ca.k
    public void a(p pVar, Object obj) {
        i iVarA = i.a(pVar, obj);
        synchronized (this) {
            try {
                this.f6561a.a(iVarA);
                if (!this.f6564h) {
                    this.f6564h = true;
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
                i iVarB = this.f6561a.b();
                if (iVarB == null) {
                    synchronized (this) {
                        iVarB = this.f6561a.b();
                        if (iVarB == null) {
                            this.f6564h = false;
                            return;
                        }
                    }
                }
                this.f6563e.h(iVarB);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < this.f6562c);
            if (!sendMessage(obtainMessage())) {
                throw new EventBusException("Could not send handler message");
            }
            this.f6564h = true;
        } catch (Throwable th) {
            this.f6564h = false;
            throw th;
        }
    }
}
