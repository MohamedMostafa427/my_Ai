package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class ActionMenuPresenter extends androidx.appcompat.view.menu.b implements q0.b.a {
    private int A;
    private final SparseBooleanArray B;
    e C;
    a D;
    c E;
    private b F;
    final f G;
    int H;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    d f1009o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Drawable f1010p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f1011q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f1012r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f1013s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f1014t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f1015u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f1016v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f1017w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f1018x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f1019y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f1020z;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1021a;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        SavedState() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f1021a);
        }

        SavedState(Parcel parcel) {
            this.f1021a = parcel.readInt();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private class a extends androidx.appcompat.view.menu.j {
        public a(Context context, androidx.appcompat.view.menu.p pVar, View view) {
            super(context, pVar, view, false, j.a.f13826l);
            if (!((androidx.appcompat.view.menu.g) pVar.getItem()).l()) {
                View view2 = ActionMenuPresenter.this.f1009o;
                f(view2 == null ? (View) ((androidx.appcompat.view.menu.b) ActionMenuPresenter.this).f863m : view2);
            }
            j(ActionMenuPresenter.this.G);
        }

        @Override // androidx.appcompat.view.menu.j
        protected void e() {
            ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
            actionMenuPresenter.D = null;
            actionMenuPresenter.H = 0;
            super.e();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private class b extends ActionMenuItemView.b {
        b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.b
        public androidx.appcompat.view.menu.n a() {
            a aVar = ActionMenuPresenter.this.D;
            if (aVar != null) {
                return aVar.c();
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f1024a;

        public c(e eVar) {
            this.f1024a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((androidx.appcompat.view.menu.b) ActionMenuPresenter.this).f857e != null) {
                ((androidx.appcompat.view.menu.b) ActionMenuPresenter.this).f857e.d();
            }
            View view = (View) ((androidx.appcompat.view.menu.b) ActionMenuPresenter.this).f863m;
            if (view != null && view.getWindowToken() != null && this.f1024a.m()) {
                ActionMenuPresenter.this.C = this.f1024a;
            }
            ActionMenuPresenter.this.E = null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private class d extends AppCompatImageView implements ActionMenuView.a {

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        class a extends d0 {

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ ActionMenuPresenter f1027n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(View view, ActionMenuPresenter actionMenuPresenter) {
                super(view);
                this.f1027n = actionMenuPresenter;
            }

            @Override // androidx.appcompat.widget.d0
            public androidx.appcompat.view.menu.n b() {
                e eVar = ActionMenuPresenter.this.C;
                if (eVar == null) {
                    return null;
                }
                return eVar.c();
            }

            @Override // androidx.appcompat.widget.d0
            public boolean c() {
                ActionMenuPresenter.this.E();
                return true;
            }

            @Override // androidx.appcompat.widget.d0
            public boolean d() {
                ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
                if (actionMenuPresenter.E != null) {
                    return false;
                }
                actionMenuPresenter.u();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, j.a.f13825k);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            t0.a(this, getContentDescription());
            setOnTouchListener(new a(this, ActionMenuPresenter.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean needsDividerAfter() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean needsDividerBefore() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            ActionMenuPresenter.this.E();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i10, int i11, int i12, int i13) {
            boolean frame = super.setFrame(i10, i11, i12, i13);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                h0.a.l(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private class e extends androidx.appcompat.view.menu.j {
        public e(Context context, androidx.appcompat.view.menu.e eVar, View view, boolean z10) {
            super(context, eVar, view, z10, j.a.f13826l);
            h(8388613);
            j(ActionMenuPresenter.this.G);
        }

        @Override // androidx.appcompat.view.menu.j
        protected void e() {
            if (((androidx.appcompat.view.menu.b) ActionMenuPresenter.this).f857e != null) {
                ((androidx.appcompat.view.menu.b) ActionMenuPresenter.this).f857e.close();
            }
            ActionMenuPresenter.this.C = null;
            super.e();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private class f implements androidx.appcompat.view.menu.k.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.k.a
        public boolean a(androidx.appcompat.view.menu.e eVar) {
            if (eVar == ((androidx.appcompat.view.menu.b) ActionMenuPresenter.this).f857e) {
                return false;
            }
            ActionMenuPresenter.this.H = ((androidx.appcompat.view.menu.p) eVar).getItem().getItemId();
            androidx.appcompat.view.menu.k.a aVarF = ActionMenuPresenter.this.f();
            if (aVarF != null) {
                return aVarF.a(eVar);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.k.a
        public void onCloseMenu(androidx.appcompat.view.menu.e eVar, boolean z10) {
            if (eVar instanceof androidx.appcompat.view.menu.p) {
                eVar.F().e(false);
            }
            androidx.appcompat.view.menu.k.a aVarF = ActionMenuPresenter.this.f();
            if (aVarF != null) {
                aVarF.onCloseMenu(eVar, z10);
            }
        }
    }

    public ActionMenuPresenter(Context context) {
        super(context, j.g.f13915c, j.g.f13914b);
        this.B = new SparseBooleanArray();
        this.G = new f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View s(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f863m;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if ((childAt instanceof androidx.appcompat.view.menu.l.a) && ((androidx.appcompat.view.menu.l.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public void A(boolean z10) {
        this.f1020z = z10;
    }

    public void B(ActionMenuView actionMenuView) {
        this.f863m = actionMenuView;
        actionMenuView.initialize(this.f857e);
    }

    public void C(Drawable drawable) {
        d dVar = this.f1009o;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            this.f1011q = true;
            this.f1010p = drawable;
        }
    }

    public void D(boolean z10) {
        this.f1012r = z10;
        this.f1013s = true;
    }

    public boolean E() {
        androidx.appcompat.view.menu.e eVar;
        if (!this.f1012r || x() || (eVar = this.f857e) == null || this.f863m == null || this.E != null || eVar.B().isEmpty()) {
            return false;
        }
        c cVar = new c(new e(this.f856c, this.f857e, this.f1009o, true));
        this.E = cVar;
        ((View) this.f863m).post(cVar);
        return true;
    }

    @Override // q0.b.a
    public void a(boolean z10) {
        if (z10) {
            super.onSubMenuSelected(null);
            return;
        }
        androidx.appcompat.view.menu.e eVar = this.f857e;
        if (eVar != null) {
            eVar.e(false);
        }
    }

    @Override // androidx.appcompat.view.menu.b
    public void c(androidx.appcompat.view.menu.g gVar, androidx.appcompat.view.menu.l.a aVar) {
        aVar.initialize(gVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f863m);
        if (this.F == null) {
            this.F = new b();
        }
        actionMenuItemView.setPopupCallback(this.F);
    }

    @Override // androidx.appcompat.view.menu.b
    public boolean e(ViewGroup viewGroup, int i10) {
        if (viewGroup.getChildAt(i10) == this.f1009o) {
            return false;
        }
        return super.e(viewGroup, i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.appcompat.widget.ActionMenuPresenter] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r15v1, types: [androidx.appcompat.view.menu.g] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v12 */
    @Override // androidx.appcompat.view.menu.k
    public boolean flagActionItems() {
        ArrayList arrayListG;
        int size;
        int i10;
        int iMeasureChildForCells;
        ?? r10;
        ActionMenuPresenter actionMenuPresenter = this;
        androidx.appcompat.view.menu.e eVar = actionMenuPresenter.f857e;
        View view = null;
        ?? r11 = 0;
        if (eVar != null) {
            arrayListG = eVar.G();
            size = arrayListG.size();
        } else {
            arrayListG = null;
            size = 0;
        }
        int i11 = actionMenuPresenter.f1016v;
        int i12 = actionMenuPresenter.f1015u;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) actionMenuPresenter.f863m;
        boolean z10 = false;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < size; i15++) {
            androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) arrayListG.get(i15);
            if (gVar.o()) {
                i13++;
            } else if (gVar.n()) {
                i14++;
            } else {
                z10 = true;
            }
            if (actionMenuPresenter.f1020z && gVar.isActionViewExpanded()) {
                i11 = 0;
            }
        }
        if (actionMenuPresenter.f1012r && (z10 || i14 + i13 > i11)) {
            i11--;
        }
        int i16 = i11 - i13;
        SparseBooleanArray sparseBooleanArray = actionMenuPresenter.B;
        sparseBooleanArray.clear();
        if (actionMenuPresenter.f1018x) {
            int i17 = actionMenuPresenter.A;
            iMeasureChildForCells = i12 / i17;
            i10 = i17 + ((i12 % i17) / iMeasureChildForCells);
        } else {
            i10 = 0;
            iMeasureChildForCells = 0;
        }
        int i18 = 0;
        int i19 = 0;
        ?? r12 = actionMenuPresenter;
        while (i18 < size) {
            ?? r15 = (androidx.appcompat.view.menu.g) arrayListG.get(i18);
            if (r15.o()) {
                View viewG = r12.g(r15, view, viewGroup);
                if (r12.f1018x) {
                    iMeasureChildForCells -= ActionMenuView.measureChildForCells(viewG, i10, iMeasureChildForCells, iMakeMeasureSpec, r11);
                } else {
                    viewG.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewG.getMeasuredWidth();
                i12 -= measuredWidth;
                if (i19 == 0) {
                    i19 = measuredWidth;
                }
                int groupId = r15.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                r15.u(true);
                r10 = r11;
            } else if (r15.n()) {
                int groupId2 = r15.getGroupId();
                boolean z11 = sparseBooleanArray.get(groupId2);
                boolean z12 = (i16 > 0 || z11) && i12 > 0 && (!r12.f1018x || iMeasureChildForCells > 0);
                boolean z13 = z12;
                if (z12) {
                    View viewG2 = r12.g(r15, null, viewGroup);
                    if (r12.f1018x) {
                        int iMeasureChildForCells2 = ActionMenuView.measureChildForCells(viewG2, i10, iMeasureChildForCells, iMakeMeasureSpec, 0);
                        iMeasureChildForCells -= iMeasureChildForCells2;
                        if (iMeasureChildForCells2 == 0) {
                            z13 = false;
                        }
                    } else {
                        viewG2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    }
                    boolean z14 = z13;
                    int measuredWidth2 = viewG2.getMeasuredWidth();
                    i12 -= measuredWidth2;
                    if (i19 == 0) {
                        i19 = measuredWidth2;
                    }
                    z12 = z14 & (!r12.f1018x ? i12 + i19 <= 0 : i12 < 0);
                }
                if (z12 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z11) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i20 = 0; i20 < i18; i20++) {
                        androidx.appcompat.view.menu.g gVar2 = (androidx.appcompat.view.menu.g) arrayListG.get(i20);
                        if (gVar2.getGroupId() == groupId2) {
                            if (gVar2.l()) {
                                i16++;
                            }
                            gVar2.u(false);
                        }
                    }
                }
                if (z12) {
                    i16--;
                }
                r15.u(z12);
                r10 = 0;
            } else {
                r10 = r11;
                r15.u(r10);
            }
            i18++;
            r11 = r10;
            size = size;
            view = null;
            r12 = this;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.b
    public View g(androidx.appcompat.view.menu.g gVar, View view, ViewGroup viewGroup) {
        View actionView = gVar.getActionView();
        if (actionView == null || gVar.j()) {
            actionView = super.g(gVar, view, viewGroup);
        }
        actionView.setVisibility(gVar.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.b
    public androidx.appcompat.view.menu.l h(ViewGroup viewGroup) {
        androidx.appcompat.view.menu.l lVar = this.f863m;
        androidx.appcompat.view.menu.l lVarH = super.h(viewGroup);
        if (lVar != lVarH) {
            ((ActionMenuView) lVarH).setPresenter(this);
        }
        return lVarH;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.k
    public void initForMenu(Context context, androidx.appcompat.view.menu.e eVar) {
        super.initForMenu(context, eVar);
        Resources resources = context.getResources();
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(context);
        if (!this.f1013s) {
            this.f1012r = aVarB.h();
        }
        if (!this.f1019y) {
            this.f1014t = aVarB.c();
        }
        if (!this.f1017w) {
            this.f1016v = aVarB.d();
        }
        int measuredWidth = this.f1014t;
        if (this.f1012r) {
            if (this.f1009o == null) {
                d dVar = new d(this.f855a);
                this.f1009o = dVar;
                if (this.f1011q) {
                    dVar.setImageDrawable(this.f1010p);
                    this.f1010p = null;
                    this.f1011q = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f1009o.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f1009o.getMeasuredWidth();
        } else {
            this.f1009o = null;
        }
        this.f1015u = measuredWidth;
        this.A = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.b
    public boolean j(int i10, androidx.appcompat.view.menu.g gVar) {
        return gVar.l();
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.k
    public void onCloseMenu(androidx.appcompat.view.menu.e eVar, boolean z10) {
        r();
        super.onCloseMenu(eVar, z10);
    }

    @Override // androidx.appcompat.view.menu.k
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i10;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof SavedState) && (i10 = ((SavedState) parcelable).f1021a) > 0 && (menuItemFindItem = this.f857e.findItem(i10)) != null) {
            onSubMenuSelected((androidx.appcompat.view.menu.p) menuItemFindItem.getSubMenu());
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState();
        savedState.f1021a = this.H;
        return savedState;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.k
    public boolean onSubMenuSelected(androidx.appcompat.view.menu.p pVar) {
        boolean z10 = false;
        if (!pVar.hasVisibleItems()) {
            return false;
        }
        androidx.appcompat.view.menu.p pVar2 = pVar;
        while (pVar2.j0() != this.f857e) {
            pVar2 = (androidx.appcompat.view.menu.p) pVar2.j0();
        }
        View viewS = s(pVar2.getItem());
        if (viewS == null) {
            return false;
        }
        this.H = pVar.getItem().getItemId();
        int size = pVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = pVar.getItem(i10);
            if (item.isVisible() && item.getIcon() != null) {
                z10 = true;
                break;
            }
        }
        a aVar = new a(this.f856c, pVar, viewS);
        this.D = aVar;
        aVar.g(z10);
        this.D.k();
        super.onSubMenuSelected(pVar);
        return true;
    }

    public boolean r() {
        return u() | v();
    }

    public Drawable t() {
        d dVar = this.f1009o;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.f1011q) {
            return this.f1010p;
        }
        return null;
    }

    public boolean u() {
        Object obj;
        c cVar = this.E;
        if (cVar != null && (obj = this.f863m) != null) {
            ((View) obj).removeCallbacks(cVar);
            this.E = null;
            return true;
        }
        e eVar = this.C;
        if (eVar == null) {
            return false;
        }
        eVar.b();
        return true;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.k
    public void updateMenuView(boolean z10) {
        super.updateMenuView(z10);
        ((View) this.f863m).requestLayout();
        androidx.appcompat.view.menu.e eVar = this.f857e;
        boolean z11 = false;
        if (eVar != null) {
            ArrayList arrayListU = eVar.u();
            int size = arrayListU.size();
            for (int i10 = 0; i10 < size; i10++) {
                q0.b bVarA = ((androidx.appcompat.view.menu.g) arrayListU.get(i10)).a();
                if (bVarA != null) {
                    bVarA.h(this);
                }
            }
        }
        androidx.appcompat.view.menu.e eVar2 = this.f857e;
        ArrayList arrayListB = eVar2 != null ? eVar2.B() : null;
        if (this.f1012r && arrayListB != null) {
            int size2 = arrayListB.size();
            if (size2 == 1) {
                z11 = !((androidx.appcompat.view.menu.g) arrayListB.get(0)).isActionViewExpanded();
            } else if (size2 > 0) {
                z11 = true;
            }
        }
        if (z11) {
            if (this.f1009o == null) {
                this.f1009o = new d(this.f855a);
            }
            ViewGroup viewGroup = (ViewGroup) this.f1009o.getParent();
            if (viewGroup != this.f863m) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f1009o);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f863m;
                actionMenuView.addView(this.f1009o, actionMenuView.generateOverflowButtonLayoutParams());
            }
        } else {
            d dVar = this.f1009o;
            if (dVar != null) {
                Object parent = dVar.getParent();
                Object obj = this.f863m;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f1009o);
                }
            }
        }
        ((ActionMenuView) this.f863m).setOverflowReserved(this.f1012r);
    }

    public boolean v() {
        a aVar = this.D;
        if (aVar == null) {
            return false;
        }
        aVar.b();
        return true;
    }

    public boolean w() {
        return this.E != null || x();
    }

    public boolean x() {
        e eVar = this.C;
        return eVar != null && eVar.d();
    }

    public boolean y() {
        return this.f1012r;
    }

    public void z(Configuration configuration) {
        if (!this.f1017w) {
            this.f1016v = androidx.appcompat.view.a.b(this.f856c).d();
        }
        androidx.appcompat.view.menu.e eVar = this.f857e;
        if (eVar != null) {
            eVar.N(true);
        }
    }
}
