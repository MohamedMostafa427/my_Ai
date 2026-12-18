package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class f extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f1876g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1877h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1878i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f1879j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f1880k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f1881l = 0.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f1882m = 0.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f1883n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f1884o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f1885p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f1886q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f1887r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f1888s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f1889t = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f1890u = Float.NaN;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f1891v = Float.NaN;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f1892w = Float.NaN;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f1893x = Float.NaN;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f1894y = Float.NaN;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f1895z = Float.NaN;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f1896a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1896a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.e.f2589t6, 1);
            f1896a.append(androidx.constraintlayout.widget.e.f2567r6, 2);
            f1896a.append(androidx.constraintlayout.widget.e.f2600u6, 3);
            f1896a.append(androidx.constraintlayout.widget.e.f2556q6, 4);
            f1896a.append(androidx.constraintlayout.widget.e.f2655z6, 5);
            f1896a.append(androidx.constraintlayout.widget.e.f2633x6, 6);
            f1896a.append(androidx.constraintlayout.widget.e.f2622w6, 7);
            f1896a.append(androidx.constraintlayout.widget.e.A6, 8);
            f1896a.append(androidx.constraintlayout.widget.e.f2446g6, 9);
            f1896a.append(androidx.constraintlayout.widget.e.f2545p6, 10);
            f1896a.append(androidx.constraintlayout.widget.e.f2501l6, 11);
            f1896a.append(androidx.constraintlayout.widget.e.f2512m6, 12);
            f1896a.append(androidx.constraintlayout.widget.e.f2523n6, 13);
            f1896a.append(androidx.constraintlayout.widget.e.f2611v6, 14);
            f1896a.append(androidx.constraintlayout.widget.e.f2479j6, 15);
            f1896a.append(androidx.constraintlayout.widget.e.f2490k6, 16);
            f1896a.append(androidx.constraintlayout.widget.e.f2457h6, 17);
            f1896a.append(androidx.constraintlayout.widget.e.f2468i6, 18);
            f1896a.append(androidx.constraintlayout.widget.e.f2534o6, 19);
            f1896a.append(androidx.constraintlayout.widget.e.f2578s6, 20);
            f1896a.append(androidx.constraintlayout.widget.e.f2644y6, 21);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(f fVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f1896a.get(index)) {
                    case 1:
                        if (MotionLayout.IS_IN_EDIT_MODE) {
                            int resourceId = typedArray.getResourceId(index, fVar.f1854b);
                            fVar.f1854b = resourceId;
                            if (resourceId == -1) {
                                fVar.f1855c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            fVar.f1855c = typedArray.getString(index);
                        } else {
                            fVar.f1854b = typedArray.getResourceId(index, fVar.f1854b);
                        }
                        break;
                    case 2:
                        fVar.f1853a = typedArray.getInt(index, fVar.f1853a);
                        break;
                    case 3:
                        fVar.f1876g = typedArray.getString(index);
                        break;
                    case 4:
                        fVar.f1877h = typedArray.getInteger(index, fVar.f1877h);
                        break;
                    case 5:
                        if (typedArray.peekValue(index).type == 3) {
                            fVar.f1879j = typedArray.getString(index);
                            fVar.f1878i = 7;
                        } else {
                            fVar.f1878i = typedArray.getInt(index, fVar.f1878i);
                        }
                        break;
                    case 6:
                        fVar.f1880k = typedArray.getFloat(index, fVar.f1880k);
                        break;
                    case 7:
                        if (typedArray.peekValue(index).type == 5) {
                            fVar.f1881l = typedArray.getDimension(index, fVar.f1881l);
                        } else {
                            fVar.f1881l = typedArray.getFloat(index, fVar.f1881l);
                        }
                        break;
                    case 8:
                        fVar.f1884o = typedArray.getInt(index, fVar.f1884o);
                        break;
                    case 9:
                        fVar.f1885p = typedArray.getFloat(index, fVar.f1885p);
                        break;
                    case 10:
                        fVar.f1886q = typedArray.getDimension(index, fVar.f1886q);
                        break;
                    case 11:
                        fVar.f1887r = typedArray.getFloat(index, fVar.f1887r);
                        break;
                    case 12:
                        fVar.f1889t = typedArray.getFloat(index, fVar.f1889t);
                        break;
                    case 13:
                        fVar.f1890u = typedArray.getFloat(index, fVar.f1890u);
                        break;
                    case 14:
                        fVar.f1888s = typedArray.getFloat(index, fVar.f1888s);
                        break;
                    case 15:
                        fVar.f1891v = typedArray.getFloat(index, fVar.f1891v);
                        break;
                    case 16:
                        fVar.f1892w = typedArray.getFloat(index, fVar.f1892w);
                        break;
                    case 17:
                        fVar.f1893x = typedArray.getDimension(index, fVar.f1893x);
                        break;
                    case 18:
                        fVar.f1894y = typedArray.getDimension(index, fVar.f1894y);
                        break;
                    case 19:
                        fVar.f1895z = typedArray.getDimension(index, fVar.f1895z);
                        break;
                    case 20:
                        fVar.f1883n = typedArray.getFloat(index, fVar.f1883n);
                        break;
                    case 21:
                        fVar.f1882m = typedArray.getFloat(index, fVar.f1882m) / 360.0f;
                        break;
                    default:
                        Integer.toHexString(index);
                        f1896a.get(index);
                        break;
                }
            }
        }
    }

    public f() {
        this.f1856d = 4;
        this.f1857e = new HashMap();
    }

    public void Y(HashMap map) {
        a0.c cVar;
        a0.c cVar2;
        for (String str : map.keySet()) {
            if (str.startsWith("CUSTOM")) {
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f1857e.get(str.substring(7));
                if (constraintAttribute != null && constraintAttribute.d() == ConstraintAttribute.AttributeType.FLOAT_TYPE && (cVar = (a0.c) map.get(str)) != null) {
                    cVar.e(this.f1853a, this.f1878i, this.f1879j, this.f1884o, this.f1880k, this.f1881l, this.f1882m, constraintAttribute.e(), constraintAttribute);
                }
            } else {
                float fZ = Z(str);
                if (!Float.isNaN(fZ) && (cVar2 = (a0.c) map.get(str)) != null) {
                    cVar2.d(this.f1853a, this.f1878i, this.f1879j, this.f1884o, this.f1880k, this.f1881l, this.f1882m, fZ);
                }
            }
        }
    }

    public float Z(String str) {
        str.getClass();
        switch (str) {
            case "rotationX":
                return this.f1889t;
            case "rotationY":
                return this.f1890u;
            case "translationX":
                return this.f1893x;
            case "translationY":
                return this.f1894y;
            case "translationZ":
                return this.f1895z;
            case "progress":
                return this.f1883n;
            case "scaleX":
                return this.f1891v;
            case "scaleY":
                return this.f1892w;
            case "rotation":
                return this.f1887r;
            case "elevation":
                return this.f1886q;
            case "transitionPathRotate":
                return this.f1888s;
            case "alpha":
                return this.f1885p;
            case "waveOffset":
                return this.f1881l;
            case "wavePhase":
                return this.f1882m;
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
                        jVar.c(this.f1853a, this.f1889t);
                        break;
                    case "rotationY":
                        jVar.c(this.f1853a, this.f1890u);
                        break;
                    case "translationX":
                        jVar.c(this.f1853a, this.f1893x);
                        break;
                    case "translationY":
                        jVar.c(this.f1853a, this.f1894y);
                        break;
                    case "translationZ":
                        jVar.c(this.f1853a, this.f1895z);
                        break;
                    case "progress":
                        jVar.c(this.f1853a, this.f1883n);
                        break;
                    case "scaleX":
                        jVar.c(this.f1853a, this.f1891v);
                        break;
                    case "scaleY":
                        jVar.c(this.f1853a, this.f1892w);
                        break;
                    case "rotation":
                        jVar.c(this.f1853a, this.f1887r);
                        break;
                    case "elevation":
                        jVar.c(this.f1853a, this.f1886q);
                        break;
                    case "transitionPathRotate":
                        jVar.c(this.f1853a, this.f1888s);
                        break;
                    case "alpha":
                        jVar.c(this.f1853a, this.f1885p);
                        break;
                    case "waveOffset":
                        jVar.c(this.f1853a, this.f1881l);
                        break;
                    case "wavePhase":
                        jVar.c(this.f1853a, this.f1882m);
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
        this.f1876g = fVar.f1876g;
        this.f1877h = fVar.f1877h;
        this.f1878i = fVar.f1878i;
        this.f1879j = fVar.f1879j;
        this.f1880k = fVar.f1880k;
        this.f1881l = fVar.f1881l;
        this.f1882m = fVar.f1882m;
        this.f1883n = fVar.f1883n;
        this.f1884o = fVar.f1884o;
        this.f1885p = fVar.f1885p;
        this.f1886q = fVar.f1886q;
        this.f1887r = fVar.f1887r;
        this.f1888s = fVar.f1888s;
        this.f1889t = fVar.f1889t;
        this.f1890u = fVar.f1890u;
        this.f1891v = fVar.f1891v;
        this.f1892w = fVar.f1892w;
        this.f1893x = fVar.f1893x;
        this.f1894y = fVar.f1894y;
        this.f1895z = fVar.f1895z;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void d(HashSet hashSet) {
        if (!Float.isNaN(this.f1885p)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f1886q)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f1887r)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f1889t)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f1890u)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f1891v)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f1892w)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f1888s)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f1893x)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f1894y)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f1895z)) {
            hashSet.add("translationZ");
        }
        if (this.f1857e.size() > 0) {
            Iterator it = this.f1857e.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + ((String) it.next()));
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void e(Context context, AttributeSet attributeSet) {
        a.b(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.f2434f6));
    }
}
