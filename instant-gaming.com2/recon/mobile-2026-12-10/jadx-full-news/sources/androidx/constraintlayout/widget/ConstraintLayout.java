package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.i;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    private static final boolean DEBUG = false;
    private static final boolean DEBUG_DRAW_CONSTRAINTS = false;
    public static final int DESIGN_INFO_ID = 0;
    private static final boolean OPTIMIZE_HEIGHT_CHANGE = false;
    private static final String TAG = "ConstraintLayout";
    private static final boolean USE_CONSTRAINTS_HELPER = true;
    public static final String VERSION = "ConstraintLayout-2.2.0-alpha04";
    private static f sSharedValues;
    SparseArray<View> mChildrenByIds;
    private ArrayList<ConstraintHelper> mConstraintHelpers;
    protected androidx.constraintlayout.widget.a mConstraintLayoutSpec;
    private androidx.constraintlayout.widget.b mConstraintSet;
    private int mConstraintSetId;
    private HashMap<String, Integer> mDesignIds;
    protected boolean mDirtyHierarchy;
    private int mLastMeasureHeight;
    int mLastMeasureHeightMode;
    int mLastMeasureHeightSize;
    private int mLastMeasureWidth;
    int mLastMeasureWidthMode;
    int mLastMeasureWidthSize;
    protected androidx.constraintlayout.core.widgets.d mLayoutWidget;
    private int mMaxHeight;
    private int mMaxWidth;
    c mMeasurer;
    private v.a mMetrics;
    private int mMinHeight;
    private int mMinWidth;
    private ArrayList<d> mModifiers;
    private int mOnMeasureHeightMeasureSpec;
    private int mOnMeasureWidthMeasureSpec;
    private int mOptimizationLevel;
    private SparseArray<ConstraintWidget> mTempMapIdToWidget;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2182a;

        static {
            int[] iArr = new int[ConstraintWidget.DimensionBehaviour.values().length];
            f2182a = iArr;
            try {
                iArr[ConstraintWidget.DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2182a[ConstraintWidget.DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2182a[ConstraintWidget.DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2182a[ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class c implements androidx.constraintlayout.core.widgets.analyzer.b.InterfaceC0026b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ConstraintLayout f2233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2234b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f2235c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f2236d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f2237e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f2238f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f2239g;

        c(ConstraintLayout constraintLayout) {
            this.f2233a = constraintLayout;
        }

        private boolean d(int i10, int i11, int i12) {
            if (i10 == i11) {
                return ConstraintLayout.USE_CONSTRAINTS_HELPER;
            }
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (mode2 != 1073741824) {
                return false;
            }
            if ((mode == Integer.MIN_VALUE || mode == 0) && i12 == size) {
                return ConstraintLayout.USE_CONSTRAINTS_HELPER;
            }
            return false;
        }

        @Override // androidx.constraintlayout.core.widgets.analyzer.b.InterfaceC0026b
        public final void a() {
            int childCount = this.f2233a.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = this.f2233a.getChildAt(i10);
                if (childAt instanceof Placeholder) {
                    ((Placeholder) childAt).updatePostMeasure(this.f2233a);
                }
            }
            int size = this.f2233a.mConstraintHelpers.size();
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    ((ConstraintHelper) this.f2233a.mConstraintHelpers.get(i11)).updatePostMeasure(this.f2233a);
                }
            }
        }

        @Override // androidx.constraintlayout.core.widgets.analyzer.b.InterfaceC0026b
        public final void b(ConstraintWidget constraintWidget, androidx.constraintlayout.core.widgets.analyzer.b.a aVar) {
            int iMakeMeasureSpec;
            int iMakeMeasureSpec2;
            int baseline;
            int iMax;
            int iMax2;
            int i10;
            if (constraintWidget == null) {
                return;
            }
            if (constraintWidget.X() == 8 && !constraintWidget.l0()) {
                aVar.f1665e = 0;
                aVar.f1666f = 0;
                aVar.f1667g = 0;
                return;
            }
            if (constraintWidget.M() == null) {
                return;
            }
            ConstraintLayout.access$000(ConstraintLayout.this);
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = aVar.f1661a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = aVar.f1662b;
            int i11 = aVar.f1663c;
            int i12 = aVar.f1664d;
            int i13 = this.f2234b + this.f2235c;
            int i14 = this.f2236d;
            View view = (View) constraintWidget.u();
            int[] iArr = a.f2182a;
            int i15 = iArr[dimensionBehaviour.ordinal()];
            if (i15 == 1) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
            } else if (i15 == 2) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f2238f, i14, -2);
            } else if (i15 == 3) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f2238f, i14 + constraintWidget.D(), -1);
            } else if (i15 != 4) {
                iMakeMeasureSpec = 0;
            } else {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f2238f, i14, -2);
                boolean z10 = constraintWidget.f1603w == 1;
                int i16 = aVar.f1670j;
                if (i16 == androidx.constraintlayout.core.widgets.analyzer.b.a.f1659l || i16 == androidx.constraintlayout.core.widgets.analyzer.b.a.f1660m) {
                    boolean z11 = view.getMeasuredHeight() == constraintWidget.z();
                    if (aVar.f1670j == androidx.constraintlayout.core.widgets.analyzer.b.a.f1660m || !z10 || ((z10 && z11) || (view instanceof Placeholder) || constraintWidget.p0())) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(constraintWidget.Y(), 1073741824);
                    }
                }
            }
            int i17 = iArr[dimensionBehaviour2.ordinal()];
            if (i17 == 1) {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
            } else if (i17 == 2) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f2239g, i13, -2);
            } else if (i17 == 3) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f2239g, i13 + constraintWidget.W(), -1);
            } else if (i17 != 4) {
                iMakeMeasureSpec2 = 0;
            } else {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f2239g, i13, -2);
                boolean z12 = constraintWidget.f1605x == 1;
                int i18 = aVar.f1670j;
                if (i18 == androidx.constraintlayout.core.widgets.analyzer.b.a.f1659l || i18 == androidx.constraintlayout.core.widgets.analyzer.b.a.f1660m) {
                    boolean z13 = view.getMeasuredWidth() == constraintWidget.Y();
                    if (aVar.f1670j == androidx.constraintlayout.core.widgets.analyzer.b.a.f1660m || !z12 || ((z12 && z13) || (view instanceof Placeholder) || constraintWidget.q0())) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(constraintWidget.z(), 1073741824);
                    }
                }
            }
            androidx.constraintlayout.core.widgets.d dVar = (androidx.constraintlayout.core.widgets.d) constraintWidget.M();
            if (dVar != null && androidx.constraintlayout.core.widgets.g.b(ConstraintLayout.this.mOptimizationLevel, UserVerificationMethods.USER_VERIFY_HANDPRINT) && view.getMeasuredWidth() == constraintWidget.Y() && view.getMeasuredWidth() < dVar.Y() && view.getMeasuredHeight() == constraintWidget.z() && view.getMeasuredHeight() < dVar.z() && view.getBaseline() == constraintWidget.r() && !constraintWidget.o0() && d(constraintWidget.E(), iMakeMeasureSpec, constraintWidget.Y()) && d(constraintWidget.F(), iMakeMeasureSpec2, constraintWidget.z())) {
                aVar.f1665e = constraintWidget.Y();
                aVar.f1666f = constraintWidget.z();
                aVar.f1667g = constraintWidget.r();
                return;
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            boolean z14 = dimensionBehaviour == dimensionBehaviour3;
            boolean z15 = dimensionBehaviour2 == dimensionBehaviour3;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            boolean z16 = dimensionBehaviour2 == dimensionBehaviour4 || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.FIXED;
            boolean z17 = dimensionBehaviour == dimensionBehaviour4 || dimensionBehaviour == ConstraintWidget.DimensionBehaviour.FIXED;
            boolean z18 = z14 && constraintWidget.f1570f0 > 0.0f;
            boolean z19 = z15 && constraintWidget.f1570f0 > 0.0f;
            if (view == null) {
                return;
            }
            b bVar = (b) view.getLayoutParams();
            int i19 = aVar.f1670j;
            if (i19 != androidx.constraintlayout.core.widgets.analyzer.b.a.f1659l && i19 != androidx.constraintlayout.core.widgets.analyzer.b.a.f1660m && z14 && constraintWidget.f1603w == 0 && z15 && constraintWidget.f1605x == 0) {
                i10 = -1;
                iMax2 = 0;
                baseline = 0;
                iMax = 0;
            } else {
                if ((view instanceof VirtualLayout) && (constraintWidget instanceof i)) {
                    ((VirtualLayout) view).onMeasure((i) constraintWidget, iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                constraintWidget.a1(iMakeMeasureSpec, iMakeMeasureSpec2);
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                int i20 = constraintWidget.f1609z;
                iMax = i20 > 0 ? Math.max(i20, measuredWidth) : measuredWidth;
                int i21 = constraintWidget.A;
                if (i21 > 0) {
                    iMax = Math.min(i21, iMax);
                }
                int i22 = constraintWidget.C;
                iMax2 = i22 > 0 ? Math.max(i22, measuredHeight) : measuredHeight;
                boolean z20 = z17;
                int i23 = constraintWidget.D;
                if (i23 > 0) {
                    iMax2 = Math.min(i23, iMax2);
                }
                boolean z21 = z16;
                if (!androidx.constraintlayout.core.widgets.g.b(ConstraintLayout.this.mOptimizationLevel, 1)) {
                    if (z18 && z21) {
                        iMax = (int) ((iMax2 * constraintWidget.f1570f0) + 0.5f);
                    } else if (z19 && z20) {
                        iMax2 = (int) ((iMax / constraintWidget.f1570f0) + 0.5f);
                    }
                }
                if (measuredWidth != iMax || measuredHeight != iMax2) {
                    if (measuredWidth != iMax) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                    }
                    if (measuredHeight != iMax2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    constraintWidget.a1(iMakeMeasureSpec, iMakeMeasureSpec2);
                    iMax = view.getMeasuredWidth();
                    iMax2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
                i10 = -1;
            }
            boolean z22 = baseline != i10 ? ConstraintLayout.USE_CONSTRAINTS_HELPER : false;
            aVar.f1669i = (iMax == aVar.f1663c && iMax2 == aVar.f1664d) ? false : ConstraintLayout.USE_CONSTRAINTS_HELPER;
            if (bVar.f2196g0) {
                z22 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            }
            if (z22 && baseline != -1 && constraintWidget.r() != baseline) {
                aVar.f1669i = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            }
            aVar.f1665e = iMax;
            aVar.f1666f = iMax2;
            aVar.f1668h = z22;
            aVar.f1667g = baseline;
            ConstraintLayout.access$000(ConstraintLayout.this);
        }

        public void c(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f2234b = i12;
            this.f2235c = i13;
            this.f2236d = i14;
            this.f2237e = i15;
            this.f2238f = i10;
            this.f2239g = i11;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface d {
    }

    public ConstraintLayout(Context context) {
        super(context);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new androidx.constraintlayout.core.widgets.d();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.mMaxHeight = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new c(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(null, 0, 0);
    }

    static /* synthetic */ v.a access$000(ConstraintLayout constraintLayout) {
        constraintLayout.getClass();
        return null;
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int iMax2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static f getSharedValues() {
        if (sSharedValues == null) {
            sSharedValues = new f();
        }
        return sSharedValues;
    }

    private ConstraintWidget getTargetWidget(int i10) {
        if (i10 == 0) {
            return this.mLayoutWidget;
        }
        View viewFindViewById = this.mChildrenByIds.get(i10);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i10)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.mLayoutWidget;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((b) viewFindViewById.getLayoutParams()).f2226v0;
    }

    private void init(AttributeSet attributeSet, int i10, int i11) {
        this.mLayoutWidget.G0(this);
        this.mLayoutWidget.b2(this.mMeasurer);
        this.mChildrenByIds.put(getId(), this);
        this.mConstraintSet = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.f2434f1, i10, i11);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i12);
                if (index == e.f2545p1) {
                    this.mMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinWidth);
                } else if (index == e.f2556q1) {
                    this.mMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinHeight);
                } else if (index == e.f2523n1) {
                    this.mMaxWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxWidth);
                } else if (index == e.f2534o1) {
                    this.mMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxHeight);
                } else if (index == e.f2412d3) {
                    this.mOptimizationLevel = typedArrayObtainStyledAttributes.getInt(index, this.mOptimizationLevel);
                } else if (index == e.Y1) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            parseLayoutDescription(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.mConstraintLayoutSpec = null;
                        }
                    }
                } else if (index == e.C1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
                        this.mConstraintSet = bVar;
                        bVar.E(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.mConstraintSet = null;
                    }
                    this.mConstraintSetId = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.mLayoutWidget.c2(this.mOptimizationLevel);
    }

    private void markHierarchyDirty() {
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
    }

    private void setChildrenConstraints() {
        boolean zIsInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            ConstraintWidget viewWidget = getViewWidget(getChildAt(i10));
            if (viewWidget != null) {
                viewWidget.v0();
            }
        }
        if (zIsInEditMode) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    setDesignInformation(0, resourceName, Integer.valueOf(childAt.getId()));
                    int iIndexOf = resourceName.indexOf(47);
                    if (iIndexOf != -1) {
                        resourceName = resourceName.substring(iIndexOf + 1);
                    }
                    getTargetWidget(childAt.getId()).H0(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.mConstraintSetId != -1) {
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt2 = getChildAt(i12);
                if (childAt2.getId() == this.mConstraintSetId && (childAt2 instanceof Constraints)) {
                    this.mConstraintSet = ((Constraints) childAt2).getConstraintSet();
                }
            }
        }
        androidx.constraintlayout.widget.b bVar = this.mConstraintSet;
        if (bVar != null) {
            bVar.k(this, USE_CONSTRAINTS_HELPER);
        }
        this.mLayoutWidget.z1();
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i13 = 0; i13 < size; i13++) {
                this.mConstraintHelpers.get(i13).updatePreLayout(this);
            }
        }
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt3 = getChildAt(i14);
            if (childAt3 instanceof Placeholder) {
                ((Placeholder) childAt3).updatePreLayout(this);
            }
        }
        this.mTempMapIdToWidget.clear();
        this.mTempMapIdToWidget.put(0, this.mLayoutWidget);
        this.mTempMapIdToWidget.put(getId(), this.mLayoutWidget);
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt4 = getChildAt(i15);
            this.mTempMapIdToWidget.put(childAt4.getId(), getViewWidget(childAt4));
        }
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt5 = getChildAt(i16);
            ConstraintWidget viewWidget2 = getViewWidget(childAt5);
            if (viewWidget2 != null) {
                b bVar2 = (b) childAt5.getLayoutParams();
                this.mLayoutWidget.b(viewWidget2);
                applyConstraintsFromLayoutParams(zIsInEditMode, childAt5, viewWidget2, bVar2, this.mTempMapIdToWidget);
            }
        }
    }

    private void setWidgetBaseline(ConstraintWidget constraintWidget, b bVar, SparseArray<ConstraintWidget> sparseArray, int i10, ConstraintAnchor.Type type) {
        View view = this.mChildrenByIds.get(i10);
        ConstraintWidget constraintWidget2 = sparseArray.get(i10);
        if (constraintWidget2 == null || view == null || !(view.getLayoutParams() instanceof b)) {
            return;
        }
        bVar.f2196g0 = USE_CONSTRAINTS_HELPER;
        ConstraintAnchor.Type type2 = ConstraintAnchor.Type.BASELINE;
        if (type == type2) {
            b bVar2 = (b) view.getLayoutParams();
            bVar2.f2196g0 = USE_CONSTRAINTS_HELPER;
            bVar2.f2226v0.P0(USE_CONSTRAINTS_HELPER);
        }
        constraintWidget.q(type2).b(constraintWidget2.q(type), bVar.D, bVar.C, USE_CONSTRAINTS_HELPER);
        constraintWidget.P0(USE_CONSTRAINTS_HELPER);
        constraintWidget.q(ConstraintAnchor.Type.TOP).q();
        constraintWidget.q(ConstraintAnchor.Type.BOTTOM).q();
    }

    private boolean updateHierarchy() {
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            if (getChildAt(i10).isLayoutRequested()) {
                z10 = USE_CONSTRAINTS_HELPER;
                break;
            }
        }
        if (z10) {
            setChildrenConstraints();
        }
        return z10;
    }

    public void addValueModifier(d dVar) {
        if (this.mModifiers == null) {
            this.mModifiers = new ArrayList<>();
        }
        this.mModifiers.add(dVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code duplicated, block: B:75:0x0174  */
    /* JADX WARN: Code duplicated, block: B:78:0x017d  */
    public void applyConstraintsFromLayoutParams(boolean z10, View view, ConstraintWidget constraintWidget, b bVar, SparseArray<ConstraintWidget> sparseArray) {
        ConstraintWidget constraintWidget2;
        ConstraintWidget constraintWidget3;
        ConstraintWidget constraintWidget4;
        ConstraintWidget constraintWidget5;
        b bVar2;
        ConstraintWidget constraintWidget6;
        float f10;
        int i10;
        bVar.c();
        bVar.f2228w0 = false;
        constraintWidget.o1(view.getVisibility());
        if (bVar.f2202j0) {
            constraintWidget.Y0(USE_CONSTRAINTS_HELPER);
            constraintWidget.o1(8);
        }
        constraintWidget.G0(view);
        if (view instanceof ConstraintHelper) {
            ((ConstraintHelper) view).resolveRtl(constraintWidget, this.mLayoutWidget.V1());
        }
        if (bVar.f2198h0) {
            androidx.constraintlayout.core.widgets.f fVar = (androidx.constraintlayout.core.widgets.f) constraintWidget;
            int i11 = bVar.f2220s0;
            int i12 = bVar.f2222t0;
            float f11 = bVar.f2224u0;
            if (f11 != -1.0f) {
                fVar.E1(f11);
                return;
            } else if (i11 != -1) {
                fVar.C1(i11);
                return;
            } else {
                if (i12 != -1) {
                    fVar.D1(i12);
                    return;
                }
                return;
            }
        }
        int i13 = bVar.f2206l0;
        int i14 = bVar.f2208m0;
        int i15 = bVar.f2210n0;
        int i16 = bVar.f2212o0;
        int i17 = bVar.f2214p0;
        int i18 = bVar.f2216q0;
        float f12 = bVar.f2218r0;
        int i19 = bVar.f2213p;
        if (i19 != -1) {
            ConstraintWidget constraintWidget7 = sparseArray.get(i19);
            if (constraintWidget7 != null) {
                constraintWidget.m(constraintWidget7, bVar.f2217r, bVar.f2215q);
            }
            constraintWidget6 = constraintWidget;
            bVar2 = bVar;
        } else {
            if (i13 != -1) {
                ConstraintWidget constraintWidget8 = sparseArray.get(i13);
                if (constraintWidget8 != null) {
                    ConstraintAnchor.Type type = ConstraintAnchor.Type.LEFT;
                    constraintWidget.g0(type, constraintWidget8, type, ((ViewGroup.MarginLayoutParams) bVar).leftMargin, i17);
                }
            } else if (i14 != -1 && (constraintWidget2 = sparseArray.get(i14)) != null) {
                constraintWidget.g0(ConstraintAnchor.Type.LEFT, constraintWidget2, ConstraintAnchor.Type.RIGHT, ((ViewGroup.MarginLayoutParams) bVar).leftMargin, i17);
            }
            if (i15 != -1) {
                ConstraintWidget constraintWidget9 = sparseArray.get(i15);
                if (constraintWidget9 != null) {
                    constraintWidget.g0(ConstraintAnchor.Type.RIGHT, constraintWidget9, ConstraintAnchor.Type.LEFT, ((ViewGroup.MarginLayoutParams) bVar).rightMargin, i18);
                }
            } else if (i16 != -1 && (constraintWidget3 = sparseArray.get(i16)) != null) {
                ConstraintAnchor.Type type2 = ConstraintAnchor.Type.RIGHT;
                constraintWidget.g0(type2, constraintWidget3, type2, ((ViewGroup.MarginLayoutParams) bVar).rightMargin, i18);
            }
            int i20 = bVar.f2199i;
            if (i20 != -1) {
                ConstraintWidget constraintWidget10 = sparseArray.get(i20);
                if (constraintWidget10 != null) {
                    ConstraintAnchor.Type type3 = ConstraintAnchor.Type.TOP;
                    constraintWidget.g0(type3, constraintWidget10, type3, ((ViewGroup.MarginLayoutParams) bVar).topMargin, bVar.f2229x);
                }
            } else {
                int i21 = bVar.f2201j;
                if (i21 != -1 && (constraintWidget4 = sparseArray.get(i21)) != null) {
                    constraintWidget.g0(ConstraintAnchor.Type.TOP, constraintWidget4, ConstraintAnchor.Type.BOTTOM, ((ViewGroup.MarginLayoutParams) bVar).topMargin, bVar.f2229x);
                }
            }
            int i22 = bVar.f2203k;
            if (i22 != -1) {
                ConstraintWidget constraintWidget11 = sparseArray.get(i22);
                if (constraintWidget11 != null) {
                    constraintWidget.g0(ConstraintAnchor.Type.BOTTOM, constraintWidget11, ConstraintAnchor.Type.TOP, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, bVar.f2231z);
                }
            } else {
                int i23 = bVar.f2205l;
                if (i23 != -1 && (constraintWidget5 = sparseArray.get(i23)) != null) {
                    ConstraintAnchor.Type type4 = ConstraintAnchor.Type.BOTTOM;
                    constraintWidget.g0(type4, constraintWidget5, type4, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, bVar.f2231z);
                }
            }
            int i24 = bVar.f2207m;
            if (i24 != -1) {
                bVar2 = bVar;
                setWidgetBaseline(constraintWidget, bVar2, sparseArray, i24, ConstraintAnchor.Type.BASELINE);
            } else {
                bVar2 = bVar;
                int i25 = bVar2.f2209n;
                if (i25 != -1) {
                    setWidgetBaseline(constraintWidget, bVar2, sparseArray, i25, ConstraintAnchor.Type.TOP);
                } else {
                    int i26 = bVar2.f2211o;
                    if (i26 != -1) {
                        setWidgetBaseline(constraintWidget, bVar2, sparseArray, i26, ConstraintAnchor.Type.BOTTOM);
                        constraintWidget6 = constraintWidget;
                    }
                    if (f12 >= 0.0f) {
                        constraintWidget6.R0(f12);
                    }
                    f10 = bVar2.H;
                    if (f10 >= 0.0f) {
                        constraintWidget6.i1(f10);
                    }
                }
            }
            constraintWidget6 = constraintWidget;
            if (f12 >= 0.0f) {
                constraintWidget6.R0(f12);
            }
            f10 = bVar2.H;
            if (f10 >= 0.0f) {
                constraintWidget6.i1(f10);
            }
        }
        if (z10 && ((i10 = bVar2.X) != -1 || bVar2.Y != -1)) {
            constraintWidget6.g1(i10, bVar2.Y);
        }
        if (bVar2.f2192e0) {
            constraintWidget6.U0(ConstraintWidget.DimensionBehaviour.FIXED);
            constraintWidget6.p1(((ViewGroup.MarginLayoutParams) bVar2).width);
            if (((ViewGroup.MarginLayoutParams) bVar2).width == -2) {
                constraintWidget6.U0(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) bVar2).width == -1) {
            if (bVar2.f2184a0) {
                constraintWidget6.U0(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            } else {
                constraintWidget6.U0(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
            }
            constraintWidget6.q(ConstraintAnchor.Type.LEFT).f1546g = ((ViewGroup.MarginLayoutParams) bVar2).leftMargin;
            constraintWidget6.q(ConstraintAnchor.Type.RIGHT).f1546g = ((ViewGroup.MarginLayoutParams) bVar2).rightMargin;
        } else {
            constraintWidget6.U0(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            constraintWidget6.p1(0);
        }
        if (bVar2.f2194f0) {
            constraintWidget6.l1(ConstraintWidget.DimensionBehaviour.FIXED);
            constraintWidget6.Q0(((ViewGroup.MarginLayoutParams) bVar2).height);
            if (((ViewGroup.MarginLayoutParams) bVar2).height == -2) {
                constraintWidget6.l1(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) bVar2).height == -1) {
            if (bVar2.f2186b0) {
                constraintWidget6.l1(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            } else {
                constraintWidget6.l1(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
            }
            constraintWidget6.q(ConstraintAnchor.Type.TOP).f1546g = ((ViewGroup.MarginLayoutParams) bVar2).topMargin;
            constraintWidget6.q(ConstraintAnchor.Type.BOTTOM).f1546g = ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin;
        } else {
            constraintWidget6.l1(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            constraintWidget6.Q0(0);
        }
        constraintWidget6.I0(bVar2.I);
        constraintWidget6.W0(bVar2.L);
        constraintWidget6.n1(bVar2.M);
        constraintWidget6.S0(bVar2.N);
        constraintWidget6.j1(bVar2.O);
        constraintWidget6.q1(bVar2.f2190d0);
        constraintWidget6.V0(bVar2.P, bVar2.R, bVar2.T, bVar2.V);
        constraintWidget6.m1(bVar2.Q, bVar2.S, bVar2.U, bVar2.W);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<ConstraintHelper> arrayList = this.mConstraintHelpers;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i10 = 0; i10 < size; i10++) {
                this.mConstraintHelpers.get(i10).updatePreDraw(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i12 = Integer.parseInt(strArrSplit[0]);
                        int i13 = Integer.parseInt(strArrSplit[1]);
                        int i14 = Integer.parseInt(strArrSplit[2]);
                        int i15 = (int) ((i12 / 1080.0f) * width);
                        int i16 = (int) ((i13 / 1920.0f) * height);
                        int i17 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f10 = i15;
                        float f11 = i16;
                        float f12 = i15 + ((int) ((i14 / 1080.0f) * width));
                        canvas.drawLine(f10, f11, f12, f11, paint);
                        float f13 = i16 + i17;
                        canvas.drawLine(f12, f11, f12, f13, paint);
                        canvas.drawLine(f12, f13, f10, f13, paint);
                        canvas.drawLine(f10, f13, f10, f11, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f10, f11, f12, f13, paint);
                        canvas.drawLine(f10, f13, f12, f11, paint);
                    }
                }
            }
        }
    }

    protected boolean dynamicUpdateConstraints(int i10, int i11) {
        if (this.mModifiers == null) {
            return false;
        }
        View.MeasureSpec.getSize(i10);
        View.MeasureSpec.getSize(i11);
        ArrayList<d> arrayList = this.mModifiers;
        int size = arrayList.size();
        int i12 = 0;
        while (i12 < size) {
            d dVar = arrayList.get(i12);
            i12++;
            android.support.v4.media.a.a(dVar);
            Iterator it = this.mLayoutWidget.w1().iterator();
            if (it.hasNext()) {
                View view = (View) ((ConstraintWidget) it.next()).u();
                view.getId();
                throw null;
            }
        }
        return false;
    }

    public void fillMetrics(v.a aVar) {
        this.mLayoutWidget.N1(aVar);
    }

    @Override // android.view.View
    public void forceLayout() {
        markHierarchyDirty();
        super.forceLayout();
    }

    public Object getDesignInformation(int i10, Object obj) {
        if (i10 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> map = this.mDesignIds;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.mDesignIds.get(str);
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public int getOptimizationLevel() {
        return this.mLayoutWidget.P1();
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        if (this.mLayoutWidget.f1587o == null) {
            int id2 = getId();
            if (id2 != -1) {
                this.mLayoutWidget.f1587o = getContext().getResources().getResourceEntryName(id2);
            } else {
                this.mLayoutWidget.f1587o = "parent";
            }
        }
        if (this.mLayoutWidget.v() == null) {
            androidx.constraintlayout.core.widgets.d dVar = this.mLayoutWidget;
            dVar.H0(dVar.f1587o);
            this.mLayoutWidget.v();
        }
        ArrayList arrayListW1 = this.mLayoutWidget.w1();
        int size = arrayListW1.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayListW1.get(i10);
            i10++;
            ConstraintWidget constraintWidget = (ConstraintWidget) obj;
            View view = (View) constraintWidget.u();
            if (view != null) {
                if (constraintWidget.f1587o == null && (id = view.getId()) != -1) {
                    constraintWidget.f1587o = getContext().getResources().getResourceEntryName(id);
                }
                if (constraintWidget.v() == null) {
                    constraintWidget.H0(constraintWidget.f1587o);
                    constraintWidget.v();
                }
            }
        }
        this.mLayoutWidget.Q(sb);
        return sb.toString();
    }

    public View getViewById(int i10) {
        return this.mChildrenByIds.get(i10);
    }

    public final ConstraintWidget getViewWidget(View view) {
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof b) {
            return ((b) view.getLayoutParams()).f2226v0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof b) {
            return ((b) view.getLayoutParams()).f2226v0;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isRtl() {
        if ((getContext().getApplicationInfo().flags & 4194304) == 0 || 1 != getLayoutDirection()) {
            return false;
        }
        return USE_CONSTRAINTS_HELPER;
    }

    public void loadLayoutDescription(int i10) {
        if (i10 == 0) {
            this.mConstraintLayoutSpec = null;
            return;
        }
        try {
            this.mConstraintLayoutSpec = new androidx.constraintlayout.widget.a(getContext(), this, i10);
        } catch (Resources.NotFoundException unused) {
            this.mConstraintLayoutSpec = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            b bVar = (b) childAt.getLayoutParams();
            ConstraintWidget constraintWidget = bVar.f2226v0;
            if ((childAt.getVisibility() != 8 || bVar.f2198h0 || bVar.f2200i0 || bVar.f2204k0 || zIsInEditMode) && !bVar.f2202j0) {
                int iZ = constraintWidget.Z();
                int iA0 = constraintWidget.a0();
                int iY = constraintWidget.Y() + iZ;
                int iZ2 = constraintWidget.z() + iA0;
                childAt.layout(iZ, iA0, iY, iZ2);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iZ, iA0, iY, iZ2);
                }
            }
        }
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i15 = 0; i15 < size; i15++) {
                this.mConstraintHelpers.get(i15).updatePostLayout(this);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        boolean zDynamicUpdateConstraints = this.mDirtyHierarchy | dynamicUpdateConstraints(i10, i11);
        this.mDirtyHierarchy = zDynamicUpdateConstraints;
        if (!zDynamicUpdateConstraints) {
            int childCount = getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                if (getChildAt(i12).isLayoutRequested()) {
                    this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
                    break;
                }
            }
        }
        this.mOnMeasureWidthMeasureSpec = i10;
        this.mOnMeasureHeightMeasureSpec = i11;
        this.mLayoutWidget.e2(isRtl());
        if (this.mDirtyHierarchy) {
            this.mDirtyHierarchy = false;
            if (updateHierarchy()) {
                this.mLayoutWidget.g2();
            }
        }
        this.mLayoutWidget.N1(null);
        resolveSystem(this.mLayoutWidget, this.mOptimizationLevel, i10, i11);
        resolveMeasuredDimension(i10, i11, this.mLayoutWidget.Y(), this.mLayoutWidget.z(), this.mLayoutWidget.W1(), this.mLayoutWidget.U1());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        ConstraintWidget viewWidget = getViewWidget(view);
        if ((view instanceof Guideline) && !(viewWidget instanceof androidx.constraintlayout.core.widgets.f)) {
            b bVar = (b) view.getLayoutParams();
            androidx.constraintlayout.core.widgets.f fVar = new androidx.constraintlayout.core.widgets.f();
            bVar.f2226v0 = fVar;
            bVar.f2198h0 = USE_CONSTRAINTS_HELPER;
            fVar.F1(bVar.Z);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.validateParams();
            ((b) view.getLayoutParams()).f2200i0 = USE_CONSTRAINTS_HELPER;
            if (!this.mConstraintHelpers.contains(constraintHelper)) {
                this.mConstraintHelpers.add(constraintHelper);
            }
        }
        this.mChildrenByIds.put(view.getId(), view);
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.mChildrenByIds.remove(view.getId());
        this.mLayoutWidget.y1(getViewWidget(view));
        this.mConstraintHelpers.remove(view);
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
    }

    protected void parseLayoutDescription(int i10) {
        this.mConstraintLayoutSpec = new androidx.constraintlayout.widget.a(getContext(), this, i10);
    }

    void removeValueModifier(d dVar) {
        if (dVar == null) {
            return;
        }
        this.mModifiers.remove(dVar);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        markHierarchyDirty();
        super.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void resolveMeasuredDimension(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
        c cVar = this.mMeasurer;
        int i14 = cVar.f2237e;
        int iResolveSizeAndState = View.resolveSizeAndState(i12 + cVar.f2236d, i10, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i13 + i14, i11, 0) & 16777215;
        int iMin = Math.min(this.mMaxWidth, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.mMaxHeight, iResolveSizeAndState2);
        if (z10) {
            iMin |= 16777216;
        }
        if (z11) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
        this.mLastMeasureWidth = iMin;
        this.mLastMeasureHeight = iMin2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void resolveSystem(androidx.constraintlayout.core.widgets.d dVar, int i10, int i11, int i12) {
        int i13;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        int iMax = Math.max(0, getPaddingTop());
        int iMax2 = Math.max(0, getPaddingBottom());
        int i14 = iMax + iMax2;
        int paddingWidth = getPaddingWidth();
        this.mMeasurer.c(i11, i12, iMax, iMax2, paddingWidth, i14);
        int iMax3 = Math.max(0, getPaddingStart());
        int iMax4 = Math.max(0, getPaddingEnd());
        if (iMax3 > 0 || iMax4 > 0) {
            if (isRtl()) {
                i13 = iMax4;
            }
            int i15 = size - paddingWidth;
            int i16 = size2 - i14;
            setSelfDimensionBehaviour(dVar, mode, i15, mode2, i16);
            dVar.X1(i10, mode, i15, mode2, i16, this.mLastMeasureWidth, this.mLastMeasureHeight, i13, iMax);
        }
        iMax3 = Math.max(0, getPaddingLeft());
        i13 = iMax3;
        int i17 = size - paddingWidth;
        int i18 = size2 - i14;
        setSelfDimensionBehaviour(dVar, mode, i17, mode2, i18);
        dVar.X1(i10, mode, i17, mode2, i18, this.mLastMeasureWidth, this.mLastMeasureHeight, i13, iMax);
    }

    public void setConstraintSet(androidx.constraintlayout.widget.b bVar) {
        this.mConstraintSet = bVar;
    }

    public void setDesignInformation(int i10, Object obj, Object obj2) {
        if (i10 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.mDesignIds == null) {
                this.mDesignIds = new HashMap<>();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            this.mDesignIds.put(strSubstring, (Integer) obj2);
        }
    }

    @Override // android.view.View
    public void setId(int i10) {
        this.mChildrenByIds.remove(getId());
        super.setId(i10);
        this.mChildrenByIds.put(getId(), this);
    }

    public void setMaxHeight(int i10) {
        if (i10 == this.mMaxHeight) {
            return;
        }
        this.mMaxHeight = i10;
        requestLayout();
    }

    public void setMaxWidth(int i10) {
        if (i10 == this.mMaxWidth) {
            return;
        }
        this.mMaxWidth = i10;
        requestLayout();
    }

    public void setMinHeight(int i10) {
        if (i10 == this.mMinHeight) {
            return;
        }
        this.mMinHeight = i10;
        requestLayout();
    }

    public void setMinWidth(int i10) {
        if (i10 == this.mMinWidth) {
            return;
        }
        this.mMinWidth = i10;
        requestLayout();
    }

    public void setOnConstraintsChanged(androidx.constraintlayout.widget.c cVar) {
        androidx.constraintlayout.widget.a aVar = this.mConstraintLayoutSpec;
        if (aVar != null) {
            aVar.c(cVar);
        }
    }

    public void setOptimizationLevel(int i10) {
        this.mOptimizationLevel = i10;
        this.mLayoutWidget.c2(i10);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r2
      0x003e: PHI (r2v4 androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour) = 
      (r2v3 androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour)
      (r2v0 androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour)
     binds: [B:21:0x004a, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    protected void setSelfDimensionBehaviour(androidx.constraintlayout.core.widgets.d dVar, int i10, int i11, int i12, int i13) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        c cVar = this.mMeasurer;
        int i14 = cVar.f2237e;
        int i15 = cVar.f2236d;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.FIXED;
        int childCount = getChildCount();
        if (i10 == Integer.MIN_VALUE) {
            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i11 = Math.max(0, this.mMinWidth);
            }
        } else if (i10 == 0) {
            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            i11 = childCount == 0 ? Math.max(0, this.mMinWidth) : 0;
        } else if (i10 != 1073741824) {
            dimensionBehaviour = dimensionBehaviour2;
        } else {
            i11 = Math.min(this.mMaxWidth - i15, i11);
            dimensionBehaviour = dimensionBehaviour2;
        }
        if (i12 == Integer.MIN_VALUE) {
            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i13 = Math.max(0, this.mMinHeight);
            }
        } else if (i12 == 0) {
            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i13 = Math.max(0, this.mMinHeight);
            } else {
                i13 = 0;
            }
        } else if (i12 != 1073741824) {
            i13 = 0;
        } else {
            i13 = Math.min(this.mMaxHeight - i14, i13);
        }
        if (i11 != dVar.Y() || i13 != dVar.z()) {
            dVar.T1();
        }
        dVar.r1(0);
        dVar.s1(0);
        dVar.c1(this.mMaxWidth - i15);
        dVar.b1(this.mMaxHeight - i14);
        dVar.f1(0);
        dVar.e1(0);
        dVar.U0(dimensionBehaviour);
        dVar.p1(i11);
        dVar.l1(dimensionBehaviour2);
        dVar.Q0(i13);
        dVar.f1(this.mMinWidth - i15);
        dVar.e1(this.mMinHeight - i14);
    }

    public void setState(int i10, int i11, int i12) {
        androidx.constraintlayout.widget.a aVar = this.mConstraintLayoutSpec;
        if (aVar != null) {
            aVar.d(i10, i11, i12);
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public b generateDefaultLayoutParams() {
        return new b(-2, -2);
    }

    @Override // android.view.ViewGroup
    public b generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new androidx.constraintlayout.core.widgets.d();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.mMaxHeight = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new c(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(attributeSet, 0, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new androidx.constraintlayout.core.widgets.d();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.mMaxHeight = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new c(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(attributeSet, i10, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new androidx.constraintlayout.core.widgets.d();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.mMaxHeight = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new c(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(attributeSet, i10, i11);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class b extends ViewGroup.MarginLayoutParams {
        public int A;
        public int B;
        public int C;
        public int D;
        boolean E;
        boolean F;
        public float G;
        public float H;
        public String I;
        float J;
        int K;
        public float L;
        public float M;
        public int N;
        public int O;
        public int P;
        public int Q;
        public int R;
        public int S;
        public int T;
        public int U;
        public float V;
        public float W;
        public int X;
        public int Y;
        public int Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2183a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public boolean f2184a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2185b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public boolean f2186b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f2187c;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public String f2188c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f2189d;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f2190d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2191e;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        boolean f2192e0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f2193f;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        boolean f2194f0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f2195g;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        boolean f2196g0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f2197h;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        boolean f2198h0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f2199i;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        boolean f2200i0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f2201j;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        boolean f2202j0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f2203k;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        boolean f2204k0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f2205l;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        int f2206l0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f2207m;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        int f2208m0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f2209n;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        int f2210n0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f2211o;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        int f2212o0;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f2213p;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        int f2214p0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f2215q;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        int f2216q0;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public float f2217r;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        float f2218r0;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f2219s;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        int f2220s0;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f2221t;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        int f2222t0;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f2223u;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        float f2224u0;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f2225v;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        ConstraintWidget f2226v0;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f2227w;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        public boolean f2228w0;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f2229x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f2230y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f2231z;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final SparseIntArray f2232a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f2232a = sparseIntArray;
                sparseIntArray.append(e.O2, 64);
                sparseIntArray.append(e.f2568r2, 65);
                sparseIntArray.append(e.A2, 8);
                sparseIntArray.append(e.B2, 9);
                sparseIntArray.append(e.D2, 10);
                sparseIntArray.append(e.E2, 11);
                sparseIntArray.append(e.K2, 12);
                sparseIntArray.append(e.J2, 13);
                sparseIntArray.append(e.f2458h2, 14);
                sparseIntArray.append(e.f2447g2, 15);
                sparseIntArray.append(e.f2399c2, 16);
                sparseIntArray.append(e.f2423e2, 52);
                sparseIntArray.append(e.f2411d2, 53);
                sparseIntArray.append(e.f2469i2, 2);
                sparseIntArray.append(e.f2491k2, 3);
                sparseIntArray.append(e.f2480j2, 4);
                sparseIntArray.append(e.T2, 49);
                sparseIntArray.append(e.U2, 50);
                sparseIntArray.append(e.f2535o2, 5);
                sparseIntArray.append(e.f2546p2, 6);
                sparseIntArray.append(e.f2557q2, 7);
                sparseIntArray.append(e.X1, 67);
                sparseIntArray.append(e.f2446g1, 1);
                sparseIntArray.append(e.F2, 17);
                sparseIntArray.append(e.G2, 18);
                sparseIntArray.append(e.f2524n2, 19);
                sparseIntArray.append(e.f2513m2, 20);
                sparseIntArray.append(e.Y2, 21);
                sparseIntArray.append(e.f2388b3, 22);
                sparseIntArray.append(e.Z2, 23);
                sparseIntArray.append(e.W2, 24);
                sparseIntArray.append(e.f2376a3, 25);
                sparseIntArray.append(e.X2, 26);
                sparseIntArray.append(e.V2, 55);
                sparseIntArray.append(e.f2400c3, 54);
                sparseIntArray.append(e.f2623w2, 29);
                sparseIntArray.append(e.L2, 30);
                sparseIntArray.append(e.f2502l2, 44);
                sparseIntArray.append(e.f2645y2, 45);
                sparseIntArray.append(e.N2, 46);
                sparseIntArray.append(e.f2634x2, 47);
                sparseIntArray.append(e.M2, 48);
                sparseIntArray.append(e.f2375a2, 27);
                sparseIntArray.append(e.Z1, 28);
                sparseIntArray.append(e.P2, 31);
                sparseIntArray.append(e.f2579s2, 32);
                sparseIntArray.append(e.R2, 33);
                sparseIntArray.append(e.Q2, 34);
                sparseIntArray.append(e.S2, 35);
                sparseIntArray.append(e.f2601u2, 36);
                sparseIntArray.append(e.f2590t2, 37);
                sparseIntArray.append(e.f2612v2, 38);
                sparseIntArray.append(e.f2656z2, 39);
                sparseIntArray.append(e.I2, 40);
                sparseIntArray.append(e.C2, 41);
                sparseIntArray.append(e.f2435f2, 42);
                sparseIntArray.append(e.f2387b2, 43);
                sparseIntArray.append(e.H2, 51);
                sparseIntArray.append(e.f2424e3, 66);
            }
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2183a = -1;
            this.f2185b = -1;
            this.f2187c = -1.0f;
            this.f2189d = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f2191e = -1;
            this.f2193f = -1;
            this.f2195g = -1;
            this.f2197h = -1;
            this.f2199i = -1;
            this.f2201j = -1;
            this.f2203k = -1;
            this.f2205l = -1;
            this.f2207m = -1;
            this.f2209n = -1;
            this.f2211o = -1;
            this.f2213p = -1;
            this.f2215q = 0;
            this.f2217r = 0.0f;
            this.f2219s = -1;
            this.f2221t = -1;
            this.f2223u = -1;
            this.f2225v = -1;
            this.f2227w = RecyclerView.UNDEFINED_DURATION;
            this.f2229x = RecyclerView.UNDEFINED_DURATION;
            this.f2230y = RecyclerView.UNDEFINED_DURATION;
            this.f2231z = RecyclerView.UNDEFINED_DURATION;
            this.A = RecyclerView.UNDEFINED_DURATION;
            this.B = RecyclerView.UNDEFINED_DURATION;
            this.C = RecyclerView.UNDEFINED_DURATION;
            this.D = 0;
            this.E = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.F = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.f2184a0 = false;
            this.f2186b0 = false;
            this.f2188c0 = null;
            this.f2190d0 = 0;
            this.f2192e0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f2194f0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f2196g0 = false;
            this.f2198h0 = false;
            this.f2200i0 = false;
            this.f2202j0 = false;
            this.f2204k0 = false;
            this.f2206l0 = -1;
            this.f2208m0 = -1;
            this.f2210n0 = -1;
            this.f2212o0 = -1;
            this.f2214p0 = RecyclerView.UNDEFINED_DURATION;
            this.f2216q0 = RecyclerView.UNDEFINED_DURATION;
            this.f2218r0 = 0.5f;
            this.f2226v0 = new ConstraintWidget();
            this.f2228w0 = false;
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
                ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
                ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
                ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
                setMarginStart(marginLayoutParams.getMarginStart());
                setMarginEnd(marginLayoutParams.getMarginEnd());
            }
            if (layoutParams instanceof b) {
                b bVar = (b) layoutParams;
                this.f2183a = bVar.f2183a;
                this.f2185b = bVar.f2185b;
                this.f2187c = bVar.f2187c;
                this.f2189d = bVar.f2189d;
                this.f2191e = bVar.f2191e;
                this.f2193f = bVar.f2193f;
                this.f2195g = bVar.f2195g;
                this.f2197h = bVar.f2197h;
                this.f2199i = bVar.f2199i;
                this.f2201j = bVar.f2201j;
                this.f2203k = bVar.f2203k;
                this.f2205l = bVar.f2205l;
                this.f2207m = bVar.f2207m;
                this.f2209n = bVar.f2209n;
                this.f2211o = bVar.f2211o;
                this.f2213p = bVar.f2213p;
                this.f2215q = bVar.f2215q;
                this.f2217r = bVar.f2217r;
                this.f2219s = bVar.f2219s;
                this.f2221t = bVar.f2221t;
                this.f2223u = bVar.f2223u;
                this.f2225v = bVar.f2225v;
                this.f2227w = bVar.f2227w;
                this.f2229x = bVar.f2229x;
                this.f2230y = bVar.f2230y;
                this.f2231z = bVar.f2231z;
                this.A = bVar.A;
                this.B = bVar.B;
                this.C = bVar.C;
                this.D = bVar.D;
                this.G = bVar.G;
                this.H = bVar.H;
                this.I = bVar.I;
                this.J = bVar.J;
                this.K = bVar.K;
                this.L = bVar.L;
                this.M = bVar.M;
                this.N = bVar.N;
                this.O = bVar.O;
                this.f2184a0 = bVar.f2184a0;
                this.f2186b0 = bVar.f2186b0;
                this.P = bVar.P;
                this.Q = bVar.Q;
                this.R = bVar.R;
                this.T = bVar.T;
                this.S = bVar.S;
                this.U = bVar.U;
                this.V = bVar.V;
                this.W = bVar.W;
                this.X = bVar.X;
                this.Y = bVar.Y;
                this.Z = bVar.Z;
                this.f2192e0 = bVar.f2192e0;
                this.f2194f0 = bVar.f2194f0;
                this.f2196g0 = bVar.f2196g0;
                this.f2198h0 = bVar.f2198h0;
                this.f2206l0 = bVar.f2206l0;
                this.f2208m0 = bVar.f2208m0;
                this.f2210n0 = bVar.f2210n0;
                this.f2212o0 = bVar.f2212o0;
                this.f2214p0 = bVar.f2214p0;
                this.f2216q0 = bVar.f2216q0;
                this.f2218r0 = bVar.f2218r0;
                this.f2188c0 = bVar.f2188c0;
                this.f2190d0 = bVar.f2190d0;
                this.f2226v0 = bVar.f2226v0;
                this.E = bVar.E;
                this.F = bVar.F;
            }
        }

        public String a() {
            return this.f2188c0;
        }

        public ConstraintWidget b() {
            return this.f2226v0;
        }

        public void c() {
            this.f2198h0 = false;
            this.f2192e0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f2194f0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            int i10 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i10 == -2 && this.f2184a0) {
                this.f2192e0 = false;
                if (this.P == 0) {
                    this.P = 1;
                }
            }
            int i11 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i11 == -2 && this.f2186b0) {
                this.f2194f0 = false;
                if (this.Q == 0) {
                    this.Q = 1;
                }
            }
            if (i10 == 0 || i10 == -1) {
                this.f2192e0 = false;
                if (i10 == 0 && this.P == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f2184a0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
                }
            }
            if (i11 == 0 || i11 == -1) {
                this.f2194f0 = false;
                if (i11 == 0 && this.Q == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f2186b0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
                }
            }
            if (this.f2187c == -1.0f && this.f2183a == -1 && this.f2185b == -1) {
                return;
            }
            this.f2198h0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f2192e0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f2194f0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            if (!(this.f2226v0 instanceof androidx.constraintlayout.core.widgets.f)) {
                this.f2226v0 = new androidx.constraintlayout.core.widgets.f();
            }
            ((androidx.constraintlayout.core.widgets.f) this.f2226v0).F1(this.Z);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x004a  */
        /* JADX WARN: Code duplicated, block: B:20:0x0051  */
        /* JADX WARN: Code duplicated, block: B:23:0x0058  */
        /* JADX WARN: Code duplicated, block: B:26:0x005e  */
        /* JADX WARN: Code duplicated, block: B:29:0x0064  */
        /* JADX WARN: Code duplicated, block: B:38:0x007a  */
        /* JADX WARN: Code duplicated, block: B:39:0x0082 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:40:0x0084  */
        /* JADX WARN: Code duplicated, block: B:41:0x008b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:42:0x008d  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        public void resolveLayoutDirection(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            int i15 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i16 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i10);
            boolean z10 = false;
            boolean z11 = 1 == getLayoutDirection();
            this.f2210n0 = -1;
            this.f2212o0 = -1;
            this.f2206l0 = -1;
            this.f2208m0 = -1;
            this.f2214p0 = this.f2227w;
            this.f2216q0 = this.f2230y;
            float f10 = this.G;
            this.f2218r0 = f10;
            int i17 = this.f2183a;
            this.f2220s0 = i17;
            int i18 = this.f2185b;
            this.f2222t0 = i18;
            float f11 = this.f2187c;
            this.f2224u0 = f11;
            if (z11) {
                int i19 = this.f2219s;
                if (i19 != -1) {
                    this.f2210n0 = i19;
                } else {
                    int i20 = this.f2221t;
                    if (i20 != -1) {
                        this.f2212o0 = i20;
                    } else {
                        i11 = this.f2223u;
                        if (i11 != -1) {
                            this.f2208m0 = i11;
                            z10 = true;
                        }
                        i12 = this.f2225v;
                        if (i12 != -1) {
                            this.f2206l0 = i12;
                            z10 = true;
                        }
                        i13 = this.A;
                        if (i13 != Integer.MIN_VALUE) {
                            this.f2216q0 = i13;
                        }
                        i14 = this.B;
                        if (i14 != Integer.MIN_VALUE) {
                            this.f2214p0 = i14;
                        }
                        if (z10) {
                            this.f2218r0 = 1.0f - f10;
                        }
                        if (this.f2198h0 && this.Z == 1 && this.f2189d) {
                            if (f11 != -1.0f) {
                                this.f2224u0 = 1.0f - f11;
                                this.f2220s0 = -1;
                                this.f2222t0 = -1;
                            } else if (i17 != -1) {
                                this.f2222t0 = i17;
                                this.f2220s0 = -1;
                                this.f2224u0 = -1.0f;
                            } else if (i18 != -1) {
                                this.f2220s0 = i18;
                                this.f2222t0 = -1;
                                this.f2224u0 = -1.0f;
                            }
                        }
                    }
                }
                z10 = true;
                i11 = this.f2223u;
                if (i11 != -1) {
                    this.f2208m0 = i11;
                    z10 = true;
                }
                i12 = this.f2225v;
                if (i12 != -1) {
                    this.f2206l0 = i12;
                    z10 = true;
                }
                i13 = this.A;
                if (i13 != Integer.MIN_VALUE) {
                    this.f2216q0 = i13;
                }
                i14 = this.B;
                if (i14 != Integer.MIN_VALUE) {
                    this.f2214p0 = i14;
                }
                if (z10) {
                    this.f2218r0 = 1.0f - f10;
                }
                if (this.f2198h0) {
                    if (f11 != -1.0f) {
                        this.f2224u0 = 1.0f - f11;
                        this.f2220s0 = -1;
                        this.f2222t0 = -1;
                    } else if (i17 != -1) {
                        this.f2222t0 = i17;
                        this.f2220s0 = -1;
                        this.f2224u0 = -1.0f;
                    } else if (i18 != -1) {
                        this.f2220s0 = i18;
                        this.f2222t0 = -1;
                        this.f2224u0 = -1.0f;
                    }
                }
            } else {
                int i21 = this.f2219s;
                if (i21 != -1) {
                    this.f2208m0 = i21;
                }
                int i22 = this.f2221t;
                if (i22 != -1) {
                    this.f2206l0 = i22;
                }
                int i23 = this.f2223u;
                if (i23 != -1) {
                    this.f2210n0 = i23;
                }
                int i24 = this.f2225v;
                if (i24 != -1) {
                    this.f2212o0 = i24;
                }
                int i25 = this.A;
                if (i25 != Integer.MIN_VALUE) {
                    this.f2214p0 = i25;
                }
                int i26 = this.B;
                if (i26 != Integer.MIN_VALUE) {
                    this.f2216q0 = i26;
                }
            }
            if (this.f2223u == -1 && this.f2225v == -1 && this.f2221t == -1 && this.f2219s == -1) {
                int i27 = this.f2195g;
                if (i27 != -1) {
                    this.f2210n0 = i27;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                    }
                } else {
                    int i28 = this.f2197h;
                    if (i28 != -1) {
                        this.f2212o0 = i28;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                        }
                    }
                }
                int i29 = this.f2191e;
                if (i29 != -1) {
                    this.f2206l0 = i29;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                    return;
                }
                int i30 = this.f2193f;
                if (i30 != -1) {
                    this.f2208m0 = i30;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                }
            }
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2183a = -1;
            this.f2185b = -1;
            this.f2187c = -1.0f;
            this.f2189d = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f2191e = -1;
            this.f2193f = -1;
            this.f2195g = -1;
            this.f2197h = -1;
            this.f2199i = -1;
            this.f2201j = -1;
            this.f2203k = -1;
            this.f2205l = -1;
            this.f2207m = -1;
            this.f2209n = -1;
            this.f2211o = -1;
            this.f2213p = -1;
            this.f2215q = 0;
            this.f2217r = 0.0f;
            this.f2219s = -1;
            this.f2221t = -1;
            this.f2223u = -1;
            this.f2225v = -1;
            this.f2227w = RecyclerView.UNDEFINED_DURATION;
            this.f2229x = RecyclerView.UNDEFINED_DURATION;
            this.f2230y = RecyclerView.UNDEFINED_DURATION;
            this.f2231z = RecyclerView.UNDEFINED_DURATION;
            this.A = RecyclerView.UNDEFINED_DURATION;
            this.B = RecyclerView.UNDEFINED_DURATION;
            this.C = RecyclerView.UNDEFINED_DURATION;
            this.D = 0;
            this.E = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.F = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.f2184a0 = false;
            this.f2186b0 = false;
            this.f2188c0 = null;
            this.f2190d0 = 0;
            this.f2192e0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f2194f0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f2196g0 = false;
            this.f2198h0 = false;
            this.f2200i0 = false;
            this.f2202j0 = false;
            this.f2204k0 = false;
            this.f2206l0 = -1;
            this.f2208m0 = -1;
            this.f2210n0 = -1;
            this.f2212o0 = -1;
            this.f2214p0 = RecyclerView.UNDEFINED_DURATION;
            this.f2216q0 = RecyclerView.UNDEFINED_DURATION;
            this.f2218r0 = 0.5f;
            this.f2226v0 = new ConstraintWidget();
            this.f2228w0 = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.f2434f1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                int i11 = a.f2232a.get(index);
                switch (i11) {
                    case 1:
                        this.Z = typedArrayObtainStyledAttributes.getInt(index, this.Z);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f2213p);
                        this.f2213p = resourceId;
                        if (resourceId == -1) {
                            this.f2213p = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.f2215q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2215q);
                        break;
                    case 4:
                        float f10 = typedArrayObtainStyledAttributes.getFloat(index, this.f2217r) % 360.0f;
                        this.f2217r = f10;
                        if (f10 < 0.0f) {
                            this.f2217r = (360.0f - f10) % 360.0f;
                        }
                        break;
                    case 5:
                        this.f2183a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f2183a);
                        break;
                    case 6:
                        this.f2185b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f2185b);
                        break;
                    case 7:
                        this.f2187c = typedArrayObtainStyledAttributes.getFloat(index, this.f2187c);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2191e);
                        this.f2191e = resourceId2;
                        if (resourceId2 == -1) {
                            this.f2191e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2193f);
                        this.f2193f = resourceId3;
                        if (resourceId3 == -1) {
                            this.f2193f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2195g);
                        this.f2195g = resourceId4;
                        if (resourceId4 == -1) {
                            this.f2195g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2197h);
                        this.f2197h = resourceId5;
                        if (resourceId5 == -1) {
                            this.f2197h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2199i);
                        this.f2199i = resourceId6;
                        if (resourceId6 == -1) {
                            this.f2199i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2201j);
                        this.f2201j = resourceId7;
                        if (resourceId7 == -1) {
                            this.f2201j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2203k);
                        this.f2203k = resourceId8;
                        if (resourceId8 == -1) {
                            this.f2203k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2205l);
                        this.f2205l = resourceId9;
                        if (resourceId9 == -1) {
                            this.f2205l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2207m);
                        this.f2207m = resourceId10;
                        if (resourceId10 == -1) {
                            this.f2207m = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2219s);
                        this.f2219s = resourceId11;
                        if (resourceId11 == -1) {
                            this.f2219s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2221t);
                        this.f2221t = resourceId12;
                        if (resourceId12 == -1) {
                            this.f2221t = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2223u);
                        this.f2223u = resourceId13;
                        if (resourceId13 == -1) {
                            this.f2223u = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2225v);
                        this.f2225v = resourceId14;
                        if (resourceId14 == -1) {
                            this.f2225v = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.f2227w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2227w);
                        break;
                    case 22:
                        this.f2229x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2229x);
                        break;
                    case 23:
                        this.f2230y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2230y);
                        break;
                    case 24:
                        this.f2231z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2231z);
                        break;
                    case 25:
                        this.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.A);
                        break;
                    case 26:
                        this.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.B);
                        break;
                    case 27:
                        this.f2184a0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f2184a0);
                        break;
                    case 28:
                        this.f2186b0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f2186b0);
                        break;
                    case 29:
                        this.G = typedArrayObtainStyledAttributes.getFloat(index, this.G);
                        break;
                    case 30:
                        this.H = typedArrayObtainStyledAttributes.getFloat(index, this.H);
                        break;
                    case 31:
                        this.P = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 32:
                        this.Q = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 33:
                        try {
                            this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.R);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.R) == -2) {
                                this.R = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.T);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.T) == -2) {
                                this.T = -2;
                            }
                        }
                        break;
                    case 35:
                        this.V = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.V));
                        this.P = 2;
                        break;
                    case 36:
                        try {
                            this.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.S);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.S) == -2) {
                                this.S = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.U);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.U) == -2) {
                                this.U = -2;
                            }
                        }
                        break;
                    case 38:
                        this.W = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.W));
                        this.Q = 2;
                        break;
                    default:
                        switch (i11) {
                            case 44:
                                androidx.constraintlayout.widget.b.K(this, typedArrayObtainStyledAttributes.getString(index));
                                break;
                            case 45:
                                this.L = typedArrayObtainStyledAttributes.getFloat(index, this.L);
                                break;
                            case 46:
                                this.M = typedArrayObtainStyledAttributes.getFloat(index, this.M);
                                break;
                            case 47:
                                this.N = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.O = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.X = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.X);
                                break;
                            case 50:
                                this.Y = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.Y);
                                break;
                            case 51:
                                this.f2188c0 = typedArrayObtainStyledAttributes.getString(index);
                                break;
                            case 52:
                                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2209n);
                                this.f2209n = resourceId15;
                                if (resourceId15 == -1) {
                                    this.f2209n = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 53:
                                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2211o);
                                this.f2211o = resourceId16;
                                if (resourceId16 == -1) {
                                    this.f2211o = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 54:
                                this.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.D);
                                break;
                            case 55:
                                this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.C);
                                break;
                            default:
                                switch (i11) {
                                    case 64:
                                        androidx.constraintlayout.widget.b.I(this, typedArrayObtainStyledAttributes, index, 0);
                                        this.E = ConstraintLayout.USE_CONSTRAINTS_HELPER;
                                        break;
                                    case 65:
                                        androidx.constraintlayout.widget.b.I(this, typedArrayObtainStyledAttributes, index, 1);
                                        this.F = ConstraintLayout.USE_CONSTRAINTS_HELPER;
                                        break;
                                    case 66:
                                        this.f2190d0 = typedArrayObtainStyledAttributes.getInt(index, this.f2190d0);
                                        break;
                                    case 67:
                                        this.f2189d = typedArrayObtainStyledAttributes.getBoolean(index, this.f2189d);
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            c();
        }

        public b(int i10, int i11) {
            super(i10, i11);
            this.f2183a = -1;
            this.f2185b = -1;
            this.f2187c = -1.0f;
            this.f2189d = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f2191e = -1;
            this.f2193f = -1;
            this.f2195g = -1;
            this.f2197h = -1;
            this.f2199i = -1;
            this.f2201j = -1;
            this.f2203k = -1;
            this.f2205l = -1;
            this.f2207m = -1;
            this.f2209n = -1;
            this.f2211o = -1;
            this.f2213p = -1;
            this.f2215q = 0;
            this.f2217r = 0.0f;
            this.f2219s = -1;
            this.f2221t = -1;
            this.f2223u = -1;
            this.f2225v = -1;
            this.f2227w = RecyclerView.UNDEFINED_DURATION;
            this.f2229x = RecyclerView.UNDEFINED_DURATION;
            this.f2230y = RecyclerView.UNDEFINED_DURATION;
            this.f2231z = RecyclerView.UNDEFINED_DURATION;
            this.A = RecyclerView.UNDEFINED_DURATION;
            this.B = RecyclerView.UNDEFINED_DURATION;
            this.C = RecyclerView.UNDEFINED_DURATION;
            this.D = 0;
            this.E = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.F = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.f2184a0 = false;
            this.f2186b0 = false;
            this.f2188c0 = null;
            this.f2190d0 = 0;
            this.f2192e0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f2194f0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f2196g0 = false;
            this.f2198h0 = false;
            this.f2200i0 = false;
            this.f2202j0 = false;
            this.f2204k0 = false;
            this.f2206l0 = -1;
            this.f2208m0 = -1;
            this.f2210n0 = -1;
            this.f2212o0 = -1;
            this.f2214p0 = RecyclerView.UNDEFINED_DURATION;
            this.f2216q0 = RecyclerView.UNDEFINED_DURATION;
            this.f2218r0 = 0.5f;
            this.f2226v0 = new ConstraintWidget();
            this.f2228w0 = false;
        }
    }
}
