package q0;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f16699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f16700b;

    public g0(ViewGroup viewGroup) {
    }

    public int a() {
        return this.f16699a | this.f16700b;
    }

    public void b(View view, View view2, int i10) {
        c(view, view2, i10, 0);
    }

    public void c(View view, View view2, int i10, int i11) {
        if (i11 == 1) {
            this.f16700b = i10;
        } else {
            this.f16699a = i10;
        }
    }

    public void d(View view) {
        e(view, 0);
    }

    public void e(View view, int i10) {
        if (i10 == 1) {
            this.f16700b = 0;
        } else {
            this.f16699a = 0;
        }
    }
}
