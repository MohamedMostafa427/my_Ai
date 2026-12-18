package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class f implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, k.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f920a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.appcompat.app.b f921c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ListMenuPresenter f922e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private k.a f923h;

    public f(e eVar) {
        this.f920a = eVar;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean a(e eVar) {
        k.a aVar = this.f923h;
        if (aVar != null) {
            return aVar.a(eVar);
        }
        return false;
    }

    public void b() {
        androidx.appcompat.app.b bVar = this.f921c;
        if (bVar != null) {
            bVar.dismiss();
        }
    }

    public void c(IBinder iBinder) {
        e eVar = this.f920a;
        androidx.appcompat.app.b.a aVar = new androidx.appcompat.app.b.a(eVar.w());
        ListMenuPresenter listMenuPresenter = new ListMenuPresenter(aVar.b(), j.g.f13941l);
        this.f922e = listMenuPresenter;
        listMenuPresenter.setCallback(this);
        this.f920a.b(this.f922e);
        aVar.c(this.f922e.getAdapter(), this);
        View viewA = eVar.A();
        if (viewA != null) {
            aVar.d(viewA);
        } else {
            aVar.e(eVar.y()).n(eVar.z());
        }
        aVar.j(this);
        androidx.appcompat.app.b bVarA = aVar.a();
        this.f921c = bVarA;
        bVarA.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f921c.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f921c.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i10) {
        this.f920a.O((g) this.f922e.getAdapter().getItem(i10), 0);
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void onCloseMenu(e eVar, boolean z10) {
        if (z10 || eVar == this.f920a) {
            b();
        }
        k.a aVar = this.f923h;
        if (aVar != null) {
            aVar.onCloseMenu(eVar, z10);
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f922e.onCloseMenu(this.f920a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i10 == 82 || i10 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f921c.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f921c.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f920a.e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f920a.performShortcut(i10, keyEvent, 0);
    }
}
