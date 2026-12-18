package q0;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f16715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f16716b;

    public g0(ViewGroup viewGroup) {
    }

    public int a() {
        return this.f16715a | this.f16716b;
    }

    public void b(View view, View view2, int i10) {
        c(view, view2, i10, 0);
    }

    public void c(View view, View view2, int i10, int i11) {
        if (i11 == 1) {
            this.f16716b = i10;
        } else {
            this.f16715a = i10;
        }
    }

    public void d(View view) {
        e(view, 0);
    }

    public void e(View view, int i10) {
        if (i10 == 1) {
            this.f16716b = 0;
        } else {
            this.f16715a = 0;
        }
    }
}
