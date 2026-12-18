package androidx.constraintlayout.motion.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import q0.f0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class MotionLayout extends ConstraintLayout implements f0 {
    private static final boolean DEBUG = false;
    public static final int DEBUG_SHOW_NONE = 0;
    public static final int DEBUG_SHOW_PATH = 2;
    public static final int DEBUG_SHOW_PROGRESS = 1;
    private static final float EPSILON = 1.0E-5f;
    public static boolean IS_IN_EDIT_MODE = false;
    static final int MAX_KEY_FRAMES = 50;
    static final String TAG = "MotionLayout";
    public static final int TOUCH_UP_COMPLETE = 0;
    public static final int TOUCH_UP_COMPLETE_TO_END = 2;
    public static final int TOUCH_UP_COMPLETE_TO_START = 1;
    public static final int TOUCH_UP_DECELERATE = 4;
    public static final int TOUCH_UP_DECELERATE_AND_COMPLETE = 5;
    public static final int TOUCH_UP_NEVER_TO_END = 7;
    public static final int TOUCH_UP_NEVER_TO_START = 6;
    public static final int TOUCH_UP_STOP = 3;
    public static final int VELOCITY_LAYOUT = 1;
    public static final int VELOCITY_POST_LAYOUT = 0;
    public static final int VELOCITY_STATIC_LAYOUT = 3;
    public static final int VELOCITY_STATIC_POST_LAYOUT = 2;
    private long mAnimationStartTime;
    private int mBeginState;
    private RectF mBoundsCheck;
    int mCurrentState;
    int mDebugPath;
    private e mDecelerateLogic;
    private ArrayList<MotionHelper> mDecoratorsHelpers;
    private boolean mDelayedApply;
    private androidx.constraintlayout.motion.widget.b mDesignTool;
    f mDevModeDraw;
    private int mEndState;
    int mEndWrapHeight;
    int mEndWrapWidth;
    boolean mFirstDown;
    HashMap<View, m> mFrameArrayList;
    private int mFrames;
    int mHeightMeasureMode;
    private boolean mInLayout;
    private boolean mInRotation;
    boolean mInTransition;
    boolean mIndirectTransition;
    private boolean mInteractionEnabled;
    Interpolator mInterpolator;
    private Matrix mInverseMatrix;
    boolean mIsAnimating;
    private boolean mKeepAnimating;
    private w.d mKeyCache;
    private long mLastDrawTime;
    private float mLastFps;
    private int mLastHeightMeasureSpec;
    int mLastLayoutHeight;
    int mLastLayoutWidth;
    private float mLastPos;
    float mLastVelocity;
    private int mLastWidthMeasureSpec;
    private float mLastY;
    private float mListenerPosition;
    private int mListenerState;
    protected boolean mMeasureDuringTransition;
    g mModel;
    private boolean mNeedsFireTransitionCompleted;
    int mOldHeight;
    int mOldWidth;
    private Runnable mOnComplete;
    private ArrayList<MotionHelper> mOnHideHelpers;
    private ArrayList<MotionHelper> mOnShowHelpers;
    float mPostInterpolationPosition;
    HashMap<View, a0.e> mPreRotate;
    private int mPreRotateHeight;
    private int mPreRotateWidth;
    private int mPreviouseRotation;
    Interpolator mProgressInterpolator;
    private View mRegionView;
    int mRotatMode;
    p mScene;
    private int[] mScheduledTransitionTo;
    int mScheduledTransitions;
    float mScrollTargetDT;
    float mScrollTargetDX;
    float mScrollTargetDY;
    long mScrollTargetTime;
    int mStartWrapHeight;
    int mStartWrapWidth;
    private j mStateCache;
    private a0.b mStopLogic;
    Rect mTempRect;
    private boolean mTemporalInterpolator;
    ArrayList<Integer> mTransitionCompleted;
    private float mTransitionDuration;
    float mTransitionGoalPosition;
    private boolean mTransitionInstantly;
    float mTransitionLastPosition;
    private long mTransitionLastTime;
    private k mTransitionListener;
    private CopyOnWriteArrayList<k> mTransitionListeners;
    float mTransitionPosition;
    TransitionState mTransitionState;
    boolean mUndergoingMotion;
    int mWidthMeasureMode;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    enum TransitionState {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MotionLayout.this.mStateCache.a();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MotionLayout.this.mInRotation = false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f1799a;

        c(View view) {
            this.f1799a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1799a.setNestedScrollingEnabled(true);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MotionLayout.this.mStateCache.a();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class e extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f1802a = 0.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f1803b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f1804c;

        e() {
        }

        @Override // androidx.constraintlayout.motion.widget.n
        public float a() {
            return MotionLayout.this.mLastVelocity;
        }

        public void b(float f10, float f11, float f12) {
            this.f1802a = f10;
            this.f1803b = f11;
            this.f1804c = f12;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11;
            float f12;
            float f13 = this.f1802a;
            if (f13 > 0.0f) {
                float f14 = this.f1804c;
                if (f13 / f14 < f10) {
                    f10 = f13 / f14;
                }
                MotionLayout.this.mLastVelocity = f13 - (f14 * f10);
                f11 = (f13 * f10) - (((f14 * f10) * f10) / 2.0f);
                f12 = this.f1803b;
            } else {
                float f15 = this.f1804c;
                if ((-f13) / f15 < f10) {
                    f10 = (-f13) / f15;
                }
                MotionLayout.this.mLastVelocity = (f15 * f10) + f13;
                f11 = (f13 * f10) + (((f15 * f10) * f10) / 2.0f);
                f12 = this.f1803b;
            }
            return f11 + f12;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float[] f1806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int[] f1807b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float[] f1808c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Path f1809d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Paint f1810e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Paint f1811f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Paint f1812g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Paint f1813h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Paint f1814i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private float[] f1815j;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        DashPathEffect f1821p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f1822q;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f1825t;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final int f1816k = -21965;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final int f1817l = -2067046;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final int f1818m = -13391360;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final int f1819n = 1996488704;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final int f1820o = 10;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Rect f1823r = new Rect();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        boolean f1824s = false;

        f() {
            this.f1825t = 1;
            Paint paint = new Paint();
            this.f1810e = paint;
            paint.setAntiAlias(true);
            this.f1810e.setColor(-21965);
            this.f1810e.setStrokeWidth(2.0f);
            Paint paint2 = this.f1810e;
            Paint.Style style = Paint.Style.STROKE;
            paint2.setStyle(style);
            Paint paint3 = new Paint();
            this.f1811f = paint3;
            paint3.setAntiAlias(true);
            this.f1811f.setColor(-2067046);
            this.f1811f.setStrokeWidth(2.0f);
            this.f1811f.setStyle(style);
            Paint paint4 = new Paint();
            this.f1812g = paint4;
            paint4.setAntiAlias(true);
            this.f1812g.setColor(-13391360);
            this.f1812g.setStrokeWidth(2.0f);
            this.f1812g.setStyle(style);
            Paint paint5 = new Paint();
            this.f1813h = paint5;
            paint5.setAntiAlias(true);
            this.f1813h.setColor(-13391360);
            this.f1813h.setTextSize(MotionLayout.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.f1815j = new float[8];
            Paint paint6 = new Paint();
            this.f1814i = paint6;
            paint6.setAntiAlias(true);
            DashPathEffect dashPathEffect = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
            this.f1821p = dashPathEffect;
            this.f1812g.setPathEffect(dashPathEffect);
            this.f1808c = new float[100];
            this.f1807b = new int[50];
            if (this.f1824s) {
                this.f1810e.setStrokeWidth(8.0f);
                this.f1814i.setStrokeWidth(8.0f);
                this.f1811f.setStrokeWidth(8.0f);
                this.f1825t = 4;
            }
        }

        private void c(Canvas canvas) {
            canvas.drawLines(this.f1806a, this.f1810e);
        }

        private void d(Canvas canvas) {
            boolean z10 = false;
            boolean z11 = false;
            for (int i10 = 0; i10 < this.f1822q; i10++) {
                int i11 = this.f1807b[i10];
                if (i11 == 1) {
                    z10 = true;
                }
                if (i11 == 0) {
                    z11 = true;
                }
            }
            if (z10) {
                g(canvas);
            }
            if (z11) {
                e(canvas);
            }
        }

        private void e(Canvas canvas) {
            float[] fArr = this.f1806a;
            float f10 = fArr[0];
            float f11 = fArr[1];
            float f12 = fArr[fArr.length - 2];
            float f13 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f10, f12), Math.max(f11, f13), Math.max(f10, f12), Math.max(f11, f13), this.f1812g);
            canvas.drawLine(Math.min(f10, f12), Math.min(f11, f13), Math.min(f10, f12), Math.max(f11, f13), this.f1812g);
        }

        private void f(Canvas canvas, float f10, float f11) {
            float[] fArr = this.f1806a;
            float f12 = fArr[0];
            float f13 = fArr[1];
            float f14 = fArr[fArr.length - 2];
            float f15 = fArr[fArr.length - 1];
            float fMin = Math.min(f12, f14);
            float fMax = Math.max(f13, f15);
            float fMin2 = f10 - Math.min(f12, f14);
            float fMax2 = Math.max(f13, f15) - f11;
            String str = "" + (((int) (((double) ((fMin2 * 100.0f) / Math.abs(f14 - f12))) + 0.5d)) / 100.0f);
            l(str, this.f1813h);
            canvas.drawText(str, ((fMin2 / 2.0f) - (this.f1823r.width() / 2)) + fMin, f11 - 20.0f, this.f1813h);
            canvas.drawLine(f10, f11, Math.min(f12, f14), f11, this.f1812g);
            String str2 = "" + (((int) (((double) ((fMax2 * 100.0f) / Math.abs(f15 - f13))) + 0.5d)) / 100.0f);
            l(str2, this.f1813h);
            canvas.drawText(str2, f10 + 5.0f, fMax - ((fMax2 / 2.0f) - (this.f1823r.height() / 2)), this.f1813h);
            canvas.drawLine(f10, f11, f10, Math.max(f13, f15), this.f1812g);
        }

        private void g(Canvas canvas) {
            float[] fArr = this.f1806a;
            canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.f1812g);
        }

        private void h(Canvas canvas, float f10, float f11) {
            float[] fArr = this.f1806a;
            float f12 = fArr[0];
            float f13 = fArr[1];
            float f14 = fArr[fArr.length - 2];
            float f15 = fArr[fArr.length - 1];
            float fHypot = (float) Math.hypot(f12 - f14, f13 - f15);
            float f16 = f14 - f12;
            float f17 = f15 - f13;
            float f18 = (((f10 - f12) * f16) + ((f11 - f13) * f17)) / (fHypot * fHypot);
            float f19 = f12 + (f16 * f18);
            float f20 = f13 + (f18 * f17);
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f19, f20);
            float fHypot2 = (float) Math.hypot(f19 - f10, f20 - f11);
            String str = "" + (((int) ((fHypot2 * 100.0f) / fHypot)) / 100.0f);
            l(str, this.f1813h);
            canvas.drawTextOnPath(str, path, (fHypot2 / 2.0f) - (this.f1823r.width() / 2), -20.0f, this.f1813h);
            canvas.drawLine(f10, f11, f19, f20, this.f1812g);
        }

        private void i(Canvas canvas, float f10, float f11, int i10, int i11) {
            String str = "" + (((int) (((double) (((f10 - (i10 / 2)) * 100.0f) / (MotionLayout.this.getWidth() - i10))) + 0.5d)) / 100.0f);
            l(str, this.f1813h);
            canvas.drawText(str, ((f10 / 2.0f) - (this.f1823r.width() / 2)) + 0.0f, f11 - 20.0f, this.f1813h);
            canvas.drawLine(f10, f11, Math.min(0.0f, 1.0f), f11, this.f1812g);
            String str2 = "" + (((int) (((double) (((f11 - (i11 / 2)) * 100.0f) / (MotionLayout.this.getHeight() - i11))) + 0.5d)) / 100.0f);
            l(str2, this.f1813h);
            canvas.drawText(str2, 5.0f + f10, 0.0f - ((f11 / 2.0f) - (this.f1823r.height() / 2)), this.f1813h);
            canvas.drawLine(f10, f11, f10, Math.max(0.0f, 1.0f), this.f1812g);
        }

        private void j(Canvas canvas, m mVar) {
            this.f1809d.reset();
            for (int i10 = 0; i10 <= 50; i10++) {
                mVar.e(i10 / 50, this.f1815j, 0);
                Path path = this.f1809d;
                float[] fArr = this.f1815j;
                path.moveTo(fArr[0], fArr[1]);
                Path path2 = this.f1809d;
                float[] fArr2 = this.f1815j;
                path2.lineTo(fArr2[2], fArr2[3]);
                Path path3 = this.f1809d;
                float[] fArr3 = this.f1815j;
                path3.lineTo(fArr3[4], fArr3[5]);
                Path path4 = this.f1809d;
                float[] fArr4 = this.f1815j;
                path4.lineTo(fArr4[6], fArr4[7]);
                this.f1809d.close();
            }
            this.f1810e.setColor(1140850688);
            canvas.translate(2.0f, 2.0f);
            canvas.drawPath(this.f1809d, this.f1810e);
            canvas.translate(-2.0f, -2.0f);
            this.f1810e.setColor(-65536);
            canvas.drawPath(this.f1809d, this.f1810e);
        }

        private void k(Canvas canvas, int i10, int i11, m mVar) {
            int width;
            int height;
            View view = mVar.f1976b;
            if (view != null) {
                width = view.getWidth();
                height = mVar.f1976b.getHeight();
            } else {
                width = 0;
                height = 0;
            }
            for (int i12 = 1; i12 < i11 - 1; i12++) {
                if (i10 != 4 || this.f1807b[i12 - 1] != 0) {
                    float[] fArr = this.f1808c;
                    int i13 = i12 * 2;
                    float f10 = fArr[i13];
                    float f11 = fArr[i13 + 1];
                    this.f1809d.reset();
                    this.f1809d.moveTo(f10, f11 + 10.0f);
                    this.f1809d.lineTo(f10 + 10.0f, f11);
                    this.f1809d.lineTo(f10, f11 - 10.0f);
                    this.f1809d.lineTo(f10 - 10.0f, f11);
                    this.f1809d.close();
                    int i14 = i12 - 1;
                    mVar.q(i14);
                    if (i10 == 4) {
                        int i15 = this.f1807b[i14];
                        if (i15 == 1) {
                            h(canvas, f10 - 0.0f, f11 - 0.0f);
                        } else if (i15 == 0) {
                            f(canvas, f10 - 0.0f, f11 - 0.0f);
                        } else if (i15 == 2) {
                            i(canvas, f10 - 0.0f, f11 - 0.0f, width, height);
                        }
                        canvas.drawPath(this.f1809d, this.f1814i);
                    }
                    if (i10 == 2) {
                        h(canvas, f10 - 0.0f, f11 - 0.0f);
                    }
                    if (i10 == 3) {
                        f(canvas, f10 - 0.0f, f11 - 0.0f);
                    }
                    if (i10 == 6) {
                        i(canvas, f10 - 0.0f, f11 - 0.0f, width, height);
                    }
                    canvas.drawPath(this.f1809d, this.f1814i);
                }
            }
            float[] fArr2 = this.f1806a;
            if (fArr2.length > 1) {
                canvas.drawCircle(fArr2[0], fArr2[1], 8.0f, this.f1811f);
                float[] fArr3 = this.f1806a;
                canvas.drawCircle(fArr3[fArr3.length - 2], fArr3[fArr3.length - 1], 8.0f, this.f1811f);
            }
        }

        public void a(Canvas canvas, HashMap map, int i10, int i11) {
            if (map == null || map.size() == 0) {
                return;
            }
            canvas.save();
            if (!MotionLayout.this.isInEditMode() && (i11 & 1) == 2) {
                String str = MotionLayout.this.getContext().getResources().getResourceName(MotionLayout.this.mEndState) + ":" + MotionLayout.this.getProgress();
                canvas.drawText(str, 10.0f, MotionLayout.this.getHeight() - 30, this.f1813h);
                canvas.drawText(str, 11.0f, MotionLayout.this.getHeight() - 29, this.f1810e);
            }
            for (m mVar : map.values()) {
                int iM = mVar.m();
                if (i11 > 0 && iM == 0) {
                    iM = 1;
                }
                if (iM != 0) {
                    this.f1822q = mVar.c(this.f1808c, this.f1807b);
                    if (iM >= 1) {
                        int i12 = i10 / 16;
                        float[] fArr = this.f1806a;
                        if (fArr == null || fArr.length != i12 * 2) {
                            this.f1806a = new float[i12 * 2];
                            this.f1809d = new Path();
                        }
                        int i13 = this.f1825t;
                        canvas.translate(i13, i13);
                        this.f1810e.setColor(1996488704);
                        this.f1814i.setColor(1996488704);
                        this.f1811f.setColor(1996488704);
                        this.f1812g.setColor(1996488704);
                        mVar.d(this.f1806a, i12);
                        b(canvas, iM, this.f1822q, mVar);
                        this.f1810e.setColor(-21965);
                        this.f1811f.setColor(-2067046);
                        this.f1814i.setColor(-2067046);
                        this.f1812g.setColor(-13391360);
                        int i14 = this.f1825t;
                        canvas.translate(-i14, -i14);
                        b(canvas, iM, this.f1822q, mVar);
                        if (iM == 5) {
                            j(canvas, mVar);
                        }
                    }
                }
            }
            canvas.restore();
        }

        public void b(Canvas canvas, int i10, int i11, m mVar) {
            if (i10 == 4) {
                d(canvas);
            }
            if (i10 == 2) {
                g(canvas);
            }
            if (i10 == 3) {
                e(canvas);
            }
            c(canvas);
            k(canvas, i10, i11, mVar);
        }

        void l(String str, Paint paint) {
            paint.getTextBounds(str, 0, str.length(), this.f1823r);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        androidx.constraintlayout.core.widgets.d f1827a = new androidx.constraintlayout.core.widgets.d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        androidx.constraintlayout.core.widgets.d f1828b = new androidx.constraintlayout.core.widgets.d();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        androidx.constraintlayout.widget.b f1829c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        androidx.constraintlayout.widget.b f1830d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f1831e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f1832f;

        g() {
        }

        private void b(int i10, int i11) {
            int optimizationLevel = MotionLayout.this.getOptimizationLevel();
            MotionLayout motionLayout = MotionLayout.this;
            if (motionLayout.mCurrentState == motionLayout.getStartState()) {
                MotionLayout motionLayout2 = MotionLayout.this;
                androidx.constraintlayout.core.widgets.d dVar = this.f1828b;
                androidx.constraintlayout.widget.b bVar = this.f1830d;
                motionLayout2.resolveSystem(dVar, optimizationLevel, (bVar == null || bVar.f2262e == 0) ? i10 : i11, (bVar == null || bVar.f2262e == 0) ? i11 : i10);
                androidx.constraintlayout.widget.b bVar2 = this.f1829c;
                if (bVar2 != null) {
                    MotionLayout motionLayout3 = MotionLayout.this;
                    androidx.constraintlayout.core.widgets.d dVar2 = this.f1827a;
                    int i12 = bVar2.f2262e;
                    int i13 = i12 == 0 ? i10 : i11;
                    if (i12 == 0) {
                        i10 = i11;
                    }
                    motionLayout3.resolveSystem(dVar2, optimizationLevel, i13, i10);
                    return;
                }
                return;
            }
            androidx.constraintlayout.widget.b bVar3 = this.f1829c;
            if (bVar3 != null) {
                MotionLayout motionLayout4 = MotionLayout.this;
                androidx.constraintlayout.core.widgets.d dVar3 = this.f1827a;
                int i14 = bVar3.f2262e;
                motionLayout4.resolveSystem(dVar3, optimizationLevel, i14 == 0 ? i10 : i11, i14 == 0 ? i11 : i10);
            }
            MotionLayout motionLayout5 = MotionLayout.this;
            androidx.constraintlayout.core.widgets.d dVar4 = this.f1828b;
            androidx.constraintlayout.widget.b bVar4 = this.f1830d;
            int i15 = (bVar4 == null || bVar4.f2262e == 0) ? i10 : i11;
            if (bVar4 == null || bVar4.f2262e == 0) {
                i10 = i11;
            }
            motionLayout5.resolveSystem(dVar4, optimizationLevel, i15, i10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private void j(androidx.constraintlayout.core.widgets.d dVar, androidx.constraintlayout.widget.b bVar) {
            SparseArray<ConstraintWidget> sparseArray = new SparseArray<>();
            Constraints.a aVar = new Constraints.a(-2, -2);
            sparseArray.clear();
            int i10 = 0;
            sparseArray.put(0, dVar);
            sparseArray.put(MotionLayout.this.getId(), dVar);
            if (bVar != null && bVar.f2262e != 0) {
                MotionLayout motionLayout = MotionLayout.this;
                motionLayout.resolveSystem(this.f1828b, motionLayout.getOptimizationLevel(), View.MeasureSpec.makeMeasureSpec(MotionLayout.this.getHeight(), 1073741824), View.MeasureSpec.makeMeasureSpec(MotionLayout.this.getWidth(), 1073741824));
            }
            ArrayList arrayListW1 = dVar.w1();
            int size = arrayListW1.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayListW1.get(i11);
                i11++;
                ConstraintWidget constraintWidget = (ConstraintWidget) obj;
                constraintWidget.E0(true);
                sparseArray.put(((View) constraintWidget.u()).getId(), constraintWidget);
            }
            ArrayList arrayListW2 = dVar.w1();
            int size2 = arrayListW2.size();
            int i12 = 0;
            while (i12 < size2) {
                int i13 = i12 + 1;
                ConstraintWidget constraintWidget2 = (ConstraintWidget) arrayListW2.get(i12);
                View view = (View) constraintWidget2.u();
                bVar.l(view.getId(), aVar);
                constraintWidget2.p1(bVar.D(view.getId()));
                constraintWidget2.Q0(bVar.x(view.getId()));
                if (view instanceof ConstraintHelper) {
                    bVar.j((ConstraintHelper) view, constraintWidget2, aVar, sparseArray);
                    if (view instanceof Barrier) {
                        ((Barrier) view).validateParams();
                    }
                }
                aVar.resolveLayoutDirection(MotionLayout.this.getLayoutDirection());
                MotionLayout.this.applyConstraintsFromLayoutParams(false, view, constraintWidget2, aVar, sparseArray);
                if (bVar.C(view.getId()) == 1) {
                    constraintWidget2.o1(view.getVisibility());
                } else {
                    constraintWidget2.o1(bVar.B(view.getId()));
                }
                i12 = i13;
            }
            ArrayList arrayListW3 = dVar.w1();
            int size3 = arrayListW3.size();
            while (i10 < size3) {
                Object obj2 = arrayListW3.get(i10);
                i10++;
                ConstraintWidget constraintWidget3 = (ConstraintWidget) obj2;
                if (constraintWidget3 instanceof androidx.constraintlayout.core.widgets.i) {
                    ConstraintHelper constraintHelper = (ConstraintHelper) constraintWidget3.u();
                    y.a aVar2 = (y.a) constraintWidget3;
                    constraintHelper.updatePreLayout(dVar, aVar2, sparseArray);
                    ((androidx.constraintlayout.core.widgets.i) aVar2).z1();
                }
            }
        }

        public void a() {
            int childCount = MotionLayout.this.getChildCount();
            MotionLayout.this.mFrameArrayList.clear();
            SparseArray sparseArray = new SparseArray();
            int[] iArr = new int[childCount];
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = MotionLayout.this.getChildAt(i10);
                m mVar = new m(childAt);
                int id = childAt.getId();
                iArr[i10] = id;
                sparseArray.put(id, mVar);
                MotionLayout.this.mFrameArrayList.put(childAt, mVar);
            }
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt2 = MotionLayout.this.getChildAt(i11);
                m mVar2 = MotionLayout.this.mFrameArrayList.get(childAt2);
                if (mVar2 != null) {
                    if (this.f1829c != null) {
                        ConstraintWidget constraintWidgetD = d(this.f1827a, childAt2);
                        if (constraintWidgetD != null) {
                            mVar2.G(MotionLayout.this.toRect(constraintWidgetD), this.f1829c, MotionLayout.this.getWidth(), MotionLayout.this.getHeight());
                        } else if (MotionLayout.this.mDebugPath != 0) {
                            androidx.constraintlayout.motion.widget.a.b();
                            androidx.constraintlayout.motion.widget.a.d(childAt2);
                            childAt2.getClass();
                        }
                    } else if (MotionLayout.this.mInRotation) {
                        a0.e eVar = MotionLayout.this.mPreRotate.get(childAt2);
                        MotionLayout motionLayout = MotionLayout.this;
                        mVar2.F(eVar, childAt2, motionLayout.mRotatMode, motionLayout.mPreRotateWidth, MotionLayout.this.mPreRotateHeight);
                    }
                    if (this.f1830d != null) {
                        ConstraintWidget constraintWidgetD2 = d(this.f1828b, childAt2);
                        if (constraintWidgetD2 != null) {
                            mVar2.C(MotionLayout.this.toRect(constraintWidgetD2), this.f1830d, MotionLayout.this.getWidth(), MotionLayout.this.getHeight());
                        } else if (MotionLayout.this.mDebugPath != 0) {
                            androidx.constraintlayout.motion.widget.a.b();
                            androidx.constraintlayout.motion.widget.a.d(childAt2);
                            childAt2.getClass();
                        }
                    }
                }
            }
            for (int i12 = 0; i12 < childCount; i12++) {
                m mVar3 = (m) sparseArray.get(iArr[i12]);
                int iH = mVar3.h();
                if (iH != -1) {
                    mVar3.J((m) sparseArray.get(iH));
                }
            }
        }

        void c(androidx.constraintlayout.core.widgets.d dVar, androidx.constraintlayout.core.widgets.d dVar2) {
            ConstraintWidget bVar;
            ArrayList arrayListW1 = dVar.w1();
            HashMap map = new HashMap();
            map.put(dVar, dVar2);
            dVar2.w1().clear();
            dVar2.n(dVar, map);
            int size = arrayListW1.size();
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayListW1.get(i11);
                i11++;
                ConstraintWidget constraintWidget = (ConstraintWidget) obj;
                if (constraintWidget instanceof androidx.constraintlayout.core.widgets.a) {
                    bVar = new androidx.constraintlayout.core.widgets.a();
                } else if (constraintWidget instanceof androidx.constraintlayout.core.widgets.f) {
                    bVar = new androidx.constraintlayout.core.widgets.f();
                } else if (constraintWidget instanceof androidx.constraintlayout.core.widgets.e) {
                    bVar = new androidx.constraintlayout.core.widgets.e();
                } else if (constraintWidget instanceof androidx.constraintlayout.core.widgets.h) {
                    bVar = new androidx.constraintlayout.core.widgets.h();
                } else {
                    bVar = constraintWidget instanceof y.a ? new y.b() : new ConstraintWidget();
                }
                dVar2.b(bVar);
                map.put(constraintWidget, bVar);
            }
            int size2 = arrayListW1.size();
            while (i10 < size2) {
                Object obj2 = arrayListW1.get(i10);
                i10++;
                ConstraintWidget constraintWidget2 = (ConstraintWidget) obj2;
                ((ConstraintWidget) map.get(constraintWidget2)).n(constraintWidget2, map);
            }
        }

        ConstraintWidget d(androidx.constraintlayout.core.widgets.d dVar, View view) {
            if (dVar.u() == view) {
                return dVar;
            }
            ArrayList arrayListW1 = dVar.w1();
            int size = arrayListW1.size();
            for (int i10 = 0; i10 < size; i10++) {
                ConstraintWidget constraintWidget = (ConstraintWidget) arrayListW1.get(i10);
                if (constraintWidget.u() == view) {
                    return constraintWidget;
                }
            }
            return null;
        }

        void e(androidx.constraintlayout.core.widgets.d dVar, androidx.constraintlayout.widget.b bVar, androidx.constraintlayout.widget.b bVar2) {
            this.f1829c = bVar;
            this.f1830d = bVar2;
            this.f1827a = new androidx.constraintlayout.core.widgets.d();
            this.f1828b = new androidx.constraintlayout.core.widgets.d();
            this.f1827a.b2(((ConstraintLayout) MotionLayout.this).mLayoutWidget.O1());
            this.f1828b.b2(((ConstraintLayout) MotionLayout.this).mLayoutWidget.O1());
            this.f1827a.z1();
            this.f1828b.z1();
            c(((ConstraintLayout) MotionLayout.this).mLayoutWidget, this.f1827a);
            c(((ConstraintLayout) MotionLayout.this).mLayoutWidget, this.f1828b);
            if (MotionLayout.this.mTransitionLastPosition > 0.5d) {
                if (bVar != null) {
                    j(this.f1827a, bVar);
                }
                j(this.f1828b, bVar2);
            } else {
                j(this.f1828b, bVar2);
                if (bVar != null) {
                    j(this.f1827a, bVar);
                }
            }
            this.f1827a.e2(MotionLayout.this.isRtl());
            this.f1827a.g2();
            this.f1828b.e2(MotionLayout.this.isRtl());
            this.f1828b.g2();
            ViewGroup.LayoutParams layoutParams = MotionLayout.this.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    androidx.constraintlayout.core.widgets.d dVar2 = this.f1827a;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    dVar2.U0(dimensionBehaviour);
                    this.f1828b.U0(dimensionBehaviour);
                }
                if (layoutParams.height == -2) {
                    androidx.constraintlayout.core.widgets.d dVar3 = this.f1827a;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    dVar3.l1(dimensionBehaviour2);
                    this.f1828b.l1(dimensionBehaviour2);
                }
            }
        }

        public boolean f(int i10, int i11) {
            return (i10 == this.f1831e && i11 == this.f1832f) ? false : true;
        }

        public void g(int i10, int i11) {
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            MotionLayout motionLayout = MotionLayout.this;
            motionLayout.mWidthMeasureMode = mode;
            motionLayout.mHeightMeasureMode = mode2;
            b(i10, i11);
            if (!(MotionLayout.this.getParent() instanceof MotionLayout) || mode != 1073741824 || mode2 != 1073741824) {
                b(i10, i11);
                MotionLayout.this.mStartWrapWidth = this.f1827a.Y();
                MotionLayout.this.mStartWrapHeight = this.f1827a.z();
                MotionLayout.this.mEndWrapWidth = this.f1828b.Y();
                MotionLayout.this.mEndWrapHeight = this.f1828b.z();
                MotionLayout motionLayout2 = MotionLayout.this;
                motionLayout2.mMeasureDuringTransition = (motionLayout2.mStartWrapWidth == motionLayout2.mEndWrapWidth && motionLayout2.mStartWrapHeight == motionLayout2.mEndWrapHeight) ? false : true;
            }
            MotionLayout motionLayout3 = MotionLayout.this;
            int i12 = motionLayout3.mStartWrapWidth;
            int i13 = motionLayout3.mStartWrapHeight;
            int i14 = motionLayout3.mWidthMeasureMode;
            if (i14 == Integer.MIN_VALUE || i14 == 0) {
                i12 = (int) (i12 + (motionLayout3.mPostInterpolationPosition * (motionLayout3.mEndWrapWidth - i12)));
            }
            int i15 = i12;
            int i16 = motionLayout3.mHeightMeasureMode;
            if (i16 == Integer.MIN_VALUE || i16 == 0) {
                i13 = (int) (i13 + (motionLayout3.mPostInterpolationPosition * (motionLayout3.mEndWrapHeight - i13)));
            }
            MotionLayout.this.resolveMeasuredDimension(i10, i11, i15, i13, this.f1827a.W1() || this.f1828b.W1(), this.f1827a.U1() || this.f1828b.U1());
        }

        public void h() {
            g(MotionLayout.this.mLastWidthMeasureSpec, MotionLayout.this.mLastHeightMeasureSpec);
            MotionLayout.this.setupMotionViews();
        }

        public void i(int i10, int i11) {
            this.f1831e = i10;
            this.f1832f = i11;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    protected interface h {
        void a();

        void b(MotionEvent motionEvent);

        float c();

        float d();

        void e(int i10);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class i implements h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static i f1834b = new i();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        VelocityTracker f1835a;

        private i() {
        }

        public static i f() {
            f1834b.f1835a = VelocityTracker.obtain();
            return f1834b;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.h
        public void a() {
            VelocityTracker velocityTracker = this.f1835a;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f1835a = null;
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.h
        public void b(MotionEvent motionEvent) {
            VelocityTracker velocityTracker = this.f1835a;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.h
        public float c() {
            VelocityTracker velocityTracker = this.f1835a;
            if (velocityTracker != null) {
                return velocityTracker.getYVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.h
        public float d() {
            VelocityTracker velocityTracker = this.f1835a;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.h
        public void e(int i10) {
            VelocityTracker velocityTracker = this.f1835a;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(i10);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f1836a = Float.NaN;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f1837b = Float.NaN;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1838c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f1839d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final String f1840e = "motion.progress";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final String f1841f = "motion.velocity";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final String f1842g = "motion.StartState";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final String f1843h = "motion.EndState";

        j() {
        }

        void a() {
            int i10 = this.f1838c;
            if (i10 != -1 || this.f1839d != -1) {
                if (i10 == -1) {
                    MotionLayout.this.transitionToState(this.f1839d);
                } else {
                    int i11 = this.f1839d;
                    if (i11 == -1) {
                        MotionLayout.this.setState(i10, -1, -1);
                    } else {
                        MotionLayout.this.setTransition(i10, i11);
                    }
                }
                MotionLayout.this.setState(TransitionState.SETUP);
            }
            if (Float.isNaN(this.f1837b)) {
                if (Float.isNaN(this.f1836a)) {
                    return;
                }
                MotionLayout.this.setProgress(this.f1836a);
            } else {
                MotionLayout.this.setProgress(this.f1836a, this.f1837b);
                this.f1836a = Float.NaN;
                this.f1837b = Float.NaN;
                this.f1838c = -1;
                this.f1839d = -1;
            }
        }

        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.f1836a);
            bundle.putFloat("motion.velocity", this.f1837b);
            bundle.putInt("motion.StartState", this.f1838c);
            bundle.putInt("motion.EndState", this.f1839d);
            return bundle;
        }

        public void c() {
            this.f1839d = MotionLayout.this.mEndState;
            this.f1838c = MotionLayout.this.mBeginState;
            this.f1837b = MotionLayout.this.getVelocity();
            this.f1836a = MotionLayout.this.getProgress();
        }

        public void d(int i10) {
            this.f1839d = i10;
        }

        public void e(float f10) {
            this.f1836a = f10;
        }

        public void f(int i10) {
            this.f1838c = i10;
        }

        public void g(Bundle bundle) {
            this.f1836a = bundle.getFloat("motion.progress");
            this.f1837b = bundle.getFloat("motion.velocity");
            this.f1838c = bundle.getInt("motion.StartState");
            this.f1839d = bundle.getInt("motion.EndState");
        }

        public void h(float f10) {
            this.f1837b = f10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface k {
        void onTransitionChange(MotionLayout motionLayout, int i10, int i11, float f10);

        void onTransitionCompleted(MotionLayout motionLayout, int i10);

        void onTransitionStarted(MotionLayout motionLayout, int i10, int i11);

        void onTransitionTrigger(MotionLayout motionLayout, int i10, boolean z10, float f10);
    }

    public MotionLayout(Context context) {
        super(context);
        this.mProgressInterpolator = null;
        this.mLastVelocity = 0.0f;
        this.mBeginState = -1;
        this.mCurrentState = -1;
        this.mEndState = -1;
        this.mLastWidthMeasureSpec = 0;
        this.mLastHeightMeasureSpec = 0;
        this.mInteractionEnabled = true;
        this.mFrameArrayList = new HashMap<>();
        this.mAnimationStartTime = 0L;
        this.mTransitionDuration = 1.0f;
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mTransitionGoalPosition = 0.0f;
        this.mInTransition = false;
        this.mIndirectTransition = false;
        this.mDebugPath = 0;
        this.mTemporalInterpolator = false;
        this.mStopLogic = new a0.b();
        this.mDecelerateLogic = new e();
        this.mFirstDown = true;
        this.mUndergoingMotion = false;
        this.mKeepAnimating = false;
        this.mOnShowHelpers = null;
        this.mOnHideHelpers = null;
        this.mDecoratorsHelpers = null;
        this.mTransitionListeners = null;
        this.mFrames = 0;
        this.mLastDrawTime = -1L;
        this.mLastFps = 0.0f;
        this.mListenerState = 0;
        this.mListenerPosition = 0.0f;
        this.mIsAnimating = false;
        this.mMeasureDuringTransition = false;
        this.mKeyCache = new w.d();
        this.mInLayout = false;
        this.mOnComplete = null;
        this.mScheduledTransitionTo = null;
        this.mScheduledTransitions = 0;
        this.mInRotation = false;
        this.mRotatMode = 0;
        this.mPreRotate = new HashMap<>();
        this.mTempRect = new Rect();
        this.mDelayedApply = false;
        this.mTransitionState = TransitionState.UNDEFINED;
        this.mModel = new g();
        this.mNeedsFireTransitionCompleted = false;
        this.mBoundsCheck = new RectF();
        this.mRegionView = null;
        this.mInverseMatrix = null;
        this.mTransitionCompleted = new ArrayList<>();
        init(null);
    }

    private boolean callTransformedTouchEvent(View view, MotionEvent motionEvent, float f10, float f11) {
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            motionEvent.offsetLocation(f10, f11);
            boolean zOnTouchEvent = view.onTouchEvent(motionEvent);
            motionEvent.offsetLocation(-f10, -f11);
            return zOnTouchEvent;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(f10, f11);
        if (this.mInverseMatrix == null) {
            this.mInverseMatrix = new Matrix();
        }
        matrix.invert(this.mInverseMatrix);
        motionEventObtain.transform(this.mInverseMatrix);
        boolean zOnTouchEvent2 = view.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
        return zOnTouchEvent2;
    }

    private void checkStructure() {
        p pVar = this.mScene;
        if (pVar == null) {
            return;
        }
        int I = pVar.I();
        p pVar2 = this.mScene;
        checkStructure(I, pVar2.n(pVar2.I()));
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        ArrayList arrayListQ = this.mScene.q();
        int size = arrayListQ.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayListQ.get(i10);
            i10++;
            p.b bVar = (p.b) obj;
            p.b bVar2 = this.mScene.f2024c;
            checkStructure(bVar);
            int iA = bVar.A();
            int iY = bVar.y();
            androidx.constraintlayout.motion.widget.a.c(getContext(), iA);
            androidx.constraintlayout.motion.widget.a.c(getContext(), iY);
            sparseIntArray.get(iA);
            sparseIntArray2.get(iY);
            sparseIntArray.put(iA, iY);
            sparseIntArray2.put(iY, iA);
            this.mScene.n(iA);
            this.mScene.n(iY);
        }
    }

    private void computeCurrentPositions() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            m mVar = this.mFrameArrayList.get(childAt);
            if (mVar != null) {
                mVar.E(childAt);
            }
        }
    }

    @SuppressLint({"LogConditional"})
    private void debugPos() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            androidx.constraintlayout.motion.widget.a.b();
            androidx.constraintlayout.motion.widget.a.d(this);
            androidx.constraintlayout.motion.widget.a.c(getContext(), this.mCurrentState);
            androidx.constraintlayout.motion.widget.a.d(childAt);
            childAt.getLeft();
            childAt.getTop();
        }
    }

    private void evaluateLayout() {
        boolean z10;
        float fSignum = Math.signum(this.mTransitionGoalPosition - this.mTransitionLastPosition);
        long nanoTime = getNanoTime();
        Interpolator interpolator = this.mInterpolator;
        float interpolation = this.mTransitionLastPosition + (!(interpolator instanceof a0.b) ? (((nanoTime - this.mTransitionLastTime) * fSignum) * 1.0E-9f) / this.mTransitionDuration : 0.0f);
        if (this.mTransitionInstantly) {
            interpolation = this.mTransitionGoalPosition;
        }
        if ((fSignum <= 0.0f || interpolation < this.mTransitionGoalPosition) && (fSignum > 0.0f || interpolation > this.mTransitionGoalPosition)) {
            z10 = false;
        } else {
            interpolation = this.mTransitionGoalPosition;
            z10 = true;
        }
        if (interpolator != null && !z10) {
            interpolation = this.mTemporalInterpolator ? interpolator.getInterpolation((nanoTime - this.mAnimationStartTime) * 1.0E-9f) : interpolator.getInterpolation(interpolation);
        }
        if ((fSignum > 0.0f && interpolation >= this.mTransitionGoalPosition) || (fSignum <= 0.0f && interpolation <= this.mTransitionGoalPosition)) {
            interpolation = this.mTransitionGoalPosition;
        }
        this.mPostInterpolationPosition = interpolation;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        Interpolator interpolator2 = this.mProgressInterpolator;
        if (interpolator2 != null) {
            interpolation = interpolator2.getInterpolation(interpolation);
        }
        float f10 = interpolation;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            m mVar = this.mFrameArrayList.get(childAt);
            if (mVar != null) {
                mVar.x(childAt, f10, nanoTime2, this.mKeyCache);
            }
        }
        if (this.mMeasureDuringTransition) {
            requestLayout();
        }
    }

    private void fireTransitionChange() {
        CopyOnWriteArrayList<k> copyOnWriteArrayList;
        if ((this.mTransitionListener == null && ((copyOnWriteArrayList = this.mTransitionListeners) == null || copyOnWriteArrayList.isEmpty())) || this.mListenerPosition == this.mTransitionPosition) {
            return;
        }
        if (this.mListenerState != -1) {
            fireTransitionStarted();
            this.mIsAnimating = true;
        }
        this.mListenerState = -1;
        float f10 = this.mTransitionPosition;
        this.mListenerPosition = f10;
        k kVar = this.mTransitionListener;
        if (kVar != null) {
            kVar.onTransitionChange(this, this.mBeginState, this.mEndState, f10);
        }
        CopyOnWriteArrayList<k> copyOnWriteArrayList2 = this.mTransitionListeners;
        if (copyOnWriteArrayList2 != null) {
            Iterator<k> it = copyOnWriteArrayList2.iterator();
            while (it.hasNext()) {
                it.next().onTransitionChange(this, this.mBeginState, this.mEndState, this.mTransitionPosition);
            }
        }
        this.mIsAnimating = true;
    }

    private void fireTransitionStarted() {
        k kVar = this.mTransitionListener;
        if (kVar != null) {
            kVar.onTransitionStarted(this, this.mBeginState, this.mEndState);
        }
        CopyOnWriteArrayList<k> copyOnWriteArrayList = this.mTransitionListeners;
        if (copyOnWriteArrayList != null) {
            Iterator<k> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().onTransitionStarted(this, this.mBeginState, this.mEndState);
            }
        }
    }

    private boolean handlesTouchEvent(float f10, float f11, View view, MotionEvent motionEvent) {
        boolean z10;
        if (!(view instanceof ViewGroup)) {
            z10 = false;
            break;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                z10 = false;
                break;
            }
            View childAt = viewGroup.getChildAt(childCount);
            if (handlesTouchEvent((childAt.getLeft() + f10) - view.getScrollX(), (childAt.getTop() + f11) - view.getScrollY(), childAt, motionEvent)) {
                z10 = true;
                break;
            }
            childCount--;
        }
        if (!z10) {
            this.mBoundsCheck.set(f10, f11, (view.getRight() + f10) - view.getLeft(), (view.getBottom() + f11) - view.getTop());
            if ((motionEvent.getAction() != 0 || this.mBoundsCheck.contains(motionEvent.getX(), motionEvent.getY())) && callTransformedTouchEvent(view, motionEvent, -f10, -f11)) {
                return true;
            }
        }
        return z10;
    }

    private void init(AttributeSet attributeSet) {
        p pVar;
        IS_IN_EDIT_MODE = isInEditMode();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.O9);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            boolean z10 = true;
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == androidx.constraintlayout.widget.e.R9) {
                    this.mScene = new p(getContext(), this, typedArrayObtainStyledAttributes.getResourceId(index, -1));
                } else if (index == androidx.constraintlayout.widget.e.Q9) {
                    this.mCurrentState = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                } else if (index == androidx.constraintlayout.widget.e.T9) {
                    this.mTransitionGoalPosition = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                    this.mInTransition = true;
                } else if (index == androidx.constraintlayout.widget.e.P9) {
                    z10 = typedArrayObtainStyledAttributes.getBoolean(index, z10);
                } else if (index == androidx.constraintlayout.widget.e.U9) {
                    if (this.mDebugPath == 0) {
                        this.mDebugPath = typedArrayObtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == androidx.constraintlayout.widget.e.S9) {
                    this.mDebugPath = typedArrayObtainStyledAttributes.getInt(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (!z10) {
                this.mScene = null;
            }
        }
        if (this.mDebugPath != 0) {
            checkStructure();
        }
        if (this.mCurrentState != -1 || (pVar = this.mScene) == null) {
            return;
        }
        this.mCurrentState = pVar.I();
        this.mBeginState = this.mScene.I();
        this.mEndState = this.mScene.s();
    }

    private void processTransitionCompleted() {
        CopyOnWriteArrayList<k> copyOnWriteArrayList;
        if (this.mTransitionListener == null && ((copyOnWriteArrayList = this.mTransitionListeners) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        int i10 = 0;
        this.mIsAnimating = false;
        ArrayList<Integer> arrayList = this.mTransitionCompleted;
        int size = arrayList.size();
        while (i10 < size) {
            Integer num = arrayList.get(i10);
            i10++;
            Integer num2 = num;
            k kVar = this.mTransitionListener;
            if (kVar != null) {
                kVar.onTransitionCompleted(this, num2.intValue());
            }
            CopyOnWriteArrayList<k> copyOnWriteArrayList2 = this.mTransitionListeners;
            if (copyOnWriteArrayList2 != null) {
                Iterator<k> it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionCompleted(this, num2.intValue());
                }
            }
        }
        this.mTransitionCompleted.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupMotionViews() {
        int childCount = getChildCount();
        this.mModel.a();
        this.mInTransition = true;
        SparseArray sparseArray = new SparseArray();
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            sparseArray.put(childAt.getId(), this.mFrameArrayList.get(childAt));
        }
        int width = getWidth();
        int height = getHeight();
        int iL = this.mScene.l();
        if (iL != -1) {
            for (int i12 = 0; i12 < childCount; i12++) {
                m mVar = this.mFrameArrayList.get(getChildAt(i12));
                if (mVar != null) {
                    mVar.D(iL);
                }
            }
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = new int[this.mFrameArrayList.size()];
        int i13 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            m mVar2 = this.mFrameArrayList.get(getChildAt(i14));
            if (mVar2.h() != -1) {
                sparseBooleanArray.put(mVar2.h(), true);
                iArr[i13] = mVar2.h();
                i13++;
            }
        }
        if (this.mDecoratorsHelpers != null) {
            for (int i15 = 0; i15 < i13; i15++) {
                m mVar3 = this.mFrameArrayList.get(findViewById(iArr[i15]));
                if (mVar3 != null) {
                    this.mScene.v(mVar3);
                }
            }
            ArrayList<MotionHelper> arrayList = this.mDecoratorsHelpers;
            int size = arrayList.size();
            int i16 = 0;
            while (i16 < size) {
                MotionHelper motionHelper = arrayList.get(i16);
                i16++;
                motionHelper.onPreSetup(this, this.mFrameArrayList);
            }
            for (int i17 = 0; i17 < i13; i17++) {
                m mVar4 = this.mFrameArrayList.get(findViewById(iArr[i17]));
                if (mVar4 != null) {
                    mVar4.I(width, height, this.mTransitionDuration, getNanoTime());
                }
            }
        } else {
            for (int i18 = 0; i18 < i13; i18++) {
                m mVar5 = this.mFrameArrayList.get(findViewById(iArr[i18]));
                if (mVar5 != null) {
                    this.mScene.v(mVar5);
                    mVar5.I(width, height, this.mTransitionDuration, getNanoTime());
                }
            }
        }
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt2 = getChildAt(i19);
            m mVar6 = this.mFrameArrayList.get(childAt2);
            if (!sparseBooleanArray.get(childAt2.getId()) && mVar6 != null) {
                this.mScene.v(mVar6);
                mVar6.I(width, height, this.mTransitionDuration, getNanoTime());
            }
        }
        float fH = this.mScene.H();
        if (fH != 0.0f) {
            boolean z10 = ((double) fH) < 0.0d;
            float fAbs = Math.abs(fH);
            float fMax = -3.4028235E38f;
            float fMin = Float.MAX_VALUE;
            float fMax2 = -3.4028235E38f;
            float fMin2 = Float.MAX_VALUE;
            for (int i20 = 0; i20 < childCount; i20++) {
                m mVar7 = this.mFrameArrayList.get(getChildAt(i20));
                if (!Float.isNaN(mVar7.f1987m)) {
                    for (int i21 = 0; i21 < childCount; i21++) {
                        m mVar8 = this.mFrameArrayList.get(getChildAt(i21));
                        if (!Float.isNaN(mVar8.f1987m)) {
                            fMin = Math.min(fMin, mVar8.f1987m);
                            fMax = Math.max(fMax, mVar8.f1987m);
                        }
                    }
                    while (i10 < childCount) {
                        m mVar9 = this.mFrameArrayList.get(getChildAt(i10));
                        if (!Float.isNaN(mVar9.f1987m)) {
                            mVar9.f1989o = 1.0f / (1.0f - fAbs);
                            if (z10) {
                                mVar9.f1988n = fAbs - (((fMax - mVar9.f1987m) / (fMax - fMin)) * fAbs);
                            } else {
                                mVar9.f1988n = fAbs - (((mVar9.f1987m - fMin) * fAbs) / (fMax - fMin));
                            }
                        }
                        i10++;
                    }
                    return;
                }
                float fN = mVar7.n();
                float fO = mVar7.o();
                float f10 = z10 ? fO - fN : fO + fN;
                fMin2 = Math.min(fMin2, f10);
                fMax2 = Math.max(fMax2, f10);
            }
            while (i10 < childCount) {
                m mVar10 = this.mFrameArrayList.get(getChildAt(i10));
                float fN2 = mVar10.n();
                float fO2 = mVar10.o();
                float f11 = z10 ? fO2 - fN2 : fO2 + fN2;
                mVar10.f1989o = 1.0f / (1.0f - fAbs);
                mVar10.f1988n = fAbs - (((f11 - fMin2) * fAbs) / (fMax2 - fMin2));
                i10++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect toRect(ConstraintWidget constraintWidget) {
        this.mTempRect.top = constraintWidget.a0();
        this.mTempRect.left = constraintWidget.Z();
        Rect rect = this.mTempRect;
        int iY = constraintWidget.Y();
        Rect rect2 = this.mTempRect;
        rect.right = iY + rect2.left;
        int iZ = constraintWidget.z();
        Rect rect3 = this.mTempRect;
        rect2.bottom = iZ + rect3.top;
        return rect3;
    }

    private static boolean willJump(float f10, float f11, float f12) {
        if (f10 > 0.0f) {
            float f13 = f10 / f12;
            return f11 + ((f10 * f13) - (((f12 * f13) * f13) / 2.0f)) > 1.0f;
        }
        float f14 = (-f10) / f12;
        return f11 + ((f10 * f14) + (((f12 * f14) * f14) / 2.0f)) < 0.0f;
    }

    public void addTransitionListener(k kVar) {
        if (this.mTransitionListeners == null) {
            this.mTransitionListeners = new CopyOnWriteArrayList<>();
        }
        this.mTransitionListeners.add(kVar);
    }

    void animateTo(float f10) {
        p pVar = this.mScene;
        if (pVar == null) {
            return;
        }
        float f11 = this.mTransitionLastPosition;
        float f12 = this.mTransitionPosition;
        if (f11 != f12 && this.mTransitionInstantly) {
            this.mTransitionLastPosition = f12;
        }
        float f13 = this.mTransitionLastPosition;
        if (f13 == f10) {
            return;
        }
        this.mTemporalInterpolator = false;
        this.mTransitionGoalPosition = f10;
        this.mTransitionDuration = pVar.r() / 1000.0f;
        setProgress(this.mTransitionGoalPosition);
        this.mInterpolator = null;
        this.mProgressInterpolator = this.mScene.u();
        this.mTransitionInstantly = false;
        this.mAnimationStartTime = getNanoTime();
        this.mInTransition = true;
        this.mTransitionPosition = f13;
        this.mTransitionLastPosition = f13;
        invalidate();
    }

    public boolean applyViewTransition(int i10, m mVar) {
        p pVar = this.mScene;
        if (pVar != null) {
            return pVar.g(i10, mVar);
        }
        return false;
    }

    public androidx.constraintlayout.widget.b cloneConstraintSet(int i10) {
        p pVar = this.mScene;
        if (pVar == null) {
            return null;
        }
        androidx.constraintlayout.widget.b bVarN = pVar.n(i10);
        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
        bVar.q(bVarN);
        return bVar;
    }

    void disableAutoTransition(boolean z10) {
        p pVar = this.mScene;
        if (pVar == null) {
            return;
        }
        pVar.j(z10);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        t tVar;
        ArrayList<MotionHelper> arrayList = this.mDecoratorsHelpers;
        int i10 = 0;
        if (arrayList != null) {
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                MotionHelper motionHelper = arrayList.get(i11);
                i11++;
                motionHelper.onPreDraw(canvas);
            }
        }
        evaluate(false);
        p pVar = this.mScene;
        if (pVar != null && (tVar = pVar.f2039r) != null) {
            tVar.c();
        }
        super.dispatchDraw(canvas);
        if (this.mScene == null) {
            return;
        }
        if ((this.mDebugPath & 1) == 1 && !isInEditMode()) {
            this.mFrames++;
            long nanoTime = getNanoTime();
            long j10 = this.mLastDrawTime;
            if (j10 != -1) {
                long j11 = nanoTime - j10;
                if (j11 > 200000000) {
                    this.mLastFps = ((int) ((this.mFrames / (j11 * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.mFrames = 0;
                    this.mLastDrawTime = nanoTime;
                }
            } else {
                this.mLastDrawTime = nanoTime;
            }
            Paint paint = new Paint();
            paint.setTextSize(42.0f);
            float progress = ((int) (getProgress() * 1000.0f)) / 10.0f;
            String str = this.mLastFps + " fps " + androidx.constraintlayout.motion.widget.a.e(this, this.mBeginState) + " -> ";
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(androidx.constraintlayout.motion.widget.a.e(this, this.mEndState));
            sb.append(" (progress: ");
            sb.append(progress);
            sb.append(" ) state=");
            int i12 = this.mCurrentState;
            sb.append(i12 == -1 ? "undefined" : androidx.constraintlayout.motion.widget.a.e(this, i12));
            String string = sb.toString();
            paint.setColor(-16777216);
            canvas.drawText(string, 11.0f, getHeight() - 29, paint);
            paint.setColor(-7864184);
            canvas.drawText(string, 10.0f, getHeight() - 30, paint);
        }
        if (this.mDebugPath > 1) {
            if (this.mDevModeDraw == null) {
                this.mDevModeDraw = new f();
            }
            this.mDevModeDraw.a(canvas, this.mFrameArrayList, this.mScene.r(), this.mDebugPath);
        }
        ArrayList<MotionHelper> arrayList2 = this.mDecoratorsHelpers;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            while (i10 < size2) {
                MotionHelper motionHelper2 = arrayList2.get(i10);
                i10++;
                motionHelper2.onPostDraw(canvas);
            }
        }
    }

    public void enableTransition(int i10, boolean z10) {
        p.b transition = getTransition(i10);
        if (z10) {
            transition.F(true);
            return;
        }
        p pVar = this.mScene;
        if (transition == pVar.f2024c) {
            for (p.b bVar : pVar.K(this.mCurrentState)) {
                if (bVar.C()) {
                    this.mScene.f2024c = bVar;
                    break;
                }
            }
        }
        transition.F(false);
    }

    public void enableViewTransition(int i10, boolean z10) {
        p pVar = this.mScene;
        if (pVar != null) {
            pVar.k(i10, z10);
        }
    }

    void endTrigger(boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            m mVar = this.mFrameArrayList.get(getChildAt(i10));
            if (mVar != null) {
                mVar.f(z10);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:127:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:129:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:143:0x0219  */
    /* JADX WARN: Code duplicated, block: B:180:0x018d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e2 A[PHI: r3
      0x00e2: PHI (r3v50 float) = (r3v49 float), (r3v51 float), (r3v51 float) binds: [B:47:0x00ae, B:58:0x00d6, B:60:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x0111  */
    /* JADX WARN: Code duplicated, block: B:74:0x0118  */
    /* JADX WARN: Code duplicated, block: B:86:0x0136  */
    /* JADX WARN: Code duplicated, block: B:89:0x014d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0150  */
    /* JADX WARN: Code duplicated, block: B:93:0x015a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0171  */
    /* JADX WARN: Code duplicated, block: B:98:0x0180  */
    void evaluate(boolean z10) {
        boolean z11;
        char c10;
        int childCount;
        long nanoTime;
        Interpolator interpolator;
        float interpolation;
        Interpolator interpolator2;
        int i10;
        int i11;
        int i12;
        int i13;
        View childAt;
        m mVar;
        boolean z12;
        if (this.mTransitionLastTime == -1) {
            this.mTransitionLastTime = getNanoTime();
        }
        float f10 = this.mTransitionLastPosition;
        if (f10 > 0.0f && f10 < 1.0f) {
            this.mCurrentState = -1;
        }
        boolean z13 = false;
        if (this.mKeepAnimating || (this.mInTransition && (z10 || this.mTransitionGoalPosition != f10))) {
            float fSignum = Math.signum(this.mTransitionGoalPosition - f10);
            long nanoTime2 = getNanoTime();
            Interpolator interpolator3 = this.mInterpolator;
            float f11 = !(interpolator3 instanceof n) ? (((nanoTime2 - this.mTransitionLastTime) * fSignum) * 1.0E-9f) / this.mTransitionDuration : 0.0f;
            float f12 = this.mTransitionLastPosition + f11;
            if (this.mTransitionInstantly) {
                f12 = this.mTransitionGoalPosition;
            }
            if ((fSignum <= 0.0f || f12 < this.mTransitionGoalPosition) && (fSignum > 0.0f || f12 > this.mTransitionGoalPosition)) {
                z11 = false;
            } else {
                f12 = this.mTransitionGoalPosition;
                this.mInTransition = false;
                z11 = true;
            }
            this.mTransitionLastPosition = f12;
            this.mTransitionPosition = f12;
            this.mTransitionLastTime = nanoTime2;
            if (interpolator3 == null || z11) {
                this.mLastVelocity = f11;
            } else {
                if (this.mTemporalInterpolator) {
                    float interpolation2 = interpolator3.getInterpolation((nanoTime2 - this.mAnimationStartTime) * 1.0E-9f);
                    Interpolator interpolator4 = this.mInterpolator;
                    a0.b bVar = this.mStopLogic;
                    c10 = interpolator4 == bVar ? bVar.c() ? (char) 2 : (char) 1 : (char) 0;
                    this.mTransitionLastPosition = interpolation2;
                    this.mTransitionLastTime = nanoTime2;
                    Interpolator interpolator5 = this.mInterpolator;
                    if (interpolator5 instanceof n) {
                        float fA = ((n) interpolator5).a();
                        this.mLastVelocity = fA;
                        if (Math.abs(fA) * this.mTransitionDuration <= EPSILON && c10 == 2) {
                            this.mInTransition = false;
                        }
                        if (fA > 0.0f && interpolation2 >= 1.0f) {
                            this.mTransitionLastPosition = 1.0f;
                            this.mInTransition = false;
                            interpolation2 = 1.0f;
                        }
                        if (fA >= 0.0f || interpolation2 > 0.0f) {
                            f12 = interpolation2;
                        } else {
                            this.mTransitionLastPosition = 0.0f;
                            this.mInTransition = false;
                            f12 = 0.0f;
                        }
                    } else {
                        f12 = interpolation2;
                    }
                } else {
                    float interpolation3 = interpolator3.getInterpolation(f12);
                    Interpolator interpolator6 = this.mInterpolator;
                    if (interpolator6 instanceof n) {
                        this.mLastVelocity = ((n) interpolator6).a();
                    } else {
                        this.mLastVelocity = ((interpolator6.getInterpolation(f12 + f11) - interpolation3) * fSignum) / f11;
                    }
                    f12 = interpolation3;
                }
                if (Math.abs(this.mLastVelocity) > EPSILON) {
                    setState(TransitionState.MOVING);
                }
                if (c10 != 1) {
                    if ((fSignum <= 0.0f && f12 >= this.mTransitionGoalPosition) || (fSignum <= 0.0f && f12 <= this.mTransitionGoalPosition)) {
                        f12 = this.mTransitionGoalPosition;
                        this.mInTransition = false;
                    }
                    if (f12 < 1.0f || f12 <= 0.0f) {
                        this.mInTransition = false;
                        setState(TransitionState.FINISHED);
                    }
                }
                childCount = getChildCount();
                this.mKeepAnimating = false;
                nanoTime = getNanoTime();
                this.mPostInterpolationPosition = f12;
                interpolator = this.mProgressInterpolator;
                if (interpolator == null) {
                    interpolation = f12;
                } else {
                    interpolation = interpolator.getInterpolation(f12);
                }
                interpolator2 = this.mProgressInterpolator;
                if (interpolator2 != null) {
                    float interpolation4 = interpolator2.getInterpolation((fSignum / this.mTransitionDuration) + f12);
                    this.mLastVelocity = interpolation4;
                    this.mLastVelocity = interpolation4 - this.mProgressInterpolator.getInterpolation(f12);
                }
                for (i10 = 0; i10 < childCount; i10++) {
                    childAt = getChildAt(i10);
                    mVar = this.mFrameArrayList.get(childAt);
                    if (mVar != null) {
                        this.mKeepAnimating |= mVar.x(childAt, interpolation, nanoTime, this.mKeyCache);
                    }
                }
                boolean z14 = (fSignum <= 0.0f && f12 >= this.mTransitionGoalPosition) || (fSignum <= 0.0f && f12 <= this.mTransitionGoalPosition);
                if (!this.mKeepAnimating && !this.mInTransition && z14) {
                    setState(TransitionState.FINISHED);
                }
                if (this.mMeasureDuringTransition) {
                    requestLayout();
                }
                this.mKeepAnimating = (!z14) | this.mKeepAnimating;
                if (f12 <= 0.0f && (i13 = this.mBeginState) != -1 && this.mCurrentState != i13) {
                    this.mCurrentState = i13;
                    this.mScene.n(i13).g(this);
                    setState(TransitionState.FINISHED);
                    z13 = true;
                }
                if (f12 >= 1.0d) {
                    i11 = this.mCurrentState;
                    i12 = this.mEndState;
                    if (i11 != i12) {
                        this.mCurrentState = i12;
                        this.mScene.n(i12).g(this);
                        setState(TransitionState.FINISHED);
                        z13 = true;
                    }
                }
                if (!this.mKeepAnimating || this.mInTransition) {
                    invalidate();
                } else if ((fSignum > 0.0f && f12 == 1.0f) || (fSignum < 0.0f && f12 == 0.0f)) {
                    setState(TransitionState.FINISHED);
                }
                if (!this.mKeepAnimating && !this.mInTransition && ((fSignum > 0.0f && f12 == 1.0f) || (fSignum < 0.0f && f12 == 0.0f))) {
                    onNewStateAttachHandlers();
                }
            }
            c10 = 0;
            if (Math.abs(this.mLastVelocity) > EPSILON) {
                setState(TransitionState.MOVING);
            }
            if (c10 != 1) {
                if (fSignum <= 0.0f) {
                    f12 = this.mTransitionGoalPosition;
                    this.mInTransition = false;
                } else {
                    f12 = this.mTransitionGoalPosition;
                    this.mInTransition = false;
                }
                if (f12 < 1.0f) {
                    this.mInTransition = false;
                    setState(TransitionState.FINISHED);
                } else {
                    this.mInTransition = false;
                    setState(TransitionState.FINISHED);
                }
            }
            childCount = getChildCount();
            this.mKeepAnimating = false;
            nanoTime = getNanoTime();
            this.mPostInterpolationPosition = f12;
            interpolator = this.mProgressInterpolator;
            if (interpolator == null) {
                interpolation = f12;
            } else {
                interpolation = interpolator.getInterpolation(f12);
            }
            interpolator2 = this.mProgressInterpolator;
            if (interpolator2 != null) {
                float interpolation5 = interpolator2.getInterpolation((fSignum / this.mTransitionDuration) + f12);
                this.mLastVelocity = interpolation5;
                this.mLastVelocity = interpolation5 - this.mProgressInterpolator.getInterpolation(f12);
            }
            while (i10 < childCount) {
                childAt = getChildAt(i10);
                mVar = this.mFrameArrayList.get(childAt);
                if (mVar != null) {
                    this.mKeepAnimating |= mVar.x(childAt, interpolation, nanoTime, this.mKeyCache);
                }
            }
            if (fSignum <= 0.0f) {
            }
            if (!this.mKeepAnimating) {
                setState(TransitionState.FINISHED);
            }
            if (this.mMeasureDuringTransition) {
                requestLayout();
            }
            this.mKeepAnimating = (!z14) | this.mKeepAnimating;
            if (f12 <= 0.0f) {
                this.mCurrentState = i13;
                this.mScene.n(i13).g(this);
                setState(TransitionState.FINISHED);
                z13 = true;
            }
            if (f12 >= 1.0d) {
                i11 = this.mCurrentState;
                i12 = this.mEndState;
                if (i11 != i12) {
                    this.mCurrentState = i12;
                    this.mScene.n(i12).g(this);
                    setState(TransitionState.FINISHED);
                    z13 = true;
                }
            }
            if (this.mKeepAnimating) {
                invalidate();
            } else {
                invalidate();
            }
            if (!this.mKeepAnimating) {
                onNewStateAttachHandlers();
            }
        }
        float f13 = this.mTransitionLastPosition;
        if (f13 < 1.0f) {
            if (f13 <= 0.0f) {
                int i14 = this.mCurrentState;
                int i15 = this.mBeginState;
                z12 = i14 == i15 ? z13 : true;
                this.mCurrentState = i15;
            }
            this.mNeedsFireTransitionCompleted |= z13;
            if (z13 && !this.mInLayout) {
                requestLayout();
            }
            this.mTransitionPosition = this.mTransitionLastPosition;
        }
        int i16 = this.mCurrentState;
        int i17 = this.mEndState;
        z12 = i16 == i17 ? z13 : true;
        this.mCurrentState = i17;
        z13 = z12;
        this.mNeedsFireTransitionCompleted |= z13;
        if (z13) {
            requestLayout();
        }
        this.mTransitionPosition = this.mTransitionLastPosition;
    }

    protected void fireTransitionCompleted() {
        int iIntValue;
        CopyOnWriteArrayList<k> copyOnWriteArrayList;
        if ((this.mTransitionListener != null || ((copyOnWriteArrayList = this.mTransitionListeners) != null && !copyOnWriteArrayList.isEmpty())) && this.mListenerState == -1) {
            this.mListenerState = this.mCurrentState;
            if (this.mTransitionCompleted.isEmpty()) {
                iIntValue = -1;
            } else {
                ArrayList<Integer> arrayList = this.mTransitionCompleted;
                iIntValue = arrayList.get(arrayList.size() - 1).intValue();
            }
            int i10 = this.mCurrentState;
            if (iIntValue != i10 && i10 != -1) {
                this.mTransitionCompleted.add(Integer.valueOf(i10));
            }
        }
        processTransitionCompleted();
        Runnable runnable = this.mOnComplete;
        if (runnable != null) {
            runnable.run();
            this.mOnComplete = null;
        }
        int[] iArr = this.mScheduledTransitionTo;
        if (iArr == null || this.mScheduledTransitions <= 0) {
            return;
        }
        transitionToState(iArr[0]);
        int[] iArr2 = this.mScheduledTransitionTo;
        System.arraycopy(iArr2, 1, iArr2, 0, iArr2.length - 1);
        this.mScheduledTransitions--;
    }

    public void fireTrigger(int i10, boolean z10, float f10) {
        k kVar = this.mTransitionListener;
        if (kVar != null) {
            kVar.onTransitionTrigger(this, i10, z10, f10);
        }
        CopyOnWriteArrayList<k> copyOnWriteArrayList = this.mTransitionListeners;
        if (copyOnWriteArrayList != null) {
            Iterator<k> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().onTransitionTrigger(this, i10, z10, f10);
            }
        }
    }

    void getAnchorDpDt(int i10, float f10, float f11, float f12, float[] fArr) {
        HashMap<View, m> map = this.mFrameArrayList;
        View viewById = getViewById(i10);
        m mVar = map.get(viewById);
        if (mVar != null) {
            mVar.l(f10, f11, f12, fArr);
            float y10 = viewById.getY();
            this.mLastPos = f10;
            this.mLastY = y10;
            return;
        }
        if (viewById != null) {
            viewById.getContext().getResources().getResourceName(i10);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append(i10);
    }

    public androidx.constraintlayout.widget.b getConstraintSet(int i10) {
        p pVar = this.mScene;
        if (pVar == null) {
            return null;
        }
        return pVar.n(i10);
    }

    public int[] getConstraintSetIds() {
        p pVar = this.mScene;
        if (pVar == null) {
            return null;
        }
        return pVar.p();
    }

    String getConstraintSetNames(int i10) {
        p pVar = this.mScene;
        if (pVar == null) {
            return null;
        }
        return pVar.Q(i10);
    }

    public int getCurrentState() {
        return this.mCurrentState;
    }

    public ArrayList<p.b> getDefinedTransitions() {
        p pVar = this.mScene;
        if (pVar == null) {
            return null;
        }
        return pVar.q();
    }

    public androidx.constraintlayout.motion.widget.b getDesignTool() {
        if (this.mDesignTool == null) {
            this.mDesignTool = new androidx.constraintlayout.motion.widget.b(this);
        }
        return this.mDesignTool;
    }

    public int getEndState() {
        return this.mEndState;
    }

    public int[] getMatchingConstraintSetIds(String... strArr) {
        p pVar = this.mScene;
        if (pVar == null) {
            return null;
        }
        return pVar.w(strArr);
    }

    m getMotionController(int i10) {
        return this.mFrameArrayList.get(findViewById(i10));
    }

    protected long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.mTransitionLastPosition;
    }

    public p getScene() {
        return this.mScene;
    }

    public int getStartState() {
        return this.mBeginState;
    }

    public float getTargetPosition() {
        return this.mTransitionGoalPosition;
    }

    public p.b getTransition(int i10) {
        return this.mScene.J(i10);
    }

    public Bundle getTransitionState() {
        if (this.mStateCache == null) {
            this.mStateCache = new j();
        }
        this.mStateCache.c();
        return this.mStateCache.b();
    }

    public long getTransitionTimeMs() {
        p pVar = this.mScene;
        if (pVar != null) {
            this.mTransitionDuration = pVar.r() / 1000.0f;
        }
        return (long) (this.mTransitionDuration * 1000.0f);
    }

    public float getVelocity() {
        return this.mLastVelocity;
    }

    public void getViewVelocity(View view, float f10, float f11, float[] fArr, int i10) {
        float interpolation;
        float[] fArr2;
        float fA = this.mLastVelocity;
        float f12 = this.mTransitionLastPosition;
        if (this.mInterpolator != null) {
            float fSignum = Math.signum(this.mTransitionGoalPosition - f12);
            float interpolation2 = this.mInterpolator.getInterpolation(this.mTransitionLastPosition + EPSILON);
            interpolation = this.mInterpolator.getInterpolation(this.mTransitionLastPosition);
            fA = (fSignum * ((interpolation2 - interpolation) / EPSILON)) / this.mTransitionDuration;
        } else {
            interpolation = f12;
        }
        Interpolator interpolator = this.mInterpolator;
        if (interpolator instanceof n) {
            fA = ((n) interpolator).a();
        }
        m mVar = this.mFrameArrayList.get(view);
        if ((i10 & 1) == 0) {
            fArr2 = fArr;
            mVar.r(interpolation, view.getWidth(), view.getHeight(), f10, f11, fArr2);
        } else {
            fArr2 = fArr;
            mVar.l(interpolation, f10, f11, fArr2);
        }
        if (i10 < 2) {
            fArr2[0] = fArr2[0] * fA;
            fArr2[1] = fArr2[1] * fA;
        }
    }

    public boolean isDelayedApplicationOfInitialState() {
        return this.mDelayedApply;
    }

    public boolean isInRotation() {
        return this.mInRotation;
    }

    public boolean isInteractionEnabled() {
        return this.mInteractionEnabled;
    }

    public boolean isViewTransitionEnabled(int i10) {
        p pVar = this.mScene;
        if (pVar != null) {
            return pVar.N(i10);
        }
        return false;
    }

    public void jumpToState(int i10) {
        if (!isAttachedToWindow()) {
            this.mCurrentState = i10;
        }
        if (this.mBeginState == i10) {
            setProgress(0.0f);
        } else if (this.mEndState == i10) {
            setProgress(1.0f);
        } else {
            setTransition(i10, i10);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void loadLayoutDescription(int i10) {
        p.b bVar;
        if (i10 == 0) {
            this.mScene = null;
            return;
        }
        try {
            p pVar = new p(getContext(), this, i10);
            this.mScene = pVar;
            if (this.mCurrentState == -1) {
                this.mCurrentState = pVar.I();
                this.mBeginState = this.mScene.I();
                this.mEndState = this.mScene.s();
            }
            if (!isAttachedToWindow()) {
                this.mScene = null;
                return;
            }
            try {
                Display display = getDisplay();
                int i11 = 0;
                this.mPreviouseRotation = display == null ? 0 : display.getRotation();
                p pVar2 = this.mScene;
                if (pVar2 != null) {
                    androidx.constraintlayout.widget.b bVarN = pVar2.n(this.mCurrentState);
                    this.mScene.Z(this);
                    ArrayList<MotionHelper> arrayList = this.mDecoratorsHelpers;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        while (i11 < size) {
                            MotionHelper motionHelper = arrayList.get(i11);
                            i11++;
                            motionHelper.onFinishedMotionScene(this);
                        }
                    }
                    if (bVarN != null) {
                        bVarN.i(this);
                    }
                    this.mBeginState = this.mCurrentState;
                }
                onNewStateAttachHandlers();
                j jVar = this.mStateCache;
                if (jVar != null) {
                    if (this.mDelayedApply) {
                        post(new a());
                        return;
                    } else {
                        jVar.a();
                        return;
                    }
                }
                p pVar3 = this.mScene;
                if (pVar3 == null || (bVar = pVar3.f2024c) == null || bVar.x() != 4) {
                    return;
                }
                transitionToEnd();
                setState(TransitionState.SETUP);
                setState(TransitionState.MOVING);
            } catch (Exception e10) {
                throw new IllegalArgumentException("unable to parse MotionScene file", e10);
            }
        } catch (Exception e11) {
            throw new IllegalArgumentException("unable to parse MotionScene file", e11);
        }
    }

    int lookUpConstraintId(String str) {
        p pVar = this.mScene;
        if (pVar == null) {
            return 0;
        }
        return pVar.P(str);
    }

    protected h obtainVelocityTracker() {
        return i.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        p.b bVar;
        int i10;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            this.mPreviouseRotation = display.getRotation();
        }
        p pVar = this.mScene;
        if (pVar != null && (i10 = this.mCurrentState) != -1) {
            androidx.constraintlayout.widget.b bVarN = pVar.n(i10);
            this.mScene.Z(this);
            ArrayList<MotionHelper> arrayList = this.mDecoratorsHelpers;
            if (arrayList != null) {
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    MotionHelper motionHelper = arrayList.get(i11);
                    i11++;
                    motionHelper.onFinishedMotionScene(this);
                }
            }
            if (bVarN != null) {
                bVarN.i(this);
            }
            this.mBeginState = this.mCurrentState;
        }
        onNewStateAttachHandlers();
        j jVar = this.mStateCache;
        if (jVar != null) {
            if (this.mDelayedApply) {
                post(new d());
                return;
            } else {
                jVar.a();
                return;
            }
        }
        p pVar2 = this.mScene;
        if (pVar2 == null || (bVar = pVar2.f2024c) == null || bVar.x() != 4) {
            return;
        }
        transitionToEnd();
        setState(TransitionState.SETUP);
        setState(TransitionState.MOVING);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        q qVarB;
        int iQ;
        RectF rectFP;
        p pVar = this.mScene;
        if (pVar != null && this.mInteractionEnabled) {
            t tVar = pVar.f2039r;
            if (tVar != null) {
                tVar.j(motionEvent);
            }
            p.b bVar = this.mScene.f2024c;
            if (bVar != null && bVar.C() && (qVarB = bVar.B()) != null && ((motionEvent.getAction() != 0 || (rectFP = qVarB.p(this, new RectF())) == null || rectFP.contains(motionEvent.getX(), motionEvent.getY())) && (iQ = qVarB.q()) != -1)) {
                View view = this.mRegionView;
                if (view == null || view.getId() != iQ) {
                    this.mRegionView = findViewById(iQ);
                }
                View view2 = this.mRegionView;
                if (view2 != null) {
                    this.mBoundsCheck.set(view2.getLeft(), this.mRegionView.getTop(), this.mRegionView.getRight(), this.mRegionView.getBottom());
                    if (this.mBoundsCheck.contains(motionEvent.getX(), motionEvent.getY()) && !handlesTouchEvent(this.mRegionView.getLeft(), this.mRegionView.getTop(), this.mRegionView, motionEvent)) {
                        return onTouchEvent(motionEvent);
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) throws Throwable {
        MotionLayout motionLayout;
        this.mInLayout = true;
        try {
            if (this.mScene == null) {
                super.onLayout(z10, i10, i11, i12, i13);
                this.mInLayout = false;
                return;
            }
            motionLayout = this;
            int i14 = i12 - i10;
            int i15 = i13 - i11;
            try {
                if (motionLayout.mLastLayoutWidth != i14 || motionLayout.mLastLayoutHeight != i15) {
                    rebuildScene();
                    evaluate(true);
                }
                motionLayout.mLastLayoutWidth = i14;
                motionLayout.mLastLayoutHeight = i15;
                motionLayout.mOldWidth = i14;
                motionLayout.mOldHeight = i15;
                motionLayout.mInLayout = false;
                return;
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            motionLayout = this;
        }
        Throwable th3 = th;
        motionLayout.mInLayout = false;
        throw th3;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.mScene == null) {
            super.onMeasure(i10, i11);
            return;
        }
        boolean z10 = false;
        boolean z11 = (this.mLastWidthMeasureSpec == i10 && this.mLastHeightMeasureSpec == i11) ? false : true;
        if (this.mNeedsFireTransitionCompleted) {
            this.mNeedsFireTransitionCompleted = false;
            onNewStateAttachHandlers();
            processTransitionCompleted();
            z11 = true;
        }
        if (this.mDirtyHierarchy) {
            z11 = true;
        }
        this.mLastWidthMeasureSpec = i10;
        this.mLastHeightMeasureSpec = i11;
        int I = this.mScene.I();
        int iS = this.mScene.s();
        if ((z11 || this.mModel.f(I, iS)) && this.mBeginState != -1) {
            super.onMeasure(i10, i11);
            this.mModel.e(this.mLayoutWidget, this.mScene.n(I), this.mScene.n(iS));
            this.mModel.h();
            this.mModel.i(I, iS);
        } else {
            if (z11) {
                super.onMeasure(i10, i11);
            }
            z10 = true;
        }
        if (this.mMeasureDuringTransition || z10) {
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int iY = this.mLayoutWidget.Y() + getPaddingLeft() + getPaddingRight();
            int iZ = this.mLayoutWidget.z() + paddingTop;
            int i12 = this.mWidthMeasureMode;
            if (i12 == Integer.MIN_VALUE || i12 == 0) {
                int i13 = this.mStartWrapWidth;
                iY = (int) (i13 + (this.mPostInterpolationPosition * (this.mEndWrapWidth - i13)));
                requestLayout();
            }
            int i14 = this.mHeightMeasureMode;
            if (i14 == Integer.MIN_VALUE || i14 == 0) {
                int i15 = this.mStartWrapHeight;
                iZ = (int) (i15 + (this.mPostInterpolationPosition * (this.mEndWrapHeight - i15)));
                requestLayout();
            }
            setMeasuredDimension(iY, iZ);
        }
        evaluateLayout();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    @Override // q0.e0
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr, int i12) {
        p.b bVar;
        q qVarB;
        int iQ;
        p pVar = this.mScene;
        if (pVar == null || (bVar = pVar.f2024c) == null || !bVar.C()) {
            return;
        }
        int i13 = -1;
        if (!bVar.C() || (qVarB = bVar.B()) == null || (iQ = qVarB.q()) == -1 || view.getId() == iQ) {
            if (pVar.z()) {
                q qVarB2 = bVar.B();
                if (qVarB2 != null && (qVarB2.e() & 4) != 0) {
                    i13 = i11;
                }
                float f10 = this.mTransitionPosition;
                if ((f10 == 1.0f || f10 == 0.0f) && view.canScrollVertically(i13)) {
                    return;
                }
            }
            if (bVar.B() != null && (bVar.B().e() & 1) != 0) {
                float fA = pVar.A(i10, i11);
                float f11 = this.mTransitionLastPosition;
                if ((f11 <= 0.0f && fA < 0.0f) || (f11 >= 1.0f && fA > 0.0f)) {
                    view.setNestedScrollingEnabled(false);
                    view.post(new c(view));
                    return;
                }
            }
            float f12 = this.mTransitionPosition;
            long nanoTime = getNanoTime();
            float f13 = i10;
            this.mScrollTargetDX = f13;
            float f14 = i11;
            this.mScrollTargetDY = f14;
            this.mScrollTargetDT = (float) ((nanoTime - this.mScrollTargetTime) * 1.0E-9d);
            this.mScrollTargetTime = nanoTime;
            pVar.V(f13, f14);
            if (f12 != this.mTransitionPosition) {
                iArr[0] = i10;
                iArr[1] = i11;
            }
            evaluate(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.mUndergoingMotion = true;
        }
    }

    @Override // q0.e0
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14) {
    }

    @Override // q0.e0
    public void onNestedScrollAccepted(View view, View view2, int i10, int i11) {
        this.mScrollTargetTime = getNanoTime();
        this.mScrollTargetDT = 0.0f;
        this.mScrollTargetDX = 0.0f;
        this.mScrollTargetDY = 0.0f;
    }

    void onNewStateAttachHandlers() {
        p pVar = this.mScene;
        if (pVar == null) {
            return;
        }
        if (pVar.h(this, this.mCurrentState)) {
            requestLayout();
            return;
        }
        int i10 = this.mCurrentState;
        if (i10 != -1) {
            this.mScene.f(this, i10);
        }
        if (this.mScene.h0()) {
            this.mScene.f0();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        p pVar = this.mScene;
        if (pVar != null) {
            pVar.c0(isRtl());
        }
    }

    @Override // q0.e0
    public boolean onStartNestedScroll(View view, View view2, int i10, int i11) {
        p.b bVar;
        p pVar = this.mScene;
        return (pVar == null || (bVar = pVar.f2024c) == null || bVar.B() == null || (this.mScene.f2024c.B().e() & 2) != 0) ? false : true;
    }

    @Override // q0.e0
    public void onStopNestedScroll(View view, int i10) {
        p pVar = this.mScene;
        if (pVar != null) {
            float f10 = this.mScrollTargetDT;
            if (f10 == 0.0f) {
                return;
            }
            pVar.W(this.mScrollTargetDX / f10, this.mScrollTargetDY / f10);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        p pVar = this.mScene;
        if (pVar == null || !this.mInteractionEnabled || !pVar.h0()) {
            return super.onTouchEvent(motionEvent);
        }
        p.b bVar = this.mScene.f2024c;
        if (bVar != null && !bVar.C()) {
            return super.onTouchEvent(motionEvent);
        }
        this.mScene.X(motionEvent, getCurrentState(), this);
        if (this.mScene.f2024c.D(4)) {
            return this.mScene.f2024c.B().r();
        }
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.mTransitionListeners == null) {
                this.mTransitionListeners = new CopyOnWriteArrayList<>();
            }
            this.mTransitionListeners.add(motionHelper);
            if (motionHelper.isUsedOnShow()) {
                if (this.mOnShowHelpers == null) {
                    this.mOnShowHelpers = new ArrayList<>();
                }
                this.mOnShowHelpers.add(motionHelper);
            }
            if (motionHelper.isUseOnHide()) {
                if (this.mOnHideHelpers == null) {
                    this.mOnHideHelpers = new ArrayList<>();
                }
                this.mOnHideHelpers.add(motionHelper);
            }
            if (motionHelper.isDecorator()) {
                if (this.mDecoratorsHelpers == null) {
                    this.mDecoratorsHelpers = new ArrayList<>();
                }
                this.mDecoratorsHelpers.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<MotionHelper> arrayList = this.mOnShowHelpers;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<MotionHelper> arrayList2 = this.mOnHideHelpers;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    protected void parseLayoutDescription(int i10) {
        this.mConstraintLayoutSpec = null;
    }

    @Deprecated
    public void rebuildMotion() {
        rebuildScene();
    }

    public void rebuildScene() {
        this.mModel.h();
        invalidate();
    }

    public boolean removeTransitionListener(k kVar) {
        CopyOnWriteArrayList<k> copyOnWriteArrayList = this.mTransitionListeners;
        if (copyOnWriteArrayList == null) {
            return false;
        }
        return copyOnWriteArrayList.remove(kVar);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        p pVar;
        p.b bVar;
        if (!this.mMeasureDuringTransition && this.mCurrentState == -1 && (pVar = this.mScene) != null && (bVar = pVar.f2024c) != null) {
            int iZ = bVar.z();
            if (iZ == 0) {
                return;
            }
            if (iZ == 2) {
                int childCount = getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    this.mFrameArrayList.get(getChildAt(i10)).z();
                }
                return;
            }
        }
        super.requestLayout();
    }

    public void rotateTo(int i10, int i11) {
        this.mInRotation = true;
        this.mPreRotateWidth = getWidth();
        this.mPreRotateHeight = getHeight();
        int rotation = getDisplay().getRotation();
        this.mRotatMode = (rotation + 1) % 4 <= (this.mPreviouseRotation + 1) % 4 ? 2 : 1;
        this.mPreviouseRotation = rotation;
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            a0.e eVar = this.mPreRotate.get(childAt);
            if (eVar == null) {
                eVar = new a0.e();
                this.mPreRotate.put(childAt, eVar);
            }
            eVar.a(childAt);
        }
        this.mBeginState = -1;
        this.mEndState = i10;
        this.mScene.d0(-1, i10);
        this.mModel.e(this.mLayoutWidget, null, this.mScene.n(this.mEndState));
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        invalidate();
        transitionToEnd(new b());
        if (i11 > 0) {
            this.mTransitionDuration = i11 / 1000.0f;
        }
    }

    public void scheduleTransitionTo(int i10) {
        if (getCurrentState() == -1) {
            transitionToState(i10);
            return;
        }
        int[] iArr = this.mScheduledTransitionTo;
        if (iArr == null) {
            this.mScheduledTransitionTo = new int[4];
        } else if (iArr.length <= this.mScheduledTransitions) {
            this.mScheduledTransitionTo = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.mScheduledTransitionTo;
        int i11 = this.mScheduledTransitions;
        this.mScheduledTransitions = i11 + 1;
        iArr2[i11] = i10;
    }

    public void setDebugMode(int i10) {
        this.mDebugPath = i10;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z10) {
        this.mDelayedApply = z10;
    }

    public void setInteractionEnabled(boolean z10) {
        this.mInteractionEnabled = z10;
    }

    public void setInterpolatedProgress(float f10) {
        if (this.mScene != null) {
            setState(TransitionState.MOVING);
            Interpolator interpolatorU = this.mScene.u();
            if (interpolatorU != null) {
                setProgress(interpolatorU.getInterpolation(f10));
                return;
            }
        }
        setProgress(f10);
    }

    public void setOnHide(float f10) {
        ArrayList<MotionHelper> arrayList = this.mOnHideHelpers;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.mOnHideHelpers.get(i10).setProgress(f10);
            }
        }
    }

    public void setOnShow(float f10) {
        ArrayList<MotionHelper> arrayList = this.mOnShowHelpers;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.mOnShowHelpers.get(i10).setProgress(f10);
            }
        }
    }

    public void setProgress(float f10, float f11) {
        if (!isAttachedToWindow()) {
            if (this.mStateCache == null) {
                this.mStateCache = new j();
            }
            this.mStateCache.e(f10);
            this.mStateCache.h(f11);
            return;
        }
        setProgress(f10);
        setState(TransitionState.MOVING);
        this.mLastVelocity = f11;
        if (f11 != 0.0f) {
            animateTo(f11 > 0.0f ? 1.0f : 0.0f);
        } else {
            if (f10 == 0.0f || f10 == 1.0f) {
                return;
            }
            animateTo(f10 > 0.5f ? 1.0f : 0.0f);
        }
    }

    public void setScene(p pVar) {
        this.mScene = pVar;
        pVar.c0(isRtl());
        rebuildScene();
    }

    void setStartState(int i10) {
        if (isAttachedToWindow()) {
            this.mCurrentState = i10;
            return;
        }
        if (this.mStateCache == null) {
            this.mStateCache = new j();
        }
        this.mStateCache.f(i10);
        this.mStateCache.d(i10);
    }

    void setState(TransitionState transitionState) {
        TransitionState transitionState2 = TransitionState.FINISHED;
        if (transitionState == transitionState2 && this.mCurrentState == -1) {
            return;
        }
        TransitionState transitionState3 = this.mTransitionState;
        this.mTransitionState = transitionState;
        TransitionState transitionState4 = TransitionState.MOVING;
        if (transitionState3 == transitionState4 && transitionState == transitionState4) {
            fireTransitionChange();
        }
        int iOrdinal = transitionState3.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2 && transitionState == transitionState2) {
                fireTransitionCompleted();
                return;
            }
            return;
        }
        if (transitionState == transitionState4) {
            fireTransitionChange();
        }
        if (transitionState == transitionState2) {
            fireTransitionCompleted();
        }
    }

    public void setTransition(int i10, int i11) {
        if (!isAttachedToWindow()) {
            if (this.mStateCache == null) {
                this.mStateCache = new j();
            }
            this.mStateCache.f(i10);
            this.mStateCache.d(i11);
            return;
        }
        p pVar = this.mScene;
        if (pVar != null) {
            this.mBeginState = i10;
            this.mEndState = i11;
            pVar.d0(i10, i11);
            this.mModel.e(this.mLayoutWidget, this.mScene.n(i10), this.mScene.n(i11));
            rebuildScene();
            this.mTransitionLastPosition = 0.0f;
            transitionToStart();
        }
    }

    public void setTransitionDuration(int i10) {
        p pVar = this.mScene;
        if (pVar == null) {
            return;
        }
        pVar.b0(i10);
    }

    public void setTransitionListener(k kVar) {
        this.mTransitionListener = kVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.mStateCache == null) {
            this.mStateCache = new j();
        }
        this.mStateCache.g(bundle);
        if (isAttachedToWindow()) {
            this.mStateCache.a();
        }
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return androidx.constraintlayout.motion.widget.a.c(context, this.mBeginState) + "->" + androidx.constraintlayout.motion.widget.a.c(context, this.mEndState) + " (pos:" + this.mTransitionLastPosition + " Dpos/Dt:" + this.mLastVelocity;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c6  */
    public void touchAnimateTo(int i10, float f10, float f11) {
        float f12;
        if (this.mScene == null || this.mTransitionLastPosition == f10) {
            return;
        }
        this.mTemporalInterpolator = true;
        this.mAnimationStartTime = getNanoTime();
        this.mTransitionDuration = this.mScene.r() / 1000.0f;
        this.mTransitionGoalPosition = f10;
        this.mInTransition = true;
        if (i10 == 0 || i10 == 1 || i10 == 2) {
            if (i10 != 1 || i10 == 7) {
                f12 = 0.0f;
            } else {
                if (i10 == 2 || i10 == 6) {
                    f10 = 1.0f;
                }
                f12 = f10;
            }
            if (this.mScene.m() == 0) {
                this.mStopLogic.b(this.mTransitionLastPosition, f12, f11, this.mTransitionDuration, this.mScene.x(), this.mScene.y());
            } else {
                this.mStopLogic.d(this.mTransitionLastPosition, f12, f11, this.mScene.E(), this.mScene.F(), this.mScene.D(), this.mScene.G(), this.mScene.C());
            }
            int i11 = this.mCurrentState;
            this.mTransitionGoalPosition = f12;
            this.mCurrentState = i11;
            this.mInterpolator = this.mStopLogic;
        } else if (i10 == 4) {
            this.mDecelerateLogic.b(f11, this.mTransitionLastPosition, this.mScene.x());
            this.mInterpolator = this.mDecelerateLogic;
        } else if (i10 != 5) {
            if (i10 == 6 || i10 == 7) {
                if (i10 != 1) {
                    f12 = 0.0f;
                } else {
                    f12 = 0.0f;
                }
                if (this.mScene.m() == 0) {
                    this.mStopLogic.b(this.mTransitionLastPosition, f12, f11, this.mTransitionDuration, this.mScene.x(), this.mScene.y());
                } else {
                    this.mStopLogic.d(this.mTransitionLastPosition, f12, f11, this.mScene.E(), this.mScene.F(), this.mScene.D(), this.mScene.G(), this.mScene.C());
                }
                int i12 = this.mCurrentState;
                this.mTransitionGoalPosition = f12;
                this.mCurrentState = i12;
                this.mInterpolator = this.mStopLogic;
            }
        } else if (willJump(f11, this.mTransitionLastPosition, this.mScene.x())) {
            this.mDecelerateLogic.b(f11, this.mTransitionLastPosition, this.mScene.x());
            this.mInterpolator = this.mDecelerateLogic;
        } else {
            this.mStopLogic.b(this.mTransitionLastPosition, f10, f11, this.mTransitionDuration, this.mScene.x(), this.mScene.y());
            this.mLastVelocity = 0.0f;
            int i13 = this.mCurrentState;
            this.mTransitionGoalPosition = f10;
            this.mCurrentState = i13;
            this.mInterpolator = this.mStopLogic;
        }
        this.mTransitionInstantly = false;
        this.mAnimationStartTime = getNanoTime();
        invalidate();
    }

    public void touchSpringTo(float f10, float f11) {
        if (this.mScene == null || this.mTransitionLastPosition == f10) {
            return;
        }
        this.mTemporalInterpolator = true;
        this.mAnimationStartTime = getNanoTime();
        this.mTransitionDuration = this.mScene.r() / 1000.0f;
        this.mTransitionGoalPosition = f10;
        this.mInTransition = true;
        this.mStopLogic.d(this.mTransitionLastPosition, f10, f11, this.mScene.E(), this.mScene.F(), this.mScene.D(), this.mScene.G(), this.mScene.C());
        int i10 = this.mCurrentState;
        this.mTransitionGoalPosition = f10;
        this.mCurrentState = i10;
        this.mInterpolator = this.mStopLogic;
        this.mTransitionInstantly = false;
        this.mAnimationStartTime = getNanoTime();
        invalidate();
    }

    public void transitionToEnd() {
        animateTo(1.0f);
        this.mOnComplete = null;
    }

    public void transitionToStart() {
        animateTo(0.0f);
    }

    public void transitionToState(int i10) {
        if (isAttachedToWindow()) {
            transitionToState(i10, -1, -1);
            return;
        }
        if (this.mStateCache == null) {
            this.mStateCache = new j();
        }
        this.mStateCache.d(i10);
    }

    public void updateState(int i10, androidx.constraintlayout.widget.b bVar) {
        p pVar = this.mScene;
        if (pVar != null) {
            pVar.a0(i10, bVar);
        }
        updateState();
        if (this.mCurrentState == i10) {
            bVar.i(this);
        }
    }

    public void updateStateAnimate(int i10, androidx.constraintlayout.widget.b bVar, int i11) {
        if (this.mScene != null && this.mCurrentState == i10) {
            int i12 = androidx.constraintlayout.widget.d.f2366b;
            updateState(i12, getConstraintSet(i10));
            setState(i12, -1, -1);
            updateState(i10, bVar);
            p.b bVar2 = new p.b(-1, this.mScene, i12, i10);
            bVar2.E(i11);
            setTransition(bVar2);
            transitionToEnd();
        }
    }

    public void viewTransition(int i10, View... viewArr) {
        p pVar = this.mScene;
        if (pVar != null) {
            pVar.i0(i10, viewArr);
        }
    }

    @Override // q0.f0
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (this.mUndergoingMotion || i10 != 0 || i11 != 0) {
            iArr[0] = iArr[0] + i12;
            iArr[1] = iArr[1] + i13;
        }
        this.mUndergoingMotion = false;
    }

    public void transitionToStart(Runnable runnable) {
        animateTo(0.0f);
        this.mOnComplete = runnable;
    }

    public void transitionToEnd(Runnable runnable) {
        animateTo(1.0f);
        this.mOnComplete = runnable;
    }

    public void transitionToState(int i10, int i11) {
        if (!isAttachedToWindow()) {
            if (this.mStateCache == null) {
                this.mStateCache = new j();
            }
            this.mStateCache.d(i10);
            return;
        }
        transitionToState(i10, -1, -1, i11);
    }

    public void updateState() {
        this.mModel.e(this.mLayoutWidget, this.mScene.n(this.mBeginState), this.mScene.n(this.mEndState));
        rebuildScene();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void setState(int i10, int i11, int i12) {
        setState(TransitionState.SETUP);
        this.mCurrentState = i10;
        this.mBeginState = -1;
        this.mEndState = -1;
        androidx.constraintlayout.widget.a aVar = this.mConstraintLayoutSpec;
        if (aVar != null) {
            aVar.d(i10, i11, i12);
            return;
        }
        p pVar = this.mScene;
        if (pVar != null) {
            pVar.n(i10).i(this);
        }
    }

    public void setProgress(float f10) {
        if (f10 >= 0.0f) {
            int i10 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
        }
        if (!isAttachedToWindow()) {
            if (this.mStateCache == null) {
                this.mStateCache = new j();
            }
            this.mStateCache.e(f10);
            return;
        }
        if (f10 <= 0.0f) {
            if (this.mTransitionLastPosition == 1.0f && this.mCurrentState == this.mEndState) {
                setState(TransitionState.MOVING);
            }
            this.mCurrentState = this.mBeginState;
            if (this.mTransitionLastPosition == 0.0f) {
                setState(TransitionState.FINISHED);
            }
        } else if (f10 >= 1.0f) {
            if (this.mTransitionLastPosition == 0.0f && this.mCurrentState == this.mBeginState) {
                setState(TransitionState.MOVING);
            }
            this.mCurrentState = this.mEndState;
            if (this.mTransitionLastPosition == 1.0f) {
                setState(TransitionState.FINISHED);
            }
        } else {
            this.mCurrentState = -1;
            setState(TransitionState.MOVING);
        }
        if (this.mScene == null) {
            return;
        }
        this.mTransitionInstantly = true;
        this.mTransitionGoalPosition = f10;
        this.mTransitionPosition = f10;
        this.mTransitionLastTime = -1L;
        this.mAnimationStartTime = -1L;
        this.mInterpolator = null;
        this.mInTransition = true;
        invalidate();
    }

    public void transitionToState(int i10, int i11, int i12) {
        transitionToState(i10, i11, i12, -1);
    }

    public void transitionToState(int i10, int i11, int i12, int i13) {
        androidx.constraintlayout.widget.g gVar;
        int iA;
        p pVar = this.mScene;
        if (pVar != null && (gVar = pVar.f2023b) != null && (iA = gVar.a(this.mCurrentState, i10, i11, i12)) != -1) {
            i10 = iA;
        }
        int i14 = this.mCurrentState;
        if (i14 == i10) {
            return;
        }
        if (this.mBeginState == i10) {
            animateTo(0.0f);
            if (i13 > 0) {
                this.mTransitionDuration = i13 / 1000.0f;
                return;
            }
            return;
        }
        if (this.mEndState == i10) {
            animateTo(1.0f);
            if (i13 > 0) {
                this.mTransitionDuration = i13 / 1000.0f;
                return;
            }
            return;
        }
        this.mEndState = i10;
        if (i14 != -1) {
            setTransition(i14, i10);
            animateTo(1.0f);
            this.mTransitionLastPosition = 0.0f;
            transitionToEnd();
            if (i13 > 0) {
                this.mTransitionDuration = i13 / 1000.0f;
                return;
            }
            return;
        }
        this.mTemporalInterpolator = false;
        this.mTransitionGoalPosition = 1.0f;
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mTransitionLastTime = getNanoTime();
        this.mAnimationStartTime = getNanoTime();
        this.mTransitionInstantly = false;
        this.mInterpolator = null;
        if (i13 == -1) {
            this.mTransitionDuration = this.mScene.r() / 1000.0f;
        }
        this.mBeginState = -1;
        this.mScene.d0(-1, this.mEndState);
        SparseArray sparseArray = new SparseArray();
        if (i13 == 0) {
            this.mTransitionDuration = this.mScene.r() / 1000.0f;
        } else if (i13 > 0) {
            this.mTransitionDuration = i13 / 1000.0f;
        }
        int childCount = getChildCount();
        this.mFrameArrayList.clear();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            this.mFrameArrayList.put(childAt, new m(childAt));
            sparseArray.put(childAt.getId(), this.mFrameArrayList.get(childAt));
        }
        this.mInTransition = true;
        this.mModel.e(this.mLayoutWidget, null, this.mScene.n(i10));
        rebuildScene();
        this.mModel.a();
        computeCurrentPositions();
        int width = getWidth();
        int height = getHeight();
        if (this.mDecoratorsHelpers != null) {
            for (int i16 = 0; i16 < childCount; i16++) {
                m mVar = this.mFrameArrayList.get(getChildAt(i16));
                if (mVar != null) {
                    this.mScene.v(mVar);
                }
            }
            ArrayList<MotionHelper> arrayList = this.mDecoratorsHelpers;
            int size = arrayList.size();
            int i17 = 0;
            while (i17 < size) {
                MotionHelper motionHelper = arrayList.get(i17);
                i17++;
                motionHelper.onPreSetup(this, this.mFrameArrayList);
            }
            for (int i18 = 0; i18 < childCount; i18++) {
                m mVar2 = this.mFrameArrayList.get(getChildAt(i18));
                if (mVar2 != null) {
                    mVar2.I(width, height, this.mTransitionDuration, getNanoTime());
                }
            }
        } else {
            for (int i19 = 0; i19 < childCount; i19++) {
                m mVar3 = this.mFrameArrayList.get(getChildAt(i19));
                if (mVar3 != null) {
                    this.mScene.v(mVar3);
                    mVar3.I(width, height, this.mTransitionDuration, getNanoTime());
                }
            }
        }
        float fH = this.mScene.H();
        if (fH != 0.0f) {
            float fMin = Float.MAX_VALUE;
            float fMax = -3.4028235E38f;
            for (int i20 = 0; i20 < childCount; i20++) {
                m mVar4 = this.mFrameArrayList.get(getChildAt(i20));
                float fO = mVar4.o() + mVar4.n();
                fMin = Math.min(fMin, fO);
                fMax = Math.max(fMax, fO);
            }
            for (int i21 = 0; i21 < childCount; i21++) {
                m mVar5 = this.mFrameArrayList.get(getChildAt(i21));
                float fN = mVar5.n();
                float fO2 = mVar5.o();
                mVar5.f1989o = 1.0f / (1.0f - fH);
                mVar5.f1988n = fH - ((((fN + fO2) - fMin) * fH) / (fMax - fMin));
            }
        }
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mInTransition = true;
        invalidate();
    }

    public void setTransition(int i10) {
        float f10;
        if (this.mScene != null) {
            p.b transition = getTransition(i10);
            this.mBeginState = transition.A();
            this.mEndState = transition.y();
            if (!isAttachedToWindow()) {
                if (this.mStateCache == null) {
                    this.mStateCache = new j();
                }
                this.mStateCache.f(this.mBeginState);
                this.mStateCache.d(this.mEndState);
                return;
            }
            int i11 = this.mCurrentState;
            if (i11 == this.mBeginState) {
                f10 = 0.0f;
            } else {
                f10 = i11 == this.mEndState ? 1.0f : Float.NaN;
            }
            this.mScene.e0(transition);
            this.mModel.e(this.mLayoutWidget, this.mScene.n(this.mBeginState), this.mScene.n(this.mEndState));
            rebuildScene();
            if (this.mTransitionLastPosition != f10) {
                if (f10 == 0.0f) {
                    endTrigger(true);
                    this.mScene.n(this.mBeginState).i(this);
                } else if (f10 == 1.0f) {
                    endTrigger(false);
                    this.mScene.n(this.mEndState).i(this);
                }
            }
            this.mTransitionLastPosition = Float.isNaN(f10) ? 0.0f : f10;
            if (Float.isNaN(f10)) {
                androidx.constraintlayout.motion.widget.a.b();
                transitionToStart();
            } else {
                setProgress(f10);
            }
        }
    }

    private void checkStructure(int i10, androidx.constraintlayout.widget.b bVar) {
        androidx.constraintlayout.motion.widget.a.c(getContext(), i10);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (bVar.w(childAt.getId()) == null) {
                androidx.constraintlayout.motion.widget.a.d(childAt);
            }
        }
        int[] iArrY = bVar.y();
        for (int i12 = 0; i12 < iArrY.length; i12++) {
            int i13 = iArrY[i12];
            androidx.constraintlayout.motion.widget.a.c(getContext(), i13);
            findViewById(iArrY[i12]);
            bVar.x(i13);
            bVar.D(i13);
        }
    }

    private void checkStructure(p.b bVar) {
        bVar.A();
        bVar.y();
    }

    protected void setTransition(p.b bVar) {
        this.mScene.e0(bVar);
        setState(TransitionState.SETUP);
        if (this.mCurrentState == this.mScene.s()) {
            this.mTransitionLastPosition = 1.0f;
            this.mTransitionPosition = 1.0f;
            this.mTransitionGoalPosition = 1.0f;
        } else {
            this.mTransitionLastPosition = 0.0f;
            this.mTransitionPosition = 0.0f;
            this.mTransitionGoalPosition = 0.0f;
        }
        this.mTransitionLastTime = bVar.D(1) ? -1L : getNanoTime();
        int I = this.mScene.I();
        int iS = this.mScene.s();
        if (I == this.mBeginState && iS == this.mEndState) {
            return;
        }
        this.mBeginState = I;
        this.mEndState = iS;
        this.mScene.d0(I, iS);
        this.mModel.e(this.mLayoutWidget, this.mScene.n(this.mBeginState), this.mScene.n(this.mEndState));
        this.mModel.i(this.mBeginState, this.mEndState);
        this.mModel.h();
        rebuildScene();
    }

    public MotionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mProgressInterpolator = null;
        this.mLastVelocity = 0.0f;
        this.mBeginState = -1;
        this.mCurrentState = -1;
        this.mEndState = -1;
        this.mLastWidthMeasureSpec = 0;
        this.mLastHeightMeasureSpec = 0;
        this.mInteractionEnabled = true;
        this.mFrameArrayList = new HashMap<>();
        this.mAnimationStartTime = 0L;
        this.mTransitionDuration = 1.0f;
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mTransitionGoalPosition = 0.0f;
        this.mInTransition = false;
        this.mIndirectTransition = false;
        this.mDebugPath = 0;
        this.mTemporalInterpolator = false;
        this.mStopLogic = new a0.b();
        this.mDecelerateLogic = new e();
        this.mFirstDown = true;
        this.mUndergoingMotion = false;
        this.mKeepAnimating = false;
        this.mOnShowHelpers = null;
        this.mOnHideHelpers = null;
        this.mDecoratorsHelpers = null;
        this.mTransitionListeners = null;
        this.mFrames = 0;
        this.mLastDrawTime = -1L;
        this.mLastFps = 0.0f;
        this.mListenerState = 0;
        this.mListenerPosition = 0.0f;
        this.mIsAnimating = false;
        this.mMeasureDuringTransition = false;
        this.mKeyCache = new w.d();
        this.mInLayout = false;
        this.mOnComplete = null;
        this.mScheduledTransitionTo = null;
        this.mScheduledTransitions = 0;
        this.mInRotation = false;
        this.mRotatMode = 0;
        this.mPreRotate = new HashMap<>();
        this.mTempRect = new Rect();
        this.mDelayedApply = false;
        this.mTransitionState = TransitionState.UNDEFINED;
        this.mModel = new g();
        this.mNeedsFireTransitionCompleted = false;
        this.mBoundsCheck = new RectF();
        this.mRegionView = null;
        this.mInverseMatrix = null;
        this.mTransitionCompleted = new ArrayList<>();
        init(attributeSet);
    }

    public MotionLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mProgressInterpolator = null;
        this.mLastVelocity = 0.0f;
        this.mBeginState = -1;
        this.mCurrentState = -1;
        this.mEndState = -1;
        this.mLastWidthMeasureSpec = 0;
        this.mLastHeightMeasureSpec = 0;
        this.mInteractionEnabled = true;
        this.mFrameArrayList = new HashMap<>();
        this.mAnimationStartTime = 0L;
        this.mTransitionDuration = 1.0f;
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mTransitionGoalPosition = 0.0f;
        this.mInTransition = false;
        this.mIndirectTransition = false;
        this.mDebugPath = 0;
        this.mTemporalInterpolator = false;
        this.mStopLogic = new a0.b();
        this.mDecelerateLogic = new e();
        this.mFirstDown = true;
        this.mUndergoingMotion = false;
        this.mKeepAnimating = false;
        this.mOnShowHelpers = null;
        this.mOnHideHelpers = null;
        this.mDecoratorsHelpers = null;
        this.mTransitionListeners = null;
        this.mFrames = 0;
        this.mLastDrawTime = -1L;
        this.mLastFps = 0.0f;
        this.mListenerState = 0;
        this.mListenerPosition = 0.0f;
        this.mIsAnimating = false;
        this.mMeasureDuringTransition = false;
        this.mKeyCache = new w.d();
        this.mInLayout = false;
        this.mOnComplete = null;
        this.mScheduledTransitionTo = null;
        this.mScheduledTransitions = 0;
        this.mInRotation = false;
        this.mRotatMode = 0;
        this.mPreRotate = new HashMap<>();
        this.mTempRect = new Rect();
        this.mDelayedApply = false;
        this.mTransitionState = TransitionState.UNDEFINED;
        this.mModel = new g();
        this.mNeedsFireTransitionCompleted = false;
        this.mBoundsCheck = new RectF();
        this.mRegionView = null;
        this.mInverseMatrix = null;
        this.mTransitionCompleted = new ArrayList<>();
        init(attributeSet);
    }
}
