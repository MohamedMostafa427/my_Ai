package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class l implements Comparable {
    static String[] H = {"position", "x", "y", "width", "height", "pathRotate"};
    private float A;
    private float B;
    private float C;
    private float D;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f1955e;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private w.c f1972x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f1974z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f1953a = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f1954c = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    LinkedHashMap f1956h = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f1957i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    double[] f1958j = new double[18];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    double[] f1959k = new double[18];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f1960l = 1.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f1961m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f1962n = 0.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f1963o = 0.0f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f1964p = 0.0f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f1965q = 1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f1966r = 1.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f1967s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f1968t = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f1969u = 0.0f;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f1970v = 0.0f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f1971w = 0.0f;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f1973y = 0;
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
                        dVar.c(i10, Float.isNaN(this.f1964p) ? 0.0f : this.f1964p);
                        break;
                    case 1:
                        dVar.c(i10, Float.isNaN(this.f1953a) ? 0.0f : this.f1953a);
                        break;
                    case 2:
                        dVar.c(i10, Float.isNaN(this.f1969u) ? 0.0f : this.f1969u);
                        break;
                    case 3:
                        dVar.c(i10, Float.isNaN(this.f1970v) ? 0.0f : this.f1970v);
                        break;
                    case 4:
                        dVar.c(i10, Float.isNaN(this.f1971w) ? 0.0f : this.f1971w);
                        break;
                    case 5:
                        dVar.c(i10, Float.isNaN(this.F) ? 0.0f : this.F);
                        break;
                    case 6:
                        dVar.c(i10, Float.isNaN(this.f1965q) ? 1.0f : this.f1965q);
                        break;
                    case 7:
                        dVar.c(i10, Float.isNaN(this.f1966r) ? 1.0f : this.f1966r);
                        break;
                    case 8:
                        dVar.c(i10, Float.isNaN(this.f1967s) ? 0.0f : this.f1967s);
                        break;
                    case 9:
                        dVar.c(i10, Float.isNaN(this.f1968t) ? 0.0f : this.f1968t);
                        break;
                    case 10:
                        dVar.c(i10, Float.isNaN(this.f1963o) ? 0.0f : this.f1963o);
                        break;
                    case 11:
                        dVar.c(i10, Float.isNaN(this.f1962n) ? 0.0f : this.f1962n);
                        break;
                    case 12:
                        dVar.c(i10, Float.isNaN(this.E) ? 0.0f : this.E);
                        break;
                    case 13:
                        dVar.c(i10, Float.isNaN(this.f1960l) ? 1.0f : this.f1960l);
                        break;
                    default:
                        if (str.startsWith("CUSTOM")) {
                            String str2 = str.split(",")[1];
                            if (this.f1956h.containsKey(str2)) {
                                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f1956h.get(str2);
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
        this.f1955e = view.getVisibility();
        this.f1960l = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        this.f1961m = false;
        this.f1962n = view.getElevation();
        this.f1963o = view.getRotation();
        this.f1964p = view.getRotationX();
        this.f1953a = view.getRotationY();
        this.f1965q = view.getScaleX();
        this.f1966r = view.getScaleY();
        this.f1967s = view.getPivotX();
        this.f1968t = view.getPivotY();
        this.f1969u = view.getTranslationX();
        this.f1970v = view.getTranslationY();
        this.f1971w = view.getTranslationZ();
    }

    public void c(androidx.constraintlayout.widget.b.a aVar) {
        androidx.constraintlayout.widget.b.d dVar = aVar.f2268c;
        int i10 = dVar.f2347c;
        this.f1954c = i10;
        int i11 = dVar.f2346b;
        this.f1955e = i11;
        this.f1960l = (i11 == 0 || i10 != 0) ? dVar.f2348d : 0.0f;
        androidx.constraintlayout.widget.b.e eVar = aVar.f2271f;
        this.f1961m = eVar.f2363m;
        this.f1962n = eVar.f2364n;
        this.f1963o = eVar.f2352b;
        this.f1964p = eVar.f2353c;
        this.f1953a = eVar.f2354d;
        this.f1965q = eVar.f2355e;
        this.f1966r = eVar.f2356f;
        this.f1967s = eVar.f2357g;
        this.f1968t = eVar.f2358h;
        this.f1969u = eVar.f2360j;
        this.f1970v = eVar.f2361k;
        this.f1971w = eVar.f2362l;
        this.f1972x = w.c.c(aVar.f2269d.f2334d);
        androidx.constraintlayout.widget.b.c cVar = aVar.f2269d;
        this.E = cVar.f2339i;
        this.f1973y = cVar.f2336f;
        this.G = cVar.f2332b;
        this.F = aVar.f2268c.f2349e;
        for (String str : aVar.f2272g.keySet()) {
            ConstraintAttribute constraintAttribute = (ConstraintAttribute) aVar.f2272g.get(str);
            if (constraintAttribute.g()) {
                this.f1956h.put(str, constraintAttribute);
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compareTo(l lVar) {
        return Float.compare(this.f1974z, lVar.f1974z);
    }

    void h(l lVar, HashSet hashSet) {
        if (g(this.f1960l, lVar.f1960l)) {
            hashSet.add("alpha");
        }
        if (g(this.f1962n, lVar.f1962n)) {
            hashSet.add("elevation");
        }
        int i10 = this.f1955e;
        int i11 = lVar.f1955e;
        if (i10 != i11 && this.f1954c == 0 && (i10 == 0 || i11 == 0)) {
            hashSet.add("alpha");
        }
        if (g(this.f1963o, lVar.f1963o)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.E) || !Float.isNaN(lVar.E)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.F) || !Float.isNaN(lVar.F)) {
            hashSet.add("progress");
        }
        if (g(this.f1964p, lVar.f1964p)) {
            hashSet.add("rotationX");
        }
        if (g(this.f1953a, lVar.f1953a)) {
            hashSet.add("rotationY");
        }
        if (g(this.f1967s, lVar.f1967s)) {
            hashSet.add("transformPivotX");
        }
        if (g(this.f1968t, lVar.f1968t)) {
            hashSet.add("transformPivotY");
        }
        if (g(this.f1965q, lVar.f1965q)) {
            hashSet.add("scaleX");
        }
        if (g(this.f1966r, lVar.f1966r)) {
            hashSet.add("scaleY");
        }
        if (g(this.f1969u, lVar.f1969u)) {
            hashSet.add("translationX");
        }
        if (g(this.f1970v, lVar.f1970v)) {
            hashSet.add("translationY");
        }
        if (g(this.f1971w, lVar.f1971w)) {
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
        this.f1967s = Float.NaN;
        this.f1968t = Float.NaN;
        if (i10 == 1) {
            this.f1963o = f10 - 90.0f;
        } else {
            if (i10 != 2) {
                return;
            }
            this.f1963o = f10 + 90.0f;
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
            float f10 = this.f1963o + 90.0f;
            this.f1963o = f10;
            if (f10 > 180.0f) {
                this.f1963o = f10 - 360.0f;
                return;
            }
            return;
        }
        this.f1963o -= 90.0f;
    }

    public void l(View view) {
        i(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        b(view);
    }
}
