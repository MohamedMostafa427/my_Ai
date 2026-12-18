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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class b extends o implements DialogInterface {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final AlertController f666j;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AlertController.b f667a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f668b;

        public a(Context context) {
            this(context, b.m(context, 0));
        }

        public b a() {
            b bVar = new b(this.f667a.f550a, this.f668b);
            this.f667a.a(bVar.f666j);
            bVar.setCancelable(this.f667a.f567r);
            if (this.f667a.f567r) {
                bVar.setCanceledOnTouchOutside(true);
            }
            bVar.setOnCancelListener(this.f667a.f568s);
            bVar.setOnDismissListener(this.f667a.f569t);
            DialogInterface.OnKeyListener onKeyListener = this.f667a.f570u;
            if (onKeyListener != null) {
                bVar.setOnKeyListener(onKeyListener);
            }
            return bVar;
        }

        public Context b() {
            return this.f667a.f550a;
        }

        public a c(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f667a;
            bVar.f572w = listAdapter;
            bVar.f573x = onClickListener;
            return this;
        }

        public a d(View view) {
            this.f667a.f556g = view;
            return this;
        }

        public a e(Drawable drawable) {
            this.f667a.f553d = drawable;
            return this;
        }

        public a f(int i10) {
            AlertController.b bVar = this.f667a;
            bVar.f557h = bVar.f550a.getText(i10);
            return this;
        }

        public a g(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f667a;
            bVar.f561l = bVar.f550a.getText(i10);
            this.f667a.f563n = onClickListener;
            return this;
        }

        public a h(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f667a;
            bVar.f564o = bVar.f550a.getText(i10);
            this.f667a.f566q = onClickListener;
            return this;
        }

        public a i(DialogInterface.OnDismissListener onDismissListener) {
            this.f667a.f569t = onDismissListener;
            return this;
        }

        public a j(DialogInterface.OnKeyListener onKeyListener) {
            this.f667a.f570u = onKeyListener;
            return this;
        }

        public a k(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f667a;
            bVar.f558i = bVar.f550a.getText(i10);
            this.f667a.f560k = onClickListener;
            return this;
        }

        public a l(ListAdapter listAdapter, int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f667a;
            bVar.f572w = listAdapter;
            bVar.f573x = onClickListener;
            bVar.I = i10;
            bVar.H = true;
            return this;
        }

        public a m(int i10) {
            AlertController.b bVar = this.f667a;
            bVar.f555f = bVar.f550a.getText(i10);
            return this;
        }

        public a n(CharSequence charSequence) {
            this.f667a.f555f = charSequence;
            return this;
        }

        public b o() {
            b bVarA = a();
            bVarA.show();
            return bVarA;
        }

        public a(Context context, int i10) {
            this.f667a = new AlertController.b(new ContextThemeWrapper(context, b.m(context, i10)));
            this.f668b = i10;
        }
    }

    protected b(Context context, int i10) {
        super(context, m(context, i10));
        this.f666j = new AlertController(getContext(), this, getWindow());
    }

    static int m(Context context, int i10) {
        if (((i10 >>> 24) & Constants.MAX_HOST_LENGTH) >= 1) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(j.a.f13829o, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView l() {
        return this.f666j.d();
    }

    @Override // androidx.appcompat.app.o, androidx.activity.q, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f666j.e();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (this.f666j.f(i10, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (this.f666j.g(i10, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // androidx.appcompat.app.o, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f666j.p(charSequence);
    }
}
