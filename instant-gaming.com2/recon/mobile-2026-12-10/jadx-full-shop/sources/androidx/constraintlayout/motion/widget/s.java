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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2095a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f2099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    g f2100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    androidx.constraintlayout.widget.b.a f2101g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f2104j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f2105k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Context f2109o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2096b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2097c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2098d = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2102h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f2103i = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f2106l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f2107m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f2108n = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f2110p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f2111q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f2112r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f2113s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f2114t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f2115u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f2116v = -1;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements Interpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w.c f2117a;

        a(w.c cVar) {
            this.f2117a = cVar;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return (float) this.f2117a.a(f10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f2119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f2120b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f2121c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        m f2122d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f2123e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f2124f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        t f2126h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Interpolator f2127i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f2129k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f2130l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        long f2131m;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f2133o;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        w.d f2125g = new w.d();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f2128j = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Rect f2132n = new Rect();

        b(t tVar, m mVar, int i10, int i11, int i12, Interpolator interpolator, int i13, int i14) {
            this.f2133o = false;
            this.f2126h = tVar;
            this.f2122d = mVar;
            this.f2123e = i10;
            this.f2124f = i11;
            long jNanoTime = System.nanoTime();
            this.f2121c = jNanoTime;
            this.f2131m = jNanoTime;
            this.f2126h.b(this);
            this.f2127i = interpolator;
            this.f2119a = i13;
            this.f2120b = i14;
            if (i12 == 3) {
                this.f2133o = true;
            }
            this.f2130l = i10 == 0 ? Float.MAX_VALUE : 1.0f / i10;
            a();
        }

        void a() {
            if (this.f2128j) {
                c();
            } else {
                b();
            }
        }

        void b() {
            long jNanoTime = System.nanoTime();
            long j10 = jNanoTime - this.f2131m;
            this.f2131m = jNanoTime;
            float f10 = this.f2129k + (((float) (j10 * 1.0E-6d)) * this.f2130l);
            this.f2129k = f10;
            if (f10 >= 1.0f) {
                this.f2129k = 1.0f;
            }
            Interpolator interpolator = this.f2127i;
            float interpolation = interpolator == null ? this.f2129k : interpolator.getInterpolation(this.f2129k);
            m mVar = this.f2122d;
            boolean zX = mVar.x(mVar.f1976b, interpolation, jNanoTime, this.f2125g);
            if (this.f2129k >= 1.0f) {
                if (this.f2119a != -1) {
                    this.f2122d.v().setTag(this.f2119a, Long.valueOf(System.nanoTime()));
                }
                if (this.f2120b != -1) {
                    this.f2122d.v().setTag(this.f2120b, null);
                }
                if (!this.f2133o) {
                    this.f2126h.i(this);
                }
            }
            if (this.f2129k < 1.0f || zX) {
                this.f2126h.f();
            }
        }

        void c() {
            long jNanoTime = System.nanoTime();
            long j10 = jNanoTime - this.f2131m;
            this.f2131m = jNanoTime;
            float f10 = this.f2129k - (((float) (j10 * 1.0E-6d)) * this.f2130l);
            this.f2129k = f10;
            if (f10 < 0.0f) {
                this.f2129k = 0.0f;
            }
            Interpolator interpolator = this.f2127i;
            float interpolation = interpolator == null ? this.f2129k : interpolator.getInterpolation(this.f2129k);
            m mVar = this.f2122d;
            boolean zX = mVar.x(mVar.f1976b, interpolation, jNanoTime, this.f2125g);
            if (this.f2129k <= 0.0f) {
                if (this.f2119a != -1) {
                    this.f2122d.v().setTag(this.f2119a, Long.valueOf(System.nanoTime()));
                }
                if (this.f2120b != -1) {
                    this.f2122d.v().setTag(this.f2120b, null);
                }
                this.f2126h.i(this);
            }
            if (this.f2129k > 0.0f || zX) {
                this.f2126h.f();
            }
        }

        public void d(int i10, float f10, float f11) {
            if (i10 == 1) {
                if (this.f2128j) {
                    return;
                }
                e(true);
            } else {
                if (i10 != 2) {
                    return;
                }
                this.f2122d.v().getHitRect(this.f2132n);
                if (this.f2132n.contains((int) f10, (int) f11) || this.f2128j) {
                    return;
                }
                e(true);
            }
        }

        void e(boolean z10) {
            int i10;
            this.f2128j = z10;
            if (z10 && (i10 = this.f2124f) != -1) {
                this.f2130l = i10 == 0 ? Float.MAX_VALUE : 1.0f / i10;
            }
            this.f2126h.f();
            this.f2131m = System.nanoTime();
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008f A[Catch: IOException | XmlPullParserException -> 0x009a, IOException | XmlPullParserException -> 0x009a, TryCatch #0 {IOException | XmlPullParserException -> 0x009a, blocks: (B:3:0x0026, B:11:0x0036, B:11:0x0036, B:33:0x0095, B:33:0x0095, B:14:0x0041, B:14:0x0041, B:15:0x0049, B:15:0x0049, B:32:0x008f, B:32:0x008f, B:17:0x004d, B:17:0x004d, B:22:0x005e, B:22:0x005e, B:20:0x0056, B:20:0x0056, B:23:0x0066, B:23:0x0066, B:25:0x006c, B:25:0x006c, B:26:0x0070, B:26:0x0070, B:28:0x0078, B:28:0x0078, B:29:0x0080, B:29:0x0080, B:31:0x0088, B:31:0x0088), top: B:37:0x0026 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    s(Context context, XmlPullParser xmlPullParser) {
        this.f2109o = context;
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
                                this.f2101g = androidx.constraintlayout.widget.b.m(context, xmlPullParser);
                            }
                            break;
                        case -1239391468:
                            if (!name.equals("KeyFrameSet")) {
                                androidx.constraintlayout.motion.widget.a.a();
                                xmlPullParser.getLineNumber();
                            } else {
                                this.f2100f = new g(context, xmlPullParser);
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
                                ConstraintAttribute.i(context, xmlPullParser, this.f2101g.f2272g);
                            }
                            break;
                        case 1791837707:
                            if (!name.equals("CustomAttribute")) {
                                androidx.constraintlayout.motion.widget.a.a();
                                xmlPullParser.getLineNumber();
                            } else {
                                ConstraintAttribute.i(context, xmlPullParser, this.f2101g.f2272g);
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
        if (sVar.f2110p != -1) {
            for (View view : viewArr) {
                view.setTag(sVar.f2110p, Long.valueOf(System.nanoTime()));
            }
        }
        if (sVar.f2111q != -1) {
            for (View view2 : viewArr) {
                view2.setTag(sVar.f2111q, null);
            }
        }
    }

    private void l(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.e.pb);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == androidx.constraintlayout.widget.e.qb) {
                this.f2095a = typedArrayObtainStyledAttributes.getResourceId(index, this.f2095a);
            } else if (index == androidx.constraintlayout.widget.e.yb) {
                if (MotionLayout.IS_IN_EDIT_MODE) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f2104j);
                    this.f2104j = resourceId;
                    if (resourceId == -1) {
                        this.f2105k = typedArrayObtainStyledAttributes.getString(index);
                    }
                } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                    this.f2105k = typedArrayObtainStyledAttributes.getString(index);
                } else {
                    this.f2104j = typedArrayObtainStyledAttributes.getResourceId(index, this.f2104j);
                }
            } else if (index == androidx.constraintlayout.widget.e.zb) {
                this.f2096b = typedArrayObtainStyledAttributes.getInt(index, this.f2096b);
            } else if (index == androidx.constraintlayout.widget.e.Cb) {
                this.f2097c = typedArrayObtainStyledAttributes.getBoolean(index, this.f2097c);
            } else if (index == androidx.constraintlayout.widget.e.Ab) {
                this.f2098d = typedArrayObtainStyledAttributes.getInt(index, this.f2098d);
            } else if (index == androidx.constraintlayout.widget.e.ub) {
                this.f2102h = typedArrayObtainStyledAttributes.getInt(index, this.f2102h);
            } else if (index == androidx.constraintlayout.widget.e.Db) {
                this.f2103i = typedArrayObtainStyledAttributes.getInt(index, this.f2103i);
            } else if (index == androidx.constraintlayout.widget.e.Eb) {
                this.f2099e = typedArrayObtainStyledAttributes.getInt(index, this.f2099e);
            } else if (index == androidx.constraintlayout.widget.e.xb) {
                int i11 = typedArrayObtainStyledAttributes.peekValue(index).type;
                if (i11 == 1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    this.f2108n = resourceId2;
                    if (resourceId2 != -1) {
                        this.f2106l = -2;
                    }
                } else if (i11 == 3) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f2107m = string;
                    if (string == null || string.indexOf("/") <= 0) {
                        this.f2106l = -1;
                    } else {
                        this.f2108n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.f2106l = -2;
                    }
                } else {
                    this.f2106l = typedArrayObtainStyledAttributes.getInteger(index, this.f2106l);
                }
            } else if (index == androidx.constraintlayout.widget.e.Bb) {
                this.f2110p = typedArrayObtainStyledAttributes.getResourceId(index, this.f2110p);
            } else if (index == androidx.constraintlayout.widget.e.tb) {
                this.f2111q = typedArrayObtainStyledAttributes.getResourceId(index, this.f2111q);
            } else if (index == androidx.constraintlayout.widget.e.wb) {
                this.f2112r = typedArrayObtainStyledAttributes.getResourceId(index, this.f2112r);
            } else if (index == androidx.constraintlayout.widget.e.vb) {
                this.f2113s = typedArrayObtainStyledAttributes.getResourceId(index, this.f2113s);
            } else if (index == androidx.constraintlayout.widget.e.sb) {
                this.f2115u = typedArrayObtainStyledAttributes.getResourceId(index, this.f2115u);
            } else if (index == androidx.constraintlayout.widget.e.rb) {
                this.f2114t = typedArrayObtainStyledAttributes.getInteger(index, this.f2114t);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void o(p.b bVar, View view) {
        int i10 = this.f2102h;
        if (i10 != -1) {
            bVar.E(i10);
        }
        bVar.I(this.f2098d);
        bVar.G(this.f2106l, this.f2107m, this.f2108n);
        int id = view.getId();
        g gVar = this.f2100f;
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
        this.f2100f.a(mVar);
        mVar.I(motionLayout.getWidth(), motionLayout.getHeight(), this.f2102h, System.nanoTime());
        new b(tVar, mVar, this.f2102h, this.f2103i, this.f2096b, f(motionLayout.getContext()), this.f2110p, this.f2111q);
    }

    void c(t tVar, MotionLayout motionLayout, int i10, androidx.constraintlayout.widget.b bVar, final View... viewArr) {
        if (this.f2097c) {
            return;
        }
        int i11 = this.f2099e;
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
                        androidx.constraintlayout.widget.b.a aVar = this.f2101g;
                        if (aVar != null) {
                            aVar.d(aVarW);
                            aVarW.f2272g.putAll(this.f2101g.f2272g);
                        }
                    }
                }
            }
        }
        androidx.constraintlayout.widget.b bVar2 = new androidx.constraintlayout.widget.b();
        bVar2.q(bVar);
        for (View view2 : viewArr) {
            androidx.constraintlayout.widget.b.a aVarW2 = bVar2.w(view2.getId());
            androidx.constraintlayout.widget.b.a aVar2 = this.f2101g;
            if (aVar2 != null) {
                aVar2.d(aVarW2);
                aVarW2.f2272g.putAll(this.f2101g.f2272g);
            }
        }
        motionLayout.updateState(i10, bVar2);
        int i13 = androidx.constraintlayout.widget.d.f2366b;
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
                s.a(this.f2093a, viewArr);
            }
        });
    }

    boolean d(View view) {
        int i10 = this.f2112r;
        boolean z10 = i10 == -1 || view.getTag(i10) != null;
        int i11 = this.f2113s;
        return z10 && (i11 == -1 || view.getTag(i11) == null);
    }

    int e() {
        return this.f2095a;
    }

    Interpolator f(Context context) {
        int i10 = this.f2106l;
        if (i10 == -2) {
            return AnimationUtils.loadInterpolator(context, this.f2108n);
        }
        if (i10 == -1) {
            return new a(w.c.c(this.f2107m));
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
        return this.f2114t;
    }

    public int h() {
        return this.f2115u;
    }

    public int i() {
        return this.f2096b;
    }

    boolean j() {
        return !this.f2097c;
    }

    boolean k(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if ((this.f2104j == -1 && this.f2105k == null) || !d(view)) {
            return false;
        }
        if (view.getId() == this.f2104j) {
            return true;
        }
        return this.f2105k != null && (view.getLayoutParams() instanceof ConstraintLayout.b) && (str = ((ConstraintLayout.b) view.getLayoutParams()).f2183c0) != null && str.matches(this.f2105k);
    }

    void m(boolean z10) {
        this.f2097c = !z10;
    }

    boolean n(int i10) {
        int i11 = this.f2096b;
        if (i11 == 1) {
            return i10 == 0;
        }
        if (i11 == 2) {
            return i10 == 1;
        }
        return i11 == 3 && i10 == 0;
    }

    public String toString() {
        return "ViewTransition(" + androidx.constraintlayout.motion.widget.a.c(this.f2109o, this.f2095a) + ")";
    }
}
