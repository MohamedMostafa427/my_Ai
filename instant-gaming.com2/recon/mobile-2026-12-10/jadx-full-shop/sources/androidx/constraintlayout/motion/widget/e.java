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
public class e extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f1858g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1859h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1860i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f1861j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f1862k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f1863l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f1864m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f1865n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f1866o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f1867p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f1868q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f1869r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f1870s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f1871t = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f1872u = Float.NaN;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f1873v = Float.NaN;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f1874w = Float.NaN;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f1875a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1875a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.e.N5, 1);
            f1875a.append(androidx.constraintlayout.widget.e.Y5, 2);
            f1875a.append(androidx.constraintlayout.widget.e.U5, 4);
            f1875a.append(androidx.constraintlayout.widget.e.V5, 5);
            f1875a.append(androidx.constraintlayout.widget.e.W5, 6);
            f1875a.append(androidx.constraintlayout.widget.e.O5, 19);
            f1875a.append(androidx.constraintlayout.widget.e.P5, 20);
            f1875a.append(androidx.constraintlayout.widget.e.S5, 7);
            f1875a.append(androidx.constraintlayout.widget.e.f2422e6, 8);
            f1875a.append(androidx.constraintlayout.widget.e.f2410d6, 9);
            f1875a.append(androidx.constraintlayout.widget.e.f2398c6, 10);
            f1875a.append(androidx.constraintlayout.widget.e.f2374a6, 12);
            f1875a.append(androidx.constraintlayout.widget.e.Z5, 13);
            f1875a.append(androidx.constraintlayout.widget.e.T5, 14);
            f1875a.append(androidx.constraintlayout.widget.e.Q5, 15);
            f1875a.append(androidx.constraintlayout.widget.e.R5, 16);
            f1875a.append(androidx.constraintlayout.widget.e.X5, 17);
            f1875a.append(androidx.constraintlayout.widget.e.f2386b6, 18);
        }

        public static void a(e eVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f1875a.get(index)) {
                    case 1:
                        eVar.f1861j = typedArray.getFloat(index, eVar.f1861j);
                        break;
                    case 2:
                        eVar.f1862k = typedArray.getDimension(index, eVar.f1862k);
                        break;
                    case 3:
                    case 11:
                    default:
                        Integer.toHexString(index);
                        f1875a.get(index);
                        break;
                    case 4:
                        eVar.f1863l = typedArray.getFloat(index, eVar.f1863l);
                        break;
                    case 5:
                        eVar.f1864m = typedArray.getFloat(index, eVar.f1864m);
                        break;
                    case 6:
                        eVar.f1865n = typedArray.getFloat(index, eVar.f1865n);
                        break;
                    case 7:
                        eVar.f1869r = typedArray.getFloat(index, eVar.f1869r);
                        break;
                    case 8:
                        eVar.f1868q = typedArray.getFloat(index, eVar.f1868q);
                        break;
                    case 9:
                        eVar.f1858g = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.IS_IN_EDIT_MODE) {
                            int resourceId = typedArray.getResourceId(index, eVar.f1854b);
                            eVar.f1854b = resourceId;
                            if (resourceId == -1) {
                                eVar.f1855c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            eVar.f1855c = typedArray.getString(index);
                        } else {
                            eVar.f1854b = typedArray.getResourceId(index, eVar.f1854b);
                        }
                        break;
                    case 12:
                        eVar.f1853a = typedArray.getInt(index, eVar.f1853a);
                        break;
                    case 13:
                        eVar.f1859h = typedArray.getInteger(index, eVar.f1859h);
                        break;
                    case 14:
                        eVar.f1870s = typedArray.getFloat(index, eVar.f1870s);
                        break;
                    case 15:
                        eVar.f1871t = typedArray.getDimension(index, eVar.f1871t);
                        break;
                    case 16:
                        eVar.f1872u = typedArray.getDimension(index, eVar.f1872u);
                        break;
                    case 17:
                        eVar.f1873v = typedArray.getDimension(index, eVar.f1873v);
                        break;
                    case 18:
                        eVar.f1874w = typedArray.getFloat(index, eVar.f1874w);
                        break;
                    case 19:
                        eVar.f1866o = typedArray.getDimension(index, eVar.f1866o);
                        break;
                    case 20:
                        eVar.f1867p = typedArray.getDimension(index, eVar.f1867p);
                        break;
                }
            }
        }
    }

    public e() {
        this.f1856d = 1;
        this.f1857e = new HashMap();
    }

    public void R(String str, Object obj) {
        str.getClass();
        switch (str) {
            case "motionProgress":
                this.f1874w = k(obj);
                break;
            case "transitionEasing":
                this.f1858g = obj.toString();
                break;
            case "rotationX":
                this.f1864m = k(obj);
                break;
            case "rotationY":
                this.f1865n = k(obj);
                break;
            case "translationX":
                this.f1871t = k(obj);
                break;
            case "translationY":
                this.f1872u = k(obj);
                break;
            case "translationZ":
                this.f1873v = k(obj);
                break;
            case "scaleX":
                this.f1869r = k(obj);
                break;
            case "scaleY":
                this.f1870s = k(obj);
                break;
            case "transformPivotX":
                this.f1866o = k(obj);
                break;
            case "transformPivotY":
                this.f1867p = k(obj);
                break;
            case "rotation":
                this.f1863l = k(obj);
                break;
            case "elevation":
                this.f1862k = k(obj);
                break;
            case "transitionPathRotate":
                this.f1868q = k(obj);
                break;
            case "alpha":
                this.f1861j = k(obj);
                break;
            case "curveFit":
                this.f1859h = l(obj);
                break;
            case "visibility":
                this.f1860i = j(obj);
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
                            if (Float.isNaN(this.f1864m)) {
                                break;
                            } else {
                                jVar.c(this.f1853a, this.f1864m);
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.f1865n)) {
                                break;
                            } else {
                                jVar.c(this.f1853a, this.f1865n);
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.f1871t)) {
                                break;
                            } else {
                                jVar.c(this.f1853a, this.f1871t);
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.f1872u)) {
                                break;
                            } else {
                                jVar.c(this.f1853a, this.f1872u);
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.f1873v)) {
                                break;
                            } else {
                                jVar.c(this.f1853a, this.f1873v);
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.f1874w)) {
                                break;
                            } else {
                                jVar.c(this.f1853a, this.f1874w);
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.f1869r)) {
                                break;
                            } else {
                                jVar.c(this.f1853a, this.f1869r);
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.f1870s)) {
                                break;
                            } else {
                                jVar.c(this.f1853a, this.f1870s);
                                break;
                            }
                            break;
                        case "transformPivotX":
                            if (Float.isNaN(this.f1864m)) {
                                break;
                            } else {
                                jVar.c(this.f1853a, this.f1866o);
                                break;
                            }
                            break;
                        case "transformPivotY":
                            if (Float.isNaN(this.f1865n)) {
                                break;
                            } else {
                                jVar.c(this.f1853a, this.f1867p);
                                break;
                            }
                            break;
                        case "rotation":
                            if (Float.isNaN(this.f1863l)) {
                                break;
                            } else {
                                jVar.c(this.f1853a, this.f1863l);
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.f1862k)) {
                                break;
                            } else {
                                jVar.c(this.f1853a, this.f1862k);
                                break;
                            }
                            break;
                        case "transitionPathRotate":
                            if (Float.isNaN(this.f1868q)) {
                                break;
                            } else {
                                jVar.c(this.f1853a, this.f1868q);
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.f1861j)) {
                                break;
                            } else {
                                jVar.c(this.f1853a, this.f1861j);
                                break;
                            }
                            break;
                    }
                } else {
                    ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f1857e.get(str.substring(7));
                    if (constraintAttribute != null) {
                        ((a0.d.b) jVar).i(this.f1853a, constraintAttribute);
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
        this.f1859h = eVar.f1859h;
        this.f1860i = eVar.f1860i;
        this.f1861j = eVar.f1861j;
        this.f1862k = eVar.f1862k;
        this.f1863l = eVar.f1863l;
        this.f1864m = eVar.f1864m;
        this.f1865n = eVar.f1865n;
        this.f1866o = eVar.f1866o;
        this.f1867p = eVar.f1867p;
        this.f1868q = eVar.f1868q;
        this.f1869r = eVar.f1869r;
        this.f1870s = eVar.f1870s;
        this.f1871t = eVar.f1871t;
        this.f1872u = eVar.f1872u;
        this.f1873v = eVar.f1873v;
        this.f1874w = eVar.f1874w;
        this.f1858g = eVar.f1858g;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void d(HashSet hashSet) {
        if (!Float.isNaN(this.f1861j)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f1862k)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f1863l)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f1864m)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f1865n)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f1866o)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.f1867p)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.f1871t)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f1872u)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f1873v)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f1868q)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f1869r)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f1870s)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f1874w)) {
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
        a.a(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.M5));
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void h(HashMap map) {
        if (this.f1859h == -1) {
            return;
        }
        if (!Float.isNaN(this.f1861j)) {
            map.put("alpha", Integer.valueOf(this.f1859h));
        }
        if (!Float.isNaN(this.f1862k)) {
            map.put("elevation", Integer.valueOf(this.f1859h));
        }
        if (!Float.isNaN(this.f1863l)) {
            map.put("rotation", Integer.valueOf(this.f1859h));
        }
        if (!Float.isNaN(this.f1864m)) {
            map.put("rotationX", Integer.valueOf(this.f1859h));
        }
        if (!Float.isNaN(this.f1865n)) {
            map.put("rotationY", Integer.valueOf(this.f1859h));
        }
        if (!Float.isNaN(this.f1866o)) {
            map.put("transformPivotX", Integer.valueOf(this.f1859h));
        }
        if (!Float.isNaN(this.f1867p)) {
            map.put("transformPivotY", Integer.valueOf(this.f1859h));
        }
        if (!Float.isNaN(this.f1871t)) {
            map.put("translationX", Integer.valueOf(this.f1859h));
        }
        if (!Float.isNaN(this.f1872u)) {
            map.put("translationY", Integer.valueOf(this.f1859h));
        }
        if (!Float.isNaN(this.f1873v)) {
            map.put("translationZ", Integer.valueOf(this.f1859h));
        }
        if (!Float.isNaN(this.f1868q)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f1859h));
        }
        if (!Float.isNaN(this.f1869r)) {
            map.put("scaleX", Integer.valueOf(this.f1859h));
        }
        if (!Float.isNaN(this.f1870s)) {
            map.put("scaleY", Integer.valueOf(this.f1859h));
        }
        if (!Float.isNaN(this.f1874w)) {
            map.put("progress", Integer.valueOf(this.f1859h));
        }
        if (this.f1857e.size() > 0) {
            Iterator it = this.f1857e.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + ((String) it.next()), Integer.valueOf(this.f1859h));
            }
        }
    }
}
