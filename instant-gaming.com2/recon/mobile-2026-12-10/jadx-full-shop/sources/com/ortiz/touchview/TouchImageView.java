package com.ortiz.touchview;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import androidx.appcompat.widget.AppCompatImageView;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class TouchImageView extends AppCompatImageView {
    public static final float AUTOMATIC_MIN_ZOOM = -1.0f;
    public static final b Companion = new b(null);
    private static final int DEFAULT_ZOOM_TIME = 500;
    private static final float SUPER_MAX_MULTIPLIER = 1.25f;
    private static final float SUPER_MIN_MULTIPLIER = 0.75f;
    private float currentZoom;
    private com.ortiz.touchview.e delayedZoomVariables;
    private GestureDetector.OnDoubleTapListener doubleTapListener;
    private float doubleTapScale;
    private e fling;
    private float[] floatMatrix;
    private GestureDetector gestureDetector;
    private ImageActionState imageActionState;
    private boolean imageRenderedAtLeastOnce;
    private boolean isRotateImageToFitScreen;
    private boolean isZoomEnabled;
    private float matchViewHeight;
    private float matchViewWidth;
    private float maxScale;
    private boolean maxScaleIsSetByMultiplier;
    private float maxScaleMultiplier;
    private float minScale;
    private boolean onDrawReady;
    private int orientation;
    private FixedPixel orientationChangeFixedPixel;
    private boolean orientationJustChanged;
    private float prevMatchViewHeight;
    private float prevMatchViewWidth;
    private Matrix prevMatrix;
    private int prevViewHeight;
    private int prevViewWidth;
    private ScaleGestureDetector scaleDetector;
    private float superMaxScale;
    private float superMinScale;
    private com.ortiz.touchview.a touchCoordinatesListener;
    private com.ortiz.touchview.b touchImageViewListener;
    private Matrix touchMatrix;
    private ImageView.ScaleType touchScaleType;
    private float userSpecifiedMinScale;
    private View.OnTouchListener userTouchListener;
    private int viewHeight;
    private FixedPixel viewSizeChangeFixedPixel;
    private int viewWidth;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private OverScroller f12976a;

        public c(Context context) {
            this.f12976a = new OverScroller(context);
        }

        public final boolean a() {
            this.f12976a.computeScrollOffset();
            return this.f12976a.computeScrollOffset();
        }

        public final void b(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.f12976a.fling(i10, i11, i12, i13, i14, i15, i16, i17);
        }

        public final void c(boolean z10) {
            this.f12976a.forceFinished(z10);
        }

        public final int d() {
            return this.f12976a.getCurrX();
        }

        public final int e() {
            return this.f12976a.getCurrY();
        }

        public final boolean f() {
            return this.f12976a.isFinished();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f12978a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f12979c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f12980e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final float f12981h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final float f12982i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final boolean f12983j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final AccelerateDecelerateInterpolator f12984k = new AccelerateDecelerateInterpolator();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final PointF f12985l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final PointF f12986m;

        public d(float f10, float f11, float f12, boolean z10) {
            TouchImageView.this.setState(ImageActionState.ANIMATE_ZOOM);
            this.f12978a = System.currentTimeMillis();
            this.f12979c = TouchImageView.this.getCurrentZoom();
            this.f12980e = f10;
            this.f12983j = z10;
            PointF pointFTransformCoordTouchToBitmap = TouchImageView.this.transformCoordTouchToBitmap(f11, f12, false);
            float f13 = pointFTransformCoordTouchToBitmap.x;
            this.f12981h = f13;
            float f14 = pointFTransformCoordTouchToBitmap.y;
            this.f12982i = f14;
            this.f12985l = TouchImageView.this.transformCoordBitmapToTouch(f13, f14);
            this.f12986m = new PointF(TouchImageView.this.viewWidth / 2, TouchImageView.this.viewHeight / 2);
        }

        private final double a(float f10) {
            float f11 = this.f12979c;
            return (((double) f11) + (((double) f10) * ((double) (this.f12980e - f11)))) / ((double) TouchImageView.this.getCurrentZoom());
        }

        private final float b() {
            return this.f12984k.getInterpolation(Math.min(1.0f, (System.currentTimeMillis() - this.f12978a) / 500.0f));
        }

        private final void c(float f10) {
            PointF pointF = this.f12985l;
            float f11 = pointF.x;
            PointF pointF2 = this.f12986m;
            float f12 = f11 + ((pointF2.x - f11) * f10);
            float f13 = pointF.y;
            float f14 = f13 + (f10 * (pointF2.y - f13));
            PointF pointFTransformCoordBitmapToTouch = TouchImageView.this.transformCoordBitmapToTouch(this.f12981h, this.f12982i);
            TouchImageView.this.touchMatrix.postTranslate(f12 - pointFTransformCoordBitmapToTouch.x, f14 - pointFTransformCoordBitmapToTouch.y);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TouchImageView.this.getDrawable() == null) {
                TouchImageView.this.setState(ImageActionState.NONE);
                return;
            }
            float fB = b();
            TouchImageView.this.scaleImage(a(fB), this.f12981h, this.f12982i, this.f12983j);
            c(fB);
            TouchImageView.this.fixScaleTrans();
            TouchImageView touchImageView = TouchImageView.this;
            touchImageView.setImageMatrix(touchImageView.touchMatrix);
            TouchImageView.access$getTouchImageViewListener$p(TouchImageView.this);
            if (fB < 1.0f) {
                TouchImageView.this.compatPostOnAnimation(this);
            } else {
                TouchImageView.this.setState(ImageActionState.NONE);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c f12988a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f12989c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f12990e;

        public e(int i10, int i11) {
            int imageWidth;
            int i12;
            int imageHeight;
            int i13;
            TouchImageView.this.setState(ImageActionState.FLING);
            this.f12988a = TouchImageView.this.new c(TouchImageView.this.getContext());
            TouchImageView.this.touchMatrix.getValues(TouchImageView.this.floatMatrix);
            int imageWidth2 = (int) TouchImageView.this.floatMatrix[2];
            int i14 = (int) TouchImageView.this.floatMatrix[5];
            if (TouchImageView.this.isRotateImageToFitScreen && TouchImageView.this.orientationMismatch(TouchImageView.this.getDrawable())) {
                imageWidth2 -= (int) TouchImageView.this.getImageWidth();
            }
            int i15 = imageWidth2;
            if (TouchImageView.this.getImageWidth() > TouchImageView.this.viewWidth) {
                imageWidth = TouchImageView.this.viewWidth - ((int) TouchImageView.this.getImageWidth());
                i12 = 0;
            } else {
                imageWidth = i15;
                i12 = imageWidth;
            }
            if (TouchImageView.this.getImageHeight() > TouchImageView.this.viewHeight) {
                imageHeight = TouchImageView.this.viewHeight - ((int) TouchImageView.this.getImageHeight());
                i13 = 0;
            } else {
                imageHeight = i14;
                i13 = imageHeight;
            }
            this.f12988a.b(i15, i14, i10, i11, imageWidth, i12, imageHeight, i13);
            this.f12989c = i15;
            this.f12990e = i14;
        }

        public final void a() {
            TouchImageView.this.setState(ImageActionState.NONE);
            this.f12988a.c(true);
        }

        @Override // java.lang.Runnable
        public void run() {
            TouchImageView.access$getTouchImageViewListener$p(TouchImageView.this);
            if (!this.f12988a.f() && this.f12988a.a()) {
                int iD = this.f12988a.d();
                int iE = this.f12988a.e();
                int i10 = iD - this.f12989c;
                int i11 = iE - this.f12990e;
                this.f12989c = iD;
                this.f12990e = iE;
                TouchImageView.this.touchMatrix.postTranslate(i10, i11);
                TouchImageView.this.fixTrans();
                TouchImageView touchImageView = TouchImageView.this;
                touchImageView.setImageMatrix(touchImageView.touchMatrix);
                TouchImageView.this.compatPostOnAnimation(this);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class f extends GestureDetector.SimpleOnGestureListener {
        public f() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            boolean zOnDoubleTap = false;
            if (motionEvent != null && TouchImageView.this.isZoomEnabled()) {
                GestureDetector.OnDoubleTapListener onDoubleTapListener = TouchImageView.this.doubleTapListener;
                zOnDoubleTap = onDoubleTapListener != null ? onDoubleTapListener.onDoubleTap(motionEvent) : false;
                if (TouchImageView.this.imageActionState == ImageActionState.NONE) {
                    float doubleTapScale = TouchImageView.this.getDoubleTapScale() == 0.0f ? TouchImageView.this.maxScale : TouchImageView.this.getDoubleTapScale();
                    if (TouchImageView.this.getCurrentZoom() != TouchImageView.this.minScale) {
                        doubleTapScale = TouchImageView.this.minScale;
                    }
                    TouchImageView.this.compatPostOnAnimation(TouchImageView.this.new d(doubleTapScale, motionEvent.getX(), motionEvent.getY(), false));
                    return true;
                }
            }
            return zOnDoubleTap;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            GestureDetector.OnDoubleTapListener onDoubleTapListener = TouchImageView.this.doubleTapListener;
            if (onDoubleTapListener != null) {
                return onDoubleTapListener.onDoubleTapEvent(motionEvent);
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            e eVar = TouchImageView.this.fling;
            if (eVar != null) {
                eVar.a();
            }
            TouchImageView touchImageView = TouchImageView.this;
            e eVar2 = touchImageView.new e((int) f10, (int) f11);
            TouchImageView.this.compatPostOnAnimation(eVar2);
            touchImageView.fling = eVar2;
            return super.onFling(motionEvent, motionEvent2, f10, f11);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            TouchImageView.this.performLongClick();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            GestureDetector.OnDoubleTapListener onDoubleTapListener = TouchImageView.this.doubleTapListener;
            return onDoubleTapListener != null ? onDoubleTapListener.onSingleTapConfirmed(motionEvent) : TouchImageView.this.performClick();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class g implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final PointF f12993a = new PointF();

        public g() {
        }

        /* JADX WARN: Code duplicated, block: B:26:0x00c0  */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v10, MotionEvent event) {
            j.f(v10, "v");
            j.f(event, "event");
            if (TouchImageView.this.getDrawable() == null) {
                TouchImageView.this.setState(ImageActionState.NONE);
                return false;
            }
            if (TouchImageView.this.isZoomEnabled()) {
                TouchImageView.this.scaleDetector.onTouchEvent(event);
            }
            TouchImageView.this.gestureDetector.onTouchEvent(event);
            PointF pointF = new PointF(event.getX(), event.getY());
            ImageActionState imageActionState = TouchImageView.this.imageActionState;
            ImageActionState imageActionState2 = ImageActionState.NONE;
            if (imageActionState == imageActionState2 || TouchImageView.this.imageActionState == ImageActionState.DRAG || TouchImageView.this.imageActionState == ImageActionState.FLING) {
                int action = event.getAction();
                if (action == 0) {
                    this.f12993a.set(pointF);
                    e eVar = TouchImageView.this.fling;
                    if (eVar != null) {
                        eVar.a();
                    }
                    TouchImageView.this.setState(ImageActionState.DRAG);
                } else if (action == 1) {
                    TouchImageView.this.setState(imageActionState2);
                } else if (action != 2) {
                    if (action == 6) {
                        TouchImageView.this.setState(imageActionState2);
                    }
                } else if (TouchImageView.this.imageActionState == ImageActionState.DRAG) {
                    float f10 = pointF.x;
                    PointF pointF2 = this.f12993a;
                    float f11 = f10 - pointF2.x;
                    float f12 = pointF.y - pointF2.y;
                    TouchImageView touchImageView = TouchImageView.this;
                    float fixDragTrans = touchImageView.getFixDragTrans(f11, touchImageView.viewWidth, TouchImageView.this.getImageWidth());
                    TouchImageView touchImageView2 = TouchImageView.this;
                    TouchImageView.this.touchMatrix.postTranslate(fixDragTrans, touchImageView2.getFixDragTrans(f12, touchImageView2.viewHeight, TouchImageView.this.getImageHeight()));
                    TouchImageView.this.fixTrans();
                    this.f12993a.set(pointF.x, pointF.y);
                }
            }
            TouchImageView.access$getTouchCoordinatesListener$p(TouchImageView.this);
            TouchImageView touchImageView3 = TouchImageView.this;
            touchImageView3.setImageMatrix(touchImageView3.touchMatrix);
            View.OnTouchListener onTouchListener = TouchImageView.this.userTouchListener;
            if (onTouchListener != null) {
                onTouchListener.onTouch(v10, event);
            }
            TouchImageView.access$getTouchImageViewListener$p(TouchImageView.this);
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class h extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public h() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector detector) {
            j.f(detector, "detector");
            TouchImageView.this.scaleImage(detector.getScaleFactor(), detector.getFocusX(), detector.getFocusY(), true);
            TouchImageView.access$getTouchImageViewListener$p(TouchImageView.this);
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector detector) {
            j.f(detector, "detector");
            TouchImageView.this.setState(ImageActionState.ZOOM);
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector detector) {
            j.f(detector, "detector");
            super.onScaleEnd(detector);
            TouchImageView.this.setState(ImageActionState.NONE);
            float currentZoom = TouchImageView.this.getCurrentZoom();
            boolean z10 = true;
            if (TouchImageView.this.getCurrentZoom() > TouchImageView.this.maxScale) {
                currentZoom = TouchImageView.this.maxScale;
            } else if (TouchImageView.this.getCurrentZoom() < TouchImageView.this.minScale) {
                currentZoom = TouchImageView.this.minScale;
            } else {
                z10 = false;
            }
            float f10 = currentZoom;
            if (z10) {
                TouchImageView touchImageView = TouchImageView.this;
                TouchImageView.this.compatPostOnAnimation(touchImageView.new d(f10, touchImageView.viewWidth / 2, TouchImageView.this.viewHeight / 2, true));
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public /* synthetic */ class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12996a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            iArr[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            iArr[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            iArr[ImageView.ScaleType.FIT_START.ordinal()] = 5;
            iArr[ImageView.ScaleType.FIT_END.ordinal()] = 6;
            iArr[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            f12996a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TouchImageView(Context context) {
        this(context, null, 0, 6, null);
        j.f(context, "context");
    }

    public static final /* synthetic */ com.ortiz.touchview.a access$getTouchCoordinatesListener$p(TouchImageView touchImageView) {
        touchImageView.getClass();
        return null;
    }

    public static final /* synthetic */ com.ortiz.touchview.b access$getTouchImageViewListener$p(TouchImageView touchImageView) {
        touchImageView.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void compatPostOnAnimation(Runnable runnable) {
        postOnAnimation(runnable);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ff  */
    private final void fitImageToView() {
        FixedPixel fixedPixel = this.orientationJustChanged ? this.orientationChangeFixedPixel : this.viewSizeChangeFixedPixel;
        this.orientationJustChanged = false;
        Drawable drawable = getDrawable();
        if (drawable == null || drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0 || this.touchMatrix == null || this.prevMatrix == null) {
            return;
        }
        if (this.userSpecifiedMinScale == -1.0f) {
            setMinZoom(-1.0f);
            float f10 = this.currentZoom;
            float f11 = this.minScale;
            if (f10 < f11) {
                this.currentZoom = f11;
            }
        }
        int drawableWidth = getDrawableWidth(drawable);
        int drawableHeight = getDrawableHeight(drawable);
        float f12 = drawableWidth;
        float fMax = this.viewWidth / f12;
        float f13 = drawableHeight;
        float f14 = this.viewHeight / f13;
        ImageView.ScaleType scaleType = this.touchScaleType;
        switch (scaleType == null ? -1 : i.f12996a[scaleType.ordinal()]) {
            case 1:
                fMax = 1.0f;
                break;
            case 2:
                fMax = Math.max(fMax, f14);
                break;
            case 3:
                float fMin = Math.min(1.0f, Math.min(fMax, f14));
                fMax = Math.min(fMin, fMin);
                break;
            case 4:
            case 5:
            case 6:
                fMax = Math.min(fMax, f14);
                break;
            default:
                int i10 = this.viewWidth;
                float f15 = i10 - (fMax * f12);
                int i11 = this.viewHeight;
                float f16 = i11 - (f14 * f13);
                this.matchViewWidth = i10 - f15;
                this.matchViewHeight = i11 - f16;
                if (!isZoomed() || this.imageRenderedAtLeastOnce) {
                    if (this.prevMatchViewWidth != 0.0f || this.prevMatchViewHeight == 0.0f) {
                        savePreviousImageValues();
                    }
                    this.prevMatrix.getValues(this.floatMatrix);
                    float[] fArr = this.floatMatrix;
                    float f17 = this.matchViewWidth / f12;
                    float f18 = this.currentZoom;
                    fArr[0] = f17 * f18;
                    fArr[4] = (this.matchViewHeight / f13) * f18;
                    float f19 = fArr[2];
                    float f20 = fArr[5];
                    this.floatMatrix[2] = newTranslationAfterChange(f19, this.prevMatchViewWidth * f18, getImageWidth(), this.prevViewWidth, this.viewWidth, drawableWidth, fixedPixel);
                    this.floatMatrix[5] = newTranslationAfterChange(f20, this.currentZoom * this.prevMatchViewHeight, getImageHeight(), this.prevViewHeight, this.viewHeight, drawableHeight, fixedPixel);
                    this.touchMatrix.setValues(this.floatMatrix);
                } else {
                    if (this.isRotateImageToFitScreen && orientationMismatch(drawable)) {
                        this.touchMatrix.setRotate(90.0f);
                        this.touchMatrix.postTranslate(f12, 0.0f);
                        this.touchMatrix.postScale(fMax, f14);
                    } else {
                        this.touchMatrix.setScale(fMax, f14);
                    }
                    ImageView.ScaleType scaleType2 = this.touchScaleType;
                    int i12 = scaleType2 == null ? -1 : i.f12996a[scaleType2.ordinal()];
                    if (i12 == 5) {
                        this.touchMatrix.postTranslate(0.0f, 0.0f);
                    } else if (i12 != 6) {
                        float f21 = 2;
                        this.touchMatrix.postTranslate(f15 / f21, f16 / f21);
                    } else {
                        this.touchMatrix.postTranslate(f15, f16);
                    }
                    this.currentZoom = 1.0f;
                }
                fixTrans();
                setImageMatrix(this.touchMatrix);
        }
        f14 = fMax;
        int i13 = this.viewWidth;
        float f110 = i13 - (fMax * f12);
        int i14 = this.viewHeight;
        float f111 = i14 - (f14 * f13);
        this.matchViewWidth = i13 - f110;
        this.matchViewHeight = i14 - f111;
        if (isZoomed()) {
            if (this.prevMatchViewWidth != 0.0f) {
                savePreviousImageValues();
            } else {
                savePreviousImageValues();
            }
            this.prevMatrix.getValues(this.floatMatrix);
            float[] fArr2 = this.floatMatrix;
            float f112 = this.matchViewWidth / f12;
            float f113 = this.currentZoom;
            fArr2[0] = f112 * f113;
            fArr2[4] = (this.matchViewHeight / f13) * f113;
            float f114 = fArr2[2];
            float f22 = fArr2[5];
            this.floatMatrix[2] = newTranslationAfterChange(f114, this.prevMatchViewWidth * f113, getImageWidth(), this.prevViewWidth, this.viewWidth, drawableWidth, fixedPixel);
            this.floatMatrix[5] = newTranslationAfterChange(f22, this.currentZoom * this.prevMatchViewHeight, getImageHeight(), this.prevViewHeight, this.viewHeight, drawableHeight, fixedPixel);
            this.touchMatrix.setValues(this.floatMatrix);
        } else {
            if (this.prevMatchViewWidth != 0.0f) {
                savePreviousImageValues();
            } else {
                savePreviousImageValues();
            }
            this.prevMatrix.getValues(this.floatMatrix);
            float[] fArr3 = this.floatMatrix;
            float f115 = this.matchViewWidth / f12;
            float f116 = this.currentZoom;
            fArr3[0] = f115 * f116;
            fArr3[4] = (this.matchViewHeight / f13) * f116;
            float f117 = fArr3[2];
            float f23 = fArr3[5];
            this.floatMatrix[2] = newTranslationAfterChange(f117, this.prevMatchViewWidth * f116, getImageWidth(), this.prevViewWidth, this.viewWidth, drawableWidth, fixedPixel);
            this.floatMatrix[5] = newTranslationAfterChange(f23, this.currentZoom * this.prevMatchViewHeight, getImageHeight(), this.prevViewHeight, this.viewHeight, drawableHeight, fixedPixel);
            this.touchMatrix.setValues(this.floatMatrix);
        }
        fixTrans();
        setImageMatrix(this.touchMatrix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fixScaleTrans() {
        fixTrans();
        this.touchMatrix.getValues(this.floatMatrix);
        float imageWidth = getImageWidth();
        int i10 = this.viewWidth;
        if (imageWidth < i10) {
            float imageWidth2 = (i10 - getImageWidth()) / 2;
            if (this.isRotateImageToFitScreen && orientationMismatch(getDrawable())) {
                imageWidth2 += getImageWidth();
            }
            this.floatMatrix[2] = imageWidth2;
        }
        float imageHeight = getImageHeight();
        int i11 = this.viewHeight;
        if (imageHeight < i11) {
            this.floatMatrix[5] = (i11 - getImageHeight()) / 2;
        }
        this.touchMatrix.setValues(this.floatMatrix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fixTrans() {
        this.touchMatrix.getValues(this.floatMatrix);
        float[] fArr = this.floatMatrix;
        this.touchMatrix.postTranslate(getFixTrans(fArr[2], this.viewWidth, getImageWidth(), (this.isRotateImageToFitScreen && orientationMismatch(getDrawable())) ? getImageWidth() : 0.0f), getFixTrans(fArr[5], this.viewHeight, getImageHeight(), 0.0f));
    }

    private final int getDrawableHeight(Drawable drawable) {
        if (orientationMismatch(drawable) && this.isRotateImageToFitScreen) {
            j.c(drawable);
            return drawable.getIntrinsicWidth();
        }
        j.c(drawable);
        return drawable.getIntrinsicHeight();
    }

    private final int getDrawableWidth(Drawable drawable) {
        if (orientationMismatch(drawable) && this.isRotateImageToFitScreen) {
            j.c(drawable);
            return drawable.getIntrinsicHeight();
        }
        j.c(drawable);
        return drawable.getIntrinsicWidth();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getFixDragTrans(float f10, float f11, float f12) {
        if (f12 <= f11) {
            return 0.0f;
        }
        return f10;
    }

    private final float getFixTrans(float f10, float f11, float f12, float f13) {
        float f14;
        if (f12 <= f11) {
            f14 = (f11 + f13) - f12;
        } else {
            f13 = (f11 + f13) - f12;
            f14 = f13;
        }
        if (f10 < f13) {
            return (-f10) + f13;
        }
        if (f10 > f14) {
            return (-f10) + f14;
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getImageHeight() {
        return this.matchViewHeight * this.currentZoom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getImageWidth() {
        return this.matchViewWidth * this.currentZoom;
    }

    private final float newTranslationAfterChange(float f10, float f11, float f12, int i10, int i11, int i12, FixedPixel fixedPixel) {
        float f13 = i11;
        float f14 = 0.5f;
        if (f12 < f13) {
            return (f13 - (i12 * this.floatMatrix[0])) * 0.5f;
        }
        if (f10 > 0.0f) {
            return -((f12 - f13) * 0.5f);
        }
        if (fixedPixel == FixedPixel.BOTTOM_RIGHT) {
            f14 = 1.0f;
        } else if (fixedPixel == FixedPixel.TOP_LEFT) {
            f14 = 0.0f;
        }
        return -(((((-f10) + (i10 * f14)) / f11) * f12) - (f13 * f14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean orientationMismatch(Drawable drawable) {
        boolean z10 = this.viewWidth > this.viewHeight;
        j.c(drawable);
        return z10 != (drawable.getIntrinsicWidth() > drawable.getIntrinsicHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scaleImage(double d10, float f10, float f11, boolean z10) {
        float f12;
        float f13;
        double d11;
        if (z10) {
            f12 = this.superMinScale;
            f13 = this.superMaxScale;
        } else {
            f12 = this.minScale;
            f13 = this.maxScale;
        }
        float f14 = this.currentZoom;
        float f15 = ((float) d10) * f14;
        this.currentZoom = f15;
        if (f15 <= f13) {
            if (f15 < f12) {
                this.currentZoom = f12;
                d11 = f12;
            }
            float f16 = (float) d10;
            this.touchMatrix.postScale(f16, f16, f10, f11);
            fixScaleTrans();
        }
        this.currentZoom = f13;
        d11 = f13;
        d10 = d11 / ((double) f14);
        float f17 = (float) d10;
        this.touchMatrix.postScale(f17, f17, f10, f11);
        fixScaleTrans();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setState(ImageActionState imageActionState) {
        this.imageActionState = imageActionState;
    }

    private final int setViewSize(int i10, int i11, int i12) {
        if (i10 != Integer.MIN_VALUE) {
            return i10 != 0 ? i11 : i12;
        }
        return Math.min(i12, i11);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i10) {
        this.touchMatrix.getValues(this.floatMatrix);
        float f10 = this.floatMatrix[2];
        if (getImageWidth() < this.viewWidth) {
            return false;
        }
        if (f10 < -1.0f || i10 >= 0) {
            return (Math.abs(f10) + ((float) this.viewWidth)) + ((float) 1) < getImageWidth() || i10 <= 0;
        }
        return false;
    }

    public final boolean canScrollHorizontallyFroyo(int i10) {
        return canScrollHorizontally(i10);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i10) {
        this.touchMatrix.getValues(this.floatMatrix);
        float f10 = this.floatMatrix[5];
        if (getImageHeight() < this.viewHeight) {
            return false;
        }
        if (f10 < -1.0f || i10 >= 0) {
            return (Math.abs(f10) + ((float) this.viewHeight)) + ((float) 1) < getImageHeight() || i10 <= 0;
        }
        return false;
    }

    public final float getCurrentZoom() {
        return this.currentZoom;
    }

    public final float getDoubleTapScale() {
        return this.doubleTapScale;
    }

    public final float getMaxZoom() {
        return this.maxScale;
    }

    public final float getMinZoom() {
        return this.minScale;
    }

    public final FixedPixel getOrientationChangeFixedPixel() {
        return this.orientationChangeFixedPixel;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        ImageView.ScaleType scaleType = this.touchScaleType;
        j.c(scaleType);
        return scaleType;
    }

    public final PointF getScrollPosition() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return new PointF(0.5f, 0.5f);
        }
        int drawableWidth = getDrawableWidth(drawable);
        int drawableHeight = getDrawableHeight(drawable);
        PointF pointFTransformCoordTouchToBitmap = transformCoordTouchToBitmap(this.viewWidth / 2.0f, this.viewHeight / 2.0f, true);
        pointFTransformCoordTouchToBitmap.x /= drawableWidth;
        pointFTransformCoordTouchToBitmap.y /= drawableHeight;
        return pointFTransformCoordTouchToBitmap;
    }

    public final FixedPixel getViewSizeChangeFixedPixel() {
        return this.viewSizeChangeFixedPixel;
    }

    public final RectF getZoomedRect() {
        if (this.touchScaleType == ImageView.ScaleType.FIT_XY) {
            throw new UnsupportedOperationException("getZoomedRect() not supported with FIT_XY");
        }
        PointF pointFTransformCoordTouchToBitmap = transformCoordTouchToBitmap(0.0f, 0.0f, true);
        PointF pointFTransformCoordTouchToBitmap2 = transformCoordTouchToBitmap(this.viewWidth, this.viewHeight, true);
        float drawableWidth = getDrawableWidth(getDrawable());
        float drawableHeight = getDrawableHeight(getDrawable());
        return new RectF(pointFTransformCoordTouchToBitmap.x / drawableWidth, pointFTransformCoordTouchToBitmap.y / drawableHeight, pointFTransformCoordTouchToBitmap2.x / drawableWidth, pointFTransformCoordTouchToBitmap2.y / drawableHeight);
    }

    public final boolean isZoomEnabled() {
        return this.isZoomEnabled;
    }

    public final boolean isZoomed() {
        return !(this.currentZoom == 1.0f);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        j.f(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        int i10 = getResources().getConfiguration().orientation;
        if (i10 != this.orientation) {
            this.orientationJustChanged = true;
            this.orientation = i10;
        }
        savePreviousImageValues();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        j.f(canvas, "canvas");
        this.onDrawReady = true;
        this.imageRenderedAtLeastOnce = true;
        com.ortiz.touchview.e eVar = this.delayedZoomVariables;
        if (eVar != null) {
            j.c(eVar);
            float fC = eVar.c();
            com.ortiz.touchview.e eVar2 = this.delayedZoomVariables;
            j.c(eVar2);
            float fA = eVar2.a();
            com.ortiz.touchview.e eVar3 = this.delayedZoomVariables;
            j.c(eVar3);
            float fB = eVar3.b();
            com.ortiz.touchview.e eVar4 = this.delayedZoomVariables;
            j.c(eVar4);
            setZoom(fC, fA, fB, eVar4.d());
            this.delayedZoomVariables = null;
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i10, int i11) {
        Drawable drawable = getDrawable();
        if (drawable == null || drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0) {
            setMeasuredDimension(0, 0);
            return;
        }
        int drawableWidth = getDrawableWidth(drawable);
        int drawableHeight = getDrawableHeight(drawable);
        int size = View.MeasureSpec.getSize(i10);
        int mode = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i11);
        int viewSize = setViewSize(mode, size, drawableWidth);
        int viewSize2 = setViewSize(mode2, size2, drawableHeight);
        if (!this.orientationJustChanged) {
            savePreviousImageValues();
        }
        setMeasuredDimension((viewSize - getPaddingLeft()) - getPaddingRight(), (viewSize2 - getPaddingTop()) - getPaddingBottom());
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        j.f(state, "state");
        if (!(state instanceof Bundle)) {
            super.onRestoreInstanceState(state);
            return;
        }
        Bundle bundle = (Bundle) state;
        this.currentZoom = bundle.getFloat("saveScale");
        float[] floatArray = bundle.getFloatArray("matrix");
        j.c(floatArray);
        this.floatMatrix = floatArray;
        this.prevMatrix.setValues(floatArray);
        this.prevMatchViewHeight = bundle.getFloat("matchViewHeight");
        this.prevMatchViewWidth = bundle.getFloat("matchViewWidth");
        this.prevViewHeight = bundle.getInt("viewHeight");
        this.prevViewWidth = bundle.getInt("viewWidth");
        this.imageRenderedAtLeastOnce = bundle.getBoolean("imageRendered");
        this.viewSizeChangeFixedPixel = (FixedPixel) bundle.getSerializable("viewSizeChangeFixedPixel");
        this.orientationChangeFixedPixel = (FixedPixel) bundle.getSerializable("orientationChangeFixedPixel");
        if (this.orientation != bundle.getInt("orientation")) {
            this.orientationJustChanged = true;
        }
        super.onRestoreInstanceState(bundle.getParcelable("instanceState"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("orientation", this.orientation);
        bundle.putFloat("saveScale", this.currentZoom);
        bundle.putFloat("matchViewHeight", this.matchViewHeight);
        bundle.putFloat("matchViewWidth", this.matchViewWidth);
        bundle.putInt("viewWidth", this.viewWidth);
        bundle.putInt("viewHeight", this.viewHeight);
        this.touchMatrix.getValues(this.floatMatrix);
        bundle.putFloatArray("matrix", this.floatMatrix);
        bundle.putBoolean("imageRendered", this.imageRenderedAtLeastOnce);
        bundle.putSerializable("viewSizeChangeFixedPixel", this.viewSizeChangeFixedPixel);
        bundle.putSerializable("orientationChangeFixedPixel", this.orientationChangeFixedPixel);
        return bundle;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.viewWidth = i10;
        this.viewHeight = i11;
        fitImageToView();
    }

    public final void resetZoom() {
        this.currentZoom = 1.0f;
        fitImageToView();
    }

    public final void resetZoomAnimated() {
        setZoomAnimated(1.0f, 0.5f, 0.5f);
    }

    public final void savePreviousImageValues() {
        if (this.viewHeight == 0 || this.viewWidth == 0) {
            return;
        }
        this.touchMatrix.getValues(this.floatMatrix);
        this.prevMatrix.setValues(this.floatMatrix);
        this.prevMatchViewHeight = this.matchViewHeight;
        this.prevMatchViewWidth = this.matchViewWidth;
        this.prevViewHeight = this.viewHeight;
        this.prevViewWidth = this.viewWidth;
    }

    public final void setDoubleTapScale(float f10) {
        this.doubleTapScale = f10;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.imageRenderedAtLeastOnce = false;
        super.setImageBitmap(bitmap);
        savePreviousImageValues();
        fitImageToView();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.imageRenderedAtLeastOnce = false;
        super.setImageDrawable(drawable);
        savePreviousImageValues();
        fitImageToView();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        this.imageRenderedAtLeastOnce = false;
        super.setImageResource(i10);
        savePreviousImageValues();
        fitImageToView();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        this.imageRenderedAtLeastOnce = false;
        super.setImageURI(uri);
        savePreviousImageValues();
        fitImageToView();
    }

    public final void setMaxZoom(float f10) {
        this.maxScale = f10;
        this.superMaxScale = f10 * SUPER_MAX_MULTIPLIER;
        this.maxScaleIsSetByMultiplier = false;
    }

    public final void setMaxZoomRatio(float f10) {
        this.maxScaleMultiplier = f10;
        float f11 = this.minScale * f10;
        this.maxScale = f11;
        this.superMaxScale = f11 * SUPER_MAX_MULTIPLIER;
        this.maxScaleIsSetByMultiplier = true;
    }

    public final void setMinZoom(float f10) {
        this.userSpecifiedMinScale = f10;
        if (f10 == -1.0f) {
            ImageView.ScaleType scaleType = this.touchScaleType;
            ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
            if (scaleType == scaleType2 || scaleType == ImageView.ScaleType.CENTER_CROP) {
                Drawable drawable = getDrawable();
                int drawableWidth = getDrawableWidth(drawable);
                int drawableHeight = getDrawableHeight(drawable);
                if (drawable != null && drawableWidth > 0 && drawableHeight > 0) {
                    float f11 = this.viewWidth / drawableWidth;
                    float f12 = this.viewHeight / drawableHeight;
                    this.minScale = this.touchScaleType == scaleType2 ? Math.min(f11, f12) : Math.min(f11, f12) / Math.max(f11, f12);
                }
            } else {
                this.minScale = 1.0f;
            }
        } else {
            this.minScale = f10;
        }
        if (this.maxScaleIsSetByMultiplier) {
            setMaxZoomRatio(this.maxScaleMultiplier);
        }
        this.superMinScale = this.minScale * SUPER_MIN_MULTIPLIER;
    }

    public final void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        j.f(onDoubleTapListener, "onDoubleTapListener");
        this.doubleTapListener = onDoubleTapListener;
    }

    public final void setOnTouchCoordinatesListener(com.ortiz.touchview.a onTouchCoordinatesListener) {
        j.f(onTouchCoordinatesListener, "onTouchCoordinatesListener");
    }

    public final void setOnTouchImageViewListener(com.ortiz.touchview.b onTouchImageViewListener) {
        j.f(onTouchImageViewListener, "onTouchImageViewListener");
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.userTouchListener = onTouchListener;
    }

    public final void setOrientationChangeFixedPixel(FixedPixel fixedPixel) {
        this.orientationChangeFixedPixel = fixedPixel;
    }

    public final void setRotateImageToFitScreen(boolean z10) {
        this.isRotateImageToFitScreen = z10;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType type) {
        j.f(type, "type");
        ImageView.ScaleType scaleType = ImageView.ScaleType.MATRIX;
        if (type == scaleType) {
            super.setScaleType(scaleType);
            return;
        }
        this.touchScaleType = type;
        if (this.onDrawReady) {
            setZoom(this);
        }
    }

    public final void setScrollPosition(float f10, float f11) {
        setZoom(this.currentZoom, f10, f11);
    }

    public final void setViewSizeChangeFixedPixel(FixedPixel fixedPixel) {
        this.viewSizeChangeFixedPixel = fixedPixel;
    }

    public final void setZoom(float f10) {
        setZoom(f10, 0.5f, 0.5f);
    }

    public final void setZoomAnimated(float f10, float f11, float f12) {
        setZoomAnimated(f10, f11, f12, 500);
    }

    public final void setZoomEnabled(boolean z10) {
        this.isZoomEnabled = z10;
    }

    protected final PointF transformCoordBitmapToTouch(float f10, float f11) {
        this.touchMatrix.getValues(this.floatMatrix);
        return new PointF(this.floatMatrix[2] + (getImageWidth() * (f10 / getDrawable().getIntrinsicWidth())), this.floatMatrix[5] + (getImageHeight() * (f11 / getDrawable().getIntrinsicHeight())));
    }

    protected final PointF transformCoordTouchToBitmap(float f10, float f11, boolean z10) {
        this.touchMatrix.getValues(this.floatMatrix);
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float[] fArr = this.floatMatrix;
        float f12 = fArr[2];
        float f13 = fArr[5];
        float imageWidth = ((f10 - f12) * intrinsicWidth) / getImageWidth();
        float imageHeight = ((f11 - f13) * intrinsicHeight) / getImageHeight();
        if (z10) {
            imageWidth = Math.min(Math.max(imageWidth, 0.0f), intrinsicWidth);
            imageHeight = Math.min(Math.max(imageHeight, 0.0f), intrinsicHeight);
        }
        return new PointF(imageWidth, imageHeight);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TouchImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.f(context, "context");
    }

    public final void setZoom(float f10, float f11, float f12) {
        setZoom(f10, f11, f12, this.touchScaleType);
    }

    public final void setZoomAnimated(float f10, float f11, float f12, int i10) {
        compatPostOnAnimation(new a(this, f10, new PointF(f11, f12), i10));
    }

    public /* synthetic */ TouchImageView(Context context, AttributeSet attributeSet, int i10, int i11, kotlin.jvm.internal.f fVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public final void setZoom(float f10, float f11, float f12, ImageView.ScaleType scaleType) {
        if (!this.onDrawReady) {
            this.delayedZoomVariables = new com.ortiz.touchview.e(f10, f11, f12, scaleType);
            return;
        }
        if (this.userSpecifiedMinScale == -1.0f) {
            setMinZoom(-1.0f);
            float f13 = this.currentZoom;
            float f14 = this.minScale;
            if (f13 < f14) {
                this.currentZoom = f14;
            }
        }
        if (scaleType != this.touchScaleType) {
            j.c(scaleType);
            setScaleType(scaleType);
        }
        resetZoom();
        scaleImage(f10, this.viewWidth / 2.0f, this.viewHeight / 2.0f, true);
        this.touchMatrix.getValues(this.floatMatrix);
        float[] fArr = this.floatMatrix;
        float f15 = this.viewWidth;
        float f16 = this.matchViewWidth;
        float f17 = 2;
        float f18 = f10 - 1;
        fArr[2] = ((f15 - f16) / f17) - ((f11 * f18) * f16);
        float f19 = this.viewHeight;
        float f20 = this.matchViewHeight;
        fArr[5] = ((f19 - f20) / f17) - ((f12 * f18) * f20);
        this.touchMatrix.setValues(fArr);
        fixTrans();
        savePreviousImageValues();
        setImageMatrix(this.touchMatrix);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        j.f(context, "context");
        FixedPixel fixedPixel = FixedPixel.CENTER;
        this.orientationChangeFixedPixel = fixedPixel;
        this.viewSizeChangeFixedPixel = fixedPixel;
        super.setClickable(true);
        this.orientation = getResources().getConfiguration().orientation;
        this.scaleDetector = new ScaleGestureDetector(context, new h());
        this.gestureDetector = new GestureDetector(context, new f());
        this.touchMatrix = new Matrix();
        this.prevMatrix = new Matrix();
        this.floatMatrix = new float[9];
        this.currentZoom = 1.0f;
        if (this.touchScaleType == null) {
            this.touchScaleType = ImageView.ScaleType.FIT_CENTER;
        }
        this.minScale = 1.0f;
        this.maxScale = 3.0f;
        this.superMinScale = 1.0f * SUPER_MIN_MULTIPLIER;
        this.superMaxScale = 3.0f * SUPER_MAX_MULTIPLIER;
        setImageMatrix(this.touchMatrix);
        setScaleType(ImageView.ScaleType.MATRIX);
        setState(ImageActionState.NONE);
        this.onDrawReady = false;
        super.setOnTouchListener(new g());
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, com.ortiz.touchview.d.S, i10, 0);
        j.e(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…chImageView, defStyle, 0)");
        try {
            if (!isInEditMode()) {
                this.isZoomEnabled = typedArrayObtainStyledAttributes.getBoolean(com.ortiz.touchview.d.T, true);
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void setZoomAnimated(float f10, float f11, float f12, int i10, com.ortiz.touchview.c cVar) {
        a aVar = new a(this, f10, new PointF(f11, f12), i10);
        aVar.b(cVar);
        compatPostOnAnimation(aVar);
    }

    public final void setZoomAnimated(float f10, float f11, float f12, com.ortiz.touchview.c cVar) {
        a aVar = new a(this, f10, new PointF(f11, f12), 500);
        aVar.b(cVar);
        compatPostOnAnimation(aVar);
    }

    public final void setZoom(TouchImageView imageSource) {
        j.f(imageSource, "imageSource");
        PointF scrollPosition = imageSource.getScrollPosition();
        setZoom(imageSource.currentZoom, scrollPosition.x, scrollPosition.y, imageSource.getScaleType());
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f12968a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f12969c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f12970e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final float f12971h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final PointF f12972i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final PointF f12973j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final LinearInterpolator f12974k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ TouchImageView f12975l;

        public a(TouchImageView touchImageView, float f10, PointF focus, int i10) {
            j.f(focus, "focus");
            this.f12975l = touchImageView;
            this.f12974k = new LinearInterpolator();
            touchImageView.setState(ImageActionState.ANIMATE_ZOOM);
            this.f12969c = System.currentTimeMillis();
            this.f12970e = touchImageView.getCurrentZoom();
            this.f12971h = f10;
            this.f12968a = i10;
            this.f12972i = touchImageView.getScrollPosition();
            this.f12973j = focus;
        }

        private final float a() {
            return this.f12974k.getInterpolation(Math.min(1.0f, (System.currentTimeMillis() - this.f12969c) / this.f12968a));
        }

        @Override // java.lang.Runnable
        public void run() {
            float fA = a();
            float f10 = this.f12970e;
            float f11 = f10 + ((this.f12971h - f10) * fA);
            PointF pointF = this.f12972i;
            float f12 = pointF.x;
            PointF pointF2 = this.f12973j;
            float f13 = f12 + ((pointF2.x - f12) * fA);
            float f14 = pointF.y;
            this.f12975l.setZoom(f11, f13, f14 + ((pointF2.y - f14) * fA));
            if (fA < 1.0f) {
                this.f12975l.compatPostOnAnimation(this);
            } else {
                this.f12975l.setState(ImageActionState.NONE);
            }
        }

        public final void b(com.ortiz.touchview.c cVar) {
        }
    }
}
