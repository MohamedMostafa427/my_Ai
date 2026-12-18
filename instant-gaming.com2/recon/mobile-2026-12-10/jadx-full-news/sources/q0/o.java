package q0;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.google.android.gms.common.api.Api;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f16743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f16744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f16745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f16746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private VelocityTracker f16747e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f16748f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f16749g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f16750h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f16751i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f16752j;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    interface a {
        float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    interface b {
        void a(Context context, int[] iArr, MotionEvent motionEvent, int i10);
    }

    public o(Context context, p pVar) {
        this(context, pVar, new b() { // from class: q0.m
            @Override // q0.o.b
            public final void a(Context context2, int[] iArr, MotionEvent motionEvent, int i10) {
                o.c(context2, iArr, motionEvent, i10);
            }
        }, new a() { // from class: q0.n
            @Override // q0.o.a
            public final float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10) {
                return o.f(velocityTracker, motionEvent, i10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, int[] iArr, MotionEvent motionEvent, int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        iArr[0] = b1.g(context, viewConfiguration, motionEvent.getDeviceId(), i10, motionEvent.getSource());
        iArr[1] = b1.f(context, viewConfiguration, motionEvent.getDeviceId(), i10, motionEvent.getSource());
    }

    private boolean d(MotionEvent motionEvent, int i10) {
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.f16750h == source && this.f16751i == deviceId && this.f16749g == i10) {
            return false;
        }
        this.f16745c.a(this.f16743a, this.f16752j, motionEvent, i10);
        this.f16750h = source;
        this.f16751i = deviceId;
        this.f16749g = i10;
        return true;
    }

    private float e(MotionEvent motionEvent, int i10) {
        if (this.f16747e == null) {
            this.f16747e = VelocityTracker.obtain();
        }
        return this.f16746d.a(this.f16747e, motionEvent, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float f(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10) {
        v0.a(velocityTracker, motionEvent);
        v0.b(velocityTracker, 1000);
        return v0.d(velocityTracker, i10);
    }

    public void g(MotionEvent motionEvent, int i10) {
        boolean zD = d(motionEvent, i10);
        if (this.f16752j[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.f16747e;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f16747e = null;
                return;
            }
            return;
        }
        float fE = e(motionEvent, i10) * this.f16744b.b();
        float fSignum = Math.signum(fE);
        if (zD || (fSignum != Math.signum(this.f16748f) && fSignum != 0.0f)) {
            this.f16744b.c();
        }
        float fAbs = Math.abs(fE);
        int[] iArr = this.f16752j;
        if (fAbs < iArr[0]) {
            return;
        }
        int i11 = iArr[1];
        float fMax = Math.max(-i11, Math.min(fE, i11));
        this.f16748f = this.f16744b.a(fMax) ? fMax : 0.0f;
    }

    o(Context context, p pVar, b bVar, a aVar) {
        this.f16749g = -1;
        this.f16750h = -1;
        this.f16751i = -1;
        this.f16752j = new int[]{Api.BaseClientBuilder.API_PRIORITY_OTHER, 0};
        this.f16743a = context;
        this.f16744b = pVar;
        this.f16745c = bVar;
        this.f16746d = aVar;
    }
}
