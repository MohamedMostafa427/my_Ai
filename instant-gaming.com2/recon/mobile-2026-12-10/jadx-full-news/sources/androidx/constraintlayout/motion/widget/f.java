package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class f extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f1881g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1882h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1883i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f1884j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f1885k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f1886l = 0.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f1887m = 0.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f1888n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f1889o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f1890p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f1891q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f1892r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f1893s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f1894t = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f1895u = Float.NaN;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f1896v = Float.NaN;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f1897w = Float.NaN;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f1898x = Float.NaN;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f1899y = Float.NaN;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f1900z = Float.NaN;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f1901a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1901a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.e.f2594t6, 1);
            f1901a.append(androidx.constraintlayout.widget.e.f2572r6, 2);
            f1901a.append(androidx.constraintlayout.widget.e.f2605u6, 3);
            f1901a.append(androidx.constraintlayout.widget.e.f2561q6, 4);
            f1901a.append(androidx.constraintlayout.widget.e.f2660z6, 5);
            f1901a.append(androidx.constraintlayout.widget.e.f2638x6, 6);
            f1901a.append(androidx.constraintlayout.widget.e.f2627w6, 7);
            f1901a.append(androidx.constraintlayout.widget.e.A6, 8);
            f1901a.append(androidx.constraintlayout.widget.e.f2451g6, 9);
            f1901a.append(androidx.constraintlayout.widget.e.f2550p6, 10);
            f1901a.append(androidx.constraintlayout.widget.e.f2506l6, 11);
            f1901a.append(androidx.constraintlayout.widget.e.f2517m6, 12);
            f1901a.append(androidx.constraintlayout.widget.e.f2528n6, 13);
            f1901a.append(androidx.constraintlayout.widget.e.f2616v6, 14);
            f1901a.append(androidx.constraintlayout.widget.e.f2484j6, 15);
            f1901a.append(androidx.constraintlayout.widget.e.f2495k6, 16);
            f1901a.append(androidx.constraintlayout.widget.e.f2462h6, 17);
            f1901a.append(androidx.constraintlayout.widget.e.f2473i6, 18);
            f1901a.append(androidx.constraintlayout.widget.e.f2539o6, 19);
            f1901a.append(androidx.constraintlayout.widget.e.f2583s6, 20);
            f1901a.append(androidx.constraintlayout.widget.e.f2649y6, 21);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(f fVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f1901a.get(index)) {
                    case 1:
                        if (MotionLayout.IS_IN_EDIT_MODE) {
                            int resourceId = typedArray.getResourceId(index, fVar.f1859b);
                            fVar.f1859b = resourceId;
                            if (resourceId == -1) {
                                fVar.f1860c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            fVar.f1860c = typedArray.getString(index);
                        } else {
                            fVar.f1859b = typedArray.getResourceId(index, fVar.f1859b);
                        }
                        break;
                    case 2:
                        fVar.f1858a = typedArray.getInt(index, fVar.f1858a);
                        break;
                    case 3:
                        fVar.f1881g = typedArray.getString(index);
                        break;
                    case 4:
                        fVar.f1882h = typedArray.getInteger(index, fVar.f1882h);
                        break;
                    case 5:
                        if (typedArray.peekValue(index).type == 3) {
                            fVar.f1884j = typedArray.getString(index);
                            fVar.f1883i = 7;
                        } else {
                            fVar.f1883i = typedArray.getInt(index, fVar.f1883i);
                        }
                        break;
                    case 6:
                        fVar.f1885k = typedArray.getFloat(index, fVar.f1885k);
                        break;
                    case 7:
                        if (typedArray.peekValue(index).type == 5) {
                            fVar.f1886l = typedArray.getDimension(index, fVar.f1886l);
                        } else {
                            fVar.f1886l = typedArray.getFloat(index, fVar.f1886l);
                        }
                        break;
                    case 8:
                        fVar.f1889o = typedArray.getInt(index, fVar.f1889o);
                        break;
                    case 9:
                        fVar.f1890p = typedArray.getFloat(index, fVar.f1890p);
                        break;
                    case 10:
                        fVar.f1891q = typedArray.getDimension(index, fVar.f1891q);
                        break;
                    case 11:
                        fVar.f1892r = typedArray.getFloat(index, fVar.f1892r);
                        break;
                    case 12:
                        fVar.f1894t = typedArray.getFloat(index, fVar.f1894t);
                        break;
                    case 13:
                        fVar.f1895u = typedArray.getFloat(index, fVar.f1895u);
                        break;
                    case 14:
                        fVar.f1893s = typedArray.getFloat(index, fVar.f1893s);
                        break;
                    case 15:
                        fVar.f1896v = typedArray.getFloat(index, fVar.f1896v);
                        break;
                    case 16:
                        fVar.f1897w = typedArray.getFloat(index, fVar.f1897w);
                        break;
                    case 17:
                        fVar.f1898x = typedArray.getDimension(index, fVar.f1898x);
                        break;
                    case 18:
                        fVar.f1899y = typedArray.getDimension(index, fVar.f1899y);
                        break;
                    case 19:
                        fVar.f1900z = typedArray.getDimension(index, fVar.f1900z);
                        break;
                    case 20:
                        fVar.f1888n = typedArray.getFloat(index, fVar.f1888n);
                        break;
                    case 21:
                        fVar.f1887m = typedArray.getFloat(index, fVar.f1887m) / 360.0f;
                        break;
                    default:
                        Integer.toHexString(index);
                        f1901a.get(index);
                        break;
                }
            }
        }
    }

    public f() {
        this.f1861d = 4;
        this.f1862e = new HashMap();
    }

    public void Y(HashMap map) {
        a0.c cVar;
        a0.c cVar2;
        for (String str : map.keySet()) {
            if (str.startsWith("CUSTOM")) {
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f1862e.get(str.substring(7));
                if (constraintAttribute != null && constraintAttribute.d() == ConstraintAttribute.AttributeType.FLOAT_TYPE && (cVar = (a0.c) map.get(str)) != null) {
                    cVar.e(this.f1858a, this.f1883i, this.f1884j, this.f1889o, this.f1885k, this.f1886l, this.f1887m, constraintAttribute.e(), constraintAttribute);
                }
            } else {
                float fZ = Z(str);
                if (!Float.isNaN(fZ) && (cVar2 = (a0.c) map.get(str)) != null) {
                    cVar2.d(this.f1858a, this.f1883i, this.f1884j, this.f1889o, this.f1885k, this.f1886l, this.f1887m, fZ);
                }
            }
        }
    }

    public float Z(String str) {
        str.getClass();
        switch (str) {
            case "rotationX":
                return this.f1894t;
            case "rotationY":
                return this.f1895u;
            case "translationX":
                return this.f1898x;
            case "translationY":
                return this.f1899y;
            case "translationZ":
                return this.f1900z;
            case "progress":
                return this.f1888n;
            case "scaleX":
                return this.f1896v;
            case "scaleY":
                return this.f1897w;
            case "rotation":
                return this.f1892r;
            case "elevation":
                return this.f1891q;
            case "transitionPathRotate":
                return this.f1893s;
            case "alpha":
                return this.f1890p;
            case "waveOffset":
                return this.f1886l;
            case "wavePhase":
                return this.f1887m;
            default:
                str.startsWith("CUSTOM");
                return Float.NaN;
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void a(HashMap map) {
        androidx.constraintlayout.motion.widget.a.g("KeyCycle", "add " + map.size() + " values", 2);
        for (String str : map.keySet()) {
            w.j jVar = (w.j) map.get(str);
            if (jVar != null) {
                str.getClass();
                switch (str) {
                    case "rotationX":
                        jVar.c(this.f1858a, this.f1894t);
                        break;
                    case "rotationY":
                        jVar.c(this.f1858a, this.f1895u);
                        break;
                    case "translationX":
                        jVar.c(this.f1858a, this.f1898x);
                        break;
                    case "translationY":
                        jVar.c(this.f1858a, this.f1899y);
                        break;
                    case "translationZ":
                        jVar.c(this.f1858a, this.f1900z);
                        break;
                    case "progress":
                        jVar.c(this.f1858a, this.f1888n);
                        break;
                    case "scaleX":
                        jVar.c(this.f1858a, this.f1896v);
                        break;
                    case "scaleY":
                        jVar.c(this.f1858a, this.f1897w);
                        break;
                    case "rotation":
                        jVar.c(this.f1858a, this.f1892r);
                        break;
                    case "elevation":
                        jVar.c(this.f1858a, this.f1891q);
                        break;
                    case "transitionPathRotate":
                        jVar.c(this.f1858a, this.f1893s);
                        break;
                    case "alpha":
                        jVar.c(this.f1858a, this.f1890p);
                        break;
                    case "waveOffset":
                        jVar.c(this.f1858a, this.f1886l);
                        break;
                    case "wavePhase":
                        jVar.c(this.f1858a, this.f1887m);
                        break;
                    default:
                        str.startsWith("CUSTOM");
                        break;
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    /* JADX INFO: renamed from: b */
    public d clone() {
        return new f().c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public d c(d dVar) {
        super.c(dVar);
        f fVar = (f) dVar;
        this.f1881g = fVar.f1881g;
        this.f1882h = fVar.f1882h;
        this.f1883i = fVar.f1883i;
        this.f1884j = fVar.f1884j;
        this.f1885k = fVar.f1885k;
        this.f1886l = fVar.f1886l;
        this.f1887m = fVar.f1887m;
        this.f1888n = fVar.f1888n;
        this.f1889o = fVar.f1889o;
        this.f1890p = fVar.f1890p;
        this.f1891q = fVar.f1891q;
        this.f1892r = fVar.f1892r;
        this.f1893s = fVar.f1893s;
        this.f1894t = fVar.f1894t;
        this.f1895u = fVar.f1895u;
        this.f1896v = fVar.f1896v;
        this.f1897w = fVar.f1897w;
        this.f1898x = fVar.f1898x;
        this.f1899y = fVar.f1899y;
        this.f1900z = fVar.f1900z;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void d(HashSet hashSet) {
        if (!Float.isNaN(this.f1890p)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f1891q)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f1892r)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f1894t)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f1895u)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f1896v)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f1897w)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f1893s)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f1898x)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f1899y)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f1900z)) {
            hashSet.add("translationZ");
        }
        if (this.f1862e.size() > 0) {
            Iterator it = this.f1862e.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + ((String) it.next()));
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void e(Context context, AttributeSet attributeSet) {
        a.b(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.f2439f6));
    }
}
