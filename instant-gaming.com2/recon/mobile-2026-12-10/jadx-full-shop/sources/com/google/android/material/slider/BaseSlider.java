package com.google.android.material.slider;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.SeekBar;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.auth.blockstore.BlockstoreClient;
import com.google.android.gms.common.api.Api;
import com.google.android.material.internal.c0;
import com.google.android.material.internal.z;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.math.BigDecimal;
import java.math.MathContext;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import k5.k;
import k5.l;
import k5.m;
import q0.y0;
import r0.s;
import x5.i;
import x5.o;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class BaseSlider extends View {
    private static final int DEFAULT_LABEL_ANIMATION_ENTER_DURATION = 83;
    private static final int DEFAULT_LABEL_ANIMATION_EXIT_DURATION = 117;
    private static final String EXCEPTION_ILLEGAL_DISCRETE_VALUE = "Value(%s) must be equal to valueFrom(%s) plus a multiple of stepSize(%s) when using stepSize(%s)";
    private static final String EXCEPTION_ILLEGAL_MIN_SEPARATION = "minSeparation(%s) must be greater or equal to 0";
    private static final String EXCEPTION_ILLEGAL_MIN_SEPARATION_STEP_SIZE = "minSeparation(%s) must be greater or equal and a multiple of stepSize(%s) when using stepSize(%s)";
    private static final String EXCEPTION_ILLEGAL_MIN_SEPARATION_STEP_SIZE_UNIT = "minSeparation(%s) cannot be set as a dimension when using stepSize(%s)";
    private static final String EXCEPTION_ILLEGAL_STEP_SIZE = "The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range";
    private static final String EXCEPTION_ILLEGAL_VALUE = "Slider value(%s) must be greater or equal to valueFrom(%s), and lower or equal to valueTo(%s)";
    private static final String EXCEPTION_ILLEGAL_VALUE_FROM = "valueFrom(%s) must be smaller than valueTo(%s)";
    private static final int HALO_ALPHA = 63;
    private static final float LEFT_LABEL_PIVOT_X = 1.2f;
    private static final float LEFT_LABEL_PIVOT_Y = 0.5f;
    private static final int MAX_TIMEOUT_TOOLTIP_WITH_ACCESSIBILITY = 120000;
    private static final int MIN_TIMEOUT_TOOLTIP_WITH_ACCESSIBILITY = 10000;
    private static final float RIGHT_LABEL_PIVOT_X = -0.2f;
    private static final float RIGHT_LABEL_PIVOT_Y = 0.5f;
    private static final String TAG = "BaseSlider";
    private static final double THRESHOLD = 1.0E-4d;
    private static final float THUMB_WIDTH_PRESSED_RATIO = 0.5f;
    private static final int TIMEOUT_SEND_ACCESSIBILITY_EVENT = 200;
    private static final float TOP_LABEL_PIVOT_X = 0.5f;
    private static final float TOP_LABEL_PIVOT_Y = 1.2f;
    private static final float TOUCH_SLOP_RATIO = 0.8f;
    private static final int TRACK_CORNER_SIZE_UNSET = -1;
    static final int UNIT_PX = 0;
    static final int UNIT_VALUE = 1;
    private static final String WARNING_FLOATING_POINT_ERROR = "Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.";
    private static final String WARNING_PARSE_ERROR = "Error parsing value(%s), valueFrom(%s), and valueTo(%s) into a float.";
    private com.google.android.material.slider.BaseSlider.b accessibilityEventSender;
    private final c accessibilityHelper;
    private final AccessibilityManager accessibilityManager;
    private int activeThumbIdx;
    private final Paint activeTicksPaint;
    private final Paint activeTrackPaint;
    private final RectF activeTrackRect;
    private boolean centered;
    private final List<com.google.android.material.slider.a> changeListeners;
    private final RectF cornerRect;
    private Drawable customThumbDrawable;
    private List<Drawable> customThumbDrawablesForValues;
    private final i defaultThumbDrawable;
    private int defaultThumbRadius;
    private int defaultThumbTrackGapSize;
    private int defaultThumbWidth;
    private int defaultTickActiveRadius;
    private int defaultTickInactiveRadius;
    private int defaultTrackThickness;
    private boolean dirtyConfig;
    private int focusedThumbIdx;
    private boolean forceDrawCompatHalo;
    private h formatter;
    private ColorStateList haloColor;
    private final Paint haloPaint;
    private int haloRadius;
    private final Rect iconRect;
    private final RectF iconRectF;
    private final Paint inactiveTicksPaint;
    private final RectF inactiveTrackLeftRect;
    private final Paint inactiveTrackPaint;
    private final RectF inactiveTrackRightRect;
    private boolean isLongPress;
    private int labelBehavior;
    private int labelPadding;
    private final Rect labelRect;
    private int labelStyle;
    private final List<a6.a> labels;
    private boolean labelsAreAnimatedIn;
    private ValueAnimator labelsInAnimator;
    private ValueAnimator labelsOutAnimator;
    private MotionEvent lastEvent;
    private int minTickSpacing;
    private int minTouchTargetSize;
    private int minTrackSidePadding;
    private int minWidgetThickness;
    private final ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
    private final ViewTreeObserver.OnScrollChangedListener onScrollChangedListener;
    private final Runnable resetActiveThumbIndex;
    private final Matrix rotationMatrix;
    private final int scaledTouchSlop;
    private int separationUnit;
    private float stepSize;
    private final Paint stopIndicatorPaint;
    private boolean thisAndAncestorsVisible;
    private int thumbHeight;
    private boolean thumbIsPressed;
    private final Paint thumbPaint;
    private int thumbTrackGapSize;
    private int thumbWidth;
    private int tickActiveRadius;
    private ColorStateList tickColorActive;
    private ColorStateList tickColorInactive;
    private int tickInactiveRadius;
    private int tickVisibilityMode;
    private float[] ticksCoordinates;
    private final int tooltipTimeoutMillis;
    private float touchDownAxis1;
    private float touchDownAxis2;
    private final List<com.google.android.material.slider.b> touchListeners;
    private float touchPosition;
    private ColorStateList trackColorActive;
    private ColorStateList trackColorInactive;
    private int trackCornerSize;
    private ColorStateList trackIconActiveColor;
    private Drawable trackIconActiveEnd;
    private boolean trackIconActiveEndMutated;
    private Drawable trackIconActiveStart;
    private boolean trackIconActiveStartMutated;
    private ColorStateList trackIconInactiveColor;
    private Drawable trackIconInactiveEnd;
    private boolean trackIconInactiveEndMutated;
    private Drawable trackIconInactiveStart;
    private boolean trackIconInactiveStartMutated;
    private int trackIconPadding;
    private int trackIconSize;
    private int trackInsideCornerSize;
    private final Path trackPath;
    private int trackSidePadding;
    private int trackStopIndicatorSize;
    private int trackThickness;
    private int trackWidth;
    private float valueFrom;
    private float valueTo;
    private ArrayList<Float> values;
    private int widgetOrientation;
    private int widgetThickness;
    static final int DEF_STYLE_RES = l.T;
    private static final int LABEL_ANIMATION_ENTER_DURATION_ATTR = k5.c.W;
    private static final int LABEL_ANIMATION_EXIT_DURATION_ATTR = k5.c.Z;
    private static final int LABEL_ANIMATION_ENTER_EASING_ATTR = k5.c.f14370d0;
    private static final int LABEL_ANIMATION_EXIT_EASING_ATTR = k5.c.f14366b0;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private enum FullCornerDirection {
        BOTH,
        LEFT,
        RIGHT,
        NONE
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class SliderState extends View.BaseSavedState {
        public static final Parcelable.Creator<SliderState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f10376a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f10377c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ArrayList f10378e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        float f10379h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f10380i;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SliderState createFromParcel(Parcel parcel) {
                return new SliderState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SliderState[] newArray(int i10) {
                return new SliderState[i10];
            }
        }

        /* synthetic */ SliderState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeFloat(this.f10376a);
            parcel.writeFloat(this.f10377c);
            parcel.writeList(this.f10378e);
            parcel.writeFloat(this.f10379h);
            parcel.writeBooleanArray(new boolean[]{this.f10380i});
        }

        SliderState(Parcelable parcelable) {
            super(parcelable);
        }

        private SliderState(Parcel parcel) {
            super(parcel);
            this.f10376a = parcel.readFloat();
            this.f10377c = parcel.readFloat();
            ArrayList arrayList = new ArrayList();
            this.f10378e = arrayList;
            parcel.readList(arrayList, Float.class.getClassLoader());
            this.f10379h = parcel.readFloat();
            this.f10380i = parcel.createBooleanArray()[0];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            ViewOverlay viewOverlayN = BaseSlider.this.N();
            if (viewOverlayN == null) {
                return;
            }
            Iterator it = BaseSlider.this.labels.iterator();
            while (it.hasNext()) {
                viewOverlayN.remove((a6.a) it.next());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class c extends b1.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final BaseSlider f10384q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final Rect f10385r;

        c(BaseSlider baseSlider) {
            super(baseSlider);
            this.f10385r = new Rect();
            this.f10384q = baseSlider;
        }

        private String Y(int i10) {
            if (i10 == this.f10384q.getValues().size() - 1) {
                return this.f10384q.getContext().getString(k.f14599l);
            }
            return i10 == 0 ? this.f10384q.getContext().getString(k.f14600m) : "";
        }

        @Override // b1.a
        protected int B(float f10, float f11) {
            for (int i10 = 0; i10 < this.f10384q.getValues().size(); i10++) {
                this.f10384q.updateBoundsForVirtualViewId(i10, this.f10385r);
                if (this.f10385r.contains((int) f10, (int) f11)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // b1.a
        protected void C(List list) {
            for (int i10 = 0; i10 < this.f10384q.getValues().size(); i10++) {
                list.add(Integer.valueOf(i10));
            }
        }

        @Override // b1.a
        protected boolean L(int i10, int i11, Bundle bundle) {
            if (!this.f10384q.isEnabled()) {
                return false;
            }
            if (i11 != 4096 && i11 != 8192) {
                if (i11 == 16908349 && bundle != null && bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                    if (this.f10384q.C0(i10, bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"))) {
                        this.f10384q.E0();
                        this.f10384q.postInvalidate();
                        E(i10);
                        return true;
                    }
                }
                return false;
            }
            float fM = this.f10384q.m(20);
            if (i11 == 8192) {
                fM = -fM;
            }
            if (this.f10384q.isRtl()) {
                fM = -fM;
            }
            if (!this.f10384q.C0(i10, j0.a.a(this.f10384q.getValues().get(i10).floatValue() + fM, this.f10384q.getValueFrom(), this.f10384q.getValueTo()))) {
                return false;
            }
            this.f10384q.setActiveThumbIndex(i10);
            this.f10384q.scheduleTooltipTimeout();
            this.f10384q.E0();
            this.f10384q.postInvalidate();
            E(i10);
            return true;
        }

        @Override // b1.a
        protected void P(int i10, s sVar) {
            sVar.b(s.a.L);
            List<Float> values = this.f10384q.getValues();
            Float f10 = values.get(i10);
            float fFloatValue = f10.floatValue();
            float valueFrom = this.f10384q.getValueFrom();
            float valueTo = this.f10384q.getValueTo();
            if (this.f10384q.isEnabled()) {
                if (fFloatValue > valueFrom) {
                    sVar.a(UserMetadata.MAX_INTERNAL_KEY_SIZE);
                }
                if (fFloatValue < valueTo) {
                    sVar.a(BlockstoreClient.MAX_SIZE);
                }
            }
            NumberFormat numberInstance = NumberFormat.getNumberInstance();
            numberInstance.setMaximumFractionDigits(2);
            try {
                valueFrom = numberInstance.parse(numberInstance.format(valueFrom)).floatValue();
                valueTo = numberInstance.parse(numberInstance.format(valueTo)).floatValue();
                fFloatValue = numberInstance.parse(numberInstance.format(fFloatValue)).floatValue();
            } catch (ParseException unused) {
                String unused2 = BaseSlider.TAG;
                String.format(BaseSlider.WARNING_PARSE_ERROR, f10, Float.valueOf(valueFrom), Float.valueOf(valueTo));
            }
            sVar.C0(s.g.a(1, valueFrom, valueTo, fFloatValue));
            sVar.i0(SeekBar.class.getName());
            StringBuilder sb = new StringBuilder();
            if (this.f10384q.getContentDescription() != null) {
                sb.append(this.f10384q.getContentDescription());
                sb.append(",");
            }
            String strI = this.f10384q.I(fFloatValue);
            String string = this.f10384q.getContext().getString(k.f14601n);
            if (values.size() > 1) {
                string = Y(i10);
            }
            CharSequence charSequenceF = y0.F(this.f10384q);
            if (TextUtils.isEmpty(charSequenceF)) {
                sb.append(String.format(Locale.getDefault(), "%s, %s", string, strI));
            } else {
                sVar.K0(charSequenceF);
            }
            sVar.m0(sb.toString());
            this.f10384q.updateBoundsForVirtualViewId(i10, this.f10385r);
            sVar.d0(this.f10385r);
        }
    }

    public BaseSlider(Context context, AttributeSet attributeSet, int i10) {
        super(z5.a.d(context, attributeSet, i10, DEF_STYLE_RES), attributeSet, i10);
        this.labels = new ArrayList();
        this.changeListeners = new ArrayList();
        this.touchListeners = new ArrayList();
        this.labelsAreAnimatedIn = false;
        this.defaultThumbWidth = -1;
        this.defaultThumbTrackGapSize = -1;
        this.centered = false;
        this.trackIconActiveStartMutated = false;
        this.trackIconActiveEndMutated = false;
        this.trackIconInactiveStartMutated = false;
        this.trackIconInactiveEndMutated = false;
        this.thumbIsPressed = false;
        this.values = new ArrayList<>();
        this.activeThumbIdx = -1;
        this.focusedThumbIdx = -1;
        this.stepSize = 0.0f;
        this.isLongPress = false;
        this.trackPath = new Path();
        this.activeTrackRect = new RectF();
        this.inactiveTrackLeftRect = new RectF();
        this.inactiveTrackRightRect = new RectF();
        this.cornerRect = new RectF();
        this.labelRect = new Rect();
        this.iconRectF = new RectF();
        this.iconRect = new Rect();
        this.rotationMatrix = new Matrix();
        i iVar = new i();
        this.defaultThumbDrawable = iVar;
        this.customThumbDrawablesForValues = Collections.EMPTY_LIST;
        this.separationUnit = 0;
        this.onScrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.google.android.material.slider.e
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                this.f10389a.G0();
            }
        };
        this.onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.google.android.material.slider.f
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f10390a.G0();
            }
        };
        this.resetActiveThumbIndex = new Runnable() { // from class: com.google.android.material.slider.g
            @Override // java.lang.Runnable
            public final void run() {
                BaseSlider.a(this.f10391a);
            }
        };
        Context context2 = getContext();
        this.thisAndAncestorsVisible = isShown();
        this.inactiveTrackPaint = new Paint();
        this.activeTrackPaint = new Paint();
        Paint paint = new Paint(1);
        this.thumbPaint = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint2 = new Paint(1);
        this.haloPaint = paint2;
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.inactiveTicksPaint = paint3;
        Paint.Style style2 = Paint.Style.STROKE;
        paint3.setStyle(style2);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        Paint paint4 = new Paint();
        this.activeTicksPaint = paint4;
        paint4.setStyle(style2);
        paint4.setStrokeCap(cap);
        Paint paint5 = new Paint();
        this.stopIndicatorPaint = paint5;
        paint5.setStyle(style);
        paint5.setStrokeCap(cap);
        h0(context2.getResources());
        u0(context2, attributeSet, i10);
        setFocusable(true);
        setClickable(true);
        iVar.s0(2);
        this.scaledTouchSlop = ViewConfiguration.get(context2).getScaledTouchSlop();
        c cVar = new c(this);
        this.accessibilityHelper = cVar;
        y0.j0(this, cVar);
        AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.accessibilityManager = accessibilityManager;
        if (Build.VERSION.SDK_INT >= 29) {
            this.tooltipTimeoutMillis = accessibilityManager.getRecommendedTimeoutMillis(MIN_TIMEOUT_TOOLTIP_WITH_ACCESSIBILITY, 6);
        } else {
            this.tooltipTimeoutMillis = MAX_TIMEOUT_TOOLTIP_WITH_ACCESSIBILITY;
        }
    }

    private void A(Canvas canvas, int i10, int i11, float f10, Drawable drawable) {
        canvas.save();
        if (isVertical()) {
            canvas.concat(this.rotationMatrix);
        }
        canvas.translate((this.trackSidePadding + ((int) (p0(f10) * i10))) - (drawable.getBounds().width() / 2.0f), i11 - (drawable.getBounds().height() / 2.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    private boolean A0(float f10) {
        return C0(this.activeThumbIdx, f10);
    }

    private void B(Canvas canvas, int i10, int i11) {
        Canvas canvas2;
        int i12;
        int i13;
        int i14 = 0;
        while (i14 < this.values.size()) {
            float fFloatValue = this.values.get(i14).floatValue();
            Drawable drawable = this.customThumbDrawable;
            if (drawable != null) {
                canvas2 = canvas;
                i12 = i10;
                i13 = i11;
                A(canvas2, i12, i13, fFloatValue, drawable);
            } else {
                canvas2 = canvas;
                i12 = i10;
                i13 = i11;
                if (i14 < this.customThumbDrawablesForValues.size()) {
                    A(canvas2, i12, i13, fFloatValue, this.customThumbDrawablesForValues.get(i14));
                } else {
                    if (!isEnabled()) {
                        canvas2.drawCircle(this.trackSidePadding + (p0(fFloatValue) * i12), i13, getThumbRadius(), this.thumbPaint);
                    }
                    A(canvas2, i12, i13, fFloatValue, this.defaultThumbDrawable);
                }
            }
            i14++;
            canvas = canvas2;
            i10 = i12;
            i11 = i13;
        }
    }

    private double B0(float f10) {
        float f11 = this.stepSize;
        if (f11 <= 0.0f) {
            return f10;
        }
        int i10 = (int) ((this.valueTo - this.valueFrom) / f11);
        return ((double) Math.round(f10 * i10)) / ((double) i10);
    }

    private void C(int i10, int i11, Canvas canvas, Paint paint) {
        while (i10 < i11) {
            float f10 = isVertical() ? this.ticksCoordinates[i10 + 1] : this.ticksCoordinates[i10];
            if (!c0(f10) && (!isCentered() || !b0(f10))) {
                float[] fArr = this.ticksCoordinates;
                canvas.drawPoint(fArr[i10], fArr[i10 + 1], paint);
            }
            i10 += 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean C0(int i10, float f10) {
        this.focusedThumbIdx = i10;
        if (Math.abs(f10 - this.values.get(i10).floatValue()) < THRESHOLD) {
            return false;
        }
        this.values.set(i10, Float.valueOf(L(i10, f10)));
        u(i10);
        return true;
    }

    private void D(Canvas canvas, RectF rectF, Drawable drawable) {
        if (isVertical()) {
            this.rotationMatrix.mapRect(rectF);
        }
        rectF.round(this.iconRect);
        drawable.setBounds(this.iconRect);
        drawable.draw(canvas);
    }

    private boolean D0() {
        return A0(R());
    }

    private void E(Canvas canvas, RectF rectF, RectF rectF2) {
        if (U()) {
            this.values.size();
            g(canvas, rectF, this.trackIconActiveStart, true);
            g(canvas, rectF2, this.trackIconInactiveStart, true);
            g(canvas, rectF, this.trackIconActiveEnd, false);
            g(canvas, rectF2, this.trackIconInactiveEnd, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E0() {
        if (z0() || getMeasuredWidth() <= 0) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof RippleDrawable) {
            float fP0 = (p0(this.values.get(this.focusedThumbIdx).floatValue()) * this.trackWidth) + this.trackSidePadding;
            int iN = n();
            int i10 = this.haloRadius;
            float[] fArr = {fP0 - i10, iN - i10, fP0 + i10, iN + i10};
            if (isVertical()) {
                this.rotationMatrix.mapPoints(fArr);
            }
            background.setHotspotBounds((int) fArr[0], (int) fArr[1], (int) fArr[2], (int) fArr[3]);
        }
    }

    private void F() {
        if (!this.labelsAreAnimatedIn) {
            this.labelsAreAnimatedIn = true;
            ValueAnimator valueAnimatorQ = q(true);
            this.labelsInAnimator = valueAnimatorQ;
            this.labelsOutAnimator = null;
            valueAnimatorQ.start();
        }
        Iterator<a6.a> it = this.labels.iterator();
        for (int i10 = 0; i10 < this.values.size() && it.hasNext(); i10++) {
            if (i10 != this.focusedThumbIdx) {
                w0(it.next(), this.values.get(i10).floatValue());
            }
        }
        if (!it.hasNext()) {
            throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(this.labels.size()), Integer.valueOf(this.values.size())));
        }
        w0(it.next(), this.values.get(this.focusedThumbIdx).floatValue());
    }

    private void F0() {
        float f10;
        boolean zIsVertical = isVertical();
        boolean zIsRtl = isRtl();
        float f11 = 0.5f;
        if (zIsVertical && zIsRtl) {
            f10 = 0.5f;
            f11 = -0.2f;
        } else {
            f10 = 1.2f;
            if (zIsVertical) {
                f11 = 1.2f;
                f10 = 0.5f;
            }
        }
        Iterator<a6.a> it = this.labels.iterator();
        while (it.hasNext()) {
            it.next().O0(f11, f10);
        }
    }

    private void G() {
        if (this.labelsAreAnimatedIn) {
            this.labelsAreAnimatedIn = false;
            ValueAnimator valueAnimatorQ = q(false);
            this.labelsOutAnimator = valueAnimatorQ;
            this.labelsInAnimator = null;
            valueAnimatorQ.addListener(new a());
            this.labelsOutAnimator.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G0() {
        F0();
        int i10 = this.labelBehavior;
        if (i10 == 0 || i10 == 1) {
            if (this.activeThumbIdx == -1 || !isEnabled()) {
                G();
                return;
            } else {
                F();
                return;
            }
        }
        if (i10 == 2) {
            G();
            return;
        }
        if (i10 != 3) {
            throw new IllegalArgumentException("Unexpected labelBehavior: " + this.labelBehavior);
        }
        if (isEnabled() && f0()) {
            F();
        } else {
            G();
        }
    }

    private void H(int i10) {
        if (i10 == 1) {
            n0(Api.BaseClientBuilder.API_PRIORITY_OTHER);
            return;
        }
        if (i10 == 2) {
            n0(RecyclerView.UNDEFINED_DURATION);
        } else if (i10 == 17) {
            o0(Api.BaseClientBuilder.API_PRIORITY_OTHER);
        } else {
            if (i10 != 66) {
                return;
            }
            o0(RecyclerView.UNDEFINED_DURATION);
        }
    }

    private void H0() {
        float fN = n();
        this.rotationMatrix.reset();
        this.rotationMatrix.setRotate(90.0f, fN, fN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String I(float f10) {
        if (hasLabelFormatter()) {
            throw null;
        }
        return String.format(((float) ((int) f10)) == f10 ? "%.0f" : "%.2f", Float.valueOf(f10));
    }

    private void I0() {
        if (T()) {
            int i10 = this.thumbWidth;
            this.defaultThumbWidth = i10;
            this.defaultThumbTrackGapSize = this.thumbTrackGapSize;
            int iRound = Math.round(i10 * 0.5f);
            int i11 = this.thumbWidth - iRound;
            setThumbWidth(iRound);
            setThumbTrackGapSize(this.thumbTrackGapSize - (i11 / 2));
        }
    }

    private float[] J() {
        float fFloatValue = this.values.get(0).floatValue();
        ArrayList<Float> arrayList = this.values;
        float fFloatValue2 = arrayList.get(arrayList.size() - 1).floatValue();
        if (this.values.size() == 1) {
            fFloatValue = this.valueFrom;
        }
        float fP0 = p0(fFloatValue);
        float fP1 = p0(fFloatValue2);
        if (isCentered()) {
            float fMin = Math.min(0.5f, fP1);
            fP1 = Math.max(0.5f, fP1);
            fP0 = fMin;
        }
        return (isCentered() || !(isRtl() || isVertical())) ? new float[]{fP0, fP1} : new float[]{fP1, fP0};
    }

    private void J0() {
        S0();
        int iMin = 0;
        if (this.stepSize <= 0.0f) {
            K0(0);
            return;
        }
        int i10 = this.tickVisibilityMode;
        if (i10 == 0) {
            iMin = Math.min(P(), Q());
        } else if (i10 == 1) {
            int iP = P();
            if (iP <= Q()) {
                iMin = iP;
            }
        } else if (i10 != 2) {
            throw new IllegalStateException("Unexpected tickVisibilityMode: " + this.tickVisibilityMode);
        }
        K0(iMin);
    }

    private static float K(ValueAnimator valueAnimator, float f10) {
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return f10;
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        valueAnimator.cancel();
        return fFloatValue;
    }

    private void K0(int i10) {
        if (i10 == 0) {
            this.ticksCoordinates = null;
            return;
        }
        float[] fArr = this.ticksCoordinates;
        if (fArr == null || fArr.length != i10 * 2) {
            this.ticksCoordinates = new float[i10 * 2];
        }
        float f10 = this.trackWidth / (i10 - 1);
        float fN = n();
        for (int i11 = 0; i11 < i10 * 2; i11 += 2) {
            float[] fArr2 = this.ticksCoordinates;
            fArr2[i11] = this.trackSidePadding + ((i11 / 2.0f) * f10);
            fArr2[i11 + 1] = fN;
        }
        if (isVertical()) {
            this.rotationMatrix.mapPoints(this.ticksCoordinates);
        }
    }

    private float L(int i10, float f10) {
        float minSeparation = getMinSeparation();
        if (this.separationUnit == 0) {
            minSeparation = t(minSeparation);
        }
        if (isRtl() || isVertical()) {
            minSeparation = -minSeparation;
        }
        int i11 = i10 + 1;
        int i12 = i10 - 1;
        return j0.a.a(f10, i12 < 0 ? this.valueFrom : this.values.get(i12).floatValue() + minSeparation, i11 >= this.values.size() ? this.valueTo : this.values.get(i11).floatValue() - minSeparation);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0039  */
    /* JADX WARN: Code duplicated, block: B:20:0x0047  */
    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x008d  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c3  */
    private void L0(Canvas canvas, Paint paint, RectF rectF, float f10, FullCornerDirection fullCornerDirection) {
        int i10;
        RectF rectF2;
        float fMax;
        int iOrdinal;
        if (rectF.isEmpty()) {
            return;
        }
        float fK = k(f10);
        float fH = h(f10);
        int iOrdinal2 = fullCornerDirection.ordinal();
        if (iOrdinal2 != 1) {
            if (iOrdinal2 == 2) {
                fK = this.trackInsideCornerSize;
            } else if (iOrdinal2 == 3) {
                i10 = this.trackInsideCornerSize;
                fK = i10;
            }
            paint.setStyle(Paint.Style.FILL);
            paint.setStrokeCap(Paint.Cap.BUTT);
            if (T()) {
                paint.setAntiAlias(true);
            }
            rectF2 = new RectF(rectF);
            if (isVertical()) {
                this.rotationMatrix.mapRect(rectF2);
            }
            this.trackPath.reset();
            if (rectF.width() >= fK + fH) {
                this.trackPath.addRoundRect(rectF2, O(fK, fH), Path.Direction.CW);
                canvas.drawPath(this.trackPath, paint);
                return;
            }
            float fMin = Math.min(fK, fH);
            fMax = Math.max(fK, fH);
            canvas.save();
            this.trackPath.addRoundRect(rectF2, fMin, fMin, Path.Direction.CW);
            canvas.clipPath(this.trackPath);
            iOrdinal = fullCornerDirection.ordinal();
            if (iOrdinal != 1) {
                RectF rectF3 = this.cornerRect;
                float f11 = rectF.left;
                rectF3.set(f11, rectF.top, (2.0f * fMax) + f11, rectF.bottom);
            } else if (iOrdinal != 2) {
                this.cornerRect.set(rectF.centerX() - fMax, rectF.top, rectF.centerX() + fMax, rectF.bottom);
            } else {
                RectF rectF4 = this.cornerRect;
                float f12 = rectF.right;
                rectF4.set(f12 - (2.0f * fMax), rectF.top, f12, rectF.bottom);
            }
            if (isVertical()) {
                this.rotationMatrix.mapRect(this.cornerRect);
            }
            canvas.drawRoundRect(this.cornerRect, fMax, fMax, paint);
            canvas.restore();
        }
        i10 = this.trackInsideCornerSize;
        fH = i10;
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.BUTT);
        if (T()) {
            paint.setAntiAlias(true);
        }
        rectF2 = new RectF(rectF);
        if (isVertical()) {
            this.rotationMatrix.mapRect(rectF2);
        }
        this.trackPath.reset();
        if (rectF.width() >= fK + fH) {
            this.trackPath.addRoundRect(rectF2, O(fK, fH), Path.Direction.CW);
            canvas.drawPath(this.trackPath, paint);
            return;
        }
        float fMin2 = Math.min(fK, fH);
        fMax = Math.max(fK, fH);
        canvas.save();
        this.trackPath.addRoundRect(rectF2, fMin2, fMin2, Path.Direction.CW);
        canvas.clipPath(this.trackPath);
        iOrdinal = fullCornerDirection.ordinal();
        if (iOrdinal != 1) {
            RectF rectF5 = this.cornerRect;
            float f13 = rectF.left;
            rectF5.set(f13, rectF.top, (2.0f * fMax) + f13, rectF.bottom);
        } else if (iOrdinal != 2) {
            this.cornerRect.set(rectF.centerX() - fMax, rectF.top, rectF.centerX() + fMax, rectF.bottom);
        } else {
            RectF rectF6 = this.cornerRect;
            float f14 = rectF.right;
            rectF6.set(f14 - (2.0f * fMax), rectF.top, f14, rectF.bottom);
        }
        if (isVertical()) {
            this.rotationMatrix.mapRect(this.cornerRect);
        }
        canvas.drawRoundRect(this.cornerRect, fMax, fMax, paint);
        canvas.restore();
    }

    private int M(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    private void M0() {
        Drawable drawable = this.trackIconActiveEnd;
        if (drawable != null) {
            if (!this.trackIconActiveEndMutated && this.trackIconActiveColor != null) {
                this.trackIconActiveEnd = h0.a.r(drawable).mutate();
                this.trackIconActiveEndMutated = true;
            }
            if (this.trackIconActiveEndMutated) {
                this.trackIconActiveEnd.setTintList(this.trackIconActiveColor);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ViewOverlay N() {
        ViewGroup viewGroupJ = c0.j(this);
        if (viewGroupJ == null) {
            return null;
        }
        return viewGroupJ.getOverlay();
    }

    private void N0() {
        Drawable drawable = this.trackIconActiveStart;
        if (drawable != null) {
            if (!this.trackIconActiveStartMutated && this.trackIconActiveColor != null) {
                this.trackIconActiveStart = h0.a.r(drawable).mutate();
                this.trackIconActiveStartMutated = true;
            }
            if (this.trackIconActiveStartMutated) {
                this.trackIconActiveStart.setTintList(this.trackIconActiveColor);
            }
        }
    }

    private float[] O(float f10, float f11) {
        return isVertical() ? new float[]{f10, f10, f10, f10, f11, f11, f11, f11} : new float[]{f10, f10, f11, f11, f11, f11, f10, f10};
    }

    private void O0() {
        Drawable drawable = this.trackIconInactiveEnd;
        if (drawable != null) {
            if (!this.trackIconInactiveEndMutated && this.trackIconInactiveColor != null) {
                this.trackIconInactiveEnd = h0.a.r(drawable).mutate();
                this.trackIconInactiveEndMutated = true;
            }
            if (this.trackIconInactiveEndMutated) {
                this.trackIconInactiveEnd.setTintList(this.trackIconInactiveColor);
            }
        }
    }

    private int P() {
        return (int) (((this.valueTo - this.valueFrom) / this.stepSize) + 1.0f);
    }

    private void P0() {
        Drawable drawable = this.trackIconInactiveStart;
        if (drawable != null) {
            if (!this.trackIconInactiveStartMutated && this.trackIconInactiveColor != null) {
                this.trackIconInactiveStart = h0.a.r(drawable).mutate();
                this.trackIconInactiveStartMutated = true;
            }
            if (this.trackIconInactiveStartMutated) {
                this.trackIconInactiveStart.setTintList(this.trackIconInactiveColor);
            }
        }
    }

    private int Q() {
        return (this.trackWidth / this.minTickSpacing) + 1;
    }

    private void Q0(int i10) {
        this.trackWidth = Math.max(i10 - (this.trackSidePadding * 2), 0);
        J0();
    }

    private float R() {
        double dB0 = B0(this.touchPosition);
        if (isRtl() || isVertical()) {
            dB0 = 1.0d - dB0;
        }
        float f10 = this.valueTo;
        float f11 = this.valueFrom;
        return (float) ((dB0 * ((double) (f10 - f11))) + ((double) f11));
    }

    private void R0(boolean z10) {
        boolean zM0 = m0();
        boolean zL0 = l0();
        if (isVertical()) {
            H0();
        }
        if (zM0 || z10) {
            requestLayout();
        } else if (zL0) {
            postInvalidate();
        }
    }

    private float S() {
        float f10 = this.touchPosition;
        if (isRtl() || isVertical()) {
            f10 = 1.0f - f10;
        }
        float f11 = this.valueTo;
        float f12 = this.valueFrom;
        return (f10 * (f11 - f12)) + f12;
    }

    private void S0() {
        if (this.dirtyConfig) {
            V0();
            U0();
            T0();
            Y0();
            this.dirtyConfig = false;
        }
    }

    private boolean T() {
        return this.thumbTrackGapSize > 0;
    }

    private void T0() {
        float minSeparation = getMinSeparation();
        if (minSeparation < 0.0f) {
            throw new IllegalStateException(String.format(EXCEPTION_ILLEGAL_MIN_SEPARATION, Float.valueOf(minSeparation)));
        }
        float f10 = this.stepSize;
        if (f10 <= 0.0f || minSeparation <= 0.0f) {
            return;
        }
        if (this.separationUnit != 1) {
            throw new IllegalStateException(String.format(EXCEPTION_ILLEGAL_MIN_SEPARATION_STEP_SIZE_UNIT, Float.valueOf(minSeparation), Float.valueOf(this.stepSize)));
        }
        if (minSeparation < f10 || !a0(minSeparation)) {
            throw new IllegalStateException(String.format(EXCEPTION_ILLEGAL_MIN_SEPARATION_STEP_SIZE, Float.valueOf(minSeparation), Float.valueOf(this.stepSize), Float.valueOf(this.stepSize)));
        }
    }

    private boolean U() {
        return (this.trackIconActiveStart == null && this.trackIconActiveEnd == null && this.trackIconInactiveStart == null && this.trackIconInactiveEnd == null) ? false : true;
    }

    private void U0() {
        if (this.stepSize > 0.0f && !W0(this.valueTo)) {
            throw new IllegalStateException(String.format(EXCEPTION_ILLEGAL_STEP_SIZE, Float.valueOf(this.stepSize), Float.valueOf(this.valueFrom), Float.valueOf(this.valueTo)));
        }
    }

    private Drawable V(Drawable drawable) {
        Drawable drawableNewDrawable = drawable.mutate().getConstantState().newDrawable();
        e(drawableNewDrawable);
        return drawableNewDrawable;
    }

    private void V0() {
        if (this.valueFrom >= this.valueTo) {
            throw new IllegalStateException(String.format(EXCEPTION_ILLEGAL_VALUE_FROM, Float.valueOf(this.valueFrom), Float.valueOf(this.valueTo)));
        }
        ArrayList<Float> arrayList = this.values;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Float f10 = arrayList.get(i10);
            i10++;
            Float f11 = f10;
            if (f11.floatValue() < this.valueFrom || f11.floatValue() > this.valueTo) {
                throw new IllegalStateException(String.format(EXCEPTION_ILLEGAL_VALUE, f11, Float.valueOf(this.valueFrom), Float.valueOf(this.valueTo)));
            }
            if (this.stepSize > 0.0f && !W0(f11.floatValue())) {
                throw new IllegalStateException(String.format(EXCEPTION_ILLEGAL_DISCRETE_VALUE, f11, Float.valueOf(this.valueFrom), Float.valueOf(this.stepSize), Float.valueOf(this.stepSize)));
            }
        }
    }

    private void W() {
        this.inactiveTrackPaint.setStrokeWidth(this.trackThickness);
        this.activeTrackPaint.setStrokeWidth(this.trackThickness);
    }

    private boolean W0(float f10) {
        return a0(new BigDecimal(Float.toString(f10)).subtract(new BigDecimal(Float.toString(this.valueFrom)), MathContext.DECIMAL64).doubleValue());
    }

    private boolean X() {
        for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if ((viewGroup.canScrollHorizontally(1) || viewGroup.canScrollHorizontally(-1)) && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    private float X0(float f10) {
        return (p0(f10) * this.trackWidth) + this.trackSidePadding;
    }

    private boolean Y() {
        for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    private void Y0() {
        float f10 = this.stepSize;
        if (f10 == 0.0f) {
            return;
        }
        if (((int) f10) != f10) {
            String.format(WARNING_FLOATING_POINT_ERROR, "stepSize", Float.valueOf(f10));
        }
        float f11 = this.valueFrom;
        if (((int) f11) != f11) {
            String.format(WARNING_FLOATING_POINT_ERROR, "valueFrom", Float.valueOf(f11));
        }
        float f12 = this.valueTo;
        if (((int) f12) != f12) {
            String.format(WARNING_FLOATING_POINT_ERROR, "valueTo", Float.valueOf(f12));
        }
    }

    private static boolean Z(MotionEvent motionEvent) {
        return motionEvent.getToolType(0) == 3;
    }

    public static /* synthetic */ void a(BaseSlider baseSlider) {
        baseSlider.setActiveThumbIndex(-1);
        baseSlider.invalidate();
    }

    private boolean a0(double d10) {
        double dDoubleValue = new BigDecimal(Double.toString(d10)).divide(new BigDecimal(Float.toString(this.stepSize)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(dDoubleValue)) - dDoubleValue) < THRESHOLD;
    }

    public static /* synthetic */ void b(BaseSlider baseSlider, ValueAnimator valueAnimator) {
        baseSlider.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        Iterator<a6.a> it = baseSlider.labels.iterator();
        while (it.hasNext()) {
            it.next().Q0(fFloatValue);
        }
        baseSlider.postInvalidateOnAnimation();
    }

    private boolean b0(float f10) {
        float f11 = this.thumbTrackGapSize + (this.thumbWidth / 2.0f);
        float f12 = (this.trackWidth + (this.trackSidePadding * 2)) / 2.0f;
        return f10 >= f12 - f11 && f10 <= f12 + f11;
    }

    private boolean c0(float f10) {
        float f11 = this.thumbTrackGapSize + (this.thumbWidth / 2.0f);
        Iterator<Float> it = this.values.iterator();
        if (it.hasNext()) {
            float fX0 = X0(it.next().floatValue());
            if (f10 >= fX0 - f11 && f10 <= fX0 + f11) {
                return true;
            }
        }
        return false;
    }

    private boolean d0(MotionEvent motionEvent) {
        return !Z(motionEvent) && X();
    }

    private void e(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == -1 && intrinsicHeight == -1) {
            drawable.setBounds(0, 0, this.thumbWidth, this.thumbHeight);
        } else {
            float fMax = Math.max(this.thumbWidth, this.thumbHeight) / Math.max(intrinsicWidth, intrinsicHeight);
            drawable.setBounds(0, 0, (int) (intrinsicWidth * fMax), (int) (intrinsicHeight * fMax));
        }
    }

    private boolean e0(MotionEvent motionEvent) {
        return !Z(motionEvent) && Y();
    }

    private void f(a6.a aVar) {
        aVar.P0(c0.j(this));
    }

    private boolean f0() {
        Rect rect = new Rect();
        c0.j(this).getHitRect(rect);
        return getLocalVisibleRect(rect) && g0();
    }

    private void g(Canvas canvas, RectF rectF, Drawable drawable, boolean z10) {
        if (drawable != null) {
            o(rectF, this.iconRectF, this.trackIconSize, this.trackIconPadding, z10);
            if (this.iconRectF.isEmpty()) {
                return;
            }
            D(canvas, this.iconRectF, drawable);
        }
    }

    private boolean g0() {
        return this.thisAndAncestorsVisible;
    }

    private float h(float f10) {
        if (this.values.isEmpty() || !T()) {
            return f10;
        }
        float fX0 = X0(this.values.get((isRtl() || isVertical()) ? 0 : this.values.size() - 1).floatValue()) - this.trackSidePadding;
        int i10 = this.trackWidth;
        return fX0 > ((float) i10) - f10 ? Math.max(i10 - fX0, this.trackInsideCornerSize) : f10;
    }

    private void h0(Resources resources) {
        this.minWidgetThickness = resources.getDimensionPixelSize(k5.e.f14435b1);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(k5.e.f14432a1);
        this.minTrackSidePadding = dimensionPixelOffset;
        this.trackSidePadding = dimensionPixelOffset;
        this.defaultThumbRadius = resources.getDimensionPixelSize(k5.e.W0);
        this.defaultTrackThickness = resources.getDimensionPixelSize(k5.e.Z0);
        int i10 = k5.e.Y0;
        this.defaultTickActiveRadius = resources.getDimensionPixelSize(i10);
        this.defaultTickInactiveRadius = resources.getDimensionPixelSize(i10);
        this.minTickSpacing = resources.getDimensionPixelSize(k5.e.X0);
        this.labelPadding = resources.getDimensionPixelSize(k5.e.V0);
        this.trackIconPadding = resources.getDimensionPixelOffset(k5.e.W);
    }

    private Float i(int i10) {
        float fM = this.isLongPress ? m(20) : l();
        if (i10 == 69) {
            return Float.valueOf(-fM);
        }
        if (i10 == 70 || i10 == 81) {
            return Float.valueOf(fM);
        }
        switch (i10) {
            case 19:
                if (isVertical()) {
                    return Float.valueOf(fM);
                }
                return null;
            case 20:
                if (isVertical()) {
                    return Float.valueOf(-fM);
                }
                return null;
            case 21:
                if (!isRtl()) {
                    fM = -fM;
                }
                return Float.valueOf(fM);
            case 22:
                if (isRtl()) {
                    fM = -fM;
                }
                return Float.valueOf(fM);
            default:
                return null;
        }
    }

    private void i0(Canvas canvas, int i10, int i11) {
        Canvas canvas2;
        if (z0()) {
            float[] fArr = {this.trackSidePadding + (p0(this.values.get(this.focusedThumbIdx).floatValue()) * i10), i11};
            if (isVertical()) {
                this.rotationMatrix.mapPoints(fArr);
            }
            if (Build.VERSION.SDK_INT < 28) {
                float f10 = fArr[0];
                int i12 = this.haloRadius;
                float f11 = fArr[1];
                canvas2 = canvas;
                canvas2.clipRect(f10 - i12, f11 - i12, f10 + i12, f11 + i12, Region.Op.UNION);
            } else {
                canvas2 = canvas;
            }
            canvas2.drawCircle(fArr[0], fArr[1], this.haloRadius, this.haloPaint);
        }
    }

    private void j(a6.a aVar, float f10) {
        int iP0;
        int intrinsicWidth;
        int iN;
        int intrinsicHeight;
        int i10;
        if (isVertical()) {
            iP0 = (this.trackSidePadding + ((int) (p0(f10) * this.trackWidth))) - (aVar.getIntrinsicHeight() / 2);
            intrinsicWidth = aVar.getIntrinsicHeight() + iP0;
            if (isRtl()) {
                iN = n() - (this.labelPadding + (this.thumbHeight / 2));
                intrinsicHeight = aVar.getIntrinsicWidth();
            } else {
                int iN2 = n() + this.labelPadding + (this.thumbHeight / 2);
                iN = aVar.getIntrinsicWidth() + iN2;
                i10 = iN2;
            }
            this.labelRect.set(iP0, i10, intrinsicWidth, iN);
        }
        iP0 = (this.trackSidePadding + ((int) (p0(f10) * this.trackWidth))) - (aVar.getIntrinsicWidth() / 2);
        intrinsicWidth = aVar.getIntrinsicWidth() + iP0;
        iN = n() - (this.labelPadding + (this.thumbHeight / 2));
        intrinsicHeight = aVar.getIntrinsicHeight();
        i10 = iN - intrinsicHeight;
        this.labelRect.set(iP0, i10, intrinsicWidth, iN);
    }

    private void j0(Canvas canvas, int i10) {
        if (this.trackStopIndicatorSize <= 0 || this.values.isEmpty()) {
            return;
        }
        ArrayList<Float> arrayList = this.values;
        float fFloatValue = arrayList.get(arrayList.size() - 1).floatValue();
        float f10 = this.valueTo;
        if (fFloatValue < f10) {
            z(canvas, X0(f10), i10);
        }
        if (isCentered() || (this.values.size() > 1 && this.values.get(0).floatValue() > this.valueFrom)) {
            z(canvas, X0(this.valueFrom), i10);
        }
    }

    private float k(float f10) {
        if (this.values.isEmpty() || !T()) {
            return f10;
        }
        float fX0 = X0(this.values.get((isRtl() || isVertical()) ? this.values.size() - 1 : 0).floatValue()) - this.trackSidePadding;
        return fX0 < f10 ? Math.max(fX0, this.trackInsideCornerSize) : f10;
    }

    private void k0(Canvas canvas) {
        float[] fArr = this.ticksCoordinates;
        if (fArr == null || fArr.length == 0) {
            return;
        }
        float[] fArrJ = J();
        int iCeil = (int) Math.ceil(fArrJ[0] * ((this.ticksCoordinates.length / 2.0f) - 1.0f));
        int iFloor = (int) Math.floor(fArrJ[1] * ((this.ticksCoordinates.length / 2.0f) - 1.0f));
        if (iCeil > 0) {
            C(0, iCeil * 2, canvas, this.inactiveTicksPaint);
        }
        if (iCeil <= iFloor) {
            C(iCeil * 2, (iFloor + 1) * 2, canvas, this.activeTicksPaint);
        }
        int i10 = (iFloor + 1) * 2;
        float[] fArr2 = this.ticksCoordinates;
        if (i10 < fArr2.length) {
            C(i10, fArr2.length, canvas, this.inactiveTicksPaint);
        }
    }

    private float l() {
        float f10 = this.stepSize;
        if (f10 == 0.0f) {
            return 1.0f;
        }
        return f10;
    }

    private boolean l0() {
        int iMax = this.minTrackSidePadding + Math.max(Math.max(Math.max((this.thumbWidth / 2) - this.defaultThumbRadius, 0), Math.max((this.trackThickness - this.defaultTrackThickness) / 2, 0)), Math.max(Math.max(this.tickActiveRadius - this.defaultTickActiveRadius, 0), Math.max(this.tickInactiveRadius - this.defaultTickInactiveRadius, 0)));
        if (this.trackSidePadding == iMax) {
            return false;
        }
        this.trackSidePadding = iMax;
        if (!isLaidOut()) {
            return true;
        }
        Q0(isVertical() ? getHeight() : getWidth());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float m(int i10) {
        float fL = l();
        float f10 = (this.valueTo - this.valueFrom) / fL;
        float f11 = i10;
        return f10 <= f11 ? fL : Math.round(f10 / f11) * fL;
    }

    private boolean m0() {
        int paddingTop;
        int paddingBottom;
        if (isVertical()) {
            paddingTop = getPaddingLeft();
            paddingBottom = getPaddingRight();
        } else {
            paddingTop = getPaddingTop();
            paddingBottom = getPaddingBottom();
        }
        int i10 = paddingTop + paddingBottom;
        int iMax = Math.max(this.minWidgetThickness, Math.max(this.trackThickness + i10, this.thumbHeight + i10));
        if (iMax == this.widgetThickness) {
            return false;
        }
        this.widgetThickness = iMax;
        return true;
    }

    private int n() {
        return (this.widgetThickness / 2) + ((this.labelBehavior == 1 || y0()) ? this.labels.get(0).getIntrinsicHeight() : 0);
    }

    private boolean n0(int i10) {
        int i11 = this.focusedThumbIdx;
        int iC = (int) j0.a.c(((long) i11) + ((long) i10), 0L, this.values.size() - 1);
        this.focusedThumbIdx = iC;
        if (iC == i11) {
            return false;
        }
        if (this.activeThumbIdx != -1) {
            this.activeThumbIdx = iC;
        }
        E0();
        postInvalidate();
        return true;
    }

    private void o(RectF rectF, RectF rectF2, int i10, int i11, boolean z10) {
        if (rectF.right - rectF.left < (i11 * 2) + i10) {
            rectF2.setEmpty();
            return;
        }
        float f10 = z10 ^ (isRtl() || isVertical()) ? rectF.left + i11 : (rectF.right - i11) - i10;
        float f11 = i10;
        float fN = n() - (f11 / 2.0f);
        rectF2.set(f10, fN, f10 + f11, f11 + fN);
    }

    private boolean o0(int i10) {
        if (isRtl() || isVertical()) {
            i10 = i10 == Integer.MIN_VALUE ? Api.BaseClientBuilder.API_PRIORITY_OTHER : -i10;
        }
        return n0(i10);
    }

    private int p(boolean z10) {
        return z10 ? 0 : 2;
    }

    private float p0(float f10) {
        float f11 = this.valueFrom;
        float f12 = (f10 - f11) / (this.valueTo - f11);
        return (isRtl() || isVertical()) ? 1.0f - f12 : f12;
    }

    private ValueAnimator q(boolean z10) {
        int iF;
        TimeInterpolator timeInterpolatorG;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(K(z10 ? this.labelsOutAnimator : this.labelsInAnimator, z10 ? 0.0f : 1.0f), z10 ? 1.0f : 0.0f);
        if (z10) {
            iF = t5.k.f(getContext(), LABEL_ANIMATION_ENTER_DURATION_ATTR, 83);
            timeInterpolatorG = t5.k.g(getContext(), LABEL_ANIMATION_ENTER_EASING_ATTR, l5.a.f15494e);
        } else {
            iF = t5.k.f(getContext(), LABEL_ANIMATION_EXIT_DURATION_ATTR, 117);
            timeInterpolatorG = t5.k.g(getContext(), LABEL_ANIMATION_EXIT_EASING_ATTR, l5.a.f15492c);
        }
        valueAnimatorOfFloat.setDuration(iF);
        valueAnimatorOfFloat.setInterpolator(timeInterpolatorG);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.slider.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                BaseSlider.b(this.f10388a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    private Boolean q0(int i10, KeyEvent keyEvent) {
        if (i10 == 61) {
            if (keyEvent.hasNoModifiers()) {
                return Boolean.valueOf(n0(1));
            }
            return keyEvent.isShiftPressed() ? Boolean.valueOf(n0(-1)) : Boolean.FALSE;
        }
        if (i10 != 66) {
            if (i10 != 81) {
                if (i10 == 69) {
                    n0(-1);
                    return Boolean.TRUE;
                }
                if (i10 != 70) {
                    switch (i10) {
                        case 21:
                            o0(-1);
                            return Boolean.TRUE;
                        case 22:
                            o0(1);
                            return Boolean.TRUE;
                        case 23:
                            break;
                        default:
                            return null;
                    }
                }
            }
            n0(1);
            return Boolean.TRUE;
        }
        this.activeThumbIdx = this.focusedThumbIdx;
        postInvalidate();
        return Boolean.TRUE;
    }

    private void r() {
        if (this.labels.size() > this.values.size()) {
            List<a6.a> listSubList = this.labels.subList(this.values.size(), this.labels.size());
            for (a6.a aVar : listSubList) {
                if (isAttachedToWindow()) {
                    s(aVar);
                }
            }
            listSubList.clear();
        }
        while (true) {
            if (this.labels.size() >= this.values.size()) {
                break;
            }
            a6.a aVarI0 = a6.a.I0(getContext(), null, 0, this.labelStyle);
            this.labels.add(aVarI0);
            if (isAttachedToWindow()) {
                f(aVarI0);
            }
        }
        int i10 = this.labels.size() != 1 ? 1 : 0;
        Iterator<a6.a> it = this.labels.iterator();
        while (it.hasNext()) {
            it.next().x0(i10);
        }
    }

    private void r0() {
        Iterator<com.google.android.material.slider.b> it = this.touchListeners.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    private void s(a6.a aVar) {
        ViewGroup viewGroupJ = c0.j(this);
        if (viewGroupJ == null) {
            return;
        }
        viewGroupJ.getOverlay().remove(aVar);
        aVar.K0(viewGroupJ);
    }

    private void s0() {
        Iterator<com.google.android.material.slider.b> it = this.touchListeners.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    private float t(float f10) {
        if (f10 == 0.0f) {
            return 0.0f;
        }
        float f11 = (f10 - this.trackSidePadding) / this.trackWidth;
        float f12 = this.valueFrom;
        return (f11 * (f12 - this.valueTo)) + f12;
    }

    private void t0(a6.a aVar, float f10) {
        j(aVar, f10);
        if (isVertical()) {
            RectF rectF = new RectF(this.labelRect);
            this.rotationMatrix.mapRect(rectF);
            rectF.round(this.labelRect);
        }
        com.google.android.material.internal.d.c(c0.j(this), this, this.labelRect);
        aVar.setBounds(this.labelRect);
    }

    private void u(int i10) {
        Iterator<com.google.android.material.slider.a> it = this.changeListeners.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            this.values.get(i10).floatValue();
            throw null;
        }
        AccessibilityManager accessibilityManager = this.accessibilityManager;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return;
        }
        v0(i10);
    }

    private void u0(Context context, AttributeSet attributeSet, int i10) {
        TypedArray typedArrayI = z.i(context, attributeSet, m.O9, i10, DEF_STYLE_RES, new int[0]);
        setOrientation(typedArrayI.getInt(m.Q9, 0));
        this.labelStyle = typedArrayI.getResourceId(m.Y9, l.W);
        this.valueFrom = typedArrayI.getFloat(m.S9, 0.0f);
        this.valueTo = typedArrayI.getFloat(m.T9, 1.0f);
        setValues(Float.valueOf(this.valueFrom));
        setCentered(typedArrayI.getBoolean(m.U9, false));
        this.stepSize = typedArrayI.getFloat(m.R9, 0.0f);
        this.minTouchTargetSize = (int) Math.ceil(typedArrayI.getDimension(m.Z9, u5.b.e(context)));
        int i11 = m.pa;
        boolean zHasValue = typedArrayI.hasValue(i11);
        int i12 = zHasValue ? i11 : m.ra;
        if (!zHasValue) {
            i11 = m.qa;
        }
        ColorStateList colorStateListA = u5.c.a(context, typedArrayI, i12);
        if (colorStateListA == null) {
            colorStateListA = k.a.a(context, k5.d.f14424j);
        }
        setTrackInactiveTintList(colorStateListA);
        ColorStateList colorStateListA2 = u5.c.a(context, typedArrayI, i11);
        if (colorStateListA2 == null) {
            colorStateListA2 = k.a.a(context, k5.d.f14421g);
        }
        setTrackActiveTintList(colorStateListA2);
        this.defaultThumbDrawable.k0(u5.c.a(context, typedArrayI, m.f14651aa));
        int i13 = m.f14699ea;
        if (typedArrayI.hasValue(i13)) {
            setThumbStrokeColor(u5.c.a(context, typedArrayI, i13));
        }
        setThumbStrokeWidth(typedArrayI.getDimension(m.f14711fa, 0.0f));
        ColorStateList colorStateListA3 = u5.c.a(context, typedArrayI, m.V9);
        if (colorStateListA3 == null) {
            colorStateListA3 = k.a.a(context, k5.d.f14422h);
        }
        setHaloTintList(colorStateListA3);
        int i14 = m.na;
        this.tickVisibilityMode = typedArrayI.hasValue(i14) ? typedArrayI.getInt(i14, -1) : p(typedArrayI.getBoolean(m.oa, true));
        int i15 = m.ia;
        boolean zHasValue2 = typedArrayI.hasValue(i15);
        int i16 = zHasValue2 ? i15 : m.ka;
        if (!zHasValue2) {
            i15 = m.ja;
        }
        ColorStateList colorStateListA4 = u5.c.a(context, typedArrayI, i16);
        if (colorStateListA4 == null) {
            colorStateListA4 = k.a.a(context, k5.d.f14423i);
        }
        setTickInactiveTintList(colorStateListA4);
        ColorStateList colorStateListA5 = u5.c.a(context, typedArrayI, i15);
        if (colorStateListA5 == null) {
            colorStateListA5 = k.a.a(context, k5.d.f14420f);
        }
        setTickActiveTintList(colorStateListA5);
        setThumbTrackGapSize(typedArrayI.getDimensionPixelSize(m.ga, 0));
        setTrackStopIndicatorSize(typedArrayI.getDimensionPixelSize(m.Ca, 0));
        setTrackCornerSize(typedArrayI.getDimensionPixelSize(m.sa, -1));
        setTrackInsideCornerSize(typedArrayI.getDimensionPixelSize(m.Ba, 0));
        setTrackIconActiveStart(u5.c.e(context, typedArrayI, m.wa));
        setTrackIconActiveEnd(u5.c.e(context, typedArrayI, m.va));
        setTrackIconActiveColor(u5.c.a(context, typedArrayI, m.ua));
        setTrackIconInactiveStart(u5.c.e(context, typedArrayI, m.za));
        setTrackIconInactiveEnd(u5.c.e(context, typedArrayI, m.ya));
        setTrackIconInactiveColor(u5.c.a(context, typedArrayI, m.xa));
        setTrackIconSize(typedArrayI.getDimensionPixelSize(m.Aa, 0));
        int dimensionPixelSize = typedArrayI.getDimensionPixelSize(m.f14687da, 0) * 2;
        int dimensionPixelSize2 = typedArrayI.getDimensionPixelSize(m.ha, dimensionPixelSize);
        int dimensionPixelSize3 = typedArrayI.getDimensionPixelSize(m.f14675ca, dimensionPixelSize);
        setThumbWidth(dimensionPixelSize2);
        setThumbHeight(dimensionPixelSize3);
        setHaloRadius(typedArrayI.getDimensionPixelSize(m.W9, 0));
        setThumbElevation(typedArrayI.getDimension(m.f14663ba, 0.0f));
        setTrackHeight(typedArrayI.getDimensionPixelSize(m.ta, 0));
        setTickActiveRadius(typedArrayI.getDimensionPixelSize(m.la, this.trackStopIndicatorSize / 2));
        setTickInactiveRadius(typedArrayI.getDimensionPixelSize(m.ma, this.trackStopIndicatorSize / 2));
        setLabelBehavior(typedArrayI.getInt(m.X9, 0));
        if (!typedArrayI.getBoolean(m.P9, true)) {
            setEnabled(false);
        }
        typedArrayI.recycle();
    }

    private void v() {
        Iterator<com.google.android.material.slider.a> it = this.changeListeners.iterator();
        while (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            Iterator<Float> it2 = this.values.iterator();
            if (it2.hasNext()) {
                it2.next().floatValue();
                throw null;
            }
        }
    }

    private void v0(int i10) {
        com.google.android.material.slider.BaseSlider.b bVar = this.accessibilityEventSender;
        if (bVar == null) {
            this.accessibilityEventSender = new b(this, null);
        } else {
            removeCallbacks(bVar);
        }
        this.accessibilityEventSender.a(i10);
        postDelayed(this.accessibilityEventSender, 200L);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d6  */
    private void w(Canvas canvas, int i10, int i11) {
        int i12;
        float f10;
        float f11;
        BaseSlider baseSlider = this;
        float[] fArrJ = baseSlider.J();
        int i13 = baseSlider.trackSidePadding;
        float f12 = i10;
        float fX0 = i13 + (fArrJ[1] * f12);
        float fX1 = i13 + (fArrJ[0] * f12);
        if (fX1 >= fX0) {
            baseSlider.activeTrackRect.setEmpty();
            return;
        }
        FullCornerDirection fullCornerDirection = FullCornerDirection.NONE;
        if (baseSlider.values.size() == 1 && !baseSlider.isCentered()) {
            fullCornerDirection = (baseSlider.isRtl() || baseSlider.isVertical()) ? FullCornerDirection.RIGHT : FullCornerDirection.LEFT;
        }
        FullCornerDirection fullCornerDirection2 = fullCornerDirection;
        int i14 = 0;
        while (i14 < baseSlider.values.size()) {
            if (baseSlider.values.size() > 1) {
                if (i14 > 0) {
                    fX1 = baseSlider.X0(baseSlider.values.get(i14 - 1).floatValue());
                }
                fX0 = baseSlider.X0(baseSlider.values.get(i14).floatValue());
                if (baseSlider.isRtl() || baseSlider.isVertical()) {
                    fX0 = fX1;
                    fX1 = fX0;
                }
            }
            int trackCornerSize = baseSlider.getTrackCornerSize();
            int iOrdinal = fullCornerDirection2.ordinal();
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    fX1 += baseSlider.thumbTrackGapSize;
                    fX0 += trackCornerSize;
                } else if (iOrdinal == 3) {
                    if (!baseSlider.isCentered()) {
                        i12 = baseSlider.thumbTrackGapSize;
                        fX1 += i12;
                    } else if (fArrJ[1] == 0.5f) {
                        fX1 += baseSlider.thumbTrackGapSize;
                    } else if (fArrJ[0] == 0.5f) {
                        i12 = baseSlider.thumbTrackGapSize;
                    }
                }
                f10 = fX1;
                f11 = fX0;
                if (f10 >= f11) {
                    baseSlider.activeTrackRect.setEmpty();
                } else {
                    RectF rectF = baseSlider.activeTrackRect;
                    float f13 = i11;
                    int i15 = baseSlider.trackThickness;
                    rectF.set(f10, f13 - (i15 / 2.0f), f11, f13 + (i15 / 2.0f));
                    baseSlider.L0(canvas, baseSlider.activeTrackPaint, baseSlider.activeTrackRect, trackCornerSize, fullCornerDirection2);
                }
                i14++;
                baseSlider = this;
                fX1 = f10;
                fX0 = f11;
            } else {
                fX1 -= trackCornerSize;
                i12 = baseSlider.thumbTrackGapSize;
            }
            fX0 -= i12;
            f10 = fX1;
            f11 = fX0;
            if (f10 >= f11) {
                baseSlider.activeTrackRect.setEmpty();
            } else {
                RectF rectF2 = baseSlider.activeTrackRect;
                float f14 = i11;
                int i16 = baseSlider.trackThickness;
                rectF2.set(f10, f14 - (i16 / 2.0f), f11, f14 + (i16 / 2.0f));
                baseSlider.L0(canvas, baseSlider.activeTrackPaint, baseSlider.activeTrackRect, trackCornerSize, fullCornerDirection2);
            }
            i14++;
            baseSlider = this;
            fX1 = f10;
            fX0 = f11;
        }
    }

    private void w0(a6.a aVar, float f10) {
        aVar.R0(I(f10));
        t0(aVar, f10);
        ViewOverlay viewOverlayN = N();
        if (viewOverlayN == null) {
            return;
        }
        viewOverlayN.add(aVar);
    }

    private void x(float f10, float f11, float f12, float f13, Canvas canvas, RectF rectF, FullCornerDirection fullCornerDirection) {
        if (f11 - f10 > getTrackCornerSize() - this.thumbTrackGapSize) {
            rectF.set(f10, f12, f11, f13);
        } else {
            rectF.setEmpty();
        }
        L0(canvas, this.inactiveTrackPaint, rectF, getTrackCornerSize(), fullCornerDirection);
    }

    private void x0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("At least one value must be set");
        }
        Collections.sort(arrayList);
        if (this.values.size() == arrayList.size() && this.values.equals(arrayList)) {
            return;
        }
        this.values = arrayList;
        this.dirtyConfig = true;
        this.focusedThumbIdx = 0;
        E0();
        r();
        v();
        postInvalidate();
    }

    private void y(Canvas canvas, int i10, int i11) {
        float[] fArrJ = J();
        float f10 = i11;
        int i12 = this.trackThickness;
        float f11 = f10 - (i12 / 2.0f);
        float f12 = f10 + (i12 / 2.0f);
        float f13 = i10;
        x(this.trackSidePadding - getTrackCornerSize(), (this.trackSidePadding + (fArrJ[0] * f13)) - this.thumbTrackGapSize, f11, f12, canvas, this.inactiveTrackLeftRect, FullCornerDirection.LEFT);
        int i13 = this.trackSidePadding;
        x(i13 + (fArrJ[1] * f13) + this.thumbTrackGapSize, i13 + i10 + getTrackCornerSize(), f11, f12, canvas, this.inactiveTrackRightRect, FullCornerDirection.RIGHT);
    }

    private boolean y0() {
        return this.labelBehavior == 3;
    }

    private void z(Canvas canvas, float f10, float f11) {
        ArrayList<Float> arrayList = this.values;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Float f12 = arrayList.get(i10);
            i10++;
            float fX0 = X0(f12.floatValue());
            float f13 = this.thumbTrackGapSize + (this.thumbWidth / 2.0f);
            if (f10 >= fX0 - f13 && f10 <= fX0 + f13) {
                return;
            }
        }
        if (isVertical()) {
            canvas.drawPoint(f11, f10, this.stopIndicatorPaint);
        } else {
            canvas.drawPoint(f10, f11, this.stopIndicatorPaint);
        }
    }

    private boolean z0() {
        return this.forceDrawCompatHalo || !(getBackground() instanceof RippleDrawable);
    }

    public void addOnChangeListener(com.google.android.material.slider.a aVar) {
        this.changeListeners.add(aVar);
    }

    public void addOnSliderTouchListener(com.google.android.material.slider.b bVar) {
        this.touchListeners.add(bVar);
    }

    public void clearOnChangeListeners() {
        this.changeListeners.clear();
    }

    public void clearOnSliderTouchListeners() {
        this.touchListeners.clear();
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.accessibilityHelper.v(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        this.inactiveTrackPaint.setColor(M(this.trackColorInactive));
        this.activeTrackPaint.setColor(M(this.trackColorActive));
        this.inactiveTicksPaint.setColor(M(this.tickColorInactive));
        this.activeTicksPaint.setColor(M(this.tickColorActive));
        this.stopIndicatorPaint.setColor(M(this.tickColorInactive));
        for (a6.a aVar : this.labels) {
            if (aVar.isStateful()) {
                aVar.setState(getDrawableState());
            }
        }
        if (this.defaultThumbDrawable.isStateful()) {
            this.defaultThumbDrawable.setState(getDrawableState());
        }
        this.haloPaint.setColor(M(this.haloColor));
        this.haloPaint.setAlpha(63);
    }

    void forceDrawCompatHalo(boolean z10) {
        this.forceDrawCompatHalo = z10;
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    final int getAccessibilityFocusedVirtualViewId() {
        return this.accessibilityHelper.x();
    }

    public int getActiveThumbIndex() {
        return this.activeThumbIdx;
    }

    public int getFocusedThumbIndex() {
        return this.focusedThumbIdx;
    }

    public int getHaloRadius() {
        return this.haloRadius;
    }

    public ColorStateList getHaloTintList() {
        return this.haloColor;
    }

    public int getLabelBehavior() {
        return this.labelBehavior;
    }

    protected float getMinSeparation() {
        return 0.0f;
    }

    public float getStepSize() {
        return this.stepSize;
    }

    public float getThumbElevation() {
        return this.defaultThumbDrawable.E();
    }

    public int getThumbHeight() {
        return this.thumbHeight;
    }

    public int getThumbRadius() {
        return this.thumbWidth / 2;
    }

    public ColorStateList getThumbStrokeColor() {
        return this.defaultThumbDrawable.N();
    }

    public float getThumbStrokeWidth() {
        return this.defaultThumbDrawable.P();
    }

    public ColorStateList getThumbTintList() {
        return this.defaultThumbDrawable.F();
    }

    public int getThumbTrackGapSize() {
        return this.thumbTrackGapSize;
    }

    public int getThumbWidth() {
        return this.thumbWidth;
    }

    public int getTickActiveRadius() {
        return this.tickActiveRadius;
    }

    public ColorStateList getTickActiveTintList() {
        return this.tickColorActive;
    }

    public int getTickInactiveRadius() {
        return this.tickInactiveRadius;
    }

    public ColorStateList getTickInactiveTintList() {
        return this.tickColorInactive;
    }

    public ColorStateList getTickTintList() {
        if (this.tickColorInactive.equals(this.tickColorActive)) {
            return this.tickColorActive;
        }
        throw new IllegalStateException("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
    }

    public int getTickVisibilityMode() {
        return this.tickVisibilityMode;
    }

    public ColorStateList getTrackActiveTintList() {
        return this.trackColorActive;
    }

    public int getTrackCornerSize() {
        int i10 = this.trackCornerSize;
        return i10 == -1 ? this.trackThickness / 2 : i10;
    }

    public int getTrackHeight() {
        return this.trackThickness;
    }

    public ColorStateList getTrackIconActiveColor() {
        return this.trackIconActiveColor;
    }

    public Drawable getTrackIconActiveEnd() {
        return this.trackIconActiveEnd;
    }

    public Drawable getTrackIconActiveStart() {
        return this.trackIconActiveStart;
    }

    public ColorStateList getTrackIconInactiveColor() {
        return this.trackIconInactiveColor;
    }

    public Drawable getTrackIconInactiveEnd() {
        return this.trackIconInactiveEnd;
    }

    public Drawable getTrackIconInactiveStart() {
        return this.trackIconInactiveStart;
    }

    public int getTrackIconSize() {
        return this.trackIconSize;
    }

    public ColorStateList getTrackInactiveTintList() {
        return this.trackColorInactive;
    }

    public int getTrackInsideCornerSize() {
        return this.trackInsideCornerSize;
    }

    public int getTrackSidePadding() {
        return this.trackSidePadding;
    }

    public int getTrackStopIndicatorSize() {
        return this.trackStopIndicatorSize;
    }

    public ColorStateList getTrackTintList() {
        if (this.trackColorInactive.equals(this.trackColorActive)) {
            return this.trackColorActive;
        }
        throw new IllegalStateException("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
    }

    public int getTrackWidth() {
        return this.trackWidth;
    }

    public float getValueFrom() {
        return this.valueFrom;
    }

    public float getValueTo() {
        return this.valueTo;
    }

    List<Float> getValues() {
        return new ArrayList(this.values);
    }

    public boolean hasLabelFormatter() {
        return false;
    }

    public boolean isCentered() {
        return this.centered;
    }

    final boolean isRtl() {
        return getLayoutDirection() == 1;
    }

    public boolean isTickVisible() {
        int i10 = this.tickVisibilityMode;
        if (i10 == 0) {
            return true;
        }
        if (i10 == 1) {
            return P() <= Q();
        }
        if (i10 == 2) {
            return false;
        }
        throw new IllegalStateException("Unexpected tickVisibilityMode: " + this.tickVisibilityMode);
    }

    public boolean isVertical() {
        return this.widgetOrientation == 1;
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.thisAndAncestorsVisible = isShown();
        getViewTreeObserver().addOnScrollChangedListener(this.onScrollChangedListener);
        getViewTreeObserver().addOnGlobalLayoutListener(this.onGlobalLayoutListener);
        Iterator<a6.a> it = this.labels.iterator();
        while (it.hasNext()) {
            f(it.next());
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        com.google.android.material.slider.BaseSlider.b bVar = this.accessibilityEventSender;
        if (bVar != null) {
            removeCallbacks(bVar);
        }
        this.labelsAreAnimatedIn = false;
        Iterator<a6.a> it = this.labels.iterator();
        while (it.hasNext()) {
            s(it.next());
        }
        getViewTreeObserver().removeOnScrollChangedListener(this.onScrollChangedListener);
        getViewTreeObserver().removeOnGlobalLayoutListener(this.onGlobalLayoutListener);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.dirtyConfig) {
            S0();
            J0();
        }
        super.onDraw(canvas);
        int iN = n();
        y(canvas, this.trackWidth, iN);
        w(canvas, this.trackWidth, iN);
        if (isRtl() || isVertical()) {
            E(canvas, this.activeTrackRect, this.inactiveTrackLeftRect);
        } else {
            E(canvas, this.activeTrackRect, this.inactiveTrackRightRect);
        }
        k0(canvas);
        j0(canvas, iN);
        if ((this.thumbIsPressed || isFocused()) && isEnabled()) {
            i0(canvas, this.trackWidth, iN);
        }
        G0();
        B(canvas, this.trackWidth, iN);
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (z10) {
            H(i10);
            this.accessibilityHelper.V(this.focusedThumbIdx);
        } else {
            this.activeThumbIdx = -1;
            this.accessibilityHelper.o(this.focusedThumbIdx);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setVisibleToUser(false);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (!isEnabled()) {
            return super.onKeyDown(i10, keyEvent);
        }
        if (this.values.size() == 1) {
            this.activeThumbIdx = 0;
        }
        if (this.activeThumbIdx == -1) {
            Boolean boolQ0 = q0(i10, keyEvent);
            return boolQ0 != null ? boolQ0.booleanValue() : super.onKeyDown(i10, keyEvent);
        }
        this.isLongPress |= keyEvent.isLongPress();
        Float fI = i(i10);
        if (fI != null) {
            if (A0(this.values.get(this.activeThumbIdx).floatValue() + fI.floatValue())) {
                E0();
                postInvalidate();
            }
            return true;
        }
        if (i10 != 23) {
            if (i10 == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return n0(1);
                }
                if (keyEvent.isShiftPressed()) {
                    return n0(-1);
                }
                return false;
            }
            if (i10 != 66) {
                return super.onKeyDown(i10, keyEvent);
            }
        }
        this.activeThumbIdx = -1;
        postInvalidate();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        this.isLongPress = false;
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.widgetThickness + ((this.labelBehavior == 1 || y0()) ? this.labels.get(0).getIntrinsicHeight() : 0), 1073741824);
        if (isVertical()) {
            super.onMeasure(iMakeMeasureSpec, i11);
        } else {
            super.onMeasure(i10, iMakeMeasureSpec);
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        SliderState sliderState = (SliderState) parcelable;
        super.onRestoreInstanceState(sliderState.getSuperState());
        this.valueFrom = sliderState.f10376a;
        this.valueTo = sliderState.f10377c;
        x0(sliderState.f10378e);
        this.stepSize = sliderState.f10379h;
        if (sliderState.f10380i) {
            requestFocus();
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SliderState sliderState = new SliderState(super.onSaveInstanceState());
        sliderState.f10376a = this.valueFrom;
        sliderState.f10377c = this.valueTo;
        sliderState.f10378e = new ArrayList(this.values);
        sliderState.f10379h = this.stepSize;
        sliderState.f10380i = hasFocus();
        return sliderState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        if (isVertical()) {
            i10 = i11;
        }
        Q0(i10);
        E0();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f7  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        int i10;
        if (!isEnabled()) {
            return false;
        }
        float y10 = isVertical() ? motionEvent.getY() : motionEvent.getX();
        float x10 = isVertical() ? motionEvent.getX() : motionEvent.getY();
        float f10 = (y10 - this.trackSidePadding) / this.trackWidth;
        this.touchPosition = f10;
        float fMax = Math.max(0.0f, f10);
        this.touchPosition = fMax;
        this.touchPosition = Math.min(1.0f, fMax);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.touchDownAxis1 = y10;
            this.touchDownAxis2 = x10;
            if ((isVertical() || !e0(motionEvent)) && (!isVertical() || !d0(motionEvent))) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (pickActiveThumb()) {
                    requestFocus();
                    this.thumbIsPressed = true;
                    I0();
                    r0();
                    D0();
                    E0();
                    invalidate();
                }
            }
        } else if (actionMasked == 1) {
            this.thumbIsPressed = false;
            motionEvent2 = this.lastEvent;
            if (motionEvent2 != null && motionEvent2.getActionMasked() == 0 && Math.abs(this.lastEvent.getX() - motionEvent.getX()) <= this.scaledTouchSlop && Math.abs(this.lastEvent.getY() - motionEvent.getY()) <= this.scaledTouchSlop && pickActiveThumb()) {
                r0();
            }
            if (this.activeThumbIdx != -1) {
                D0();
                E0();
                if (T() && (i10 = this.defaultThumbWidth) != -1 && this.defaultThumbTrackGapSize != -1) {
                    setThumbWidth(i10);
                    setThumbTrackGapSize(this.defaultThumbTrackGapSize);
                }
                this.activeThumbIdx = -1;
                s0();
            }
            invalidate();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                this.thumbIsPressed = false;
                motionEvent2 = this.lastEvent;
                if (motionEvent2 != null) {
                    r0();
                }
                if (this.activeThumbIdx != -1) {
                    D0();
                    E0();
                    if (T()) {
                        setThumbWidth(i10);
                        setThumbTrackGapSize(this.defaultThumbTrackGapSize);
                    }
                    this.activeThumbIdx = -1;
                    s0();
                }
                invalidate();
            }
        } else if (this.thumbIsPressed) {
            D0();
            E0();
            invalidate();
        } else {
            if (!isVertical() && e0(motionEvent) && Math.abs(y10 - this.touchDownAxis1) < this.scaledTouchSlop) {
                return false;
            }
            if (isVertical() && d0(motionEvent) && Math.abs(x10 - this.touchDownAxis2) < this.scaledTouchSlop * TOUCH_SLOP_RATIO) {
                return false;
            }
            getParent().requestDisallowInterceptTouchEvent(true);
            if (pickActiveThumb()) {
                this.thumbIsPressed = true;
                I0();
                r0();
                D0();
                E0();
                invalidate();
            }
        }
        setPressed(this.thumbIsPressed);
        this.lastEvent = MotionEvent.obtain(motionEvent);
        return true;
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z10) {
        super.onVisibilityAggregated(z10);
        this.thisAndAncestorsVisible = z10;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i10) {
        ViewOverlay viewOverlayN;
        super.onVisibilityChanged(view, i10);
        if (i10 == 0 || (viewOverlayN = N()) == null) {
            return;
        }
        Iterator<a6.a> it = this.labels.iterator();
        while (it.hasNext()) {
            viewOverlayN.remove(it.next());
        }
    }

    protected boolean pickActiveThumb() {
        if (this.activeThumbIdx != -1) {
            return true;
        }
        float fS = S();
        float fX0 = X0(fS);
        this.activeThumbIdx = 0;
        float fAbs = Math.abs(this.values.get(0).floatValue() - fS);
        for (int i10 = 1; i10 < this.values.size(); i10++) {
            float fAbs2 = Math.abs(this.values.get(i10).floatValue() - fS);
            float fX1 = X0(this.values.get(i10).floatValue());
            if (Float.compare(fAbs2, fAbs) > 0) {
                break;
            }
            boolean z10 = isRtl() || isVertical() ? fX1 - fX0 > 0.0f : fX1 - fX0 < 0.0f;
            if (Float.compare(fAbs2, fAbs) < 0) {
                this.activeThumbIdx = i10;
            } else {
                if (Float.compare(fAbs2, fAbs) != 0) {
                    continue;
                } else {
                    if (Math.abs(fX1 - fX0) < this.scaledTouchSlop) {
                        this.activeThumbIdx = -1;
                        return false;
                    }
                    if (z10) {
                        this.activeThumbIdx = i10;
                    }
                }
            }
            fAbs = fAbs2;
        }
        return this.activeThumbIdx != -1;
    }

    public void removeOnChangeListener(com.google.android.material.slider.a aVar) {
        this.changeListeners.remove(aVar);
    }

    public void removeOnSliderTouchListener(com.google.android.material.slider.b bVar) {
        this.touchListeners.remove(bVar);
    }

    public void scheduleTooltipTimeout() {
        removeCallbacks(this.resetActiveThumbIndex);
        postDelayed(this.resetActiveThumbIndex, this.tooltipTimeoutMillis);
    }

    protected void setActiveThumbIndex(int i10) {
        this.activeThumbIdx = i10;
    }

    public void setCentered(boolean z10) {
        if (this.centered == z10) {
            return;
        }
        this.centered = z10;
        if (z10) {
            setValues(Float.valueOf((this.valueFrom + this.valueTo) / 2.0f));
        } else {
            setValues(Float.valueOf(this.valueFrom));
        }
        R0(true);
    }

    void setCustomThumbDrawable(int i10) {
        setCustomThumbDrawable(getResources().getDrawable(i10));
    }

    void setCustomThumbDrawablesForValues(int... iArr) {
        Drawable[] drawableArr = new Drawable[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            drawableArr[i10] = getResources().getDrawable(iArr[i10]);
        }
        setCustomThumbDrawablesForValues(drawableArr);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        setLayerType(z10 ? 0 : 2, null);
    }

    public void setFocusedThumbIndex(int i10) {
        if (i10 < 0 || i10 >= this.values.size()) {
            throw new IllegalArgumentException("index out of range");
        }
        this.focusedThumbIdx = i10;
        this.accessibilityHelper.V(i10);
        postInvalidate();
    }

    public void setHaloRadius(int i10) {
        if (i10 == this.haloRadius) {
            return;
        }
        this.haloRadius = i10;
        Drawable background = getBackground();
        if (z0() || !(background instanceof RippleDrawable)) {
            postInvalidate();
        } else {
            com.google.android.material.drawable.d.m((RippleDrawable) background, this.haloRadius);
        }
    }

    public void setHaloRadiusResource(int i10) {
        setHaloRadius(getResources().getDimensionPixelSize(i10));
    }

    public void setHaloTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.haloColor)) {
            return;
        }
        this.haloColor = colorStateList;
        Drawable background = getBackground();
        if (!z0() && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setColor(colorStateList);
            return;
        }
        this.haloPaint.setColor(M(colorStateList));
        this.haloPaint.setAlpha(63);
        invalidate();
    }

    public void setLabelBehavior(int i10) {
        if (this.labelBehavior != i10) {
            this.labelBehavior = i10;
            R0(true);
        }
    }

    public void setOrientation(int i10) {
        if (this.widgetOrientation == i10) {
            return;
        }
        this.widgetOrientation = i10;
        R0(true);
    }

    protected void setSeparationUnit(int i10) {
        this.separationUnit = i10;
        this.dirtyConfig = true;
        postInvalidate();
    }

    public void setStepSize(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException(String.format(EXCEPTION_ILLEGAL_STEP_SIZE, Float.valueOf(f10), Float.valueOf(this.valueFrom), Float.valueOf(this.valueTo)));
        }
        if (this.stepSize != f10) {
            this.stepSize = f10;
            this.dirtyConfig = true;
            postInvalidate();
        }
    }

    public void setThumbElevation(float f10) {
        this.defaultThumbDrawable.j0(f10);
    }

    public void setThumbElevationResource(int i10) {
        setThumbElevation(getResources().getDimension(i10));
    }

    public void setThumbHeight(int i10) {
        if (i10 == this.thumbHeight) {
            return;
        }
        this.thumbHeight = i10;
        this.defaultThumbDrawable.setBounds(0, 0, this.thumbWidth, i10);
        Drawable drawable = this.customThumbDrawable;
        if (drawable != null) {
            e(drawable);
        }
        Iterator<Drawable> it = this.customThumbDrawablesForValues.iterator();
        while (it.hasNext()) {
            e(it.next());
        }
        R0(false);
    }

    public void setThumbHeightResource(int i10) {
        setThumbHeight(getResources().getDimensionPixelSize(i10));
    }

    public void setThumbRadius(int i10) {
        int i11 = i10 * 2;
        setThumbWidth(i11);
        setThumbHeight(i11);
    }

    public void setThumbRadiusResource(int i10) {
        setThumbRadius(getResources().getDimensionPixelSize(i10));
    }

    public void setThumbStrokeColor(ColorStateList colorStateList) {
        this.defaultThumbDrawable.w0(colorStateList);
        postInvalidate();
    }

    public void setThumbStrokeColorResource(int i10) {
        if (i10 != 0) {
            setThumbStrokeColor(k.a.a(getContext(), i10));
        }
    }

    public void setThumbStrokeWidth(float f10) {
        this.defaultThumbDrawable.x0(f10);
        postInvalidate();
    }

    public void setThumbStrokeWidthResource(int i10) {
        if (i10 != 0) {
            setThumbStrokeWidth(getResources().getDimension(i10));
        }
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.defaultThumbDrawable.F())) {
            return;
        }
        this.defaultThumbDrawable.k0(colorStateList);
        invalidate();
    }

    public void setThumbTrackGapSize(int i10) {
        if (this.thumbTrackGapSize == i10) {
            return;
        }
        this.thumbTrackGapSize = i10;
        invalidate();
    }

    public void setThumbWidth(int i10) {
        if (i10 == this.thumbWidth) {
            return;
        }
        this.thumbWidth = i10;
        this.defaultThumbDrawable.setShapeAppearanceModel(o.a().q(0, this.thumbWidth / 2.0f).m());
        this.defaultThumbDrawable.setBounds(0, 0, this.thumbWidth, this.thumbHeight);
        Drawable drawable = this.customThumbDrawable;
        if (drawable != null) {
            e(drawable);
        }
        Iterator<Drawable> it = this.customThumbDrawablesForValues.iterator();
        while (it.hasNext()) {
            e(it.next());
        }
        R0(false);
    }

    public void setThumbWidthResource(int i10) {
        setThumbWidth(getResources().getDimensionPixelSize(i10));
    }

    public void setTickActiveRadius(int i10) {
        if (this.tickActiveRadius != i10) {
            this.tickActiveRadius = i10;
            this.activeTicksPaint.setStrokeWidth(i10 * 2);
            R0(false);
        }
    }

    public void setTickActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.tickColorActive)) {
            return;
        }
        this.tickColorActive = colorStateList;
        this.activeTicksPaint.setColor(M(colorStateList));
        invalidate();
    }

    public void setTickInactiveRadius(int i10) {
        if (this.tickInactiveRadius != i10) {
            this.tickInactiveRadius = i10;
            this.inactiveTicksPaint.setStrokeWidth(i10 * 2);
            R0(false);
        }
    }

    public void setTickInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.tickColorInactive)) {
            return;
        }
        this.tickColorInactive = colorStateList;
        this.inactiveTicksPaint.setColor(M(colorStateList));
        invalidate();
    }

    public void setTickTintList(ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTickVisibilityMode(int i10) {
        if (this.tickVisibilityMode != i10) {
            this.tickVisibilityMode = i10;
            postInvalidate();
        }
    }

    public void setTickVisible(boolean z10) {
        setTickVisibilityMode(p(z10));
    }

    public void setTrackActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.trackColorActive)) {
            return;
        }
        this.trackColorActive = colorStateList;
        this.activeTrackPaint.setColor(M(colorStateList));
        invalidate();
    }

    public void setTrackCornerSize(int i10) {
        if (this.trackCornerSize == i10) {
            return;
        }
        this.trackCornerSize = i10;
        invalidate();
    }

    public void setTrackHeight(int i10) {
        if (this.trackThickness != i10) {
            this.trackThickness = i10;
            W();
            R0(false);
        }
    }

    public void setTrackIconActiveColor(ColorStateList colorStateList) {
        if (colorStateList == this.trackIconActiveColor) {
            return;
        }
        this.trackIconActiveColor = colorStateList;
        N0();
        M0();
        invalidate();
    }

    public void setTrackIconActiveEnd(Drawable drawable) {
        if (drawable == this.trackIconActiveEnd) {
            return;
        }
        this.trackIconActiveEnd = drawable;
        this.trackIconActiveEndMutated = false;
        M0();
        invalidate();
    }

    public void setTrackIconActiveStart(Drawable drawable) {
        if (drawable == this.trackIconActiveStart) {
            return;
        }
        this.trackIconActiveStart = drawable;
        this.trackIconActiveStartMutated = false;
        N0();
        invalidate();
    }

    public void setTrackIconInactiveColor(ColorStateList colorStateList) {
        if (colorStateList == this.trackIconInactiveColor) {
            return;
        }
        this.trackIconInactiveColor = colorStateList;
        P0();
        O0();
        invalidate();
    }

    public void setTrackIconInactiveEnd(Drawable drawable) {
        if (drawable == this.trackIconInactiveEnd) {
            return;
        }
        this.trackIconInactiveEnd = drawable;
        this.trackIconInactiveEndMutated = false;
        O0();
        invalidate();
    }

    public void setTrackIconInactiveStart(Drawable drawable) {
        if (drawable == this.trackIconInactiveStart) {
            return;
        }
        this.trackIconInactiveStart = drawable;
        this.trackIconInactiveStartMutated = false;
        P0();
        invalidate();
    }

    public void setTrackIconSize(int i10) {
        if (this.trackIconSize == i10) {
            return;
        }
        this.trackIconSize = i10;
        invalidate();
    }

    public void setTrackInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.trackColorInactive)) {
            return;
        }
        this.trackColorInactive = colorStateList;
        this.inactiveTrackPaint.setColor(M(colorStateList));
        invalidate();
    }

    public void setTrackInsideCornerSize(int i10) {
        if (this.trackInsideCornerSize == i10) {
            return;
        }
        this.trackInsideCornerSize = i10;
        invalidate();
    }

    public void setTrackStopIndicatorSize(int i10) {
        if (this.trackStopIndicatorSize == i10) {
            return;
        }
        this.trackStopIndicatorSize = i10;
        this.stopIndicatorPaint.setStrokeWidth(i10);
        invalidate();
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValueFrom(float f10) {
        this.valueFrom = f10;
        this.dirtyConfig = true;
        postInvalidate();
    }

    public void setValueTo(float f10) {
        this.valueTo = f10;
        this.dirtyConfig = true;
        postInvalidate();
    }

    void setValues(Float... fArr) {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, fArr);
        x0(arrayList);
    }

    void updateBoundsForVirtualViewId(int i10, Rect rect) {
        int iP0 = this.trackSidePadding + ((int) (p0(getValues().get(i10).floatValue()) * this.trackWidth));
        int iN = n();
        int iMax = Math.max(this.thumbWidth / 2, this.minTouchTargetSize / 2);
        int iMax2 = Math.max(this.thumbHeight / 2, this.minTouchTargetSize / 2);
        RectF rectF = new RectF(iP0 - iMax, iN - iMax2, iP0 + iMax, iN + iMax2);
        if (isVertical()) {
            this.rotationMatrix.mapRect(rectF);
        }
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10382a;

        private b() {
            this.f10382a = -1;
        }

        void a(int i10) {
            this.f10382a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseSlider.this.accessibilityHelper.W(this.f10382a, 4);
        }

        /* synthetic */ b(BaseSlider baseSlider, a aVar) {
            this();
        }
    }

    void setCustomThumbDrawable(Drawable drawable) {
        this.customThumbDrawable = V(drawable);
        this.customThumbDrawablesForValues.clear();
        postInvalidate();
    }

    void setValues(List<Float> list) {
        x0(new ArrayList(list));
    }

    void setCustomThumbDrawablesForValues(Drawable... drawableArr) {
        this.customThumbDrawable = null;
        this.customThumbDrawablesForValues = new ArrayList();
        for (Drawable drawable : drawableArr) {
            this.customThumbDrawablesForValues.add(V(drawable));
        }
        postInvalidate();
    }

    public void setTrackIconActiveEnd(int i10) {
        setTrackIconActiveEnd(i10 != 0 ? k.a.b(getContext(), i10) : null);
    }

    public void setTrackIconActiveStart(int i10) {
        setTrackIconActiveStart(i10 != 0 ? k.a.b(getContext(), i10) : null);
    }

    public void setTrackIconInactiveEnd(int i10) {
        setTrackIconInactiveEnd(i10 != 0 ? k.a.b(getContext(), i10) : null);
    }

    public void setTrackIconInactiveStart(int i10) {
        setTrackIconInactiveStart(i10 != 0 ? k.a.b(getContext(), i10) : null);
    }

    public void setLabelFormatter(h hVar) {
    }
}
