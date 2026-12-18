package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class l implements Comparable {
    static String[] H = {"position", "x", "y", "width", "height", "pathRotate"};
    private float A;
    private float B;
    private float C;
    private float D;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f1960e;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private w.c f1977x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f1979z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f1958a = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f1959c = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    LinkedHashMap f1961h = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f1962i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    double[] f1963j = new double[18];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    double[] f1964k = new double[18];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f1965l = 1.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f1966m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f1967n = 0.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f1968o = 0.0f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f1969p = 0.0f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f1970q = 1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f1971r = 1.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f1972s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f1973t = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f1974u = 0.0f;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f1975v = 0.0f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f1976w = 0.0f;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f1978y = 0;
    private float E = Float.NaN;
    private float F = Float.NaN;
    private int G = -1;

    l() {
    }

    private boolean g(float f10, float f11) {
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            return Float.isNaN(f10) != Float.isNaN(f11);
        }
        return Math.abs(f10 - f11) > 1.0E-6f;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void a(HashMap map, int i10) {
        for (String str : map.keySet()) {
            a0.d dVar = (a0.d) map.get(str);
            if (dVar != null) {
                str.getClass();
                byte b10 = -1;
                switch (str.hashCode()) {
                    case -1249320806:
                        if (str.equals("rotationX")) {
                            b10 = 0;
                        }
                        break;
                    case -1249320805:
                        if (str.equals("rotationY")) {
                            b10 = 1;
                        }
                        break;
                    case -1225497657:
                        if (str.equals("translationX")) {
                            b10 = 2;
                        }
                        break;
                    case -1225497656:
                        if (str.equals("translationY")) {
                            b10 = 3;
                        }
                        break;
                    case -1225497655:
                        if (str.equals("translationZ")) {
                            b10 = 4;
                        }
                        break;
                    case -1001078227:
                        if (str.equals("progress")) {
                            b10 = 5;
                        }
                        break;
                    case -908189618:
                        if (str.equals("scaleX")) {
                            b10 = 6;
                        }
                        break;
                    case -908189617:
                        if (str.equals("scaleY")) {
                            b10 = 7;
                        }
                        break;
                    case -760884510:
                        if (str.equals("transformPivotX")) {
                            b10 = 8;
                        }
                        break;
                    case -760884509:
                        if (str.equals("transformPivotY")) {
                            b10 = 9;
                        }
                        break;
                    case -40300674:
                        if (str.equals("rotation")) {
                            b10 = 10;
                        }
                        break;
                    case -4379043:
                        if (str.equals("elevation")) {
                            b10 = 11;
                        }
                        break;
                    case 37232917:
                        if (str.equals("transitionPathRotate")) {
                            b10 = 12;
                        }
                        break;
                    case 92909918:
                        if (str.equals("alpha")) {
                            b10 = 13;
                        }
                        break;
                }
                switch (b10) {
                    case 0:
                        dVar.c(i10, Float.isNaN(this.f1969p) ? 0.0f : this.f1969p);
                        break;
                    case 1:
                        dVar.c(i10, Float.isNaN(this.f1958a) ? 0.0f : this.f1958a);
                        break;
                    case 2:
                        dVar.c(i10, Float.isNaN(this.f1974u) ? 0.0f : this.f1974u);
                        break;
                    case 3:
                        dVar.c(i10, Float.isNaN(this.f1975v) ? 0.0f : this.f1975v);
                        break;
                    case 4:
                        dVar.c(i10, Float.isNaN(this.f1976w) ? 0.0f : this.f1976w);
                        break;
                    case 5:
                        dVar.c(i10, Float.isNaN(this.F) ? 0.0f : this.F);
                        break;
                    case 6:
                        dVar.c(i10, Float.isNaN(this.f1970q) ? 1.0f : this.f1970q);
                        break;
                    case 7:
                        dVar.c(i10, Float.isNaN(this.f1971r) ? 1.0f : this.f1971r);
                        break;
                    case 8:
                        dVar.c(i10, Float.isNaN(this.f1972s) ? 0.0f : this.f1972s);
                        break;
                    case 9:
                        dVar.c(i10, Float.isNaN(this.f1973t) ? 0.0f : this.f1973t);
                        break;
                    case 10:
                        dVar.c(i10, Float.isNaN(this.f1968o) ? 0.0f : this.f1968o);
                        break;
                    case 11:
                        dVar.c(i10, Float.isNaN(this.f1967n) ? 0.0f : this.f1967n);
                        break;
                    case 12:
                        dVar.c(i10, Float.isNaN(this.E) ? 0.0f : this.E);
                        break;
                    case 13:
                        dVar.c(i10, Float.isNaN(this.f1965l) ? 1.0f : this.f1965l);
                        break;
                    default:
                        if (str.startsWith("CUSTOM")) {
                            String str2 = str.split(",")[1];
                            if (this.f1961h.containsKey(str2)) {
                                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f1961h.get(str2);
                                if (dVar instanceof a0.d.b) {
                                    ((a0.d.b) dVar).i(i10, constraintAttribute);
                                } else {
                                    constraintAttribute.e();
                                    dVar.toString();
                                }
                            }
                        }
                        break;
                }
            }
        }
    }

    public void b(View view) {
        this.f1960e = view.getVisibility();
        this.f1965l = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        this.f1966m = false;
        this.f1967n = view.getElevation();
        this.f1968o = view.getRotation();
        this.f1969p = view.getRotationX();
        this.f1958a = view.getRotationY();
        this.f1970q = view.getScaleX();
        this.f1971r = view.getScaleY();
        this.f1972s = view.getPivotX();
        this.f1973t = view.getPivotY();
        this.f1974u = view.getTranslationX();
        this.f1975v = view.getTranslationY();
        this.f1976w = view.getTranslationZ();
    }

    public void c(androidx.constraintlayout.widget.b.a aVar) {
        androidx.constraintlayout.widget.b.d dVar = aVar.f2273c;
        int i10 = dVar.f2352c;
        this.f1959c = i10;
        int i11 = dVar.f2351b;
        this.f1960e = i11;
        this.f1965l = (i11 == 0 || i10 != 0) ? dVar.f2353d : 0.0f;
        androidx.constraintlayout.widget.b.e eVar = aVar.f2276f;
        this.f1966m = eVar.f2368m;
        this.f1967n = eVar.f2369n;
        this.f1968o = eVar.f2357b;
        this.f1969p = eVar.f2358c;
        this.f1958a = eVar.f2359d;
        this.f1970q = eVar.f2360e;
        this.f1971r = eVar.f2361f;
        this.f1972s = eVar.f2362g;
        this.f1973t = eVar.f2363h;
        this.f1974u = eVar.f2365j;
        this.f1975v = eVar.f2366k;
        this.f1976w = eVar.f2367l;
        this.f1977x = w.c.c(aVar.f2274d.f2339d);
        androidx.constraintlayout.widget.b.c cVar = aVar.f2274d;
        this.E = cVar.f2344i;
        this.f1978y = cVar.f2341f;
        this.G = cVar.f2337b;
        this.F = aVar.f2273c.f2354e;
        for (String str : aVar.f2277g.keySet()) {
            ConstraintAttribute constraintAttribute = (ConstraintAttribute) aVar.f2277g.get(str);
            if (constraintAttribute.g()) {
                this.f1961h.put(str, constraintAttribute);
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compareTo(l lVar) {
        return Float.compare(this.f1979z, lVar.f1979z);
    }

    void h(l lVar, HashSet hashSet) {
        if (g(this.f1965l, lVar.f1965l)) {
            hashSet.add("alpha");
        }
        if (g(this.f1967n, lVar.f1967n)) {
            hashSet.add("elevation");
        }
        int i10 = this.f1960e;
        int i11 = lVar.f1960e;
        if (i10 != i11 && this.f1959c == 0 && (i10 == 0 || i11 == 0)) {
            hashSet.add("alpha");
        }
        if (g(this.f1968o, lVar.f1968o)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.E) || !Float.isNaN(lVar.E)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.F) || !Float.isNaN(lVar.F)) {
            hashSet.add("progress");
        }
        if (g(this.f1969p, lVar.f1969p)) {
            hashSet.add("rotationX");
        }
        if (g(this.f1958a, lVar.f1958a)) {
            hashSet.add("rotationY");
        }
        if (g(this.f1972s, lVar.f1972s)) {
            hashSet.add("transformPivotX");
        }
        if (g(this.f1973t, lVar.f1973t)) {
            hashSet.add("transformPivotY");
        }
        if (g(this.f1970q, lVar.f1970q)) {
            hashSet.add("scaleX");
        }
        if (g(this.f1971r, lVar.f1971r)) {
            hashSet.add("scaleY");
        }
        if (g(this.f1974u, lVar.f1974u)) {
            hashSet.add("translationX");
        }
        if (g(this.f1975v, lVar.f1975v)) {
            hashSet.add("translationY");
        }
        if (g(this.f1976w, lVar.f1976w)) {
            hashSet.add("translationZ");
        }
    }

    void i(float f10, float f11, float f12, float f13) {
        this.A = f10;
        this.B = f11;
        this.C = f12;
        this.D = f13;
    }

    public void j(Rect rect, View view, int i10, float f10) {
        i(rect.left, rect.top, rect.width(), rect.height());
        b(view);
        this.f1972s = Float.NaN;
        this.f1973t = Float.NaN;
        if (i10 == 1) {
            this.f1968o = f10 - 90.0f;
        } else {
            if (i10 != 2) {
                return;
            }
            this.f1968o = f10 + 90.0f;
        }
    }

    public void k(Rect rect, androidx.constraintlayout.widget.b bVar, int i10, int i11) {
        i(rect.left, rect.top, rect.width(), rect.height());
        c(bVar.z(i11));
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        return;
                    }
                }
            }
            float f10 = this.f1968o + 90.0f;
            this.f1968o = f10;
            if (f10 > 180.0f) {
                this.f1968o = f10 - 360.0f;
                return;
            }
            return;
        }
        this.f1968o -= 90.0f;
    }

    public void l(View view) {
        i(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        b(view);
    }
}
