package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class l extends PopupWindow {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f1248b = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f1249a;

    public l(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        a(context, attributeSet, i10, i11);
    }

    private void a(Context context, AttributeSet attributeSet, int i10, int i11) {
        o0 o0VarV = o0.v(context, attributeSet, j.j.f14009i2, i10, i11);
        int i12 = j.j.f14019k2;
        if (o0VarV.s(i12)) {
            b(o0VarV.a(i12, false));
        }
        setBackgroundDrawable(o0VarV.g(j.j.f14014j2));
        o0VarV.x();
    }

    private void b(boolean z10) {
        if (f1248b) {
            this.f1249a = z10;
        } else {
            androidx.core.widget.l.a(this, z10);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i10, int i11) {
        if (f1248b && this.f1249a) {
            i11 -= view.getHeight();
        }
        super.showAsDropDown(view, i10, i11);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i10, int i11, int i12, int i13) {
        if (f1248b && this.f1249a) {
            i11 -= view.getHeight();
        }
        super.update(view, i10, i11, i12, i13);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i10, int i11, int i12) {
        if (f1248b && this.f1249a) {
            i11 -= view.getHeight();
        }
        super.showAsDropDown(view, i10, i11, i12);
    }
}
