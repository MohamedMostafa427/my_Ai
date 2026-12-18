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
public class j extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f1913g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1914h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f1915i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f1916j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f1917k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f1918l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f1919m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f1920n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f1921o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f1922p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f1923q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f1924r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f1925s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f1926t = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f1927u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f1928v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f1929w = Float.NaN;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f1930x = 0.0f;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f1931a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1931a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.e.S6, 1);
            f1931a.append(androidx.constraintlayout.widget.e.f2387b7, 2);
            f1931a.append(androidx.constraintlayout.widget.e.X6, 4);
            f1931a.append(androidx.constraintlayout.widget.e.Y6, 5);
            f1931a.append(androidx.constraintlayout.widget.e.Z6, 6);
            f1931a.append(androidx.constraintlayout.widget.e.V6, 7);
            f1931a.append(androidx.constraintlayout.widget.e.f2458h7, 8);
            f1931a.append(androidx.constraintlayout.widget.e.f2447g7, 9);
            f1931a.append(androidx.constraintlayout.widget.e.f2435f7, 10);
            f1931a.append(androidx.constraintlayout.widget.e.f2411d7, 12);
            f1931a.append(androidx.constraintlayout.widget.e.f2399c7, 13);
            f1931a.append(androidx.constraintlayout.widget.e.W6, 14);
            f1931a.append(androidx.constraintlayout.widget.e.T6, 15);
            f1931a.append(androidx.constraintlayout.widget.e.U6, 16);
            f1931a.append(androidx.constraintlayout.widget.e.f2375a7, 17);
            f1931a.append(androidx.constraintlayout.widget.e.f2423e7, 18);
            f1931a.append(androidx.constraintlayout.widget.e.f2480j7, 20);
            f1931a.append(androidx.constraintlayout.widget.e.f2469i7, 21);
            f1931a.append(androidx.constraintlayout.widget.e.f2491k7, 19);
        }

        public static void a(j jVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f1931a.get(index)) {
                    case 1:
                        jVar.f1915i = typedArray.getFloat(index, jVar.f1915i);
                        break;
                    case 2:
                        jVar.f1916j = typedArray.getDimension(index, jVar.f1916j);
                        break;
                    case 3:
                    case 11:
                    default:
                        Integer.toHexString(index);
                        f1931a.get(index);
                        break;
                    case 4:
                        jVar.f1917k = typedArray.getFloat(index, jVar.f1917k);
                        break;
                    case 5:
                        jVar.f1918l = typedArray.getFloat(index, jVar.f1918l);
                        break;
                    case 6:
                        jVar.f1919m = typedArray.getFloat(index, jVar.f1919m);
                        break;
                    case 7:
                        jVar.f1921o = typedArray.getFloat(index, jVar.f1921o);
                        break;
                    case 8:
                        jVar.f1920n = typedArray.getFloat(index, jVar.f1920n);
                        break;
                    case 9:
                        jVar.f1913g = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.IS_IN_EDIT_MODE) {
                            int resourceId = typedArray.getResourceId(index, jVar.f1854b);
                            jVar.f1854b = resourceId;
                            if (resourceId == -1) {
                                jVar.f1855c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            jVar.f1855c = typedArray.getString(index);
                        } else {
                            jVar.f1854b = typedArray.getResourceId(index, jVar.f1854b);
                        }
                        break;
                    case 12:
                        jVar.f1853a = typedArray.getInt(index, jVar.f1853a);
                        break;
                    case 13:
                        jVar.f1914h = typedArray.getInteger(index, jVar.f1914h);
                        break;
                    case 14:
                        jVar.f1922p = typedArray.getFloat(index, jVar.f1922p);
                        break;
                    case 15:
                        jVar.f1923q = typedArray.getDimension(index, jVar.f1923q);
                        break;
                    case 16:
                        jVar.f1924r = typedArray.getDimension(index, jVar.f1924r);
                        break;
                    case 17:
                        jVar.f1925s = typedArray.getDimension(index, jVar.f1925s);
                        break;
                    case 18:
                        jVar.f1926t = typedArray.getFloat(index, jVar.f1926t);
                        break;
                    case 19:
                        if (typedArray.peekValue(index).type == 3) {
                            jVar.f1928v = typedArray.getString(index);
                            jVar.f1927u = 7;
                        } else {
                            jVar.f1927u = typedArray.getInt(index, jVar.f1927u);
                        }
                        break;
                    case 20:
                        jVar.f1929w = typedArray.getFloat(index, jVar.f1929w);
                        break;
                    case 21:
                        if (typedArray.peekValue(index).type == 5) {
                            jVar.f1930x = typedArray.getDimension(index, jVar.f1930x);
                        } else {
                            jVar.f1930x = typedArray.getFloat(index, jVar.f1930x);
                        }
                        break;
                }
            }
        }
    }

    public j() {
        this.f1856d = 3;
        this.f1857e = new HashMap();
    }

    public void U(HashMap map) {
        for (String str : map.keySet()) {
            a0.f fVar = (a0.f) map.get(str);
            if (fVar != null) {
                if (!str.startsWith("CUSTOM")) {
                    switch (str) {
                        case "rotationX":
                            if (Float.isNaN(this.f1918l)) {
                                break;
                            } else {
                                fVar.b(this.f1853a, this.f1918l, this.f1929w, this.f1927u, this.f1930x);
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.f1919m)) {
                                break;
                            } else {
                                fVar.b(this.f1853a, this.f1919m, this.f1929w, this.f1927u, this.f1930x);
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.f1923q)) {
                                break;
                            } else {
                                fVar.b(this.f1853a, this.f1923q, this.f1929w, this.f1927u, this.f1930x);
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.f1924r)) {
                                break;
                            } else {
                                fVar.b(this.f1853a, this.f1924r, this.f1929w, this.f1927u, this.f1930x);
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.f1925s)) {
                                break;
                            } else {
                                fVar.b(this.f1853a, this.f1925s, this.f1929w, this.f1927u, this.f1930x);
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.f1926t)) {
                                break;
                            } else {
                                fVar.b(this.f1853a, this.f1926t, this.f1929w, this.f1927u, this.f1930x);
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.f1921o)) {
                                break;
                            } else {
                                fVar.b(this.f1853a, this.f1921o, this.f1929w, this.f1927u, this.f1930x);
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.f1922p)) {
                                break;
                            } else {
                                fVar.b(this.f1853a, this.f1922p, this.f1929w, this.f1927u, this.f1930x);
                                break;
                            }
                            break;
                        case "rotation":
                            if (Float.isNaN(this.f1917k)) {
                                break;
                            } else {
                                fVar.b(this.f1853a, this.f1917k, this.f1929w, this.f1927u, this.f1930x);
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.f1916j)) {
                                break;
                            } else {
                                fVar.b(this.f1853a, this.f1916j, this.f1929w, this.f1927u, this.f1930x);
                                break;
                            }
                            break;
                        case "transitionPathRotate":
                            if (Float.isNaN(this.f1920n)) {
                                break;
                            } else {
                                fVar.b(this.f1853a, this.f1920n, this.f1929w, this.f1927u, this.f1930x);
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.f1915i)) {
                                break;
                            } else {
                                fVar.b(this.f1853a, this.f1915i, this.f1929w, this.f1927u, this.f1930x);
                                break;
                            }
                            break;
                    }
                } else {
                    ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f1857e.get(str.substring(7));
                    if (constraintAttribute != null) {
                        ((a0.f.b) fVar).j(this.f1853a, constraintAttribute, this.f1929w, this.f1927u, this.f1930x);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void a(HashMap map) {
        throw new IllegalArgumentException(" KeyTimeCycles do not support SplineSet");
    }

    @Override // androidx.constraintlayout.motion.widget.d
    /* JADX INFO: renamed from: b */
    public d clone() {
        return new j().c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public d c(d dVar) {
        super.c(dVar);
        j jVar = (j) dVar;
        this.f1913g = jVar.f1913g;
        this.f1914h = jVar.f1914h;
        this.f1927u = jVar.f1927u;
        this.f1929w = jVar.f1929w;
        this.f1930x = jVar.f1930x;
        this.f1926t = jVar.f1926t;
        this.f1915i = jVar.f1915i;
        this.f1916j = jVar.f1916j;
        this.f1917k = jVar.f1917k;
        this.f1920n = jVar.f1920n;
        this.f1918l = jVar.f1918l;
        this.f1919m = jVar.f1919m;
        this.f1921o = jVar.f1921o;
        this.f1922p = jVar.f1922p;
        this.f1923q = jVar.f1923q;
        this.f1924r = jVar.f1924r;
        this.f1925s = jVar.f1925s;
        this.f1928v = jVar.f1928v;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void d(HashSet hashSet) {
        if (!Float.isNaN(this.f1915i)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f1916j)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f1917k)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f1918l)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f1919m)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f1923q)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f1924r)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f1925s)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f1920n)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f1921o)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f1922p)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f1926t)) {
            hashSet.add("progress");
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
        a.a(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.R6));
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void h(HashMap map) {
        if (this.f1914h == -1) {
            return;
        }
        if (!Float.isNaN(this.f1915i)) {
            map.put("alpha", Integer.valueOf(this.f1914h));
        }
        if (!Float.isNaN(this.f1916j)) {
            map.put("elevation", Integer.valueOf(this.f1914h));
        }
        if (!Float.isNaN(this.f1917k)) {
            map.put("rotation", Integer.valueOf(this.f1914h));
        }
        if (!Float.isNaN(this.f1918l)) {
            map.put("rotationX", Integer.valueOf(this.f1914h));
        }
        if (!Float.isNaN(this.f1919m)) {
            map.put("rotationY", Integer.valueOf(this.f1914h));
        }
        if (!Float.isNaN(this.f1923q)) {
            map.put("translationX", Integer.valueOf(this.f1914h));
        }
        if (!Float.isNaN(this.f1924r)) {
            map.put("translationY", Integer.valueOf(this.f1914h));
        }
        if (!Float.isNaN(this.f1925s)) {
            map.put("translationZ", Integer.valueOf(this.f1914h));
        }
        if (!Float.isNaN(this.f1920n)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f1914h));
        }
        if (!Float.isNaN(this.f1921o)) {
            map.put("scaleX", Integer.valueOf(this.f1914h));
        }
        if (!Float.isNaN(this.f1921o)) {
            map.put("scaleY", Integer.valueOf(this.f1914h));
        }
        if (!Float.isNaN(this.f1926t)) {
            map.put("progress", Integer.valueOf(this.f1914h));
        }
        if (this.f1857e.size() > 0) {
            Iterator it = this.f1857e.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + ((String) it.next()), Integer.valueOf(this.f1914h));
            }
        }
    }
}
