package androidx.constraintlayout.helper.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.e;
import androidx.constraintlayout.core.widgets.i;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.VirtualLayout;
import androidx.constraintlayout.widget.b;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class Flow extends VirtualLayout {
    public static final int CHAIN_PACKED = 2;
    public static final int CHAIN_SPREAD = 0;
    public static final int CHAIN_SPREAD_INSIDE = 1;
    public static final int HORIZONTAL = 0;
    public static final int HORIZONTAL_ALIGN_CENTER = 2;
    public static final int HORIZONTAL_ALIGN_END = 1;
    public static final int HORIZONTAL_ALIGN_START = 0;
    private static final String TAG = "Flow";
    public static final int VERTICAL = 1;
    public static final int VERTICAL_ALIGN_BASELINE = 3;
    public static final int VERTICAL_ALIGN_BOTTOM = 1;
    public static final int VERTICAL_ALIGN_CENTER = 2;
    public static final int VERTICAL_ALIGN_TOP = 0;
    public static final int WRAP_ALIGNED = 2;
    public static final int WRAP_CHAIN = 1;
    public static final int WRAP_NONE = 0;
    private e mFlow;

    public Flow(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    protected void init(AttributeSet attributeSet) {
        super.init(attributeSet);
        this.mFlow = new e();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.f2429f1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == androidx.constraintlayout.widget.e.f2441g1) {
                    this.mFlow.I2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.f2452h1) {
                    this.mFlow.N1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.f2562r1) {
                    this.mFlow.S1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.f2573s1) {
                    this.mFlow.P1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.f2463i1) {
                    this.mFlow.Q1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.f2474j1) {
                    this.mFlow.T1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.f2485k1) {
                    this.mFlow.R1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.f2496l1) {
                    this.mFlow.O1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.W1) {
                    this.mFlow.N2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.M1) {
                    this.mFlow.C2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.V1) {
                    this.mFlow.M2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.G1) {
                    this.mFlow.w2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.O1) {
                    this.mFlow.E2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.I1) {
                    this.mFlow.y2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.Q1) {
                    this.mFlow.G2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.K1) {
                    this.mFlow.A2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == androidx.constraintlayout.widget.e.F1) {
                    this.mFlow.v2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == androidx.constraintlayout.widget.e.N1) {
                    this.mFlow.D2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == androidx.constraintlayout.widget.e.H1) {
                    this.mFlow.x2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == androidx.constraintlayout.widget.e.P1) {
                    this.mFlow.F2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == androidx.constraintlayout.widget.e.T1) {
                    this.mFlow.K2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == androidx.constraintlayout.widget.e.J1) {
                    this.mFlow.z2(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == androidx.constraintlayout.widget.e.S1) {
                    this.mFlow.J2(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == androidx.constraintlayout.widget.e.L1) {
                    this.mFlow.B2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.U1) {
                    this.mFlow.L2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == androidx.constraintlayout.widget.e.R1) {
                    this.mFlow.H2(typedArrayObtainStyledAttributes.getInt(index, -1));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.mHelperWidget = this.mFlow;
        validateParams();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void loadParameters(b.a aVar, y.b bVar, ConstraintLayout.b bVar2, SparseArray<ConstraintWidget> sparseArray) {
        super.loadParameters(aVar, bVar, bVar2, sparseArray);
        if (bVar instanceof e) {
            e eVar = (e) bVar;
            int i10 = bVar2.Z;
            if (i10 != -1) {
                eVar.I2(i10);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    @SuppressLint({"WrongCall"})
    protected void onMeasure(int i10, int i11) {
        onMeasure(this.mFlow, i10, i11);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void resolveRtl(ConstraintWidget constraintWidget, boolean z10) {
        this.mFlow.y1(z10);
    }

    public void setFirstHorizontalBias(float f10) {
        this.mFlow.v2(f10);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i10) {
        this.mFlow.w2(i10);
        requestLayout();
    }

    public void setFirstVerticalBias(float f10) {
        this.mFlow.x2(f10);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i10) {
        this.mFlow.y2(i10);
        requestLayout();
    }

    public void setHorizontalAlign(int i10) {
        this.mFlow.z2(i10);
        requestLayout();
    }

    public void setHorizontalBias(float f10) {
        this.mFlow.A2(f10);
        requestLayout();
    }

    public void setHorizontalGap(int i10) {
        this.mFlow.B2(i10);
        requestLayout();
    }

    public void setHorizontalStyle(int i10) {
        this.mFlow.C2(i10);
        requestLayout();
    }

    public void setLastHorizontalBias(float f10) {
        this.mFlow.D2(f10);
        requestLayout();
    }

    public void setLastHorizontalStyle(int i10) {
        this.mFlow.E2(i10);
        requestLayout();
    }

    public void setLastVerticalBias(float f10) {
        this.mFlow.F2(f10);
        requestLayout();
    }

    public void setLastVerticalStyle(int i10) {
        this.mFlow.G2(i10);
        requestLayout();
    }

    public void setMaxElementsWrap(int i10) {
        this.mFlow.H2(i10);
        requestLayout();
    }

    public void setOrientation(int i10) {
        this.mFlow.I2(i10);
        requestLayout();
    }

    public void setPadding(int i10) {
        this.mFlow.N1(i10);
        requestLayout();
    }

    public void setPaddingBottom(int i10) {
        this.mFlow.O1(i10);
        requestLayout();
    }

    public void setPaddingLeft(int i10) {
        this.mFlow.Q1(i10);
        requestLayout();
    }

    public void setPaddingRight(int i10) {
        this.mFlow.R1(i10);
        requestLayout();
    }

    public void setPaddingTop(int i10) {
        this.mFlow.T1(i10);
        requestLayout();
    }

    public void setVerticalAlign(int i10) {
        this.mFlow.J2(i10);
        requestLayout();
    }

    public void setVerticalBias(float f10) {
        this.mFlow.K2(f10);
        requestLayout();
    }

    public void setVerticalGap(int i10) {
        this.mFlow.L2(i10);
        requestLayout();
    }

    public void setVerticalStyle(int i10) {
        this.mFlow.M2(i10);
        requestLayout();
    }

    public void setWrapMode(int i10) {
        this.mFlow.N2(i10);
        requestLayout();
    }

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    public void onMeasure(i iVar, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (iVar == null) {
            setMeasuredDimension(0, 0);
        } else {
            iVar.H1(mode, size, mode2, size2);
            setMeasuredDimension(iVar.C1(), iVar.B1());
        }
    }

    public Flow(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
