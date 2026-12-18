package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.constraintlayout.core.widgets.ConstraintWidget;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class Barrier extends ConstraintHelper {
    public static final int BOTTOM = 3;
    public static final int END = 6;
    public static final int LEFT = 0;
    public static final int RIGHT = 1;
    public static final int START = 5;
    public static final int TOP = 2;
    private androidx.constraintlayout.core.widgets.a mBarrier;
    private int mIndicatedType;
    private int mResolvedType;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    private void updateType(ConstraintWidget constraintWidget, int i10, boolean z10) {
        this.mResolvedType = i10;
        if (z10) {
            int i11 = this.mIndicatedType;
            if (i11 == 5) {
                this.mResolvedType = 1;
            } else if (i11 == 6) {
                this.mResolvedType = 0;
            }
        } else {
            int i12 = this.mIndicatedType;
            if (i12 == 5) {
                this.mResolvedType = 0;
            } else if (i12 == 6) {
                this.mResolvedType = 1;
            }
        }
        if (constraintWidget instanceof androidx.constraintlayout.core.widgets.a) {
            ((androidx.constraintlayout.core.widgets.a) constraintWidget).F1(this.mResolvedType);
        }
    }

    @Deprecated
    public boolean allowsGoneWidget() {
        return this.mBarrier.z1();
    }

    public boolean getAllowsGoneWidget() {
        return this.mBarrier.z1();
    }

    public int getMargin() {
        return this.mBarrier.B1();
    }

    public int getType() {
        return this.mIndicatedType;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    protected void init(AttributeSet attributeSet) {
        super.init(attributeSet);
        this.mBarrier = new androidx.constraintlayout.core.widgets.a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.f2429f1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == e.f2606v1) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == e.f2595u1) {
                    this.mBarrier.E1(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (index == e.f2617w1) {
                    this.mBarrier.G1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.mHelperWidget = this.mBarrier;
        validateParams();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void loadParameters(b.a aVar, y.b bVar, ConstraintLayout.b bVar2, SparseArray<ConstraintWidget> sparseArray) {
        super.loadParameters(aVar, bVar, bVar2, sparseArray);
        if (bVar instanceof androidx.constraintlayout.core.widgets.a) {
            androidx.constraintlayout.core.widgets.a aVar2 = (androidx.constraintlayout.core.widgets.a) bVar;
            updateType(aVar2, aVar.f2270e.f2302h0, ((androidx.constraintlayout.core.widgets.d) bVar.M()).V1());
            aVar2.E1(aVar.f2270e.f2318p0);
            aVar2.G1(aVar.f2270e.f2304i0);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void resolveRtl(ConstraintWidget constraintWidget, boolean z10) {
        updateType(constraintWidget, this.mIndicatedType, z10);
    }

    public void setAllowsGoneWidget(boolean z10) {
        this.mBarrier.E1(z10);
    }

    public void setDpMargin(int i10) {
        this.mBarrier.G1((int) ((i10 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i10) {
        this.mBarrier.G1(i10);
    }

    public void setType(int i10) {
        this.mIndicatedType = i10;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        super.setVisibility(8);
    }
}
