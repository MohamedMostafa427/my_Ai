package androidx.appcompat.widget;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1206a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1207b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1208c = RecyclerView.UNDEFINED_DURATION;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1209d = RecyclerView.UNDEFINED_DURATION;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1210e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1211f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1212g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1213h = false;

    i0() {
    }

    public int a() {
        return this.f1212g ? this.f1206a : this.f1207b;
    }

    public int b() {
        return this.f1206a;
    }

    public int c() {
        return this.f1207b;
    }

    public int d() {
        return this.f1212g ? this.f1207b : this.f1206a;
    }

    public void e(int i10, int i11) {
        this.f1213h = false;
        if (i10 != Integer.MIN_VALUE) {
            this.f1210e = i10;
            this.f1206a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f1211f = i11;
            this.f1207b = i11;
        }
    }

    public void f(boolean z10) {
        if (z10 == this.f1212g) {
            return;
        }
        this.f1212g = z10;
        if (!this.f1213h) {
            this.f1206a = this.f1210e;
            this.f1207b = this.f1211f;
            return;
        }
        if (z10) {
            int i10 = this.f1209d;
            if (i10 == Integer.MIN_VALUE) {
                i10 = this.f1210e;
            }
            this.f1206a = i10;
            int i11 = this.f1208c;
            if (i11 == Integer.MIN_VALUE) {
                i11 = this.f1211f;
            }
            this.f1207b = i11;
            return;
        }
        int i12 = this.f1208c;
        if (i12 == Integer.MIN_VALUE) {
            i12 = this.f1210e;
        }
        this.f1206a = i12;
        int i13 = this.f1209d;
        if (i13 == Integer.MIN_VALUE) {
            i13 = this.f1211f;
        }
        this.f1207b = i13;
    }

    public void g(int i10, int i11) {
        this.f1208c = i10;
        this.f1209d = i11;
        this.f1213h = true;
        if (this.f1212g) {
            if (i11 != Integer.MIN_VALUE) {
                this.f1206a = i11;
            }
            if (i10 != Integer.MIN_VALUE) {
                this.f1207b = i10;
                return;
            }
            return;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f1206a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f1207b = i11;
        }
    }
}
