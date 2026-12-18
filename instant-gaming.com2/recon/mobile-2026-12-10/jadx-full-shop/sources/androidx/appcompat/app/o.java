package androidx.appcompat.app;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o extends androidx.activity.q implements d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private f f686h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final q0.t.a f687i;

    public o(Context context, int i10) {
        super(context, i(context, i10));
        this.f687i = new q0.t.a() { // from class: androidx.appcompat.app.n
            @Override // q0.t.a
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.f685a.j(keyEvent);
            }
        };
        f fVarH = h();
        fVarH.L(i(context, i10));
        fVarH.w(null);
    }

    private static int i(Context context, int i10) {
        if (i10 != 0) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(j.a.B, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // androidx.activity.q, android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e();
        h().e(view, layoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        h().x();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return q0.t.e(this.f687i, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // androidx.appcompat.app.d
    public androidx.appcompat.view.b f(androidx.appcompat.view.b.a aVar) {
        return null;
    }

    @Override // android.app.Dialog
    public View findViewById(int i10) {
        return h().j(i10);
    }

    public f h() {
        if (this.f686h == null) {
            this.f686h = f.i(this, this);
        }
        return this.f686h;
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        h().t();
    }

    boolean j(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean k(int i10) {
        return h().F(i10);
    }

    @Override // androidx.activity.q, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        h().s();
        super.onCreate(bundle);
        h().w(bundle);
    }

    @Override // androidx.activity.q, android.app.Dialog
    protected void onStop() {
        super.onStop();
        h().C();
    }

    @Override // androidx.activity.q, android.app.Dialog
    public void setContentView(int i10) {
        e();
        h().G(i10);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        h().M(charSequence);
    }

    @Override // androidx.activity.q, android.app.Dialog
    public void setContentView(View view) {
        e();
        h().H(view);
    }

    @Override // android.app.Dialog
    public void setTitle(int i10) {
        super.setTitle(i10);
        h().M(getContext().getString(i10));
    }

    @Override // androidx.activity.q, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e();
        h().I(view, layoutParams);
    }

    @Override // androidx.appcompat.app.d
    public void c(androidx.appcompat.view.b bVar) {
    }

    @Override // androidx.appcompat.app.d
    public void d(androidx.appcompat.view.b bVar) {
    }
}
