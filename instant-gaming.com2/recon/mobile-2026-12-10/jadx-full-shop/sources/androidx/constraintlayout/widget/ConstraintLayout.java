package androidx.constraintlayout.widget;

import android.annotation.TargetApi;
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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2177a;

        static {
            int[] iArr = new int[ConstraintWidget.DimensionBehaviour.values().length];
            f2177a = iArr;
            try {
                iArr[ConstraintWidget.DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2177a[ConstraintWidget.DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2177a[ConstraintWidget.DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2177a[ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class c implements androidx.constraintlayout.core.widgets.analyzer.b.InterfaceC0026b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ConstraintLayout f2228a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2229b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f2230c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f2231d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f2232e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f2233f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f2234g;

        c(ConstraintLayout constraintLayout) {
            this.f2228a = constraintLayout;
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
            int childCount = this.f2228a.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = this.f2228a.getChildAt(i10);
                if (childAt instanceof Placeholder) {
                    ((Placeholder) childAt).updatePostMeasure(this.f2228a);
                }
            }
            int size = this.f2228a.mConstraintHelpers.size();
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    ((ConstraintHelper) this.f2228a.mConstraintHelpers.get(i11)).updatePostMeasure(this.f2228a);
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
                aVar.f1660e = 0;
                aVar.f1661f = 0;
                aVar.f1662g = 0;
                return;
            }
            if (constraintWidget.M() == null) {
                return;
            }
            ConstraintLayout.access$000(ConstraintLayout.this);
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = aVar.f1656a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = aVar.f1657b;
            int i11 = aVar.f1658c;
            int i12 = aVar.f1659d;
            int i13 = this.f2229b + this.f2230c;
            int i14 = this.f2231d;
            View view = (View) constraintWidget.u();
            int[] iArr = a.f2177a;
            int i15 = iArr[dimensionBehaviour.ordinal()];
            if (i15 == 1) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
            } else if (i15 == 2) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f2233f, i14, -2);
            } else if (i15 == 3) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f2233f, i14 + constraintWidget.D(), -1);
            } else if (i15 != 4) {
                iMakeMeasureSpec = 0;
            } else {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f2233f, i14, -2);
                boolean z10 = constraintWidget.f1598w == 1;
                int i16 = aVar.f1665j;
                if (i16 == androidx.constraintlayout.core.widgets.analyzer.b.a.f1654l || i16 == androidx.constraintlayout.core.widgets.analyzer.b.a.f1655m) {
                    boolean z11 = view.getMeasuredHeight() == constraintWidget.z();
                    if (aVar.f1665j == androidx.constraintlayout.core.widgets.analyzer.b.a.f1655m || !z10 || ((z10 && z11) || (view instanceof Placeholder) || constraintWidget.p0())) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(constraintWidget.Y(), 1073741824);
                    }
                }
            }
            int i17 = iArr[dimensionBehaviour2.ordinal()];
            if (i17 == 1) {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
            } else if (i17 == 2) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f2234g, i13, -2);
            } else if (i17 == 3) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f2234g, i13 + constraintWidget.W(), -1);
            } else if (i17 != 4) {
                iMakeMeasureSpec2 = 0;
            } else {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f2234g, i13, -2);
                boolean z12 = constraintWidget.f1600x == 1;
                int i18 = aVar.f1665j;
                if (i18 == androidx.constraintlayout.core.widgets.analyzer.b.a.f1654l || i18 == androidx.constraintlayout.core.widgets.analyzer.b.a.f1655m) {
                    boolean z13 = view.getMeasuredWidth() == constraintWidget.Y();
                    if (aVar.f1665j == androidx.constraintlayout.core.widgets.analyzer.b.a.f1655m || !z12 || ((z12 && z13) || (view instanceof Placeholder) || constraintWidget.q0())) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(constraintWidget.z(), 1073741824);
                    }
                }
            }
            androidx.constraintlayout.core.widgets.d dVar = (androidx.constraintlayout.core.widgets.d) constraintWidget.M();
            if (dVar != null && androidx.constraintlayout.core.widgets.g.b(ConstraintLayout.this.mOptimizationLevel, UserVerificationMethods.USER_VERIFY_HANDPRINT) && view.getMeasuredWidth() == constraintWidget.Y() && view.getMeasuredWidth() < dVar.Y() && view.getMeasuredHeight() == constraintWidget.z() && view.getMeasuredHeight() < dVar.z() && view.getBaseline() == constraintWidget.r() && !constraintWidget.o0() && d(constraintWidget.E(), iMakeMeasureSpec, constraintWidget.Y()) && d(constraintWidget.F(), iMakeMeasureSpec2, constraintWidget.z())) {
                aVar.f1660e = constraintWidget.Y();
                aVar.f1661f = constraintWidget.z();
                aVar.f1662g = constraintWidget.r();
                return;
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            boolean z14 = dimensionBehaviour == dimensionBehaviour3;
            boolean z15 = dimensionBehaviour2 == dimensionBehaviour3;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            boolean z16 = dimensionBehaviour2 == dimensionBehaviour4 || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.FIXED;
            boolean z17 = dimensionBehaviour == dimensionBehaviour4 || dimensionBehaviour == ConstraintWidget.DimensionBehaviour.FIXED;
            boolean z18 = z14 && constraintWidget.f1565f0 > 0.0f;
            boolean z19 = z15 && constraintWidget.f1565f0 > 0.0f;
            if (view == null) {
                return;
            }
            b bVar = (b) view.getLayoutParams();
            int i19 = aVar.f1665j;
            if (i19 != androidx.constraintlayout.core.widgets.analyzer.b.a.f1654l && i19 != androidx.constraintlayout.core.widgets.analyzer.b.a.f1655m && z14 && constraintWidget.f1598w == 0 && z15 && constraintWidget.f1600x == 0) {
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
                int i20 = constraintWidget.f1604z;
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
                        iMax = (int) ((iMax2 * constraintWidget.f1565f0) + 0.5f);
                    } else if (z19 && z20) {
                        iMax2 = (int) ((iMax / constraintWidget.f1565f0) + 0.5f);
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
            aVar.f1664i = (iMax == aVar.f1658c && iMax2 == aVar.f1659d) ? false : ConstraintLayout.USE_CONSTRAINTS_HELPER;
            if (bVar.f2191g0) {
                z22 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            }
            if (z22 && baseline != -1 && constraintWidget.r() != baseline) {
                aVar.f1664i = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            }
            aVar.f1660e = iMax;
            aVar.f1661f = iMax2;
            aVar.f1663h = z22;
            aVar.f1662g = baseline;
            ConstraintLayout.access$000(ConstraintLayout.this);
        }

        public void c(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f2229b = i12;
            this.f2230c = i13;
            this.f2231d = i14;
            this.f2232e = i15;
            this.f2233f = i10;
            this.f2234g = i11;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        return ((b) viewFindViewById.getLayoutParams()).f2221v0;
    }

    private void init(AttributeSet attributeSet, int i10, int i11) {
        this.mLayoutWidget.G0(this);
        this.mLayoutWidget.b2(this.mMeasurer);
        this.mChildrenByIds.put(getId(), this);
        this.mConstraintSet = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.f2429f1, i10, i11);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i12);
                if (index == e.f2540p1) {
                    this.mMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinWidth);
                } else if (index == e.f2551q1) {
                    this.mMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinHeight);
                } else if (index == e.f2518n1) {
                    this.mMaxWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxWidth);
                } else if (index == e.f2529o1) {
                    this.mMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxHeight);
                } else if (index == e.f2407d3) {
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
        bVar.f2191g0 = USE_CONSTRAINTS_HELPER;
        ConstraintAnchor.Type type2 = ConstraintAnchor.Type.BASELINE;
        if (type == type2) {
            b bVar2 = (b) view.getLayoutParams();
            bVar2.f2191g0 = USE_CONSTRAINTS_HELPER;
            bVar2.f2221v0.P0(USE_CONSTRAINTS_HELPER);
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
        bVar.f2223w0 = false;
        constraintWidget.o1(view.getVisibility());
        if (bVar.f2197j0) {
            constraintWidget.Y0(USE_CONSTRAINTS_HELPER);
            constraintWidget.o1(8);
        }
        constraintWidget.G0(view);
        if (view instanceof ConstraintHelper) {
            ((ConstraintHelper) view).resolveRtl(constraintWidget, this.mLayoutWidget.V1());
        }
        if (bVar.f2193h0) {
            androidx.constraintlayout.core.widgets.f fVar = (androidx.constraintlayout.core.widgets.f) constraintWidget;
            int i11 = bVar.f2215s0;
            int i12 = bVar.f2217t0;
            float f11 = bVar.f2219u0;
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
        int i13 = bVar.f2201l0;
        int i14 = bVar.f2203m0;
        int i15 = bVar.f2205n0;
        int i16 = bVar.f2207o0;
        int i17 = bVar.f2209p0;
        int i18 = bVar.f2211q0;
        float f12 = bVar.f2213r0;
        int i19 = bVar.f2208p;
        if (i19 != -1) {
            ConstraintWidget constraintWidget7 = sparseArray.get(i19);
            if (constraintWidget7 != null) {
                constraintWidget.m(constraintWidget7, bVar.f2212r, bVar.f2210q);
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
            int i20 = bVar.f2194i;
            if (i20 != -1) {
                ConstraintWidget constraintWidget10 = sparseArray.get(i20);
                if (constraintWidget10 != null) {
                    ConstraintAnchor.Type type3 = ConstraintAnchor.Type.TOP;
                    constraintWidget.g0(type3, constraintWidget10, type3, ((ViewGroup.MarginLayoutParams) bVar).topMargin, bVar.f2224x);
                }
            } else {
                int i21 = bVar.f2196j;
                if (i21 != -1 && (constraintWidget4 = sparseArray.get(i21)) != null) {
                    constraintWidget.g0(ConstraintAnchor.Type.TOP, constraintWidget4, ConstraintAnchor.Type.BOTTOM, ((ViewGroup.MarginLayoutParams) bVar).topMargin, bVar.f2224x);
                }
            }
            int i22 = bVar.f2198k;
            if (i22 != -1) {
                ConstraintWidget constraintWidget11 = sparseArray.get(i22);
                if (constraintWidget11 != null) {
                    constraintWidget.g0(ConstraintAnchor.Type.BOTTOM, constraintWidget11, ConstraintAnchor.Type.TOP, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, bVar.f2226z);
                }
            } else {
                int i23 = bVar.f2200l;
                if (i23 != -1 && (constraintWidget5 = sparseArray.get(i23)) != null) {
                    ConstraintAnchor.Type type4 = ConstraintAnchor.Type.BOTTOM;
                    constraintWidget.g0(type4, constraintWidget5, type4, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, bVar.f2226z);
                }
            }
            int i24 = bVar.f2202m;
            if (i24 != -1) {
                bVar2 = bVar;
                setWidgetBaseline(constraintWidget, bVar2, sparseArray, i24, ConstraintAnchor.Type.BASELINE);
            } else {
                bVar2 = bVar;
                int i25 = bVar2.f2204n;
                if (i25 != -1) {
                    setWidgetBaseline(constraintWidget, bVar2, sparseArray, i25, ConstraintAnchor.Type.TOP);
                } else {
                    int i26 = bVar2.f2206o;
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
        if (bVar2.f2187e0) {
            constraintWidget6.U0(ConstraintWidget.DimensionBehaviour.FIXED);
            constraintWidget6.p1(((ViewGroup.MarginLayoutParams) bVar2).width);
            if (((ViewGroup.MarginLayoutParams) bVar2).width == -2) {
                constraintWidget6.U0(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) bVar2).width == -1) {
            if (bVar2.f2179a0) {
                constraintWidget6.U0(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            } else {
                constraintWidget6.U0(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
            }
            constraintWidget6.q(ConstraintAnchor.Type.LEFT).f1541g = ((ViewGroup.MarginLayoutParams) bVar2).leftMargin;
            constraintWidget6.q(ConstraintAnchor.Type.RIGHT).f1541g = ((ViewGroup.MarginLayoutParams) bVar2).rightMargin;
        } else {
            constraintWidget6.U0(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            constraintWidget6.p1(0);
        }
        if (bVar2.f2189f0) {
            constraintWidget6.l1(ConstraintWidget.DimensionBehaviour.FIXED);
            constraintWidget6.Q0(((ViewGroup.MarginLayoutParams) bVar2).height);
            if (((ViewGroup.MarginLayoutParams) bVar2).height == -2) {
                constraintWidget6.l1(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) bVar2).height == -1) {
            if (bVar2.f2181b0) {
                constraintWidget6.l1(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            } else {
                constraintWidget6.l1(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
            }
            constraintWidget6.q(ConstraintAnchor.Type.TOP).f1541g = ((ViewGroup.MarginLayoutParams) bVar2).topMargin;
            constraintWidget6.q(ConstraintAnchor.Type.BOTTOM).f1541g = ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin;
        } else {
            constraintWidget6.l1(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            constraintWidget6.Q0(0);
        }
        constraintWidget6.I0(bVar2.I);
        constraintWidget6.W0(bVar2.L);
        constraintWidget6.n1(bVar2.M);
        constraintWidget6.S0(bVar2.N);
        constraintWidget6.j1(bVar2.O);
        constraintWidget6.q1(bVar2.f2185d0);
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
        if (this.mLayoutWidget.f1582o == null) {
            int id2 = getId();
            if (id2 != -1) {
                this.mLayoutWidget.f1582o = getContext().getResources().getResourceEntryName(id2);
            } else {
                this.mLayoutWidget.f1582o = "parent";
            }
        }
        if (this.mLayoutWidget.v() == null) {
            androidx.constraintlayout.core.widgets.d dVar = this.mLayoutWidget;
            dVar.H0(dVar.f1582o);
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
                if (constraintWidget.f1582o == null && (id = view.getId()) != -1) {
                    constraintWidget.f1582o = getContext().getResources().getResourceEntryName(id);
                }
                if (constraintWidget.v() == null) {
                    constraintWidget.H0(constraintWidget.f1582o);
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
            return ((b) view.getLayoutParams()).f2221v0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof b) {
            return ((b) view.getLayoutParams()).f2221v0;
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
            ConstraintWidget constraintWidget = bVar.f2221v0;
            if ((childAt.getVisibility() != 8 || bVar.f2193h0 || bVar.f2195i0 || bVar.f2199k0 || zIsInEditMode) && !bVar.f2197j0) {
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
            bVar.f2221v0 = fVar;
            bVar.f2193h0 = USE_CONSTRAINTS_HELPER;
            fVar.F1(bVar.Z);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.validateParams();
            ((b) view.getLayoutParams()).f2195i0 = USE_CONSTRAINTS_HELPER;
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
        int i14 = cVar.f2232e;
        int iResolveSizeAndState = View.resolveSizeAndState(i12 + cVar.f2231d, i10, 0);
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
        int i14 = cVar.f2232e;
        int i15 = cVar.f2231d;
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

    @TargetApi(21)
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        public int f2178a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public boolean f2179a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2180b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public boolean f2181b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f2182c;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public String f2183c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f2184d;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f2185d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2186e;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        boolean f2187e0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f2188f;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        boolean f2189f0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f2190g;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        boolean f2191g0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f2192h;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        boolean f2193h0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f2194i;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        boolean f2195i0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f2196j;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        boolean f2197j0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f2198k;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        boolean f2199k0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f2200l;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        int f2201l0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f2202m;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        int f2203m0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f2204n;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        int f2205n0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f2206o;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        int f2207o0;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f2208p;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        int f2209p0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f2210q;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        int f2211q0;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public float f2212r;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        float f2213r0;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f2214s;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        int f2215s0;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f2216t;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        int f2217t0;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f2218u;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        float f2219u0;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f2220v;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        ConstraintWidget f2221v0;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f2222w;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        public boolean f2223w0;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f2224x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f2225y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f2226z;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final SparseIntArray f2227a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f2227a = sparseIntArray;
                sparseIntArray.append(e.O2, 64);
                sparseIntArray.append(e.f2563r2, 65);
                sparseIntArray.append(e.A2, 8);
                sparseIntArray.append(e.B2, 9);
                sparseIntArray.append(e.D2, 10);
                sparseIntArray.append(e.E2, 11);
                sparseIntArray.append(e.K2, 12);
                sparseIntArray.append(e.J2, 13);
                sparseIntArray.append(e.f2453h2, 14);
                sparseIntArray.append(e.f2442g2, 15);
                sparseIntArray.append(e.f2394c2, 16);
                sparseIntArray.append(e.f2418e2, 52);
                sparseIntArray.append(e.f2406d2, 53);
                sparseIntArray.append(e.f2464i2, 2);
                sparseIntArray.append(e.f2486k2, 3);
                sparseIntArray.append(e.f2475j2, 4);
                sparseIntArray.append(e.T2, 49);
                sparseIntArray.append(e.U2, 50);
                sparseIntArray.append(e.f2530o2, 5);
                sparseIntArray.append(e.f2541p2, 6);
                sparseIntArray.append(e.f2552q2, 7);
                sparseIntArray.append(e.X1, 67);
                sparseIntArray.append(e.f2441g1, 1);
                sparseIntArray.append(e.F2, 17);
                sparseIntArray.append(e.G2, 18);
                sparseIntArray.append(e.f2519n2, 19);
                sparseIntArray.append(e.f2508m2, 20);
                sparseIntArray.append(e.Y2, 21);
                sparseIntArray.append(e.f2383b3, 22);
                sparseIntArray.append(e.Z2, 23);
                sparseIntArray.append(e.W2, 24);
                sparseIntArray.append(e.f2371a3, 25);
                sparseIntArray.append(e.X2, 26);
                sparseIntArray.append(e.V2, 55);
                sparseIntArray.append(e.f2395c3, 54);
                sparseIntArray.append(e.f2618w2, 29);
                sparseIntArray.append(e.L2, 30);
                sparseIntArray.append(e.f2497l2, 44);
                sparseIntArray.append(e.f2640y2, 45);
                sparseIntArray.append(e.N2, 46);
                sparseIntArray.append(e.f2629x2, 47);
                sparseIntArray.append(e.M2, 48);
                sparseIntArray.append(e.f2370a2, 27);
                sparseIntArray.append(e.Z1, 28);
                sparseIntArray.append(e.P2, 31);
                sparseIntArray.append(e.f2574s2, 32);
                sparseIntArray.append(e.R2, 33);
                sparseIntArray.append(e.Q2, 34);
                sparseIntArray.append(e.S2, 35);
                sparseIntArray.append(e.f2596u2, 36);
                sparseIntArray.append(e.f2585t2, 37);
                sparseIntArray.append(e.f2607v2, 38);
                sparseIntArray.append(e.f2651z2, 39);
                sparseIntArray.append(e.I2, 40);
                sparseIntArray.append(e.C2, 41);
                sparseIntArray.append(e.f2430f2, 42);
                sparseIntArray.append(e.f2382b2, 43);
                sparseIntArray.append(e.H2, 51);
                sparseIntArray.append(e.f2419e3, 66);
            }
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2178a = -1;
            this.f2180b = -1;
            this.f2182c = -1.0f;
            this.f2184d = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f2186e = -1;
            this.f2188f = -1;
            this.f2190g = -1;
            this.f2192h = -1;
            this.f2194i = -1;
            this.f2196j = -1;
            this.f2198k = -1;
            this.f2200l = -1;
            this.f2202m = -1;
            this.f2204n = -1;
            this.f2206o = -1;
            this.f2208p = -1;
            this.f2210q = 0;
            this.f2212r = 0.0f;
            this.f2214s = -1;
            this.f2216t = -1;
            this.f2218u = -1;
            this.f2220v = -1;
            this.f2222w = RecyclerView.UNDEFINED_DURATION;
            this.f2224x = RecyclerView.UNDEFINED_DURATION;
            this.f2225y = RecyclerView.UNDEFINED_DURATION;
            this.f2226z = RecyclerView.UNDEFINED_DURATION;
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
            this.f2179a0 = false;
            this.f2181b0 = false;
            this.f2183c0 = null;
            this.f2185d0 = 0;
            this.f2187e0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f2189f0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f2191g0 = false;
            this.f2193h0 = false;
            this.f2195i0 = false;
            this.f2197j0 = false;
            this.f2199k0 = false;
            this.f2201l0 = -1;
            this.f2203m0 = -1;
            this.f2205n0 = -1;
            this.f2207o0 = -1;
            this.f2209p0 = RecyclerView.UNDEFINED_DURATION;
            this.f2211q0 = RecyclerView.UNDEFINED_DURATION;
            this.f2213r0 = 0.5f;
            this.f2221v0 = new ConstraintWidget();
            this.f2223w0 = false;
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
                this.f2178a = bVar.f2178a;
                this.f2180b = bVar.f2180b;
                this.f2182c = bVar.f2182c;
                this.f2184d = bVar.f2184d;
                this.f2186e = bVar.f2186e;
                this.f2188f = bVar.f2188f;
                this.f2190g = bVar.f2190g;
                this.f2192h = bVar.f2192h;
                this.f2194i = bVar.f2194i;
                this.f2196j = bVar.f2196j;
                this.f2198k = bVar.f2198k;
                this.f2200l = bVar.f2200l;
                this.f2202m = bVar.f2202m;
                this.f2204n = bVar.f2204n;
                this.f2206o = bVar.f2206o;
                this.f2208p = bVar.f2208p;
                this.f2210q = bVar.f2210q;
                this.f2212r = bVar.f2212r;
                this.f2214s = bVar.f2214s;
                this.f2216t = bVar.f2216t;
                this.f2218u = bVar.f2218u;
                this.f2220v = bVar.f2220v;
                this.f2222w = bVar.f2222w;
                this.f2224x = bVar.f2224x;
                this.f2225y = bVar.f2225y;
                this.f2226z = bVar.f2226z;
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
                this.f2179a0 = bVar.f2179a0;
                this.f2181b0 = bVar.f2181b0;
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
                this.f2187e0 = bVar.f2187e0;
                this.f2189f0 = bVar.f2189f0;
                this.f2191g0 = bVar.f2191g0;
                this.f2193h0 = bVar.f2193h0;
                this.f2201l0 = bVar.f2201l0;
                this.f2203m0 = bVar.f2203m0;
                this.f2205n0 = bVar.f2205n0;
                this.f2207o0 = bVar.f2207o0;
                this.f2209p0 = bVar.f2209p0;
                this.f2211q0 = bVar.f2211q0;
                this.f2213r0 = bVar.f2213r0;
                this.f2183c0 = bVar.f2183c0;
                this.f2185d0 = bVar.f2185d0;
                this.f2221v0 = bVar.f2221v0;
                this.E = bVar.E;
                this.F = bVar.F;
            }
        }

        public String a() {
            return this.f2183c0;
        }

        public ConstraintWidget b() {
            return this.f2221v0;
        }

        public void c() {
            this.f2193h0 = false;
            this.f2187e0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f2189f0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            int i10 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i10 == -2 && this.f2179a0) {
                this.f2187e0 = false;
                if (this.P == 0) {
                    this.P = 1;
                }
            }
            int i11 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i11 == -2 && this.f2181b0) {
                this.f2189f0 = false;
                if (this.Q == 0) {
                    this.Q = 1;
                }
            }
            if (i10 == 0 || i10 == -1) {
                this.f2187e0 = false;
                if (i10 == 0 && this.P == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f2179a0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
                }
            }
            if (i11 == 0 || i11 == -1) {
                this.f2189f0 = false;
                if (i11 == 0 && this.Q == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f2181b0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
                }
            }
            if (this.f2182c == -1.0f && this.f2178a == -1 && this.f2180b == -1) {
                return;
            }
            this.f2193h0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f2187e0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f2189f0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            if (!(this.f2221v0 instanceof androidx.constraintlayout.core.widgets.f)) {
                this.f2221v0 = new androidx.constraintlayout.core.widgets.f();
            }
            ((androidx.constraintlayout.core.widgets.f) this.f2221v0).F1(this.Z);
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
            this.f2205n0 = -1;
            this.f2207o0 = -1;
            this.f2201l0 = -1;
            this.f2203m0 = -1;
            this.f2209p0 = this.f2222w;
            this.f2211q0 = this.f2225y;
            float f10 = this.G;
            this.f2213r0 = f10;
            int i17 = this.f2178a;
            this.f2215s0 = i17;
            int i18 = this.f2180b;
            this.f2217t0 = i18;
            float f11 = this.f2182c;
            this.f2219u0 = f11;
            if (z11) {
                int i19 = this.f2214s;
                if (i19 != -1) {
                    this.f2205n0 = i19;
                } else {
                    int i20 = this.f2216t;
                    if (i20 != -1) {
                        this.f2207o0 = i20;
                    } else {
                        i11 = this.f2218u;
                        if (i11 != -1) {
                            this.f2203m0 = i11;
                            z10 = true;
                        }
                        i12 = this.f2220v;
                        if (i12 != -1) {
                            this.f2201l0 = i12;
                            z10 = true;
                        }
                        i13 = this.A;
                        if (i13 != Integer.MIN_VALUE) {
                            this.f2211q0 = i13;
                        }
                        i14 = this.B;
                        if (i14 != Integer.MIN_VALUE) {
                            this.f2209p0 = i14;
                        }
                        if (z10) {
                            this.f2213r0 = 1.0f - f10;
                        }
                        if (this.f2193h0 && this.Z == 1 && this.f2184d) {
                            if (f11 != -1.0f) {
                                this.f2219u0 = 1.0f - f11;
                                this.f2215s0 = -1;
                                this.f2217t0 = -1;
                            } else if (i17 != -1) {
                                this.f2217t0 = i17;
                                this.f2215s0 = -1;
                                this.f2219u0 = -1.0f;
                            } else if (i18 != -1) {
                                this.f2215s0 = i18;
                                this.f2217t0 = -1;
                                this.f2219u0 = -1.0f;
                            }
                        }
                    }
                }
                z10 = true;
                i11 = this.f2218u;
                if (i11 != -1) {
                    this.f2203m0 = i11;
                    z10 = true;
                }
                i12 = this.f2220v;
                if (i12 != -1) {
                    this.f2201l0 = i12;
                    z10 = true;
                }
                i13 = this.A;
                if (i13 != Integer.MIN_VALUE) {
                    this.f2211q0 = i13;
                }
                i14 = this.B;
                if (i14 != Integer.MIN_VALUE) {
                    this.f2209p0 = i14;
                }
                if (z10) {
                    this.f2213r0 = 1.0f - f10;
                }
                if (this.f2193h0) {
                    if (f11 != -1.0f) {
                        this.f2219u0 = 1.0f - f11;
                        this.f2215s0 = -1;
                        this.f2217t0 = -1;
                    } else if (i17 != -1) {
                        this.f2217t0 = i17;
                        this.f2215s0 = -1;
                        this.f2219u0 = -1.0f;
                    } else if (i18 != -1) {
                        this.f2215s0 = i18;
                        this.f2217t0 = -1;
                        this.f2219u0 = -1.0f;
                    }
                }
            } else {
                int i21 = this.f2214s;
                if (i21 != -1) {
                    this.f2203m0 = i21;
                }
                int i22 = this.f2216t;
                if (i22 != -1) {
                    this.f2201l0 = i22;
                }
                int i23 = this.f2218u;
                if (i23 != -1) {
                    this.f2205n0 = i23;
                }
                int i24 = this.f2220v;
                if (i24 != -1) {
                    this.f2207o0 = i24;
                }
                int i25 = this.A;
                if (i25 != Integer.MIN_VALUE) {
                    this.f2209p0 = i25;
                }
                int i26 = this.B;
                if (i26 != Integer.MIN_VALUE) {
                    this.f2211q0 = i26;
                }
            }
            if (this.f2218u == -1 && this.f2220v == -1 && this.f2216t == -1 && this.f2214s == -1) {
                int i27 = this.f2190g;
                if (i27 != -1) {
                    this.f2205n0 = i27;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                    }
                } else {
                    int i28 = this.f2192h;
                    if (i28 != -1) {
                        this.f2207o0 = i28;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                        }
                    }
                }
                int i29 = this.f2186e;
                if (i29 != -1) {
                    this.f2201l0 = i29;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                    return;
                }
                int i30 = this.f2188f;
                if (i30 != -1) {
                    this.f2203m0 = i30;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                }
            }
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2178a = -1;
            this.f2180b = -1;
            this.f2182c = -1.0f;
            this.f2184d = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f2186e = -1;
            this.f2188f = -1;
            this.f2190g = -1;
            this.f2192h = -1;
            this.f2194i = -1;
            this.f2196j = -1;
            this.f2198k = -1;
            this.f2200l = -1;
            this.f2202m = -1;
            this.f2204n = -1;
            this.f2206o = -1;
            this.f2208p = -1;
            this.f2210q = 0;
            this.f2212r = 0.0f;
            this.f2214s = -1;
            this.f2216t = -1;
            this.f2218u = -1;
            this.f2220v = -1;
            this.f2222w = RecyclerView.UNDEFINED_DURATION;
            this.f2224x = RecyclerView.UNDEFINED_DURATION;
            this.f2225y = RecyclerView.UNDEFINED_DURATION;
            this.f2226z = RecyclerView.UNDEFINED_DURATION;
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
            this.f2179a0 = false;
            this.f2181b0 = false;
            this.f2183c0 = null;
            this.f2185d0 = 0;
            this.f2187e0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f2189f0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f2191g0 = false;
            this.f2193h0 = false;
            this.f2195i0 = false;
            this.f2197j0 = false;
            this.f2199k0 = false;
            this.f2201l0 = -1;
            this.f2203m0 = -1;
            this.f2205n0 = -1;
            this.f2207o0 = -1;
            this.f2209p0 = RecyclerView.UNDEFINED_DURATION;
            this.f2211q0 = RecyclerView.UNDEFINED_DURATION;
            this.f2213r0 = 0.5f;
            this.f2221v0 = new ConstraintWidget();
            this.f2223w0 = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.f2429f1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                int i11 = a.f2227a.get(index);
                switch (i11) {
                    case 1:
                        this.Z = typedArrayObtainStyledAttributes.getInt(index, this.Z);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f2208p);
                        this.f2208p = resourceId;
                        if (resourceId == -1) {
                            this.f2208p = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.f2210q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2210q);
                        break;
                    case 4:
                        float f10 = typedArrayObtainStyledAttributes.getFloat(index, this.f2212r) % 360.0f;
                        this.f2212r = f10;
                        if (f10 < 0.0f) {
                            this.f2212r = (360.0f - f10) % 360.0f;
                        }
                        break;
                    case 5:
                        this.f2178a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f2178a);
                        break;
                    case 6:
                        this.f2180b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f2180b);
                        break;
                    case 7:
                        this.f2182c = typedArrayObtainStyledAttributes.getFloat(index, this.f2182c);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2186e);
                        this.f2186e = resourceId2;
                        if (resourceId2 == -1) {
                            this.f2186e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2188f);
                        this.f2188f = resourceId3;
                        if (resourceId3 == -1) {
                            this.f2188f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2190g);
                        this.f2190g = resourceId4;
                        if (resourceId4 == -1) {
                            this.f2190g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2192h);
                        this.f2192h = resourceId5;
                        if (resourceId5 == -1) {
                            this.f2192h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2194i);
                        this.f2194i = resourceId6;
                        if (resourceId6 == -1) {
                            this.f2194i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2196j);
                        this.f2196j = resourceId7;
                        if (resourceId7 == -1) {
                            this.f2196j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2198k);
                        this.f2198k = resourceId8;
                        if (resourceId8 == -1) {
                            this.f2198k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2200l);
                        this.f2200l = resourceId9;
                        if (resourceId9 == -1) {
                            this.f2200l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2202m);
                        this.f2202m = resourceId10;
                        if (resourceId10 == -1) {
                            this.f2202m = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2214s);
                        this.f2214s = resourceId11;
                        if (resourceId11 == -1) {
                            this.f2214s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2216t);
                        this.f2216t = resourceId12;
                        if (resourceId12 == -1) {
                            this.f2216t = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2218u);
                        this.f2218u = resourceId13;
                        if (resourceId13 == -1) {
                            this.f2218u = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2220v);
                        this.f2220v = resourceId14;
                        if (resourceId14 == -1) {
                            this.f2220v = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.f2222w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2222w);
                        break;
                    case 22:
                        this.f2224x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2224x);
                        break;
                    case 23:
                        this.f2225y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2225y);
                        break;
                    case 24:
                        this.f2226z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2226z);
                        break;
                    case 25:
                        this.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.A);
                        break;
                    case 26:
                        this.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.B);
                        break;
                    case 27:
                        this.f2179a0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f2179a0);
                        break;
                    case 28:
                        this.f2181b0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f2181b0);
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
                                this.f2183c0 = typedArrayObtainStyledAttributes.getString(index);
                                break;
                            case 52:
                                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2204n);
                                this.f2204n = resourceId15;
                                if (resourceId15 == -1) {
                                    this.f2204n = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 53:
                                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, this.f2206o);
                                this.f2206o = resourceId16;
                                if (resourceId16 == -1) {
                                    this.f2206o = typedArrayObtainStyledAttributes.getInt(index, -1);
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
                                        this.f2185d0 = typedArrayObtainStyledAttributes.getInt(index, this.f2185d0);
                                        break;
                                    case 67:
                                        this.f2184d = typedArrayObtainStyledAttributes.getBoolean(index, this.f2184d);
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
            this.f2178a = -1;
            this.f2180b = -1;
            this.f2182c = -1.0f;
            this.f2184d = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f2186e = -1;
            this.f2188f = -1;
            this.f2190g = -1;
            this.f2192h = -1;
            this.f2194i = -1;
            this.f2196j = -1;
            this.f2198k = -1;
            this.f2200l = -1;
            this.f2202m = -1;
            this.f2204n = -1;
            this.f2206o = -1;
            this.f2208p = -1;
            this.f2210q = 0;
            this.f2212r = 0.0f;
            this.f2214s = -1;
            this.f2216t = -1;
            this.f2218u = -1;
            this.f2220v = -1;
            this.f2222w = RecyclerView.UNDEFINED_DURATION;
            this.f2224x = RecyclerView.UNDEFINED_DURATION;
            this.f2225y = RecyclerView.UNDEFINED_DURATION;
            this.f2226z = RecyclerView.UNDEFINED_DURATION;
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
            this.f2179a0 = false;
            this.f2181b0 = false;
            this.f2183c0 = null;
            this.f2185d0 = 0;
            this.f2187e0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f2189f0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f2191g0 = false;
            this.f2193h0 = false;
            this.f2195i0 = false;
            this.f2197j0 = false;
            this.f2199k0 = false;
            this.f2201l0 = -1;
            this.f2203m0 = -1;
            this.f2205n0 = -1;
            this.f2207o0 = -1;
            this.f2209p0 = RecyclerView.UNDEFINED_DURATION;
            this.f2211q0 = RecyclerView.UNDEFINED_DURATION;
            this.f2213r0 = 0.5f;
            this.f2221v0 = new ConstraintWidget();
            this.f2223w0 = false;
        }
    }
}
