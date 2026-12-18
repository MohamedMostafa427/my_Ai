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
public class e extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f1863g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1864h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1865i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f1866j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f1867k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f1868l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f1869m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f1870n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f1871o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f1872p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f1873q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f1874r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f1875s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f1876t = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f1877u = Float.NaN;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f1878v = Float.NaN;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f1879w = Float.NaN;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f1880a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1880a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.e.N5, 1);
            f1880a.append(androidx.constraintlayout.widget.e.Y5, 2);
            f1880a.append(androidx.constraintlayout.widget.e.U5, 4);
            f1880a.append(androidx.constraintlayout.widget.e.V5, 5);
            f1880a.append(androidx.constraintlayout.widget.e.W5, 6);
            f1880a.append(androidx.constraintlayout.widget.e.O5, 19);
            f1880a.append(androidx.constraintlayout.widget.e.P5, 20);
            f1880a.append(androidx.constraintlayout.widget.e.S5, 7);
            f1880a.append(androidx.constraintlayout.widget.e.f2427e6, 8);
            f1880a.append(androidx.constraintlayout.widget.e.f2415d6, 9);
            f1880a.append(androidx.constraintlayout.widget.e.f2403c6, 10);
            f1880a.append(androidx.constraintlayout.widget.e.f2379a6, 12);
            f1880a.append(androidx.constraintlayout.widget.e.Z5, 13);
            f1880a.append(androidx.constraintlayout.widget.e.T5, 14);
            f1880a.append(androidx.constraintlayout.widget.e.Q5, 15);
            f1880a.append(androidx.constraintlayout.widget.e.R5, 16);
            f1880a.append(androidx.constraintlayout.widget.e.X5, 17);
            f1880a.append(androidx.constraintlayout.widget.e.f2391b6, 18);
        }

        public static void a(e eVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f1880a.get(index)) {
                    case 1:
                        eVar.f1866j = typedArray.getFloat(index, eVar.f1866j);
                        break;
                    case 2:
                        eVar.f1867k = typedArray.getDimension(index, eVar.f1867k);
                        break;
                    case 3:
                    case 11:
                    default:
                        Integer.toHexString(index);
                        f1880a.get(index);
                        break;
                    case 4:
                        eVar.f1868l = typedArray.getFloat(index, eVar.f1868l);
                        break;
                    case 5:
                        eVar.f1869m = typedArray.getFloat(index, eVar.f1869m);
                        break;
                    case 6:
                        eVar.f1870n = typedArray.getFloat(index, eVar.f1870n);
                        break;
                    case 7:
                        eVar.f1874r = typedArray.getFloat(index, eVar.f1874r);
                        break;
                    case 8:
                        eVar.f1873q = typedArray.getFloat(index, eVar.f1873q);
                        break;
                    case 9:
                        eVar.f1863g = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.IS_IN_EDIT_MODE) {
                            int resourceId = typedArray.getResourceId(index, eVar.f1859b);
                            eVar.f1859b = resourceId;
                            if (resourceId == -1) {
                                eVar.f1860c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            eVar.f1860c = typedArray.getString(index);
                        } else {
                            eVar.f1859b = typedArray.getResourceId(index, eVar.f1859b);
                        }
                        break;
                    case 12:
                        eVar.f1858a = typedArray.getInt(index, eVar.f1858a);
                        break;
                    case 13:
                        eVar.f1864h = typedArray.getInteger(index, eVar.f1864h);
                        break;
                    case 14:
                        eVar.f1875s = typedArray.getFloat(index, eVar.f1875s);
                        break;
                    case 15:
                        eVar.f1876t = typedArray.getDimension(index, eVar.f1876t);
                        break;
                    case 16:
                        eVar.f1877u = typedArray.getDimension(index, eVar.f1877u);
                        break;
                    case 17:
                        eVar.f1878v = typedArray.getDimension(index, eVar.f1878v);
                        break;
                    case 18:
                        eVar.f1879w = typedArray.getFloat(index, eVar.f1879w);
                        break;
                    case 19:
                        eVar.f1871o = typedArray.getDimension(index, eVar.f1871o);
                        break;
                    case 20:
                        eVar.f1872p = typedArray.getDimension(index, eVar.f1872p);
                        break;
                }
            }
        }
    }

    public e() {
        this.f1861d = 1;
        this.f1862e = new HashMap();
    }

    public void R(String str, Object obj) {
        str.getClass();
        switch (str) {
            case "motionProgress":
                this.f1879w = k(obj);
                break;
            case "transitionEasing":
                this.f1863g = obj.toString();
                break;
            case "rotationX":
                this.f1869m = k(obj);
                break;
            case "rotationY":
                this.f1870n = k(obj);
                break;
            case "translationX":
                this.f1876t = k(obj);
                break;
            case "translationY":
                this.f1877u = k(obj);
                break;
            case "translationZ":
                this.f1878v = k(obj);
                break;
            case "scaleX":
                this.f1874r = k(obj);
                break;
            case "scaleY":
                this.f1875s = k(obj);
                break;
            case "transformPivotX":
                this.f1871o = k(obj);
                break;
            case "transformPivotY":
                this.f1872p = k(obj);
                break;
            case "rotation":
                this.f1868l = k(obj);
                break;
            case "elevation":
                this.f1867k = k(obj);
                break;
            case "transitionPathRotate":
                this.f1873q = k(obj);
                break;
            case "alpha":
                this.f1866j = k(obj);
                break;
            case "curveFit":
                this.f1864h = l(obj);
                break;
            case "visibility":
                this.f1865i = j(obj);
                break;
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void a(HashMap map) {
        for (String str : map.keySet()) {
            w.j jVar = (w.j) map.get(str);
            if (jVar != null) {
                if (!str.startsWith("CUSTOM")) {
                    switch (str) {
                        case "rotationX":
                            if (Float.isNaN(this.f1869m)) {
                                break;
                            } else {
                                jVar.c(this.f1858a, this.f1869m);
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.f1870n)) {
                                break;
                            } else {
                                jVar.c(this.f1858a, this.f1870n);
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.f1876t)) {
                                break;
                            } else {
                                jVar.c(this.f1858a, this.f1876t);
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.f1877u)) {
                                break;
                            } else {
                                jVar.c(this.f1858a, this.f1877u);
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.f1878v)) {
                                break;
                            } else {
                                jVar.c(this.f1858a, this.f1878v);
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.f1879w)) {
                                break;
                            } else {
                                jVar.c(this.f1858a, this.f1879w);
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.f1874r)) {
                                break;
                            } else {
                                jVar.c(this.f1858a, this.f1874r);
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.f1875s)) {
                                break;
                            } else {
                                jVar.c(this.f1858a, this.f1875s);
                                break;
                            }
                            break;
                        case "transformPivotX":
                            if (Float.isNaN(this.f1869m)) {
                                break;
                            } else {
                                jVar.c(this.f1858a, this.f1871o);
                                break;
                            }
                            break;
                        case "transformPivotY":
                            if (Float.isNaN(this.f1870n)) {
                                break;
                            } else {
                                jVar.c(this.f1858a, this.f1872p);
                                break;
                            }
                            break;
                        case "rotation":
                            if (Float.isNaN(this.f1868l)) {
                                break;
                            } else {
                                jVar.c(this.f1858a, this.f1868l);
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.f1867k)) {
                                break;
                            } else {
                                jVar.c(this.f1858a, this.f1867k);
                                break;
                            }
                            break;
                        case "transitionPathRotate":
                            if (Float.isNaN(this.f1873q)) {
                                break;
                            } else {
                                jVar.c(this.f1858a, this.f1873q);
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.f1866j)) {
                                break;
                            } else {
                                jVar.c(this.f1858a, this.f1866j);
                                break;
                            }
                            break;
                    }
                } else {
                    ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f1862e.get(str.substring(7));
                    if (constraintAttribute != null) {
                        ((a0.d.b) jVar).i(this.f1858a, constraintAttribute);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    /* JADX INFO: renamed from: b */
    public d clone() {
        return new e().c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public d c(d dVar) {
        super.c(dVar);
        e eVar = (e) dVar;
        this.f1864h = eVar.f1864h;
        this.f1865i = eVar.f1865i;
        this.f1866j = eVar.f1866j;
        this.f1867k = eVar.f1867k;
        this.f1868l = eVar.f1868l;
        this.f1869m = eVar.f1869m;
        this.f1870n = eVar.f1870n;
        this.f1871o = eVar.f1871o;
        this.f1872p = eVar.f1872p;
        this.f1873q = eVar.f1873q;
        this.f1874r = eVar.f1874r;
        this.f1875s = eVar.f1875s;
        this.f1876t = eVar.f1876t;
        this.f1877u = eVar.f1877u;
        this.f1878v = eVar.f1878v;
        this.f1879w = eVar.f1879w;
        this.f1863g = eVar.f1863g;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void d(HashSet hashSet) {
        if (!Float.isNaN(this.f1866j)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f1867k)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f1868l)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f1869m)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f1870n)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f1871o)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.f1872p)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.f1876t)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f1877u)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f1878v)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f1873q)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f1874r)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f1875s)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f1879w)) {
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
        a.a(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.M5));
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void h(HashMap map) {
        if (this.f1864h == -1) {
            return;
        }
        if (!Float.isNaN(this.f1866j)) {
            map.put("alpha", Integer.valueOf(this.f1864h));
        }
        if (!Float.isNaN(this.f1867k)) {
            map.put("elevation", Integer.valueOf(this.f1864h));
        }
        if (!Float.isNaN(this.f1868l)) {
            map.put("rotation", Integer.valueOf(this.f1864h));
        }
        if (!Float.isNaN(this.f1869m)) {
            map.put("rotationX", Integer.valueOf(this.f1864h));
        }
        if (!Float.isNaN(this.f1870n)) {
            map.put("rotationY", Integer.valueOf(this.f1864h));
        }
        if (!Float.isNaN(this.f1871o)) {
            map.put("transformPivotX", Integer.valueOf(this.f1864h));
        }
        if (!Float.isNaN(this.f1872p)) {
            map.put("transformPivotY", Integer.valueOf(this.f1864h));
        }
        if (!Float.isNaN(this.f1876t)) {
            map.put("translationX", Integer.valueOf(this.f1864h));
        }
        if (!Float.isNaN(this.f1877u)) {
            map.put("translationY", Integer.valueOf(this.f1864h));
        }
        if (!Float.isNaN(this.f1878v)) {
            map.put("translationZ", Integer.valueOf(this.f1864h));
        }
        if (!Float.isNaN(this.f1873q)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f1864h));
        }
        if (!Float.isNaN(this.f1874r)) {
            map.put("scaleX", Integer.valueOf(this.f1864h));
        }
        if (!Float.isNaN(this.f1875s)) {
            map.put("scaleY", Integer.valueOf(this.f1864h));
        }
        if (!Float.isNaN(this.f1879w)) {
            map.put("progress", Integer.valueOf(this.f1864h));
        }
        if (this.f1862e.size() > 0) {
            Iterator it = this.f1862e.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + ((String) it.next()), Integer.valueOf(this.f1864h));
            }
        }
    }
}
