package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class LinearProgressIndicator extends BaseProgressIndicator<q> {
    public static final int DEF_STYLE_RES = k5.l.M;
    public static final int INDETERMINATE_ANIMATION_TYPE_CONTIGUOUS = 0;
    public static final int INDETERMINATE_ANIMATION_TYPE_DISJOINT = 1;
    public static final int INDICATOR_DIRECTION_END_TO_START = 3;
    public static final int INDICATOR_DIRECTION_LEFT_TO_RIGHT = 0;
    public static final int INDICATOR_DIRECTION_RIGHT_TO_LEFT = 1;
    public static final int INDICATOR_DIRECTION_START_TO_END = 2;

    public LinearProgressIndicator(Context context) {
        this(context, null);
    }

    private void initializeDrawables() {
        n nVar = new n((q) this.spec);
        setIndeterminateDrawable(m.w(getContext(), (q) this.spec, nVar));
        setProgressDrawable(i.B(getContext(), (q) this.spec, nVar));
    }

    public int getIndeterminateAnimationType() {
        return ((q) this.spec).f10219o;
    }

    public int getIndicatorDirection() {
        return ((q) this.spec).f10220p;
    }

    public int getTrackInnerCornerRadius() {
        return ((q) this.spec).f10224t;
    }

    public Integer getTrackStopIndicatorPadding() {
        return ((q) this.spec).f10223s;
    }

    public int getTrackStopIndicatorSize() {
        return ((q) this.spec).f10222r;
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        S s10 = this.spec;
        q qVar = (q) s10;
        boolean z11 = true;
        if (((q) s10).f10220p != 1 && ((getLayoutDirection() != 1 || ((q) this.spec).f10220p != 2) && (getLayoutDirection() != 0 || ((q) this.spec).f10220p != 3))) {
            z11 = false;
        }
        qVar.f10221q = z11;
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        int paddingLeft = i10 - (getPaddingLeft() + getPaddingRight());
        int paddingTop = i11 - (getPaddingTop() + getPaddingBottom());
        m indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
        i progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
    }

    public void setIndeterminateAnimationType(int i10) {
        if (((q) this.spec).f10219o == i10) {
            return;
        }
        if (visibleToUser() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        S s10 = this.spec;
        ((q) s10).f10219o = i10;
        ((q) s10).h();
        if (i10 == 0) {
            getIndeterminateDrawable().A(new o((q) this.spec));
        } else {
            getIndeterminateDrawable().A(new p(getContext(), (q) this.spec));
        }
        registerSwitchIndeterminateModeCallback();
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setIndicatorColor(int... iArr) {
        super.setIndicatorColor(iArr);
        ((q) this.spec).h();
    }

    public void setIndicatorDirection(int i10) {
        S s10 = this.spec;
        ((q) s10).f10220p = i10;
        q qVar = (q) s10;
        boolean z10 = true;
        if (i10 != 1 && ((getLayoutDirection() != 1 || ((q) this.spec).f10220p != 2) && (getLayoutDirection() != 0 || i10 != 3))) {
            z10 = false;
        }
        qVar.f10221q = z10;
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setProgressCompat(int i10, boolean z10) {
        S s10 = this.spec;
        if (s10 != 0 && ((q) s10).f10219o == 0 && isIndeterminate()) {
            return;
        }
        super.setProgressCompat(i10, z10);
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackCornerRadius(int i10) {
        super.setTrackCornerRadius(i10);
        ((q) this.spec).h();
        invalidate();
    }

    public void setTrackInnerCornerRadius(int i10) {
        S s10 = this.spec;
        if (((q) s10).f10224t != i10) {
            ((q) s10).f10224t = Math.round(Math.min(i10, ((q) s10).f10078a / 2.0f));
            S s11 = this.spec;
            ((q) s11).f10226v = false;
            ((q) s11).f10227w = true;
            ((q) s11).h();
            invalidate();
        }
    }

    public void setTrackInnerCornerRadiusFraction(float f10) {
        S s10 = this.spec;
        if (((q) s10).f10225u != f10) {
            ((q) s10).f10225u = Math.min(f10, 0.5f);
            S s11 = this.spec;
            ((q) s11).f10226v = true;
            ((q) s11).f10227w = true;
            ((q) s11).h();
            invalidate();
        }
    }

    public void setTrackStopIndicatorPadding(Integer num) {
        if (Objects.equals(((q) this.spec).f10223s, num)) {
            return;
        }
        ((q) this.spec).f10223s = num;
        invalidate();
    }

    public void setTrackStopIndicatorSize(int i10) {
        S s10 = this.spec;
        if (((q) s10).f10222r != i10) {
            ((q) s10).f10222r = Math.min(i10, ((q) s10).f10078a);
            ((q) this.spec).h();
            invalidate();
        }
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k5.c.A);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public q createSpec(Context context, AttributeSet attributeSet) {
        return new q(context, attributeSet);
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10, DEF_STYLE_RES);
        initializeDrawables();
        this.initialized = true;
    }
}
