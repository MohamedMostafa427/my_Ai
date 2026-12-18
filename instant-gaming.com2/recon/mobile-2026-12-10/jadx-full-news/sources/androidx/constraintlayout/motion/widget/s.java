package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.Xml;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2100a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f2104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    g f2105f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    androidx.constraintlayout.widget.b.a f2106g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f2109j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f2110k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Context f2114o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2101b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2102c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2103d = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2107h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f2108i = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f2111l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f2112m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f2113n = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f2115p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f2116q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f2117r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f2118s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f2119t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f2120u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f2121v = -1;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements Interpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w.c f2122a;

        a(w.c cVar) {
            this.f2122a = cVar;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return (float) this.f2122a.a(f10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f2124a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f2125b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f2126c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        m f2127d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f2128e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f2129f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        t f2131h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Interpolator f2132i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f2134k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f2135l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        long f2136m;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f2138o;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        w.d f2130g = new w.d();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f2133j = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Rect f2137n = new Rect();

        b(t tVar, m mVar, int i10, int i11, int i12, Interpolator interpolator, int i13, int i14) {
            this.f2138o = false;
            this.f2131h = tVar;
            this.f2127d = mVar;
            this.f2128e = i10;
            this.f2129f = i11;
            long jNanoTime = System.nanoTime();
            this.f2126c = jNanoTime;
            this.f2136m = jNanoTime;
            this.f2131h.b(this);
            this.f2132i = interpolator;
            this.f2124a = i13;
            this.f2125b = i14;
            if (i12 == 3) {
                this.f2138o = true;
            }
            this.f2135l = i10 == 0 ? Float.MAX_VALUE : 1.0f / i10;
            a();
        }

        void a() {
            if (this.f2133j) {
                c();
            } else {
                b();
            }
        }

        void b() {
            long jNanoTime = System.nanoTime();
            long j10 = jNanoTime - this.f2136m;
            this.f2136m = jNanoTime;
            float f10 = this.f2134k + (((float) (j10 * 1.0E-6d)) * this.f2135l);
            this.f2134k = f10;
            if (f10 >= 1.0f) {
                this.f2134k = 1.0f;
            }
            Interpolator interpolator = this.f2132i;
            float interpolation = interpolator == null ? this.f2134k : interpolator.getInterpolation(this.f2134k);
            m mVar = this.f2127d;
            boolean zX = mVar.x(mVar.f1981b, interpolation, jNanoTime, this.f2130g);
            if (this.f2134k >= 1.0f) {
                if (this.f2124a != -1) {
                    this.f2127d.v().setTag(this.f2124a, Long.valueOf(System.nanoTime()));
                }
                if (this.f2125b != -1) {
                    this.f2127d.v().setTag(this.f2125b, null);
                }
                if (!this.f2138o) {
                    this.f2131h.i(this);
                }
            }
            if (this.f2134k < 1.0f || zX) {
                this.f2131h.f();
            }
        }

        void c() {
            long jNanoTime = System.nanoTime();
            long j10 = jNanoTime - this.f2136m;
            this.f2136m = jNanoTime;
            float f10 = this.f2134k - (((float) (j10 * 1.0E-6d)) * this.f2135l);
            this.f2134k = f10;
            if (f10 < 0.0f) {
                this.f2134k = 0.0f;
            }
            Interpolator interpolator = this.f2132i;
            float interpolation = interpolator == null ? this.f2134k : interpolator.getInterpolation(this.f2134k);
            m mVar = this.f2127d;
            boolean zX = mVar.x(mVar.f1981b, interpolation, jNanoTime, this.f2130g);
            if (this.f2134k <= 0.0f) {
                if (this.f2124a != -1) {
                    this.f2127d.v().setTag(this.f2124a, Long.valueOf(System.nanoTime()));
                }
                if (this.f2125b != -1) {
                    this.f2127d.v().setTag(this.f2125b, null);
                }
                this.f2131h.i(this);
            }
            if (this.f2134k > 0.0f || zX) {
                this.f2131h.f();
            }
        }

        public void d(int i10, float f10, float f11) {
            if (i10 == 1) {
                if (this.f2133j) {
                    return;
                }
                e(true);
            } else {
                if (i10 != 2) {
                    return;
                }
                this.f2127d.v().getHitRect(this.f2137n);
                if (this.f2137n.contains((int) f10, (int) f11) || this.f2133j) {
                    return;
                }
                e(true);
            }
        }

        void e(boolean z10) {
            int i10;
            this.f2133j = z10;
            if (z10 && (i10 = this.f2129f) != -1) {
                this.f2135l = i10 == 0 ? Float.MAX_VALUE : 1.0f / i10;
            }
            this.f2131h.f();
            this.f2136m = System.nanoTime();
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008f A[Catch: IOException | XmlPullParserException -> 0x009a, IOException | XmlPullParserException -> 0x009a, TryCatch #0 {IOException | XmlPullParserException -> 0x009a, blocks: (B:3:0x0026, B:11:0x0036, B:11:0x0036, B:33:0x0095, B:33:0x0095, B:14:0x0041, B:14:0x0041, B:15:0x0049, B:15:0x0049, B:32:0x008f, B:32:0x008f, B:17:0x004d, B:17:0x004d, B:22:0x005e, B:22:0x005e, B:20:0x0056, B:20:0x0056, B:23:0x0066, B:23:0x0066, B:25:0x006c, B:25:0x006c, B:26:0x0070, B:26:0x0070, B:28:0x0078, B:28:0x0078, B:29:0x0080, B:29:0x0080, B:31:0x0088, B:31:0x0088), top: B:37:0x0026 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    s(Context context, XmlPullParser xmlPullParser) {
        this.f2114o = context;
        try {
            int eventType = xmlPullParser.getEventType();
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case -1962203927:
                            if (!name.equals("ConstraintOverride")) {
                                androidx.constraintlayout.motion.widget.a.a();
                                xmlPullParser.getLineNumber();
                            } else {
                                this.f2106g = androidx.constraintlayout.widget.b.m(context, xmlPullParser);
                            }
                            break;
                        case -1239391468:
                            if (!name.equals("KeyFrameSet")) {
                                androidx.constraintlayout.motion.widget.a.a();
                                xmlPullParser.getLineNumber();
                            } else {
                                this.f2105f = new g(context, xmlPullParser);
                            }
                            break;
                        case 61998586:
                            if (!name.equals("ViewTransition")) {
                                androidx.constraintlayout.motion.widget.a.a();
                                xmlPullParser.getLineNumber();
                            } else {
                                l(context, xmlPullParser);
                            }
                            break;
                        case 366511058:
                            if (!name.equals("CustomMethod")) {
                                androidx.constraintlayout.motion.widget.a.a();
                                xmlPullParser.getLineNumber();
                            } else {
                                ConstraintAttribute.i(context, xmlPullParser, this.f2106g.f2277g);
                            }
                            break;
                        case 1791837707:
                            if (!name.equals("CustomAttribute")) {
                                androidx.constraintlayout.motion.widget.a.a();
                                xmlPullParser.getLineNumber();
                            } else {
                                ConstraintAttribute.i(context, xmlPullParser, this.f2106g.f2277g);
                            }
                            break;
                        default:
                            androidx.constraintlayout.motion.widget.a.a();
                            xmlPullParser.getLineNumber();
                            break;
                    }
                } else if (eventType == 3 && "ViewTransition".equals(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    public static /* synthetic */ void a(s sVar, View[] viewArr) {
        if (sVar.f2115p != -1) {
            for (View view : viewArr) {
                view.setTag(sVar.f2115p, Long.valueOf(System.nanoTime()));
            }
        }
        if (sVar.f2116q != -1) {
            for (View view2 : viewArr) {
                view2.setTag(sVar.f2116q, null);
            }
        }
    }

    private void l(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.e.pb);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == androidx.constraintlayout.widget.e.qb) {
                this.f2100a = typedArrayObtainStyledAttributes.getResourceId(index, this.f2100a);
            } else if (index == androidx.constraintlayout.widget.e.yb) {
                if (MotionLayout.IS_IN_EDIT_MODE) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f2109j);
                    this.f2109j = resourceId;
                    if (resourceId == -1) {
                        this.f2110k = typedArrayObtainStyledAttributes.getString(index);
                    }
                } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                    this.f2110k = typedArrayObtainStyledAttributes.getString(index);
                } else {
                    this.f2109j = typedArrayObtainStyledAttributes.getResourceId(index, this.f2109j);
                }
            } else if (index == androidx.constraintlayout.widget.e.zb) {
                this.f2101b = typedArrayObtainStyledAttributes.getInt(index, this.f2101b);
            } else if (index == androidx.constraintlayout.widget.e.Cb) {
                this.f2102c = typedArrayObtainStyledAttributes.getBoolean(index, this.f2102c);
            } else if (index == androidx.constraintlayout.widget.e.Ab) {
                this.f2103d = typedArrayObtainStyledAttributes.getInt(index, this.f2103d);
            } else if (index == androidx.constraintlayout.widget.e.ub) {
                this.f2107h = typedArrayObtainStyledAttributes.getInt(index, this.f2107h);
            } else if (index == androidx.constraintlayout.widget.e.Db) {
                this.f2108i = typedArrayObtainStyledAttributes.getInt(index, this.f2108i);
            } else if (index == androidx.constraintlayout.widget.e.Eb) {
                this.f2104e = typedArrayObtainStyledAttributes.getInt(index, this.f2104e);
            } else if (index == androidx.constraintlayout.widget.e.xb) {
                int i11 = typedArrayObtainStyledAttributes.peekValue(index).type;
                if (i11 == 1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    this.f2113n = resourceId2;
                    if (resourceId2 != -1) {
                        this.f2111l = -2;
                    }
                } else if (i11 == 3) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f2112m = string;
                    if (string == null || string.indexOf("/") <= 0) {
                        this.f2111l = -1;
                    } else {
                        this.f2113n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.f2111l = -2;
                    }
                } else {
                    this.f2111l = typedArrayObtainStyledAttributes.getInteger(index, this.f2111l);
                }
            } else if (index == androidx.constraintlayout.widget.e.Bb) {
                this.f2115p = typedArrayObtainStyledAttributes.getResourceId(index, this.f2115p);
            } else if (index == androidx.constraintlayout.widget.e.tb) {
                this.f2116q = typedArrayObtainStyledAttributes.getResourceId(index, this.f2116q);
            } else if (index == androidx.constraintlayout.widget.e.wb) {
                this.f2117r = typedArrayObtainStyledAttributes.getResourceId(index, this.f2117r);
            } else if (index == androidx.constraintlayout.widget.e.vb) {
                this.f2118s = typedArrayObtainStyledAttributes.getResourceId(index, this.f2118s);
            } else if (index == androidx.constraintlayout.widget.e.sb) {
                this.f2120u = typedArrayObtainStyledAttributes.getResourceId(index, this.f2120u);
            } else if (index == androidx.constraintlayout.widget.e.rb) {
                this.f2119t = typedArrayObtainStyledAttributes.getInteger(index, this.f2119t);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void o(p.b bVar, View view) {
        int i10 = this.f2107h;
        if (i10 != -1) {
            bVar.E(i10);
        }
        bVar.I(this.f2103d);
        bVar.G(this.f2111l, this.f2112m, this.f2113n);
        int id = view.getId();
        g gVar = this.f2105f;
        if (gVar != null) {
            ArrayList arrayListD = gVar.d(-1);
            g gVar2 = new g();
            int size = arrayListD.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayListD.get(i11);
                i11++;
                gVar2.c(((d) obj).clone().i(id));
            }
            bVar.t(gVar2);
        }
    }

    void b(t tVar, MotionLayout motionLayout, View view) {
        m mVar = new m(view);
        mVar.B(view);
        this.f2105f.a(mVar);
        mVar.I(motionLayout.getWidth(), motionLayout.getHeight(), this.f2107h, System.nanoTime());
        new b(tVar, mVar, this.f2107h, this.f2108i, this.f2101b, f(motionLayout.getContext()), this.f2115p, this.f2116q);
    }

    void c(t tVar, MotionLayout motionLayout, int i10, androidx.constraintlayout.widget.b bVar, final View... viewArr) {
        if (this.f2102c) {
            return;
        }
        int i11 = this.f2104e;
        if (i11 == 2) {
            b(tVar, motionLayout, viewArr[0]);
            return;
        }
        if (i11 == 1) {
            for (int i12 : motionLayout.getConstraintSetIds()) {
                if (i12 != i10) {
                    androidx.constraintlayout.widget.b constraintSet = motionLayout.getConstraintSet(i12);
                    for (View view : viewArr) {
                        androidx.constraintlayout.widget.b.a aVarW = constraintSet.w(view.getId());
                        androidx.constraintlayout.widget.b.a aVar = this.f2106g;
                        if (aVar != null) {
                            aVar.d(aVarW);
                            aVarW.f2277g.putAll(this.f2106g.f2277g);
                        }
                    }
                }
            }
        }
        androidx.constraintlayout.widget.b bVar2 = new androidx.constraintlayout.widget.b();
        bVar2.q(bVar);
        for (View view2 : viewArr) {
            androidx.constraintlayout.widget.b.a aVarW2 = bVar2.w(view2.getId());
            androidx.constraintlayout.widget.b.a aVar2 = this.f2106g;
            if (aVar2 != null) {
                aVar2.d(aVarW2);
                aVarW2.f2277g.putAll(this.f2106g.f2277g);
            }
        }
        motionLayout.updateState(i10, bVar2);
        int i13 = androidx.constraintlayout.widget.d.f2371b;
        motionLayout.updateState(i13, bVar);
        motionLayout.setState(i13, -1, -1);
        p.b bVar3 = new p.b(-1, motionLayout.mScene, i13, i10);
        for (View view3 : viewArr) {
            o(bVar3, view3);
        }
        motionLayout.setTransition(bVar3);
        motionLayout.transitionToEnd(new Runnable() { // from class: androidx.constraintlayout.motion.widget.r
            @Override // java.lang.Runnable
            public final void run() {
                s.a(this.f2098a, viewArr);
            }
        });
    }

    boolean d(View view) {
        int i10 = this.f2117r;
        boolean z10 = i10 == -1 || view.getTag(i10) != null;
        int i11 = this.f2118s;
        return z10 && (i11 == -1 || view.getTag(i11) == null);
    }

    int e() {
        return this.f2100a;
    }

    Interpolator f(Context context) {
        int i10 = this.f2111l;
        if (i10 == -2) {
            return AnimationUtils.loadInterpolator(context, this.f2113n);
        }
        if (i10 == -1) {
            return new a(w.c.c(this.f2112m));
        }
        if (i10 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i10 == 1) {
            return new AccelerateInterpolator();
        }
        if (i10 == 2) {
            return new DecelerateInterpolator();
        }
        if (i10 == 4) {
            return new BounceInterpolator();
        }
        if (i10 == 5) {
            return new OvershootInterpolator();
        }
        if (i10 != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    public int g() {
        return this.f2119t;
    }

    public int h() {
        return this.f2120u;
    }

    public int i() {
        return this.f2101b;
    }

    boolean j() {
        return !this.f2102c;
    }

    boolean k(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if ((this.f2109j == -1 && this.f2110k == null) || !d(view)) {
            return false;
        }
        if (view.getId() == this.f2109j) {
            return true;
        }
        return this.f2110k != null && (view.getLayoutParams() instanceof ConstraintLayout.b) && (str = ((ConstraintLayout.b) view.getLayoutParams()).f2188c0) != null && str.matches(this.f2110k);
    }

    void m(boolean z10) {
        this.f2102c = !z10;
    }

    boolean n(int i10) {
        int i11 = this.f2101b;
        if (i11 == 1) {
            return i10 == 0;
        }
        if (i11 == 2) {
            return i10 == 1;
        }
        return i11 == 3 && i10 == 0;
    }

    public String toString() {
        return "ViewTransition(" + androidx.constraintlayout.motion.widget.a.c(this.f2114o, this.f2100a) + ")";
    }
}
