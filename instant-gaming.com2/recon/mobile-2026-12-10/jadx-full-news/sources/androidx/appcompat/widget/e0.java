package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Api;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class e0 implements androidx.appcompat.view.menu.n {
    private static Method K;
    private static Method L;
    final i A;
    private final h B;
    private final g C;
    private final e D;
    private Runnable E;
    final Handler F;
    private final Rect G;
    private Rect H;
    private boolean I;
    PopupWindow J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f1147a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ListAdapter f1148c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    b0 f1149e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1150h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1151i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1152j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1153k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f1154l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f1155m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f1156n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f1157o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f1158p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f1159q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f1160r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f1161s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private View f1162t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f1163u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private DataSetObserver f1164v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f1165w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Drawable f1166x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private AdapterView.OnItemClickListener f1167y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private AdapterView.OnItemSelectedListener f1168z;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewT = e0.this.t();
            if (viewT == null || viewT.getWindowToken() == null) {
                return;
            }
            e0.this.b();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class c {
        static int a(PopupWindow popupWindow, View view, int i10, boolean z10) {
            return popupWindow.getMaxAvailableHeight(view, i10, z10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class d {
        static void a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        static void b(PopupWindow popupWindow, boolean z10) {
            popupWindow.setIsClippedToScreen(z10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e0.this.r();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private class f extends DataSetObserver {
        f() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (e0.this.a()) {
                e0.this.b();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            e0.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private class h implements View.OnTouchListener {
        h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = e0.this.J) != null && popupWindow.isShowing() && x10 >= 0 && x10 < e0.this.J.getWidth() && y10 >= 0 && y10 < e0.this.J.getHeight()) {
                e0 e0Var = e0.this;
                e0Var.F.postDelayed(e0Var.A, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            e0 e0Var2 = e0.this;
            e0Var2.F.removeCallbacks(e0Var2.A);
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b0 b0Var = e0.this.f1149e;
            if (b0Var == null || !b0Var.isAttachedToWindow() || e0.this.f1149e.getCount() <= e0.this.f1149e.getChildCount()) {
                return;
            }
            int childCount = e0.this.f1149e.getChildCount();
            e0 e0Var = e0.this;
            if (childCount <= e0Var.f1161s) {
                e0Var.J.setInputMethodMode(2);
                e0.this.b();
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                K = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
            }
            try {
                L = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
            }
        }
    }

    public e0(Context context) {
        this(context, null, j.a.H);
    }

    private void C() {
        View view = this.f1162t;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f1162t);
            }
        }
    }

    private void O(boolean z10) {
        if (Build.VERSION.SDK_INT > 28) {
            d.b(this.J, z10);
            return;
        }
        Method method = K;
        if (method != null) {
            try {
                method.invoke(this.J, Boolean.valueOf(z10));
            } catch (Exception unused) {
            }
        }
    }

    private int q() {
        int measuredHeight;
        int i10;
        int iMakeMeasureSpec;
        View view;
        int i11;
        if (this.f1149e == null) {
            Context context = this.f1147a;
            this.E = new a();
            b0 b0VarS = s(context, !this.I);
            this.f1149e = b0VarS;
            Drawable drawable = this.f1166x;
            if (drawable != null) {
                b0VarS.setSelector(drawable);
            }
            this.f1149e.setAdapter(this.f1148c);
            this.f1149e.setOnItemClickListener(this.f1167y);
            this.f1149e.setFocusable(true);
            this.f1149e.setFocusableInTouchMode(true);
            this.f1149e.setOnItemSelectedListener(new b());
            this.f1149e.setOnScrollListener(this.C);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f1168z;
            if (onItemSelectedListener != null) {
                this.f1149e.setOnItemSelectedListener(onItemSelectedListener);
            }
            b0 b0Var = this.f1149e;
            View view2 = this.f1162t;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i12 = this.f1163u;
                if (i12 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(b0Var, layoutParams);
                } else if (i12 == 1) {
                    linearLayout.addView(b0Var, layoutParams);
                    linearLayout.addView(view2);
                }
                int i13 = this.f1151i;
                if (i13 >= 0) {
                    i11 = Integer.MIN_VALUE;
                } else {
                    i13 = 0;
                    i11 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i13, i11), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
                view = b0Var;
            }
            this.J.setContentView(view);
        } else {
            View view3 = this.f1162t;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.J.getBackground();
        if (background != null) {
            background.getPadding(this.G);
            Rect rect = this.G;
            int i14 = rect.top;
            i10 = rect.bottom + i14;
            if (!this.f1155m) {
                this.f1153k = -i14;
            }
        } else {
            this.G.setEmpty();
            i10 = 0;
        }
        int iU = u(t(), this.f1153k, this.J.getInputMethodMode() == 2);
        if (this.f1159q || this.f1150h == -1) {
            return iU + i10;
        }
        int i15 = this.f1151i;
        if (i15 == -2) {
            int i16 = this.f1147a.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.G;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16 - (rect2.left + rect2.right), RecyclerView.UNDEFINED_DURATION);
        } else if (i15 != -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
        } else {
            int i17 = this.f1147a.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.G;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i17 - (rect3.left + rect3.right), 1073741824);
        }
        int iMeasureHeightOfChildrenCompat = this.f1149e.measureHeightOfChildrenCompat(iMakeMeasureSpec, 0, -1, iU - measuredHeight, -1);
        if (iMeasureHeightOfChildrenCompat > 0) {
            measuredHeight += i10 + this.f1149e.getPaddingTop() + this.f1149e.getPaddingBottom();
        }
        return iMeasureHeightOfChildrenCompat + measuredHeight;
    }

    private int u(View view, int i10, boolean z10) {
        return c.a(this.J, view, i10, z10);
    }

    public boolean A() {
        return this.J.getInputMethodMode() == 2;
    }

    public boolean B() {
        return this.I;
    }

    public void D(View view) {
        this.f1165w = view;
    }

    public void E(int i10) {
        this.J.setAnimationStyle(i10);
    }

    public void F(int i10) {
        Drawable background = this.J.getBackground();
        if (background == null) {
            R(i10);
            return;
        }
        background.getPadding(this.G);
        Rect rect = this.G;
        this.f1151i = rect.left + rect.right + i10;
    }

    public void G(int i10) {
        this.f1158p = i10;
    }

    public void H(Rect rect) {
        this.H = rect != null ? new Rect(rect) : null;
    }

    public void I(int i10) {
        this.J.setInputMethodMode(i10);
    }

    public void J(boolean z10) {
        this.I = z10;
        this.J.setFocusable(z10);
    }

    public void K(PopupWindow.OnDismissListener onDismissListener) {
        this.J.setOnDismissListener(onDismissListener);
    }

    public void L(AdapterView.OnItemClickListener onItemClickListener) {
        this.f1167y = onItemClickListener;
    }

    public void M(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f1168z = onItemSelectedListener;
    }

    public void N(boolean z10) {
        this.f1157o = true;
        this.f1156n = z10;
    }

    public void P(int i10) {
        this.f1163u = i10;
    }

    public void Q(int i10) {
        b0 b0Var = this.f1149e;
        if (!a() || b0Var == null) {
            return;
        }
        b0Var.setListSelectionHidden(false);
        b0Var.setSelection(i10);
        if (b0Var.getChoiceMode() != 0) {
            b0Var.setItemChecked(i10, true);
        }
    }

    public void R(int i10) {
        this.f1151i = i10;
    }

    @Override // androidx.appcompat.view.menu.n
    public boolean a() {
        return this.J.isShowing();
    }

    @Override // androidx.appcompat.view.menu.n
    public void b() {
        int iQ = q();
        boolean zA = A();
        androidx.core.widget.l.b(this.J, this.f1154l);
        if (this.J.isShowing()) {
            if (t().isAttachedToWindow()) {
                int width = this.f1151i;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = t().getWidth();
                }
                int i10 = this.f1150h;
                if (i10 == -1) {
                    if (!zA) {
                        iQ = -1;
                    }
                    if (zA) {
                        this.J.setWidth(this.f1151i == -1 ? -1 : 0);
                        this.J.setHeight(0);
                    } else {
                        this.J.setWidth(this.f1151i == -1 ? -1 : 0);
                        this.J.setHeight(-1);
                    }
                } else if (i10 != -2) {
                    iQ = i10;
                }
                this.J.setOutsideTouchable((this.f1160r || this.f1159q) ? false : true);
                this.J.update(t(), this.f1152j, this.f1153k, width < 0 ? -1 : width, iQ < 0 ? -1 : iQ);
                return;
            }
            return;
        }
        int width2 = this.f1151i;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = t().getWidth();
        }
        int i11 = this.f1150h;
        if (i11 == -1) {
            iQ = -1;
        } else if (i11 != -2) {
            iQ = i11;
        }
        this.J.setWidth(width2);
        this.J.setHeight(iQ);
        O(true);
        this.J.setOutsideTouchable((this.f1160r || this.f1159q) ? false : true);
        this.J.setTouchInterceptor(this.B);
        if (this.f1157o) {
            androidx.core.widget.l.a(this.J, this.f1156n);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = L;
            if (method != null) {
                try {
                    method.invoke(this.J, this.H);
                } catch (Exception unused) {
                }
            }
        } else {
            d.a(this.J, this.H);
        }
        androidx.core.widget.l.c(this.J, t(), this.f1152j, this.f1153k, this.f1158p);
        this.f1149e.setSelection(-1);
        if (!this.I || this.f1149e.isInTouchMode()) {
            r();
        }
        if (this.I) {
            return;
        }
        this.F.post(this.D);
    }

    public void c(Drawable drawable) {
        this.J.setBackgroundDrawable(drawable);
    }

    public int d() {
        return this.f1152j;
    }

    @Override // androidx.appcompat.view.menu.n
    public void dismiss() {
        this.J.dismiss();
        C();
        this.J.setContentView(null);
        this.f1149e = null;
        this.F.removeCallbacks(this.A);
    }

    public void f(int i10) {
        this.f1152j = i10;
    }

    public Drawable i() {
        return this.J.getBackground();
    }

    @Override // androidx.appcompat.view.menu.n
    public ListView j() {
        return this.f1149e;
    }

    public void l(int i10) {
        this.f1153k = i10;
        this.f1155m = true;
    }

    public int o() {
        if (this.f1155m) {
            return this.f1153k;
        }
        return 0;
    }

    public void p(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f1164v;
        if (dataSetObserver == null) {
            this.f1164v = new f();
        } else {
            ListAdapter listAdapter2 = this.f1148c;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f1148c = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f1164v);
        }
        b0 b0Var = this.f1149e;
        if (b0Var != null) {
            b0Var.setAdapter(this.f1148c);
        }
    }

    public void r() {
        b0 b0Var = this.f1149e;
        if (b0Var != null) {
            b0Var.setListSelectionHidden(true);
            b0Var.requestLayout();
        }
    }

    b0 s(Context context, boolean z10) {
        return new b0(context, z10);
    }

    public View t() {
        return this.f1165w;
    }

    public Object v() {
        if (a()) {
            return this.f1149e.getSelectedItem();
        }
        return null;
    }

    public long w() {
        if (a()) {
            return this.f1149e.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    public int x() {
        if (a()) {
            return this.f1149e.getSelectedItemPosition();
        }
        return -1;
    }

    public View y() {
        if (a()) {
            return this.f1149e.getSelectedView();
        }
        return null;
    }

    public int z() {
        return this.f1151i;
    }

    public e0(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public e0(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f1150h = -2;
        this.f1151i = -2;
        this.f1154l = 1002;
        this.f1158p = 0;
        this.f1159q = false;
        this.f1160r = false;
        this.f1161s = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.f1163u = 0;
        this.A = new i();
        this.B = new h();
        this.C = new g();
        this.D = new e();
        this.G = new Rect();
        this.f1147a = context;
        this.F = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.j.f14073v1, i10, i11);
        this.f1152j = typedArrayObtainStyledAttributes.getDimensionPixelOffset(j.j.f14078w1, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(j.j.f14083x1, 0);
        this.f1153k = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f1155m = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        l lVar = new l(context, attributeSet, i10, i11);
        this.J = lVar;
        lVar.setInputMethodMode(1);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b implements AdapterView.OnItemSelectedListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i10, long j10) {
            b0 b0Var;
            if (i10 == -1 || (b0Var = e0.this.f1149e) == null) {
                return;
            }
            b0Var.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private class g implements AbsListView.OnScrollListener {
        g() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i10) {
            if (i10 != 1 || e0.this.A() || e0.this.J.getContentView() == null) {
                return;
            }
            e0 e0Var = e0.this;
            e0Var.F.removeCallbacks(e0Var.A);
            e0.this.A.run();
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        }
    }
}
