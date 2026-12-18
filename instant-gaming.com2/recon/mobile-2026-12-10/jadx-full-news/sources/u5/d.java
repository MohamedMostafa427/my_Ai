package u5;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Xml;
import k5.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f17616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f17617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorStateList f17618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f17620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f17621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f17622g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f17623h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f17624i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f17625j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f17626k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f17627l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f17628m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ColorStateList f17629n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f17630o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f17631p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f17632q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f17633r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Typeface f17634s;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends f0.h.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f17635a;

        a(f fVar) {
            this.f17635a = fVar;
        }

        @Override // f0.h.e
        public void f(int i10) {
            d.this.f17632q = true;
            this.f17635a.a(i10);
        }

        @Override // f0.h.e
        public void g(Typeface typeface) {
            d dVar = d.this;
            dVar.f17634s = Typeface.create(typeface, dVar.f17621f);
            d.this.f17632q = true;
            this.f17635a.b(d.this.f17634s, false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f17637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextPaint f17638b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f f17639c;

        b(Context context, TextPaint textPaint, f fVar) {
            this.f17637a = context;
            this.f17638b = textPaint;
            this.f17639c = fVar;
        }

        @Override // u5.f
        public void a(int i10) {
            this.f17639c.a(i10);
        }

        @Override // u5.f
        public void b(Typeface typeface, boolean z10) {
            d.this.r(this.f17637a, this.f17638b, typeface);
            this.f17639c.b(typeface, z10);
        }
    }

    public d(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, j.j.f13974c3);
        o(typedArrayObtainStyledAttributes.getDimension(j.j.f13980d3, 0.0f));
        n(c.a(context, typedArrayObtainStyledAttributes, j.j.f13998g3));
        this.f17616a = c.a(context, typedArrayObtainStyledAttributes, j.j.f14004h3);
        this.f17617b = c.a(context, typedArrayObtainStyledAttributes, j.j.f14010i3);
        this.f17621f = typedArrayObtainStyledAttributes.getInt(j.j.f13992f3, 0);
        this.f17622g = typedArrayObtainStyledAttributes.getInt(j.j.f13986e3, 1);
        int iG = c.g(typedArrayObtainStyledAttributes, j.j.f14045p3, j.j.f14035n3);
        this.f17631p = typedArrayObtainStyledAttributes.getResourceId(iG, 0);
        this.f17619d = typedArrayObtainStyledAttributes.getString(iG);
        this.f17623h = typedArrayObtainStyledAttributes.getBoolean(j.j.f14055r3, false);
        this.f17618c = c.a(context, typedArrayObtainStyledAttributes, j.j.f14015j3);
        this.f17624i = typedArrayObtainStyledAttributes.getFloat(j.j.f14020k3, 0.0f);
        this.f17625j = typedArrayObtainStyledAttributes.getFloat(j.j.f14025l3, 0.0f);
        this.f17626k = typedArrayObtainStyledAttributes.getFloat(j.j.f14030m3, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i10, m.f14867v6);
        int i11 = m.f14878w6;
        this.f17627l = typedArrayObtainStyledAttributes2.hasValue(i11);
        this.f17628m = typedArrayObtainStyledAttributes2.getFloat(i11, 0.0f);
        this.f17620e = typedArrayObtainStyledAttributes2.getString(c.g(typedArrayObtainStyledAttributes2, m.f14911z6, m.f14889x6));
        typedArrayObtainStyledAttributes2.recycle();
    }

    private void d() {
        String str;
        if (this.f17634s == null && (str = this.f17619d) != null) {
            this.f17634s = Typeface.create(str, this.f17621f);
        }
        if (this.f17634s == null) {
            int i10 = this.f17622g;
            if (i10 == 1) {
                this.f17634s = Typeface.SANS_SERIF;
            } else if (i10 == 2) {
                this.f17634s = Typeface.SERIF;
            } else if (i10 != 3) {
                this.f17634s = Typeface.DEFAULT;
            } else {
                this.f17634s = Typeface.MONOSPACE;
            }
            this.f17634s = Typeface.create(this.f17634s, this.f17621f);
        }
    }

    private Typeface i(Context context) {
        Typeface typefaceCreate;
        if (this.f17633r) {
            return null;
        }
        this.f17633r = true;
        String strM = m(context, this.f17631p);
        if (strM == null || (typefaceCreate = Typeface.create(strM, 0)) == Typeface.DEFAULT) {
            return null;
        }
        return Typeface.create(typefaceCreate, this.f17621f);
    }

    private boolean l(Context context) {
        if (e.a()) {
            f(context);
            return true;
        }
        if (this.f17632q) {
            return true;
        }
        int i10 = this.f17631p;
        if (i10 == 0) {
            return false;
        }
        Typeface typefaceC = f0.h.c(context, i10);
        if (typefaceC != null) {
            this.f17634s = typefaceC;
            this.f17632q = true;
            return true;
        }
        Typeface typefaceI = i(context);
        if (typefaceI == null) {
            return false;
        }
        this.f17634s = typefaceI;
        this.f17632q = true;
        return true;
    }

    private static String m(Context context, int i10) {
        Resources resources = context.getResources();
        if (i10 != 0 && resources.getResourceTypeName(i10).equals("font")) {
            try {
                XmlResourceParser xml = resources.getXml(i10);
                while (xml.getEventType() != 1) {
                    if (xml.getEventType() == 2 && xml.getName().equals("font-family")) {
                        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xml), c0.c.f6341h);
                        String string = typedArrayObtainAttributes.getString(c0.c.f6349p);
                        typedArrayObtainAttributes.recycle();
                        return string;
                    }
                    xml.next();
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public Typeface e() {
        d();
        return this.f17634s;
    }

    public Typeface f(Context context) {
        if (this.f17632q) {
            return this.f17634s;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceG = f0.h.g(context, this.f17631p);
                this.f17634s = typefaceG;
                if (typefaceG != null) {
                    this.f17634s = Typeface.create(typefaceG, this.f17621f);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException | Exception unused) {
            }
        }
        d();
        this.f17632q = true;
        return this.f17634s;
    }

    public void g(Context context, TextPaint textPaint, f fVar) {
        r(context, textPaint, e());
        h(context, new b(context, textPaint, fVar));
    }

    public void h(Context context, f fVar) {
        if (!l(context)) {
            d();
        }
        int i10 = this.f17631p;
        if (i10 == 0) {
            this.f17632q = true;
        }
        if (this.f17632q) {
            fVar.b(this.f17634s, true);
            return;
        }
        try {
            f0.h.i(context, i10, new a(fVar), null);
        } catch (Resources.NotFoundException unused) {
            this.f17632q = true;
            fVar.a(1);
        } catch (Exception unused2) {
            this.f17632q = true;
            fVar.a(-3);
        }
    }

    public ColorStateList j() {
        return this.f17629n;
    }

    public float k() {
        return this.f17630o;
    }

    public void n(ColorStateList colorStateList) {
        this.f17629n = colorStateList;
    }

    public void o(float f10) {
        this.f17630o = f10;
    }

    public void p(Context context, TextPaint textPaint, f fVar) {
        q(context, textPaint, fVar);
        ColorStateList colorStateList = this.f17629n;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f10 = this.f17626k;
        float f11 = this.f17624i;
        float f12 = this.f17625j;
        ColorStateList colorStateList2 = this.f17618c;
        textPaint.setShadowLayer(f10, f11, f12, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void q(Context context, TextPaint textPaint, f fVar) {
        Typeface typeface;
        if (l(context) && this.f17632q && (typeface = this.f17634s) != null) {
            r(context, textPaint, typeface);
        } else {
            g(context, textPaint, fVar);
        }
    }

    public void r(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceA = j.a(context, typeface);
        if (typefaceA != null) {
            typeface = typefaceA;
        }
        textPaint.setTypeface(typeface);
        int i10 = this.f17621f & (~typeface.getStyle());
        textPaint.setFakeBoldText((i10 & 1) != 0);
        textPaint.setTextSkewX((i10 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f17630o);
        textPaint.setFontVariationSettings(this.f17620e);
        if (this.f17627l) {
            textPaint.setLetterSpacing(this.f17628m);
        }
    }
}
