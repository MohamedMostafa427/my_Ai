package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.google.firebase.perf.util.Constants;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class b extends o implements DialogInterface {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final AlertController f661j;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AlertController.b f662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f663b;

        public a(Context context) {
            this(context, b.m(context, 0));
        }

        public b a() {
            b bVar = new b(this.f662a.f545a, this.f663b);
            this.f662a.a(bVar.f661j);
            bVar.setCancelable(this.f662a.f562r);
            if (this.f662a.f562r) {
                bVar.setCanceledOnTouchOutside(true);
            }
            bVar.setOnCancelListener(this.f662a.f563s);
            bVar.setOnDismissListener(this.f662a.f564t);
            DialogInterface.OnKeyListener onKeyListener = this.f662a.f565u;
            if (onKeyListener != null) {
                bVar.setOnKeyListener(onKeyListener);
            }
            return bVar;
        }

        public Context b() {
            return this.f662a.f545a;
        }

        public a c(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f662a;
            bVar.f567w = listAdapter;
            bVar.f568x = onClickListener;
            return this;
        }

        public a d(View view) {
            this.f662a.f551g = view;
            return this;
        }

        public a e(Drawable drawable) {
            this.f662a.f548d = drawable;
            return this;
        }

        public a f(int i10) {
            AlertController.b bVar = this.f662a;
            bVar.f552h = bVar.f545a.getText(i10);
            return this;
        }

        public a g(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f662a;
            bVar.f556l = bVar.f545a.getText(i10);
            this.f662a.f558n = onClickListener;
            return this;
        }

        public a h(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f662a;
            bVar.f559o = bVar.f545a.getText(i10);
            this.f662a.f561q = onClickListener;
            return this;
        }

        public a i(DialogInterface.OnDismissListener onDismissListener) {
            this.f662a.f564t = onDismissListener;
            return this;
        }

        public a j(DialogInterface.OnKeyListener onKeyListener) {
            this.f662a.f565u = onKeyListener;
            return this;
        }

        public a k(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f662a;
            bVar.f553i = bVar.f545a.getText(i10);
            this.f662a.f555k = onClickListener;
            return this;
        }

        public a l(ListAdapter listAdapter, int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f662a;
            bVar.f567w = listAdapter;
            bVar.f568x = onClickListener;
            bVar.I = i10;
            bVar.H = true;
            return this;
        }

        public a m(int i10) {
            AlertController.b bVar = this.f662a;
            bVar.f550f = bVar.f545a.getText(i10);
            return this;
        }

        public a n(CharSequence charSequence) {
            this.f662a.f550f = charSequence;
            return this;
        }

        public b o() {
            b bVarA = a();
            bVarA.show();
            return bVarA;
        }

        public a(Context context, int i10) {
            this.f662a = new AlertController.b(new ContextThemeWrapper(context, b.m(context, i10)));
            this.f663b = i10;
        }
    }

    protected b(Context context, int i10) {
        super(context, m(context, i10));
        this.f661j = new AlertController(getContext(), this, getWindow());
    }

    static int m(Context context, int i10) {
        if (((i10 >>> 24) & Constants.MAX_HOST_LENGTH) >= 1) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(j.a.f13846o, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView l() {
        return this.f661j.d();
    }

    @Override // androidx.appcompat.app.o, androidx.activity.q, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f661j.e();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (this.f661j.f(i10, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (this.f661j.g(i10, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // androidx.appcompat.app.o, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f661j.p(charSequence);
    }
}
