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
public class j extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f1918g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1919h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f1920i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f1921j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f1922k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f1923l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f1924m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f1925n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f1926o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f1927p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f1928q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f1929r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f1930s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f1931t = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f1932u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f1933v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f1934w = Float.NaN;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f1935x = 0.0f;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f1936a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1936a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.e.S6, 1);
            f1936a.append(androidx.constraintlayout.widget.e.f2392b7, 2);
            f1936a.append(androidx.constraintlayout.widget.e.X6, 4);
            f1936a.append(androidx.constraintlayout.widget.e.Y6, 5);
            f1936a.append(androidx.constraintlayout.widget.e.Z6, 6);
            f1936a.append(androidx.constraintlayout.widget.e.V6, 7);
            f1936a.append(androidx.constraintlayout.widget.e.f2463h7, 8);
            f1936a.append(androidx.constraintlayout.widget.e.f2452g7, 9);
            f1936a.append(androidx.constraintlayout.widget.e.f2440f7, 10);
            f1936a.append(androidx.constraintlayout.widget.e.f2416d7, 12);
            f1936a.append(androidx.constraintlayout.widget.e.f2404c7, 13);
            f1936a.append(androidx.constraintlayout.widget.e.W6, 14);
            f1936a.append(androidx.constraintlayout.widget.e.T6, 15);
            f1936a.append(androidx.constraintlayout.widget.e.U6, 16);
            f1936a.append(androidx.constraintlayout.widget.e.f2380a7, 17);
            f1936a.append(androidx.constraintlayout.widget.e.f2428e7, 18);
            f1936a.append(androidx.constraintlayout.widget.e.f2485j7, 20);
            f1936a.append(androidx.constraintlayout.widget.e.f2474i7, 21);
            f1936a.append(androidx.constraintlayout.widget.e.f2496k7, 19);
        }

        public static void a(j jVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f1936a.get(index)) {
                    case 1:
                        jVar.f1920i = typedArray.getFloat(index, jVar.f1920i);
                        break;
                    case 2:
                        jVar.f1921j = typedArray.getDimension(index, jVar.f1921j);
                        break;
                    case 3:
                    case 11:
                    default:
                        Integer.toHexString(index);
                        f1936a.get(index);
                        break;
                    case 4:
                        jVar.f1922k = typedArray.getFloat(index, jVar.f1922k);
                        break;
                    case 5:
                        jVar.f1923l = typedArray.getFloat(index, jVar.f1923l);
                        break;
                    case 6:
                        jVar.f1924m = typedArray.getFloat(index, jVar.f1924m);
                        break;
                    case 7:
                        jVar.f1926o = typedArray.getFloat(index, jVar.f1926o);
                        break;
                    case 8:
                        jVar.f1925n = typedArray.getFloat(index, jVar.f1925n);
                        break;
                    case 9:
                        jVar.f1918g = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.IS_IN_EDIT_MODE) {
                            int resourceId = typedArray.getResourceId(index, jVar.f1859b);
                            jVar.f1859b = resourceId;
                            if (resourceId == -1) {
                                jVar.f1860c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            jVar.f1860c = typedArray.getString(index);
                        } else {
                            jVar.f1859b = typedArray.getResourceId(index, jVar.f1859b);
                        }
                        break;
                    case 12:
                        jVar.f1858a = typedArray.getInt(index, jVar.f1858a);
                        break;
                    case 13:
                        jVar.f1919h = typedArray.getInteger(index, jVar.f1919h);
                        break;
                    case 14:
                        jVar.f1927p = typedArray.getFloat(index, jVar.f1927p);
                        break;
                    case 15:
                        jVar.f1928q = typedArray.getDimension(index, jVar.f1928q);
                        break;
                    case 16:
                        jVar.f1929r = typedArray.getDimension(index, jVar.f1929r);
                        break;
                    case 17:
                        jVar.f1930s = typedArray.getDimension(index, jVar.f1930s);
                        break;
                    case 18:
                        jVar.f1931t = typedArray.getFloat(index, jVar.f1931t);
                        break;
                    case 19:
                        if (typedArray.peekValue(index).type == 3) {
                            jVar.f1933v = typedArray.getString(index);
                            jVar.f1932u = 7;
                        } else {
                            jVar.f1932u = typedArray.getInt(index, jVar.f1932u);
                        }
                        break;
                    case 20:
                        jVar.f1934w = typedArray.getFloat(index, jVar.f1934w);
                        break;
                    case 21:
                        if (typedArray.peekValue(index).type == 5) {
                            jVar.f1935x = typedArray.getDimension(index, jVar.f1935x);
                        } else {
                            jVar.f1935x = typedArray.getFloat(index, jVar.f1935x);
                        }
                        break;
                }
            }
        }
    }

    public j() {
        this.f1861d = 3;
        this.f1862e = new HashMap();
    }

    public void U(HashMap map) {
        for (String str : map.keySet()) {
            a0.f fVar = (a0.f) map.get(str);
            if (fVar != null) {
                if (!str.startsWith("CUSTOM")) {
                    switch (str) {
                        case "rotationX":
                            if (Float.isNaN(this.f1923l)) {
                                break;
                            } else {
                                fVar.b(this.f1858a, this.f1923l, this.f1934w, this.f1932u, this.f1935x);
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.f1924m)) {
                                break;
                            } else {
                                fVar.b(this.f1858a, this.f1924m, this.f1934w, this.f1932u, this.f1935x);
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.f1928q)) {
                                break;
                            } else {
                                fVar.b(this.f1858a, this.f1928q, this.f1934w, this.f1932u, this.f1935x);
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.f1929r)) {
                                break;
                            } else {
                                fVar.b(this.f1858a, this.f1929r, this.f1934w, this.f1932u, this.f1935x);
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.f1930s)) {
                                break;
                            } else {
                                fVar.b(this.f1858a, this.f1930s, this.f1934w, this.f1932u, this.f1935x);
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.f1931t)) {
                                break;
                            } else {
                                fVar.b(this.f1858a, this.f1931t, this.f1934w, this.f1932u, this.f1935x);
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.f1926o)) {
                                break;
                            } else {
                                fVar.b(this.f1858a, this.f1926o, this.f1934w, this.f1932u, this.f1935x);
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.f1927p)) {
                                break;
                            } else {
                                fVar.b(this.f1858a, this.f1927p, this.f1934w, this.f1932u, this.f1935x);
                                break;
                            }
                            break;
                        case "rotation":
                            if (Float.isNaN(this.f1922k)) {
                                break;
                            } else {
                                fVar.b(this.f1858a, this.f1922k, this.f1934w, this.f1932u, this.f1935x);
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.f1921j)) {
                                break;
                            } else {
                                fVar.b(this.f1858a, this.f1921j, this.f1934w, this.f1932u, this.f1935x);
                                break;
                            }
                            break;
                        case "transitionPathRotate":
                            if (Float.isNaN(this.f1925n)) {
                                break;
                            } else {
                                fVar.b(this.f1858a, this.f1925n, this.f1934w, this.f1932u, this.f1935x);
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.f1920i)) {
                                break;
                            } else {
                                fVar.b(this.f1858a, this.f1920i, this.f1934w, this.f1932u, this.f1935x);
                                break;
                            }
                            break;
                    }
                } else {
                    ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f1862e.get(str.substring(7));
                    if (constraintAttribute != null) {
                        ((a0.f.b) fVar).j(this.f1858a, constraintAttribute, this.f1934w, this.f1932u, this.f1935x);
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
        this.f1918g = jVar.f1918g;
        this.f1919h = jVar.f1919h;
        this.f1932u = jVar.f1932u;
        this.f1934w = jVar.f1934w;
        this.f1935x = jVar.f1935x;
        this.f1931t = jVar.f1931t;
        this.f1920i = jVar.f1920i;
        this.f1921j = jVar.f1921j;
        this.f1922k = jVar.f1922k;
        this.f1925n = jVar.f1925n;
        this.f1923l = jVar.f1923l;
        this.f1924m = jVar.f1924m;
        this.f1926o = jVar.f1926o;
        this.f1927p = jVar.f1927p;
        this.f1928q = jVar.f1928q;
        this.f1929r = jVar.f1929r;
        this.f1930s = jVar.f1930s;
        this.f1933v = jVar.f1933v;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void d(HashSet hashSet) {
        if (!Float.isNaN(this.f1920i)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f1921j)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f1922k)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f1923l)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f1924m)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f1928q)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f1929r)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f1930s)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f1925n)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f1926o)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f1927p)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f1931t)) {
            hashSet.add("progress");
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
        a.a(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.R6));
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void h(HashMap map) {
        if (this.f1919h == -1) {
            return;
        }
        if (!Float.isNaN(this.f1920i)) {
            map.put("alpha", Integer.valueOf(this.f1919h));
        }
        if (!Float.isNaN(this.f1921j)) {
            map.put("elevation", Integer.valueOf(this.f1919h));
        }
        if (!Float.isNaN(this.f1922k)) {
            map.put("rotation", Integer.valueOf(this.f1919h));
        }
        if (!Float.isNaN(this.f1923l)) {
            map.put("rotationX", Integer.valueOf(this.f1919h));
        }
        if (!Float.isNaN(this.f1924m)) {
            map.put("rotationY", Integer.valueOf(this.f1919h));
        }
        if (!Float.isNaN(this.f1928q)) {
            map.put("translationX", Integer.valueOf(this.f1919h));
        }
        if (!Float.isNaN(this.f1929r)) {
            map.put("translationY", Integer.valueOf(this.f1919h));
        }
        if (!Float.isNaN(this.f1930s)) {
            map.put("translationZ", Integer.valueOf(this.f1919h));
        }
        if (!Float.isNaN(this.f1925n)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f1919h));
        }
        if (!Float.isNaN(this.f1926o)) {
            map.put("scaleX", Integer.valueOf(this.f1919h));
        }
        if (!Float.isNaN(this.f1926o)) {
            map.put("scaleY", Integer.valueOf(this.f1919h));
        }
        if (!Float.isNaN(this.f1931t)) {
            map.put("progress", Integer.valueOf(this.f1919h));
        }
        if (this.f1862e.size() > 0) {
            Iterator it = this.f1862e.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + ((String) it.next()), Integer.valueOf(this.f1919h));
            }
        }
    }
}
