package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class h extends i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String f1904h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f1905i = d.f1857f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f1906j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    float f1907k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    float f1908l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f1909m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    float f1910n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    float f1911o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f1912p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f1913q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f1914r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f1915s = Float.NaN;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f1916a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1916a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.e.J6, 1);
            f1916a.append(androidx.constraintlayout.widget.e.H6, 2);
            f1916a.append(androidx.constraintlayout.widget.e.Q6, 3);
            f1916a.append(androidx.constraintlayout.widget.e.F6, 4);
            f1916a.append(androidx.constraintlayout.widget.e.G6, 5);
            f1916a.append(androidx.constraintlayout.widget.e.N6, 6);
            f1916a.append(androidx.constraintlayout.widget.e.O6, 7);
            f1916a.append(androidx.constraintlayout.widget.e.I6, 9);
            f1916a.append(androidx.constraintlayout.widget.e.P6, 8);
            f1916a.append(androidx.constraintlayout.widget.e.M6, 11);
            f1916a.append(androidx.constraintlayout.widget.e.L6, 12);
            f1916a.append(androidx.constraintlayout.widget.e.K6, 10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(h hVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f1916a.get(index)) {
                    case 1:
                        if (MotionLayout.IS_IN_EDIT_MODE) {
                            int resourceId = typedArray.getResourceId(index, hVar.f1859b);
                            hVar.f1859b = resourceId;
                            if (resourceId == -1) {
                                hVar.f1860c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            hVar.f1860c = typedArray.getString(index);
                        } else {
                            hVar.f1859b = typedArray.getResourceId(index, hVar.f1859b);
                        }
                        break;
                    case 2:
                        hVar.f1858a = typedArray.getInt(index, hVar.f1858a);
                        break;
                    case 3:
                        if (typedArray.peekValue(index).type == 3) {
                            hVar.f1904h = typedArray.getString(index);
                        } else {
                            hVar.f1904h = w.c.f17787c[typedArray.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        hVar.f1917g = typedArray.getInteger(index, hVar.f1917g);
                        break;
                    case 5:
                        hVar.f1906j = typedArray.getInt(index, hVar.f1906j);
                        break;
                    case 6:
                        hVar.f1909m = typedArray.getFloat(index, hVar.f1909m);
                        break;
                    case 7:
                        hVar.f1910n = typedArray.getFloat(index, hVar.f1910n);
                        break;
                    case 8:
                        float f10 = typedArray.getFloat(index, hVar.f1908l);
                        hVar.f1907k = f10;
                        hVar.f1908l = f10;
                        break;
                    case 9:
                        hVar.f1913q = typedArray.getInt(index, hVar.f1913q);
                        break;
                    case 10:
                        hVar.f1905i = typedArray.getInt(index, hVar.f1905i);
                        break;
                    case 11:
                        hVar.f1907k = typedArray.getFloat(index, hVar.f1907k);
                        break;
                    case 12:
                        hVar.f1908l = typedArray.getFloat(index, hVar.f1908l);
                        break;
                    default:
                        Integer.toHexString(index);
                        f1916a.get(index);
                        break;
                }
            }
            int i11 = hVar.f1858a;
        }
    }

    public h() {
        this.f1861d = 2;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    /* JADX INFO: renamed from: b */
    public d clone() {
        return new h().c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public d c(d dVar) {
        super.c(dVar);
        h hVar = (h) dVar;
        this.f1904h = hVar.f1904h;
        this.f1905i = hVar.f1905i;
        this.f1906j = hVar.f1906j;
        this.f1907k = hVar.f1907k;
        this.f1908l = Float.NaN;
        this.f1909m = hVar.f1909m;
        this.f1910n = hVar.f1910n;
        this.f1911o = hVar.f1911o;
        this.f1912p = hVar.f1912p;
        this.f1914r = hVar.f1914r;
        this.f1915s = hVar.f1915s;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void e(Context context, AttributeSet attributeSet) {
        a.b(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.E6));
    }

    public void m(int i10) {
        this.f1913q = i10;
    }

    public void n(String str, Object obj) {
        str.getClass();
        switch (str) {
            case "transitionEasing":
                this.f1904h = obj.toString();
                break;
            case "percentWidth":
                this.f1907k = k(obj);
                break;
            case "percentHeight":
                this.f1908l = k(obj);
                break;
            case "drawPath":
                this.f1906j = l(obj);
                break;
            case "sizePercent":
                float fK = k(obj);
                this.f1907k = fK;
                this.f1908l = fK;
                break;
            case "percentX":
                this.f1909m = k(obj);
                break;
            case "percentY":
                this.f1910n = k(obj);
                break;
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void a(HashMap map) {
    }
}
