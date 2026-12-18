package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class MaterialCalendar<S> extends r {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final Object f9586u = "MONTHS_VIEW_GROUP_TAG";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final Object f9587v = "NAVIGATION_PREV_TAG";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final Object f9588w = "NAVIGATION_NEXT_TAG";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final Object f9589x = "SELECTOR_TOGGLE_TAG";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9590c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DateSelector f9591e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private CalendarConstraints f9592h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DayViewDecorator f9593i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Month f9594j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CalendarSelector f9595k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private com.google.android.material.datepicker.b f9596l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private RecyclerView f9597m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private RecyclerView f9598n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f9599o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f9600p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f9601q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f9602r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private MaterialButton f9603s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private AccessibilityManager f9604t;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    enum CalendarSelector {
        DAY,
        YEAR
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f9608a;

        a(p pVar) {
            this.f9608a = pVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MaterialCalendar.this.F(this.f9608a.y(MaterialCalendar.this.B().e2() - 1));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f9610a;

        b(int i10) {
            this.f9610a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            MaterialCalendar.this.f9598n.smoothScrollToPosition(this.f9610a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class c extends q0.a {
        c() {
        }

        @Override // q0.a
        public void g(View view, r0.s sVar) {
            super.g(view, sVar);
            sVar.k0(null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class d extends s {
        final /* synthetic */ int I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context, int i10, boolean z10, int i11) {
            super(context, i10, z10);
            this.I = i11;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        protected void Q1(RecyclerView.z zVar, int[] iArr) {
            if (this.I == 0) {
                iArr[0] = MaterialCalendar.this.f9598n.getWidth();
                iArr[1] = MaterialCalendar.this.f9598n.getWidth();
            } else {
                iArr[0] = MaterialCalendar.this.f9598n.getHeight();
                iArr[1] = MaterialCalendar.this.f9598n.getHeight();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class e implements l {
        e() {
        }

        @Override // com.google.android.material.datepicker.MaterialCalendar.l
        public void a(long j10) {
            if (MaterialCalendar.this.f9592h.g().i0(j10)) {
                MaterialCalendar.this.f9591e.y0(j10);
                Iterator it = MaterialCalendar.this.f9741a.iterator();
                while (it.hasNext()) {
                    ((q) it.next()).b(MaterialCalendar.this.f9591e.u0());
                }
                MaterialCalendar.this.f9598n.getAdapter().i();
                if (MaterialCalendar.this.f9597m != null) {
                    MaterialCalendar.this.f9597m.getAdapter().i();
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class f extends q0.a {
        f() {
        }

        @Override // q0.a
        public void g(View view, r0.s sVar) {
            super.g(view, sVar);
            sVar.F0(false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class g extends RecyclerView.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Calendar f9615a = u.m();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Calendar f9616b = u.m();

        g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void g(Canvas canvas, RecyclerView recyclerView, RecyclerView.z zVar) {
            if ((recyclerView.getAdapter() instanceof v) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                v vVar = (v) recyclerView.getAdapter();
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                for (p0.c cVar : MaterialCalendar.this.f9591e.y()) {
                    Object obj = cVar.f16548a;
                    if (obj != null && cVar.f16549b != null) {
                        this.f9615a.setTimeInMillis(((Long) obj).longValue());
                        this.f9616b.setTimeInMillis(((Long) cVar.f16549b).longValue());
                        int iZ = vVar.z(this.f9615a.get(1));
                        int iZ2 = vVar.z(this.f9616b.get(1));
                        View viewH = gridLayoutManager.H(iZ);
                        View viewH2 = gridLayoutManager.H(iZ2);
                        int iX2 = iZ / gridLayoutManager.X2();
                        int iX3 = iZ2 / gridLayoutManager.X2();
                        int i10 = iX2;
                        while (i10 <= iX3) {
                            View viewH3 = gridLayoutManager.H(gridLayoutManager.X2() * i10);
                            if (viewH3 != null) {
                                canvas.drawRect((i10 != iX2 || viewH == null) ? 0 : viewH.getLeft() + (viewH.getWidth() / 2), viewH3.getTop() + MaterialCalendar.this.f9596l.f9665d.c(), (i10 != iX3 || viewH2 == null) ? recyclerView.getWidth() : viewH2.getLeft() + (viewH2.getWidth() / 2), viewH3.getBottom() - MaterialCalendar.this.f9596l.f9665d.b(), MaterialCalendar.this.f9596l.f9669h);
                            }
                            i10++;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class h extends q0.a {
        h() {
        }

        @Override // q0.a
        public void g(View view, r0.s sVar) {
            super.g(view, sVar);
            sVar.b(new r0.s.a(16, MaterialCalendar.this.f9602r.getVisibility() == 0 ? MaterialCalendar.this.getString(k5.k.X) : MaterialCalendar.this.getString(k5.k.V)));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class i extends RecyclerView.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f9619a;

        i(p pVar) {
            this.f9619a = pVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void b(RecyclerView recyclerView, int i10, int i11) {
            int iC2 = i10 < 0 ? MaterialCalendar.this.B().c2() : MaterialCalendar.this.B().e2();
            Month monthY = this.f9619a.y(iC2);
            MaterialCalendar.this.f9594j = monthY;
            MaterialCalendar.this.f9603s.setText(this.f9619a.z(iC2));
            MaterialCalendar.this.J(this.f9619a.A(monthY));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MaterialCalendar.this.I();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class k implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f9622a;

        k(p pVar) {
            this.f9622a = pVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MaterialCalendar.this.F(this.f9622a.y(MaterialCalendar.this.B().c2() + 1));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    interface l {
        void a(long j10);
    }

    private static int A(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(k5.e.H0) + resources.getDimensionPixelOffset(k5.e.I0) + resources.getDimensionPixelOffset(k5.e.G0);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(k5.e.B0);
        int i10 = o.f9724k;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(k5.e.f14473z0) * i10) + ((i10 - 1) * resources.getDimensionPixelOffset(k5.e.F0)) + resources.getDimensionPixelOffset(k5.e.f14469x0);
    }

    public static MaterialCalendar C(DateSelector dateSelector, int i10, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        MaterialCalendar materialCalendar = new MaterialCalendar();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("GRID_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", dayViewDecorator);
        bundle.putParcelable("CURRENT_MONTH_KEY", calendarConstraints.k());
        materialCalendar.setArguments(bundle);
        return materialCalendar;
    }

    private void D(int i10) {
        this.f9598n.post(new b(i10));
    }

    private void H() {
        y0.j0(this.f9598n, new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(int i10) {
        this.f9600p.setEnabled(i10 + 1 < this.f9598n.getAdapter().d());
        this.f9599o.setEnabled(i10 - 1 >= 0);
    }

    private void t(View view, p pVar) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(k5.g.f14521r);
        this.f9603s = materialButton;
        materialButton.setTag(f9589x);
        y0.j0(this.f9603s, new h());
        View viewFindViewById = view.findViewById(k5.g.f14525t);
        this.f9599o = viewFindViewById;
        viewFindViewById.setTag(f9587v);
        View viewFindViewById2 = view.findViewById(k5.g.f14523s);
        this.f9600p = viewFindViewById2;
        viewFindViewById2.setTag(f9588w);
        this.f9601q = view.findViewById(k5.g.A);
        this.f9602r = view.findViewById(k5.g.f14529v);
        G(CalendarSelector.DAY);
        this.f9603s.setText(this.f9594j.j());
        this.f9598n.addOnScrollListener(new i(pVar));
        this.f9603s.setOnClickListener(new j());
        this.f9600p.setOnClickListener(new k(pVar));
        this.f9599o.setOnClickListener(new a(pVar));
        J(pVar.A(this.f9594j));
    }

    private RecyclerView.n u() {
        return new g();
    }

    static int z(Context context) {
        return context.getResources().getDimensionPixelSize(k5.e.f14473z0);
    }

    LinearLayoutManager B() {
        return (LinearLayoutManager) this.f9598n.getLayoutManager();
    }

    void E() {
        MaterialButton materialButton = this.f9603s;
        if (materialButton != null) {
            materialButton.sendAccessibilityEvent(8);
        }
    }

    void F(Month month) {
        p pVar = (p) this.f9598n.getAdapter();
        int iA = pVar.A(month);
        AccessibilityManager accessibilityManager = this.f9604t;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            int iA2 = iA - pVar.A(this.f9594j);
            boolean z10 = Math.abs(iA2) > 3;
            boolean z11 = iA2 > 0;
            this.f9594j = month;
            if (z10 && z11) {
                this.f9598n.scrollToPosition(iA - 3);
                D(iA);
            } else if (z10) {
                this.f9598n.scrollToPosition(iA + 3);
                D(iA);
            } else {
                D(iA);
            }
        } else {
            this.f9594j = month;
            this.f9598n.scrollToPosition(iA);
        }
        J(iA);
    }

    void G(CalendarSelector calendarSelector) {
        this.f9595k = calendarSelector;
        if (calendarSelector == CalendarSelector.YEAR) {
            this.f9597m.getLayoutManager().B1(((v) this.f9597m.getAdapter()).z(this.f9594j.f9629e));
            this.f9601q.setVisibility(0);
            this.f9602r.setVisibility(8);
            this.f9599o.setVisibility(8);
            this.f9600p.setVisibility(8);
            return;
        }
        if (calendarSelector == CalendarSelector.DAY) {
            this.f9601q.setVisibility(8);
            this.f9602r.setVisibility(0);
            this.f9599o.setVisibility(0);
            this.f9600p.setVisibility(0);
            F(this.f9594j);
        }
    }

    void I() {
        CalendarSelector calendarSelector = this.f9595k;
        CalendarSelector calendarSelector2 = CalendarSelector.YEAR;
        if (calendarSelector == calendarSelector2) {
            G(CalendarSelector.DAY);
            this.f9598n.announceForAccessibility(getString(k5.k.Y));
        } else if (calendarSelector == CalendarSelector.DAY) {
            G(calendarSelector2);
            this.f9597m.announceForAccessibility(getString(k5.k.Z));
        }
    }

    @Override // com.google.android.material.datepicker.r
    public boolean i(q qVar) {
        return super.i(qVar);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f9590c = bundle.getInt("THEME_RES_ID_KEY");
        this.f9591e = (DateSelector) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f9592h = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f9593i = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f9594j = (Month) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10;
        int i11;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.f9590c);
        this.f9596l = new com.google.android.material.datepicker.b(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        this.f9604t = (AccessibilityManager) requireContext().getSystemService("accessibility");
        Month monthL = this.f9592h.l();
        if (m.x(contextThemeWrapper)) {
            i10 = k5.i.A;
            i11 = 1;
        } else {
            i10 = k5.i.f14564y;
            i11 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i10, viewGroup, false);
        viewInflate.setMinimumHeight(A(requireContext()));
        GridView gridView = (GridView) viewInflate.findViewById(k5.g.f14531w);
        y0.j0(gridView, new c());
        int i12 = this.f9592h.i();
        gridView.setAdapter((ListAdapter) (i12 > 0 ? new com.google.android.material.datepicker.i(i12) : new com.google.android.material.datepicker.i()));
        gridView.setNumColumns(monthL.f9630h);
        gridView.setEnabled(false);
        this.f9598n = (RecyclerView) viewInflate.findViewById(k5.g.f14536z);
        this.f9598n.setLayoutManager(new d(getContext(), i11, false, i11));
        this.f9598n.setTag(f9586u);
        p pVar = new p(contextThemeWrapper, this.f9591e, this.f9592h, this.f9593i, new e());
        this.f9598n.setAdapter(pVar);
        int integer = contextThemeWrapper.getResources().getInteger(k5.h.f14539c);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(k5.g.A);
        this.f9597m = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f9597m.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f9597m.setAdapter(new v(this));
            this.f9597m.addItemDecoration(u());
        }
        if (viewInflate.findViewById(k5.g.f14521r) != null) {
            t(viewInflate, pVar);
        }
        if (!m.x(contextThemeWrapper)) {
            new androidx.recyclerview.widget.j().b(this.f9598n);
        }
        this.f9598n.scrollToPosition(pVar.A(this.f9594j));
        H();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f9590c);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f9591e);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f9592h);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f9593i);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f9594j);
    }

    CalendarConstraints v() {
        return this.f9592h;
    }

    com.google.android.material.datepicker.b w() {
        return this.f9596l;
    }

    Month x() {
        return this.f9594j;
    }

    public DateSelector y() {
        return this.f9591e;
    }
}
