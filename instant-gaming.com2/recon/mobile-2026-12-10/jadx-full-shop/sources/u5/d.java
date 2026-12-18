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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f17631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f17632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorStateList f17633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17634d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f17635e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f17636f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f17637g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f17638h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f17639i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f17640j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f17641k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f17642l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f17643m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ColorStateList f17644n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f17645o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f17646p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f17647q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f17648r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Typeface f17649s;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends f0.h.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f17650a;

        a(f fVar) {
            this.f17650a = fVar;
        }

        @Override // f0.h.e
        public void f(int i10) {
            d.this.f17647q = true;
            this.f17650a.a(i10);
        }

        @Override // f0.h.e
        public void g(Typeface typeface) {
            d dVar = d.this;
            dVar.f17649s = Typeface.create(typeface, dVar.f17636f);
            d.this.f17647q = true;
            this.f17650a.b(d.this.f17649s, false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f17652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextPaint f17653b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f f17654c;

        b(Context context, TextPaint textPaint, f fVar) {
            this.f17652a = context;
            this.f17653b = textPaint;
            this.f17654c = fVar;
        }

        @Override // u5.f
        public void a(int i10) {
            this.f17654c.a(i10);
        }

        @Override // u5.f
        public void b(Typeface typeface, boolean z10) {
            d.this.r(this.f17652a, this.f17653b, typeface);
            this.f17654c.b(typeface, z10);
        }
    }

    public d(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, j.j.f13991c3);
        o(typedArrayObtainStyledAttributes.getDimension(j.j.f13997d3, 0.0f));
        n(c.a(context, typedArrayObtainStyledAttributes, j.j.f14015g3));
        this.f17631a = c.a(context, typedArrayObtainStyledAttributes, j.j.f14021h3);
        this.f17632b = c.a(context, typedArrayObtainStyledAttributes, j.j.f14027i3);
        this.f17636f = typedArrayObtainStyledAttributes.getInt(j.j.f14009f3, 0);
        this.f17637g = typedArrayObtainStyledAttributes.getInt(j.j.f14003e3, 1);
        int iG = c.g(typedArrayObtainStyledAttributes, j.j.f14062p3, j.j.f14052n3);
        this.f17646p = typedArrayObtainStyledAttributes.getResourceId(iG, 0);
        this.f17634d = typedArrayObtainStyledAttributes.getString(iG);
        this.f17638h = typedArrayObtainStyledAttributes.getBoolean(j.j.f14072r3, false);
        this.f17633c = c.a(context, typedArrayObtainStyledAttributes, j.j.f14032j3);
        this.f17639i = typedArrayObtainStyledAttributes.getFloat(j.j.f14037k3, 0.0f);
        this.f17640j = typedArrayObtainStyledAttributes.getFloat(j.j.f14042l3, 0.0f);
        this.f17641k = typedArrayObtainStyledAttributes.getFloat(j.j.f14047m3, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i10, m.f14884v6);
        int i11 = m.f14895w6;
        this.f17642l = typedArrayObtainStyledAttributes2.hasValue(i11);
        this.f17643m = typedArrayObtainStyledAttributes2.getFloat(i11, 0.0f);
        this.f17635e = typedArrayObtainStyledAttributes2.getString(c.g(typedArrayObtainStyledAttributes2, m.f14928z6, m.f14906x6));
        typedArrayObtainStyledAttributes2.recycle();
    }

    private void d() {
        String str;
        if (this.f17649s == null && (str = this.f17634d) != null) {
            this.f17649s = Typeface.create(str, this.f17636f);
        }
        if (this.f17649s == null) {
            int i10 = this.f17637g;
            if (i10 == 1) {
                this.f17649s = Typeface.SANS_SERIF;
            } else if (i10 == 2) {
                this.f17649s = Typeface.SERIF;
            } else if (i10 != 3) {
                this.f17649s = Typeface.DEFAULT;
            } else {
                this.f17649s = Typeface.MONOSPACE;
            }
            this.f17649s = Typeface.create(this.f17649s, this.f17636f);
        }
    }

    private Typeface i(Context context) {
        Typeface typefaceCreate;
        if (this.f17648r) {
            return null;
        }
        this.f17648r = true;
        String strM = m(context, this.f17646p);
        if (strM == null || (typefaceCreate = Typeface.create(strM, 0)) == Typeface.DEFAULT) {
            return null;
        }
        return Typeface.create(typefaceCreate, this.f17636f);
    }

    private boolean l(Context context) {
        if (e.a()) {
            f(context);
            return true;
        }
        if (this.f17647q) {
            return true;
        }
        int i10 = this.f17646p;
        if (i10 == 0) {
            return false;
        }
        Typeface typefaceC = f0.h.c(context, i10);
        if (typefaceC != null) {
            this.f17649s = typefaceC;
            this.f17647q = true;
            return true;
        }
        Typeface typefaceI = i(context);
        if (typefaceI == null) {
            return false;
        }
        this.f17649s = typefaceI;
        this.f17647q = true;
        return true;
    }

    private static String m(Context context, int i10) {
        Resources resources = context.getResources();
        if (i10 != 0 && resources.getResourceTypeName(i10).equals("font")) {
            try {
                XmlResourceParser xml = resources.getXml(i10);
                while (xml.getEventType() != 1) {
                    if (xml.getEventType() == 2 && xml.getName().equals("font-family")) {
                        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xml), c0.c.f6354h);
                        String string = typedArrayObtainAttributes.getString(c0.c.f6362p);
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
        return this.f17649s;
    }

    public Typeface f(Context context) {
        if (this.f17647q) {
            return this.f17649s;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceH = f0.h.h(context, this.f17646p);
                this.f17649s = typefaceH;
                if (typefaceH != null) {
                    this.f17649s = Typeface.create(typefaceH, this.f17636f);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException | Exception unused) {
            }
        }
        d();
        this.f17647q = true;
        return this.f17649s;
    }

    public void g(Context context, TextPaint textPaint, f fVar) {
        r(context, textPaint, e());
        h(context, new b(context, textPaint, fVar));
    }

    public void h(Context context, f fVar) {
        if (!l(context)) {
            d();
        }
        int i10 = this.f17646p;
        if (i10 == 0) {
            this.f17647q = true;
        }
        if (this.f17647q) {
            fVar.b(this.f17649s, true);
            return;
        }
        try {
            f0.h.j(context, i10, new a(fVar), null);
        } catch (Resources.NotFoundException unused) {
            this.f17647q = true;
            fVar.a(1);
        } catch (Exception unused2) {
            this.f17647q = true;
            fVar.a(-3);
        }
    }

    public ColorStateList j() {
        return this.f17644n;
    }

    public float k() {
        return this.f17645o;
    }

    public void n(ColorStateList colorStateList) {
        this.f17644n = colorStateList;
    }

    public void o(float f10) {
        this.f17645o = f10;
    }

    public void p(Context context, TextPaint textPaint, f fVar) {
        q(context, textPaint, fVar);
        ColorStateList colorStateList = this.f17644n;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f10 = this.f17641k;
        float f11 = this.f17639i;
        float f12 = this.f17640j;
        ColorStateList colorStateList2 = this.f17633c;
        textPaint.setShadowLayer(f10, f11, f12, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void q(Context context, TextPaint textPaint, f fVar) {
        Typeface typeface;
        if (l(context) && this.f17647q && (typeface = this.f17649s) != null) {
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
        int i10 = this.f17636f & (~typeface.getStyle());
        textPaint.setFakeBoldText((i10 & 1) != 0);
        textPaint.setTextSkewX((i10 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f17645o);
        textPaint.setFontVariationSettings(this.f17635e);
        if (this.f17642l) {
            textPaint.setLetterSpacing(this.f17643m);
        }
    }
}
