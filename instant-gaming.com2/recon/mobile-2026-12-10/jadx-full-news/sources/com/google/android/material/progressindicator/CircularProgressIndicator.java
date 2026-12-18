package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class CircularProgressIndicator extends BaseProgressIndicator<f> {
    public static final int DEF_STYLE_RES = k5.l.H;
    public static final int INDETERMINATE_ANIMATION_TYPE_ADVANCE = 0;
    public static final int INDETERMINATE_ANIMATION_TYPE_RETREAT = 1;
    public static final int INDICATOR_DIRECTION_CLOCKWISE = 0;
    public static final int INDICATOR_DIRECTION_COUNTERCLOCKWISE = 1;

    public CircularProgressIndicator(Context context) {
        this(context, null);
    }

    private void initializeDrawables() {
        c cVar = new c((f) this.spec);
        setIndeterminateDrawable(m.v(getContext(), (f) this.spec, cVar));
        setProgressDrawable(i.A(getContext(), (f) this.spec, cVar));
    }

    public int getIndeterminateAnimationType() {
        return ((f) this.spec).f10134o;
    }

    public int getIndicatorDirection() {
        return ((f) this.spec).f10137r;
    }

    public int getIndicatorInset() {
        return ((f) this.spec).f10136q;
    }

    public int getIndicatorSize() {
        return ((f) this.spec).f10135p;
    }

    public void setIndeterminateAnimationType(int i10) {
        if (((f) this.spec).f10134o == i10) {
            return;
        }
        if (visibleToUser() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        S s10 = this.spec;
        ((f) s10).f10134o = i10;
        ((f) s10).h();
        getIndeterminateDrawable().A(i10 == 1 ? new e(getContext(), (f) this.spec) : new d((f) this.spec));
        registerSwitchIndeterminateModeCallback();
        invalidate();
    }

    public void setIndicatorDirection(int i10) {
        ((f) this.spec).f10137r = i10;
        invalidate();
    }

    public void setIndicatorInset(int i10) {
        S s10 = this.spec;
        if (((f) s10).f10136q != i10) {
            ((f) s10).f10136q = i10;
            invalidate();
        }
    }

    public void setIndicatorSize(int i10) {
        int iMax = Math.max(i10, getTrackThickness() * 2);
        S s10 = this.spec;
        if (((f) s10).f10135p != iMax) {
            ((f) s10).f10135p = iMax;
            ((f) s10).h();
            requestLayout();
            invalidate();
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackThickness(int i10) {
        super.setTrackThickness(i10);
        ((f) this.spec).h();
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k5.c.f14362i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public f createSpec(Context context, AttributeSet attributeSet) {
        return new f(context, attributeSet);
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10, DEF_STYLE_RES);
        initializeDrawables();
        this.initialized = true;
    }
}
