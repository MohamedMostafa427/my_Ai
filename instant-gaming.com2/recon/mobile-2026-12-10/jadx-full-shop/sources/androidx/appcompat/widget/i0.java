package androidx.appcompat.widget;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1201a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1202b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1203c = RecyclerView.UNDEFINED_DURATION;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1204d = RecyclerView.UNDEFINED_DURATION;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1205e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1206f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1207g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1208h = false;

    i0() {
    }

    public int a() {
        return this.f1207g ? this.f1201a : this.f1202b;
    }

    public int b() {
        return this.f1201a;
    }

    public int c() {
        return this.f1202b;
    }

    public int d() {
        return this.f1207g ? this.f1202b : this.f1201a;
    }

    public void e(int i10, int i11) {
        this.f1208h = false;
        if (i10 != Integer.MIN_VALUE) {
            this.f1205e = i10;
            this.f1201a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f1206f = i11;
            this.f1202b = i11;
        }
    }

    public void f(boolean z10) {
        if (z10 == this.f1207g) {
            return;
        }
        this.f1207g = z10;
        if (!this.f1208h) {
            this.f1201a = this.f1205e;
            this.f1202b = this.f1206f;
            return;
        }
        if (z10) {
            int i10 = this.f1204d;
            if (i10 == Integer.MIN_VALUE) {
                i10 = this.f1205e;
            }
            this.f1201a = i10;
            int i11 = this.f1203c;
            if (i11 == Integer.MIN_VALUE) {
                i11 = this.f1206f;
            }
            this.f1202b = i11;
            return;
        }
        int i12 = this.f1203c;
        if (i12 == Integer.MIN_VALUE) {
            i12 = this.f1205e;
        }
        this.f1201a = i12;
        int i13 = this.f1204d;
        if (i13 == Integer.MIN_VALUE) {
            i13 = this.f1206f;
        }
        this.f1202b = i13;
    }

    public void g(int i10, int i11) {
        this.f1203c = i10;
        this.f1204d = i11;
        this.f1208h = true;
        if (this.f1207g) {
            if (i11 != Integer.MIN_VALUE) {
                this.f1201a = i11;
            }
            if (i10 != Integer.MIN_VALUE) {
                this.f1202b = i10;
                return;
            }
            return;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f1201a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f1202b = i11;
        }
    }
}
