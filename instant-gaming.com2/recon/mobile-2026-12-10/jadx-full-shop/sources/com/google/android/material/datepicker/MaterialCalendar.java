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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class MaterialCalendar<S> extends r {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final Object f9600u = "MONTHS_VIEW_GROUP_TAG";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final Object f9601v = "NAVIGATION_PREV_TAG";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final Object f9602w = "NAVIGATION_NEXT_TAG";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final Object f9603x = "SELECTOR_TOGGLE_TAG";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9604c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DateSelector f9605e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private CalendarConstraints f9606h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DayViewDecorator f9607i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Month f9608j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CalendarSelector f9609k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private com.google.android.material.datepicker.b f9610l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private RecyclerView f9611m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private RecyclerView f9612n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f9613o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f9614p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f9615q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f9616r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private MaterialButton f9617s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private AccessibilityManager f9618t;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    enum CalendarSelector {
        DAY,
        YEAR
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f9622a;

        a(p pVar) {
            this.f9622a = pVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MaterialCalendar.this.F(this.f9622a.y(MaterialCalendar.this.B().e2() - 1));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f9624a;

        b(int i10) {
            this.f9624a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            MaterialCalendar.this.f9612n.smoothScrollToPosition(this.f9624a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class c extends q0.a {
        c() {
        }

        @Override // q0.a
        public void g(View view, r0.s sVar) {
            super.g(view, sVar);
            sVar.k0(null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
                iArr[0] = MaterialCalendar.this.f9612n.getWidth();
                iArr[1] = MaterialCalendar.this.f9612n.getWidth();
            } else {
                iArr[0] = MaterialCalendar.this.f9612n.getHeight();
                iArr[1] = MaterialCalendar.this.f9612n.getHeight();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class e implements l {
        e() {
        }

        @Override // com.google.android.material.datepicker.MaterialCalendar.l
        public void a(long j10) {
            if (MaterialCalendar.this.f9606h.g().i0(j10)) {
                MaterialCalendar.this.f9605e.y0(j10);
                Iterator it = MaterialCalendar.this.f9755a.iterator();
                while (it.hasNext()) {
                    ((q) it.next()).b(MaterialCalendar.this.f9605e.u0());
                }
                MaterialCalendar.this.f9612n.getAdapter().i();
                if (MaterialCalendar.this.f9611m != null) {
                    MaterialCalendar.this.f9611m.getAdapter().i();
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class f extends q0.a {
        f() {
        }

        @Override // q0.a
        public void g(View view, r0.s sVar) {
            super.g(view, sVar);
            sVar.F0(false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class g extends RecyclerView.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Calendar f9629a = u.m();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Calendar f9630b = u.m();

        g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void g(Canvas canvas, RecyclerView recyclerView, RecyclerView.z zVar) {
            if ((recyclerView.getAdapter() instanceof v) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                v vVar = (v) recyclerView.getAdapter();
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                for (p0.c cVar : MaterialCalendar.this.f9605e.y()) {
                    Object obj = cVar.f16564a;
                    if (obj != null && cVar.f16565b != null) {
                        this.f9629a.setTimeInMillis(((Long) obj).longValue());
                        this.f9630b.setTimeInMillis(((Long) cVar.f16565b).longValue());
                        int iZ = vVar.z(this.f9629a.get(1));
                        int iZ2 = vVar.z(this.f9630b.get(1));
                        View viewH = gridLayoutManager.H(iZ);
                        View viewH2 = gridLayoutManager.H(iZ2);
                        int iX2 = iZ / gridLayoutManager.X2();
                        int iX3 = iZ2 / gridLayoutManager.X2();
                        int i10 = iX2;
                        while (i10 <= iX3) {
                            View viewH3 = gridLayoutManager.H(gridLayoutManager.X2() * i10);
                            if (viewH3 != null) {
                                canvas.drawRect((i10 != iX2 || viewH == null) ? 0 : viewH.getLeft() + (viewH.getWidth() / 2), viewH3.getTop() + MaterialCalendar.this.f9610l.f9679d.c(), (i10 != iX3 || viewH2 == null) ? recyclerView.getWidth() : viewH2.getLeft() + (viewH2.getWidth() / 2), viewH3.getBottom() - MaterialCalendar.this.f9610l.f9679d.b(), MaterialCalendar.this.f9610l.f9683h);
                            }
                            i10++;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class h extends q0.a {
        h() {
        }

        @Override // q0.a
        public void g(View view, r0.s sVar) {
            super.g(view, sVar);
            sVar.b(new r0.s.a(16, MaterialCalendar.this.f9616r.getVisibility() == 0 ? MaterialCalendar.this.getString(k5.k.X) : MaterialCalendar.this.getString(k5.k.V)));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class i extends RecyclerView.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f9633a;

        i(p pVar) {
            this.f9633a = pVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void b(RecyclerView recyclerView, int i10, int i11) {
            int iC2 = i10 < 0 ? MaterialCalendar.this.B().c2() : MaterialCalendar.this.B().e2();
            Month monthY = this.f9633a.y(iC2);
            MaterialCalendar.this.f9608j = monthY;
            MaterialCalendar.this.f9617s.setText(this.f9633a.z(iC2));
            MaterialCalendar.this.J(this.f9633a.A(monthY));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MaterialCalendar.this.I();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class k implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f9636a;

        k(p pVar) {
            this.f9636a = pVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MaterialCalendar.this.F(this.f9636a.y(MaterialCalendar.this.B().c2() + 1));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    interface l {
        void a(long j10);
    }

    private static int A(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(k5.e.H0) + resources.getDimensionPixelOffset(k5.e.I0) + resources.getDimensionPixelOffset(k5.e.G0);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(k5.e.B0);
        int i10 = o.f9738k;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(k5.e.f14490z0) * i10) + ((i10 - 1) * resources.getDimensionPixelOffset(k5.e.F0)) + resources.getDimensionPixelOffset(k5.e.f14486x0);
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
        this.f9612n.post(new b(i10));
    }

    private void H() {
        y0.j0(this.f9612n, new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(int i10) {
        this.f9614p.setEnabled(i10 + 1 < this.f9612n.getAdapter().d());
        this.f9613o.setEnabled(i10 - 1 >= 0);
    }

    private void t(View view, p pVar) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(k5.g.f14538r);
        this.f9617s = materialButton;
        materialButton.setTag(f9603x);
        y0.j0(this.f9617s, new h());
        View viewFindViewById = view.findViewById(k5.g.f14542t);
        this.f9613o = viewFindViewById;
        viewFindViewById.setTag(f9601v);
        View viewFindViewById2 = view.findViewById(k5.g.f14540s);
        this.f9614p = viewFindViewById2;
        viewFindViewById2.setTag(f9602w);
        this.f9615q = view.findViewById(k5.g.A);
        this.f9616r = view.findViewById(k5.g.f14546v);
        G(CalendarSelector.DAY);
        this.f9617s.setText(this.f9608j.j());
        this.f9612n.addOnScrollListener(new i(pVar));
        this.f9617s.setOnClickListener(new j());
        this.f9614p.setOnClickListener(new k(pVar));
        this.f9613o.setOnClickListener(new a(pVar));
        J(pVar.A(this.f9608j));
    }

    private RecyclerView.n u() {
        return new g();
    }

    static int z(Context context) {
        return context.getResources().getDimensionPixelSize(k5.e.f14490z0);
    }

    LinearLayoutManager B() {
        return (LinearLayoutManager) this.f9612n.getLayoutManager();
    }

    void E() {
        MaterialButton materialButton = this.f9617s;
        if (materialButton != null) {
            materialButton.sendAccessibilityEvent(8);
        }
    }

    void F(Month month) {
        p pVar = (p) this.f9612n.getAdapter();
        int iA = pVar.A(month);
        AccessibilityManager accessibilityManager = this.f9618t;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            int iA2 = iA - pVar.A(this.f9608j);
            boolean z10 = Math.abs(iA2) > 3;
            boolean z11 = iA2 > 0;
            this.f9608j = month;
            if (z10 && z11) {
                this.f9612n.scrollToPosition(iA - 3);
                D(iA);
            } else if (z10) {
                this.f9612n.scrollToPosition(iA + 3);
                D(iA);
            } else {
                D(iA);
            }
        } else {
            this.f9608j = month;
            this.f9612n.scrollToPosition(iA);
        }
        J(iA);
    }

    void G(CalendarSelector calendarSelector) {
        this.f9609k = calendarSelector;
        if (calendarSelector == CalendarSelector.YEAR) {
            this.f9611m.getLayoutManager().B1(((v) this.f9611m.getAdapter()).z(this.f9608j.f9643e));
            this.f9615q.setVisibility(0);
            this.f9616r.setVisibility(8);
            this.f9613o.setVisibility(8);
            this.f9614p.setVisibility(8);
            return;
        }
        if (calendarSelector == CalendarSelector.DAY) {
            this.f9615q.setVisibility(8);
            this.f9616r.setVisibility(0);
            this.f9613o.setVisibility(0);
            this.f9614p.setVisibility(0);
            F(this.f9608j);
        }
    }

    void I() {
        CalendarSelector calendarSelector = this.f9609k;
        CalendarSelector calendarSelector2 = CalendarSelector.YEAR;
        if (calendarSelector == calendarSelector2) {
            G(CalendarSelector.DAY);
            this.f9612n.announceForAccessibility(getString(k5.k.Y));
        } else if (calendarSelector == CalendarSelector.DAY) {
            G(calendarSelector2);
            this.f9611m.announceForAccessibility(getString(k5.k.Z));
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
        this.f9604c = bundle.getInt("THEME_RES_ID_KEY");
        this.f9605e = (DateSelector) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f9606h = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f9607i = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f9608j = (Month) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10;
        int i11;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.f9604c);
        this.f9610l = new com.google.android.material.datepicker.b(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        this.f9618t = (AccessibilityManager) requireContext().getSystemService("accessibility");
        Month monthL = this.f9606h.l();
        if (m.x(contextThemeWrapper)) {
            i10 = k5.i.A;
            i11 = 1;
        } else {
            i10 = k5.i.f14581y;
            i11 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i10, viewGroup, false);
        viewInflate.setMinimumHeight(A(requireContext()));
        GridView gridView = (GridView) viewInflate.findViewById(k5.g.f14548w);
        y0.j0(gridView, new c());
        int i12 = this.f9606h.i();
        gridView.setAdapter((ListAdapter) (i12 > 0 ? new com.google.android.material.datepicker.i(i12) : new com.google.android.material.datepicker.i()));
        gridView.setNumColumns(monthL.f9644h);
        gridView.setEnabled(false);
        this.f9612n = (RecyclerView) viewInflate.findViewById(k5.g.f14553z);
        this.f9612n.setLayoutManager(new d(getContext(), i11, false, i11));
        this.f9612n.setTag(f9600u);
        p pVar = new p(contextThemeWrapper, this.f9605e, this.f9606h, this.f9607i, new e());
        this.f9612n.setAdapter(pVar);
        int integer = contextThemeWrapper.getResources().getInteger(k5.h.f14556c);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(k5.g.A);
        this.f9611m = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f9611m.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f9611m.setAdapter(new v(this));
            this.f9611m.addItemDecoration(u());
        }
        if (viewInflate.findViewById(k5.g.f14538r) != null) {
            t(viewInflate, pVar);
        }
        if (!m.x(contextThemeWrapper)) {
            new androidx.recyclerview.widget.j().b(this.f9612n);
        }
        this.f9612n.scrollToPosition(pVar.A(this.f9608j));
        H();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f9604c);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f9605e);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f9606h);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f9607i);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f9608j);
    }

    CalendarConstraints v() {
        return this.f9606h;
    }

    com.google.android.material.datepicker.b w() {
        return this.f9610l;
    }

    Month x() {
        return this.f9608j;
    }

    public DateSelector y() {
        return this.f9605e;
    }
}
