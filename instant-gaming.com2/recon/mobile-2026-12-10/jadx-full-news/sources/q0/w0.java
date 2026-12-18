package q0;

import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f16771a = new float[20];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f16772b = new long[20];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f16773c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f16774d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f16775e = 0;

    w0() {
    }

    private void b() {
        this.f16774d = 0;
        this.f16773c = 0.0f;
    }

    private float e() {
        long[] jArr;
        long j10;
        int i10 = this.f16774d;
        if (i10 < 2) {
            return 0.0f;
        }
        int i11 = this.f16775e;
        int i12 = ((i11 + 20) - (i10 - 1)) % 20;
        long j11 = this.f16772b[i11];
        while (true) {
            jArr = this.f16772b;
            j10 = jArr[i12];
            if (j11 - j10 <= 100) {
                break;
            }
            this.f16774d--;
            i12 = (i12 + 1) % 20;
        }
        int i13 = this.f16774d;
        if (i13 < 2) {
            return 0.0f;
        }
        if (i13 == 2) {
            int i14 = (i12 + 1) % 20;
            long j12 = jArr[i14];
            if (j10 == j12) {
                return 0.0f;
            }
            return this.f16771a[i14] / (j12 - j10);
        }
        float fAbs = 0.0f;
        int i15 = 0;
        for (int i16 = 0; i16 < this.f16774d - 1; i16++) {
            int i17 = i16 + i12;
            long[] jArr2 = this.f16772b;
            long j13 = jArr2[i17 % 20];
            int i18 = (i17 + 1) % 20;
            if (jArr2[i18] != j13) {
                i15++;
                float f10 = f(fAbs);
                float f11 = this.f16771a[i18] / (this.f16772b[i18] - j13);
                fAbs += (f11 - f10) * Math.abs(f11);
                if (i15 == 1) {
                    fAbs *= 0.5f;
                }
            }
        }
        return f(fAbs);
    }

    private static float f(float f10) {
        return (f10 < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f10) * 2.0f));
    }

    void a(MotionEvent motionEvent) {
        long eventTime = motionEvent.getEventTime();
        if (this.f16774d != 0 && eventTime - this.f16772b[this.f16775e] > 40) {
            b();
        }
        int i10 = (this.f16775e + 1) % 20;
        this.f16775e = i10;
        int i11 = this.f16774d;
        if (i11 != 20) {
            this.f16774d = i11 + 1;
        }
        this.f16771a[i10] = motionEvent.getAxisValue(26);
        this.f16772b[this.f16775e] = eventTime;
    }

    void c(int i10, float f10) {
        float fE = e() * i10;
        this.f16773c = fE;
        if (fE < (-Math.abs(f10))) {
            this.f16773c = -Math.abs(f10);
        } else if (this.f16773c > Math.abs(f10)) {
            this.f16773c = Math.abs(f10);
        }
    }

    float d(int i10) {
        if (i10 != 26) {
            return 0.0f;
        }
        return this.f16773c;
    }
}
