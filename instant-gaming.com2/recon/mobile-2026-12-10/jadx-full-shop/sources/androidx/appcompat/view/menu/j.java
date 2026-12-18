package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import q0.s;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f968g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f969h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private k.a f970i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private i f971j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PopupWindow.OnDismissListener f972k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final PopupWindow.OnDismissListener f973l;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        Display defaultDisplay = ((WindowManager) this.f962a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        i dVar = Math.min(point.x, point.y) >= this.f962a.getResources().getDimensionPixelSize(j.d.f13869c) ? new d(this.f962a, this.f967f, this.f965d, this.f966e, this.f964c) : new o(this.f962a, this.f963b, this.f967f, this.f965d, this.f966e, this.f964c);
        dVar.c(this.f963b);
        dVar.m(this.f973l);
        dVar.g(this.f967f);
        dVar.setCallback(this.f970i);
        dVar.i(this.f969h);
        dVar.k(this.f968g);
        return dVar;
    }

    private void l(int i10, int i11, boolean z10, boolean z11) {
        i iVarC = c();
        iVarC.n(z11);
        if (z10) {
            if ((s.b(this.f968g, this.f967f.getLayoutDirection()) & 7) == 5) {
                i10 -= this.f967f.getWidth();
            }
            iVarC.l(i10);
            iVarC.o(i11);
            int i12 = (int) ((this.f962a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            iVarC.h(new Rect(i10 - i12, i11 - i12, i10 + i12, i11 + i12));
        }
        iVarC.b();
    }

    public void b() {
        if (d()) {
            this.f971j.dismiss();
        }
    }

    public i c() {
        if (this.f971j == null) {
            this.f971j = a();
        }
        return this.f971j;
    }

    public boolean d() {
        i iVar = this.f971j;
        return iVar != null && iVar.a();
    }

    protected void e() {
        this.f971j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f972k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void f(View view) {
        this.f967f = view;
    }

    public void g(boolean z10) {
        this.f969h = z10;
        i iVar = this.f971j;
        if (iVar != null) {
            iVar.i(z10);
        }
    }

    public void h(int i10) {
        this.f968g = i10;
    }

    public void i(PopupWindow.OnDismissListener onDismissListener) {
        this.f972k = onDismissListener;
    }

    public void j(k.a aVar) {
        this.f970i = aVar;
        i iVar = this.f971j;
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
        if (this.f967f == null) {
            return false;
        }
        l(0, 0, false, false);
        return true;
    }

    public boolean n(int i10, int i11) {
        if (d()) {
            return true;
        }
        if (this.f967f == null) {
            return false;
        }
        l(i10, i11, true, true);
        return true;
    }

    public j(Context context, e eVar, View view, boolean z10, int i10, int i11) {
        this.f968g = 8388611;
        this.f973l = new a();
        this.f962a = context;
        this.f963b = eVar;
        this.f967f = view;
        this.f964c = z10;
        this.f965d = i10;
        this.f966e = i11;
    }
}
