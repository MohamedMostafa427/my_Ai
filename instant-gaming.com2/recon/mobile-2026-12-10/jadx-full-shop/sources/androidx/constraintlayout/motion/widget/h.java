package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class h extends i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String f1899h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f1900i = d.f1852f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f1901j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    float f1902k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    float f1903l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f1904m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    float f1905n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    float f1906o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f1907p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f1908q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f1909r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f1910s = Float.NaN;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f1911a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1911a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.e.J6, 1);
            f1911a.append(androidx.constraintlayout.widget.e.H6, 2);
            f1911a.append(androidx.constraintlayout.widget.e.Q6, 3);
            f1911a.append(androidx.constraintlayout.widget.e.F6, 4);
            f1911a.append(androidx.constraintlayout.widget.e.G6, 5);
            f1911a.append(androidx.constraintlayout.widget.e.N6, 6);
            f1911a.append(androidx.constraintlayout.widget.e.O6, 7);
            f1911a.append(androidx.constraintlayout.widget.e.I6, 9);
            f1911a.append(androidx.constraintlayout.widget.e.P6, 8);
            f1911a.append(androidx.constraintlayout.widget.e.M6, 11);
            f1911a.append(androidx.constraintlayout.widget.e.L6, 12);
            f1911a.append(androidx.constraintlayout.widget.e.K6, 10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(h hVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f1911a.get(index)) {
                    case 1:
                        if (MotionLayout.IS_IN_EDIT_MODE) {
                            int resourceId = typedArray.getResourceId(index, hVar.f1854b);
                            hVar.f1854b = resourceId;
                            if (resourceId == -1) {
                                hVar.f1855c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            hVar.f1855c = typedArray.getString(index);
                        } else {
                            hVar.f1854b = typedArray.getResourceId(index, hVar.f1854b);
                        }
                        break;
                    case 2:
                        hVar.f1853a = typedArray.getInt(index, hVar.f1853a);
                        break;
                    case 3:
                        if (typedArray.peekValue(index).type == 3) {
                            hVar.f1899h = typedArray.getString(index);
                        } else {
                            hVar.f1899h = w.c.f17802c[typedArray.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        hVar.f1912g = typedArray.getInteger(index, hVar.f1912g);
                        break;
                    case 5:
                        hVar.f1901j = typedArray.getInt(index, hVar.f1901j);
                        break;
                    case 6:
                        hVar.f1904m = typedArray.getFloat(index, hVar.f1904m);
                        break;
                    case 7:
                        hVar.f1905n = typedArray.getFloat(index, hVar.f1905n);
                        break;
                    case 8:
                        float f10 = typedArray.getFloat(index, hVar.f1903l);
                        hVar.f1902k = f10;
                        hVar.f1903l = f10;
                        break;
                    case 9:
                        hVar.f1908q = typedArray.getInt(index, hVar.f1908q);
                        break;
                    case 10:
                        hVar.f1900i = typedArray.getInt(index, hVar.f1900i);
                        break;
                    case 11:
                        hVar.f1902k = typedArray.getFloat(index, hVar.f1902k);
                        break;
                    case 12:
                        hVar.f1903l = typedArray.getFloat(index, hVar.f1903l);
                        break;
                    default:
                        Integer.toHexString(index);
                        f1911a.get(index);
                        break;
                }
            }
            int i11 = hVar.f1853a;
        }
    }

    public h() {
        this.f1856d = 2;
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
        this.f1899h = hVar.f1899h;
        this.f1900i = hVar.f1900i;
        this.f1901j = hVar.f1901j;
        this.f1902k = hVar.f1902k;
        this.f1903l = Float.NaN;
        this.f1904m = hVar.f1904m;
        this.f1905n = hVar.f1905n;
        this.f1906o = hVar.f1906o;
        this.f1907p = hVar.f1907p;
        this.f1909r = hVar.f1909r;
        this.f1910s = hVar.f1910s;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void e(Context context, AttributeSet attributeSet) {
        a.b(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.E6));
    }

    public void m(int i10) {
        this.f1908q = i10;
    }

    public void n(String str, Object obj) {
        str.getClass();
        switch (str) {
            case "transitionEasing":
                this.f1899h = obj.toString();
                break;
            case "percentWidth":
                this.f1902k = k(obj);
                break;
            case "percentHeight":
                this.f1903l = k(obj);
                break;
            case "drawPath":
                this.f1901j = l(obj);
                break;
            case "sizePercent":
                float fK = k(obj);
                this.f1902k = fK;
                this.f1903l = fK;
                break;
            case "percentX":
                this.f1904m = k(obj);
                break;
            case "percentY":
                this.f1905n = k(obj);
                break;
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void a(HashMap map) {
    }
}
