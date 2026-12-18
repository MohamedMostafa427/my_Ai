package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.c0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import q0.h0;
import q0.x1;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class m<S> extends androidx.fragment.app.j {
    static final Object I = "CONFIRM_BUTTON_TAG";
    static final Object J = "CANCEL_BUTTON_TAG";
    static final Object K = "TOGGLE_BUTTON_TAG";
    private TextView A;
    private TextView B;
    private CheckableImageButton C;
    private x5.i D;
    private Button E;
    private boolean F;
    private CharSequence G;
    private CharSequence H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashSet f9691a = new LinkedHashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LinkedHashSet f9692c = new LinkedHashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final LinkedHashSet f9693e = new LinkedHashSet();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final LinkedHashSet f9694h = new LinkedHashSet();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f9695i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private DateSelector f9696j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private r f9697k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private CalendarConstraints f9698l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private DayViewDecorator f9699m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private MaterialCalendar f9700n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f9701o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f9702p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f9703q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f9704r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f9705s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private CharSequence f9706t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f9707u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private CharSequence f9708v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f9709w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CharSequence f9710x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f9711y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private CharSequence f9712z;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements h0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f9713a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f9714b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f9715c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f9716d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f9717e;

        a(int i10, View view, int i11, int i12, int i13) {
            this.f9713a = i10;
            this.f9714b = view;
            this.f9715c = i11;
            this.f9716d = i12;
            this.f9717e = i13;
        }

        @Override // q0.h0
        public x1 a(View view, x1 x1Var) {
            g0.b bVarF = x1Var.f(x1.l.e());
            if (this.f9713a >= 0) {
                this.f9714b.getLayoutParams().height = this.f9713a + bVarF.f13424b;
                View view2 = this.f9714b;
                view2.setLayoutParams(view2.getLayoutParams());
            }
            View view3 = this.f9714b;
            view3.setPadding(this.f9715c + bVarF.f13423a, this.f9716d + bVarF.f13424b, this.f9717e + bVarF.f13425c, view3.getPaddingBottom());
            return x1Var;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b extends q {
        b() {
        }

        @Override // com.google.android.material.datepicker.q
        public void a() {
            m.this.E.setEnabled(false);
        }

        @Override // com.google.android.material.datepicker.q
        public void b(Object obj) {
            m mVar = m.this;
            mVar.E(mVar.s());
            m.this.E.setEnabled(m.this.p().j0());
        }
    }

    static boolean C(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(u5.b.f(context, k5.c.H, MaterialCalendar.class.getCanonicalName()), new int[]{i10});
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z10;
    }

    private void D() {
        int iV = v(requireContext());
        MaterialCalendar materialCalendarC = MaterialCalendar.C(p(), iV, this.f9698l, this.f9699m);
        this.f9700n = materialCalendarC;
        r rVarK = materialCalendarC;
        if (this.f9704r == 1) {
            rVarK = n.k(p(), iV, this.f9698l);
        }
        this.f9697k = rVarK;
        F();
        E(s());
        androidx.fragment.app.h0 h0VarN = getChildFragmentManager().n();
        h0VarN.o(k5.g.f14533x, this.f9697k);
        h0VarN.i();
        this.f9697k.i(new b());
    }

    private void F() {
        this.A.setText((this.f9704r == 1 && y()) ? this.H : this.G);
    }

    private void G(CheckableImageButton checkableImageButton) {
        this.C.setContentDescription(this.f9704r == 1 ? checkableImageButton.getContext().getString(k5.k.U) : checkableImageButton.getContext().getString(k5.k.W));
    }

    public static /* synthetic */ void k(m mVar, View view) {
        mVar.E.setEnabled(mVar.p().j0());
        mVar.C.toggle();
        mVar.f9704r = mVar.f9704r == 1 ? 0 : 1;
        mVar.G(mVar.C);
        mVar.D();
    }

    private static Drawable n(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, k.a.b(context, k5.f.f14478e));
        stateListDrawable.addState(new int[0], k.a.b(context, k5.f.f14479f));
        return stateListDrawable;
    }

    private void o(Window window) {
        if (this.F) {
            return;
        }
        View viewFindViewById = requireView().findViewById(k5.g.f14499g);
        com.google.android.material.internal.e.a(window, true, c0.h(viewFindViewById), null);
        int paddingTop = viewFindViewById.getPaddingTop();
        y0.u0(viewFindViewById, new a(viewFindViewById.getLayoutParams().height, viewFindViewById, viewFindViewById.getPaddingLeft(), paddingTop, viewFindViewById.getPaddingRight()));
        this.F = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DateSelector p() {
        if (this.f9696j == null) {
            this.f9696j = (DateSelector) getArguments().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.f9696j;
    }

    private static CharSequence q(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String[] strArrSplit = TextUtils.split(String.valueOf(charSequence), "\n");
        return strArrSplit.length > 1 ? strArrSplit[0] : charSequence;
    }

    private String r() {
        return p().c0(requireContext());
    }

    private static int t(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(k5.e.f14471y0);
        int i10 = Month.d().f9630h;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(k5.e.A0) * i10) + ((i10 - 1) * resources.getDimensionPixelOffset(k5.e.E0));
    }

    private int v(Context context) {
        int i10 = this.f9695i;
        return i10 != 0 ? i10 : p().f0(context);
    }

    private void w(Context context) {
        this.C.setTag(K);
        this.C.setImageDrawable(n(context));
        this.C.setChecked(this.f9704r != 0);
        y0.j0(this.C, null);
        G(this.C);
        this.C.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m.k(this.f9690a, view);
            }
        });
    }

    static boolean x(Context context) {
        return C(context, R.attr.windowFullscreen);
    }

    private boolean y() {
        return getResources().getConfiguration().orientation == 2;
    }

    static boolean z(Context context) {
        return C(context, k5.c.f14367k0);
    }

    public void A(View view) {
        Iterator it = this.f9692c.iterator();
        while (it.hasNext()) {
            ((View.OnClickListener) it.next()).onClick(view);
        }
        dismiss();
    }

    public void B(View view) {
        Iterator it = this.f9691a.iterator();
        if (!it.hasNext()) {
            dismiss();
        } else {
            android.support.v4.media.a.a(it.next());
            u();
            throw null;
        }
    }

    void E(String str) {
        this.B.setContentDescription(r());
        this.B.setText(str);
    }

    @Override // androidx.fragment.app.j, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f9693e.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.j, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f9695i = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f9696j = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f9698l = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f9699m = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f9701o = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f9702p = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f9704r = bundle.getInt("INPUT_MODE_KEY");
        this.f9705s = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f9706t = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f9707u = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f9708v = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.f9709w = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f9710x = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.f9711y = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f9712z = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence text = this.f9702p;
        if (text == null) {
            text = requireContext().getResources().getText(this.f9701o);
        }
        this.G = text;
        this.H = q(text);
    }

    @Override // androidx.fragment.app.j
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), v(requireContext()));
        Context context = dialog.getContext();
        this.f9703q = x(context);
        int i10 = k5.c.H;
        int i11 = k5.l.O;
        this.D = new x5.i(context, null, i10, i11);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, k5.m.f14712h5, i10, i11);
        int color = typedArrayObtainStyledAttributes.getColor(k5.m.f14723i5, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.D.Y(context);
        this.D.k0(ColorStateList.valueOf(color));
        this.D.j0(dialog.getWindow().getDecorView().getElevation());
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.f9703q ? k5.i.G : k5.i.F, viewGroup);
        Context context = viewInflate.getContext();
        DayViewDecorator dayViewDecorator = this.f9699m;
        if (dayViewDecorator != null) {
            dayViewDecorator.h(context);
        }
        if (this.f9703q) {
            viewInflate.findViewById(k5.g.f14533x).setLayoutParams(new LinearLayout.LayoutParams(t(context), -2));
        } else {
            viewInflate.findViewById(k5.g.f14535y).setLayoutParams(new LinearLayout.LayoutParams(t(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(k5.g.E);
        this.B = textView;
        textView.setAccessibilityLiveRegion(1);
        this.C = (CheckableImageButton) viewInflate.findViewById(k5.g.F);
        this.A = (TextView) viewInflate.findViewById(k5.g.J);
        w(context);
        this.E = (Button) viewInflate.findViewById(k5.g.f14493d);
        if (p().j0()) {
            this.E.setEnabled(true);
        } else {
            this.E.setEnabled(false);
        }
        this.E.setTag(I);
        CharSequence charSequence = this.f9706t;
        if (charSequence != null) {
            this.E.setText(charSequence);
        } else {
            int i10 = this.f9705s;
            if (i10 != 0) {
                this.E.setText(i10);
            }
        }
        CharSequence charSequence2 = this.f9708v;
        if (charSequence2 != null) {
            this.E.setContentDescription(charSequence2);
        } else if (this.f9707u != 0) {
            this.E.setContentDescription(getContext().getResources().getText(this.f9707u));
        }
        this.E.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f9688a.B(view);
            }
        });
        Button button = (Button) viewInflate.findViewById(k5.g.f14487a);
        button.setTag(J);
        CharSequence charSequence3 = this.f9710x;
        if (charSequence3 != null) {
            button.setText(charSequence3);
        } else {
            int i11 = this.f9709w;
            if (i11 != 0) {
                button.setText(i11);
            }
        }
        CharSequence charSequence4 = this.f9712z;
        if (charSequence4 != null) {
            button.setContentDescription(charSequence4);
        } else if (this.f9711y != 0) {
            button.setContentDescription(getContext().getResources().getText(this.f9711y));
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f9689a.A(view);
            }
        });
        return viewInflate;
    }

    @Override // androidx.fragment.app.j, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.f9694h.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.j, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f9695i);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f9696j);
        CalendarConstraints.b bVar = new CalendarConstraints.b(this.f9698l);
        MaterialCalendar materialCalendar = this.f9700n;
        Month monthX = materialCalendar == null ? null : materialCalendar.x();
        if (monthX != null) {
            bVar.b(monthX.f9632j);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar.a());
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f9699m);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f9701o);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f9702p);
        bundle.putInt("INPUT_MODE_KEY", this.f9704r);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f9705s);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f9706t);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f9707u);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f9708v);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f9709w);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f9710x);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f9711y);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f9712z);
    }

    @Override // androidx.fragment.app.j, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.f9703q) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.D);
            o(window);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(k5.e.C0);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.D, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new p5.a(requireDialog(), rect));
        }
        D();
    }

    @Override // androidx.fragment.app.j, androidx.fragment.app.Fragment
    public void onStop() {
        this.f9697k.j();
        super.onStop();
    }

    public String s() {
        return p().x(getContext());
    }

    public final Object u() {
        return p().u0();
    }
}
