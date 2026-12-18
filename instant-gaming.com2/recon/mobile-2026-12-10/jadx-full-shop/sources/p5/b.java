package p5;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.ListAdapter;
import androidx.appcompat.view.d;
import k5.l;
import k5.m;
import x5.i;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class b extends androidx.appcompat.app.b.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f16615e = j.a.f13845n;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f16616f = l.f14614a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f16617g = k5.c.C;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Drawable f16618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f16619d;

    public b(Context context) {
        this(context, 0);
    }

    private static Context p(Context context) {
        int iQ = q(context);
        Context contextD = z5.a.d(context, null, f16615e, f16616f);
        return iQ == 0 ? contextD : new d(contextD, iQ);
    }

    private static int q(Context context) {
        TypedValue typedValueA = u5.b.a(context, f16617g);
        if (typedValueA == null) {
            return 0;
        }
        return typedValueA.data;
    }

    private static int r(Context context, int i10) {
        return i10 == 0 ? q(context) : i10;
    }

    public b A(int i10, DialogInterface.OnClickListener onClickListener) {
        return (b) super.k(i10, onClickListener);
    }

    @Override // androidx.appcompat.app.b.a
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public b l(ListAdapter listAdapter, int i10, DialogInterface.OnClickListener onClickListener) {
        return (b) super.l(listAdapter, i10, onClickListener);
    }

    public b C(int i10) {
        return (b) super.m(i10);
    }

    @Override // androidx.appcompat.app.b.a
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public b n(CharSequence charSequence) {
        return (b) super.n(charSequence);
    }

    @Override // androidx.appcompat.app.b.a
    public androidx.appcompat.app.b a() {
        androidx.appcompat.app.b bVarA = super.a();
        Window window = bVarA.getWindow();
        View decorView = window.getDecorView();
        Drawable drawable = this.f16618c;
        if (drawable instanceof i) {
            ((i) drawable).j0(decorView.getElevation());
        }
        window.setBackgroundDrawable(c.b(this.f16618c, this.f16619d));
        decorView.setOnTouchListener(new a(bVarA, this.f16619d));
        return bVarA;
    }

    @Override // androidx.appcompat.app.b.a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public b c(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
        return (b) super.c(listAdapter, onClickListener);
    }

    @Override // androidx.appcompat.app.b.a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public b d(View view) {
        return (b) super.d(view);
    }

    @Override // androidx.appcompat.app.b.a
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public b e(Drawable drawable) {
        return (b) super.e(drawable);
    }

    public b v(int i10) {
        return (b) super.f(i10);
    }

    public b w(int i10, DialogInterface.OnClickListener onClickListener) {
        return (b) super.g(i10, onClickListener);
    }

    public b x(int i10, DialogInterface.OnClickListener onClickListener) {
        return (b) super.h(i10, onClickListener);
    }

    public b y(DialogInterface.OnDismissListener onDismissListener) {
        return (b) super.i(onDismissListener);
    }

    @Override // androidx.appcompat.app.b.a
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public b j(DialogInterface.OnKeyListener onKeyListener) {
        return (b) super.j(onKeyListener);
    }

    public b(Context context, int i10) {
        super(p(context), r(context, i10));
        Context contextB = b();
        Resources.Theme theme = contextB.getTheme();
        int i11 = f16615e;
        int i12 = f16616f;
        this.f16619d = c.a(contextB, i11, i12);
        int iC = o5.a.c(contextB, k5.c.f14391o, getClass().getCanonicalName());
        TypedArray typedArrayObtainStyledAttributes = contextB.obtainStyledAttributes(null, m.f14739i4, i11, i12);
        int color = typedArrayObtainStyledAttributes.getColor(m.f14794n4, iC);
        typedArrayObtainStyledAttributes.recycle();
        i iVar = new i(contextB, null, i11, i12);
        iVar.Y(contextB);
        iVar.k0(ColorStateList.valueOf(color));
        if (Build.VERSION.SDK_INT >= 28) {
            TypedValue typedValue = new TypedValue();
            theme.resolveAttribute(R.attr.dialogCornerRadius, typedValue, true);
            float dimension = typedValue.getDimension(b().getResources().getDisplayMetrics());
            if (typedValue.type == 5 && dimension >= 0.0f) {
                iVar.g0(dimension);
            }
        }
        this.f16618c = iVar;
    }
}
