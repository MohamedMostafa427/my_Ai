package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import q0.s;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f973g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f974h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private k.a f975i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private i f976j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PopupWindow.OnDismissListener f977k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final PopupWindow.OnDismissListener f978l;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            j.this.e();
        }
    }

    public j(Context context, e eVar, View view, boolean z10, int i10) {
        this(context, eVar, view, z10, i10, 0);
    }

    private i a() {
        Display defaultDisplay = ((WindowManager) this.f967a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        i dVar = Math.min(point.x, point.y) >= this.f967a.getResources().getDimensionPixelSize(j.d.f13852c) ? new d(this.f967a, this.f972f, this.f970d, this.f971e, this.f969c) : new o(this.f967a, this.f968b, this.f972f, this.f970d, this.f971e, this.f969c);
        dVar.c(this.f968b);
        dVar.m(this.f978l);
        dVar.g(this.f972f);
        dVar.setCallback(this.f975i);
        dVar.i(this.f974h);
        dVar.k(this.f973g);
        return dVar;
    }

    private void l(int i10, int i11, boolean z10, boolean z11) {
        i iVarC = c();
        iVarC.n(z11);
        if (z10) {
            if ((s.b(this.f973g, this.f972f.getLayoutDirection()) & 7) == 5) {
                i10 -= this.f972f.getWidth();
            }
            iVarC.l(i10);
            iVarC.o(i11);
            int i12 = (int) ((this.f967a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            iVarC.h(new Rect(i10 - i12, i11 - i12, i10 + i12, i11 + i12));
        }
        iVarC.b();
    }

    public void b() {
        if (d()) {
            this.f976j.dismiss();
        }
    }

    public i c() {
        if (this.f976j == null) {
            this.f976j = a();
        }
        return this.f976j;
    }

    public boolean d() {
        i iVar = this.f976j;
        return iVar != null && iVar.a();
    }

    protected void e() {
        this.f976j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f977k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void f(View view) {
        this.f972f = view;
    }

    public void g(boolean z10) {
        this.f974h = z10;
        i iVar = this.f976j;
        if (iVar != null) {
            iVar.i(z10);
        }
    }

    public void h(int i10) {
        this.f973g = i10;
    }

    public void i(PopupWindow.OnDismissListener onDismissListener) {
        this.f977k = onDismissListener;
    }

    public void j(k.a aVar) {
        this.f975i = aVar;
        i iVar = this.f976j;
        if (iVar != null) {
            iVar.setCallback(aVar);
        }
    }

    public void k() {
        if (!m()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public boolean m() {
        if (d()) {
            return true;
        }
        if (this.f972f == null) {
            return false;
        }
        l(0, 0, false, false);
        return true;
    }

    public boolean n(int i10, int i11) {
        if (d()) {
            return true;
        }
        if (this.f972f == null) {
            return false;
        }
        l(i10, i11, true, true);
        return true;
    }

    public j(Context context, e eVar, View view, boolean z10, int i10, int i11) {
        this.f973g = 8388611;
        this.f978l = new a();
        this.f967a = context;
        this.f968b = eVar;
        this.f972f = view;
        this.f969c = z10;
        this.f970d = i10;
        this.f971e = i11;
    }
}
