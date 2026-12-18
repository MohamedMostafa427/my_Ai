package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.Menu;
import android.view.ViewGroup;
import android.view.Window;
import q0.f1;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public interface v {
    void a();

    void b(ScrollingTabContainerView scrollingTabContainerView);

    boolean c();

    boolean canShowOverflowMenu();

    void collapseActionView();

    void d(int i10);

    void e(SparseArray sparseArray);

    Menu f();

    void g(int i10);

    Context getContext();

    CharSequence getTitle();

    int h();

    boolean hideOverflowMenu();

    f1 i(int i10, long j10);

    boolean isOverflowMenuShowPending();

    boolean isOverflowMenuShowing();

    boolean j();

    void k(androidx.appcompat.view.menu.k.a aVar, androidx.appcompat.view.menu.e.a aVar2);

    void l(int i10);

    ViewGroup m();

    void n(boolean z10);

    void o(SparseArray sparseArray);

    boolean p();

    int q();

    void r();

    void s();

    void setIcon(int i10);

    void setIcon(Drawable drawable);

    void setMenu(Menu menu, androidx.appcompat.view.menu.k.a aVar);

    void setMenuPrepared();

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);

    boolean showOverflowMenu();

    void t(boolean z10);
}
