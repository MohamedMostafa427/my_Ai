package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class k extends d {
    private boolean A;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f1932g = 0.1f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f1933h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f1934i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f1935j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    RectF f1936k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    RectF f1937l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    HashMap f1938m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f1939n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f1940o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f1941p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f1942q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f1943r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f1944s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f1945t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private View f1946u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f1947v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f1948w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f1949x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f1950y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f1951z;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f1952a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1952a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.e.f2513m7, 8);
            f1952a.append(androidx.constraintlayout.widget.e.f2557q7, 4);
            f1952a.append(androidx.constraintlayout.widget.e.f2568r7, 1);
            f1952a.append(androidx.constraintlayout.widget.e.f2579s7, 2);
            f1952a.append(androidx.constraintlayout.widget.e.f2524n7, 7);
            f1952a.append(androidx.constraintlayout.widget.e.f2590t7, 6);
            f1952a.append(androidx.constraintlayout.widget.e.f2612v7, 5);
            f1952a.append(androidx.constraintlayout.widget.e.f2546p7, 9);
            f1952a.append(androidx.constraintlayout.widget.e.f2535o7, 10);
            f1952a.append(androidx.constraintlayout.widget.e.f2601u7, 11);
            f1952a.append(androidx.constraintlayout.widget.e.f2623w7, 12);
            f1952a.append(androidx.constraintlayout.widget.e.f2634x7, 13);
            f1952a.append(androidx.constraintlayout.widget.e.f2645y7, 14);
        }

        public static void a(k kVar, TypedArray typedArray, Context context) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f1952a.get(index)) {
                    case 1:
                        kVar.f1942q = typedArray.getString(index);
                        break;
                    case 2:
                        kVar.f1943r = typedArray.getString(index);
                        break;
                    case 3:
                    default:
                        Integer.toHexString(index);
                        f1952a.get(index);
                        break;
                    case 4:
                        kVar.f1940o = typedArray.getString(index);
                        break;
                    case 5:
                        kVar.f1932g = typedArray.getFloat(index, kVar.f1932g);
                        break;
                    case 6:
                        kVar.f1944s = typedArray.getResourceId(index, kVar.f1944s);
                        break;
                    case 7:
                        if (MotionLayout.IS_IN_EDIT_MODE) {
                            int resourceId = typedArray.getResourceId(index, kVar.f1854b);
                            kVar.f1854b = resourceId;
                            if (resourceId == -1) {
                                kVar.f1855c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            kVar.f1855c = typedArray.getString(index);
                        } else {
                            kVar.f1854b = typedArray.getResourceId(index, kVar.f1854b);
                        }
                        break;
                    case 8:
                        int integer = typedArray.getInteger(index, kVar.f1853a);
                        kVar.f1853a = integer;
                        kVar.f1950y = (integer + 0.5f) / 100.0f;
                        break;
                    case 9:
                        kVar.f1945t = typedArray.getResourceId(index, kVar.f1945t);
                        break;
                    case 10:
                        kVar.A = typedArray.getBoolean(index, kVar.A);
                        break;
                    case 11:
                        kVar.f1941p = typedArray.getResourceId(index, kVar.f1941p);
                        break;
                    case 12:
                        kVar.f1935j = typedArray.getResourceId(index, kVar.f1935j);
                        break;
                    case 13:
                        kVar.f1933h = typedArray.getResourceId(index, kVar.f1933h);
                        break;
                    case 14:
                        kVar.f1934i = typedArray.getResourceId(index, kVar.f1934i);
                        break;
                }
            }
        }
    }

    public k() {
        int i10 = d.f1852f;
        this.f1933h = i10;
        this.f1934i = i10;
        this.f1935j = i10;
        this.f1936k = new RectF();
        this.f1937l = new RectF();
        this.f1938m = new HashMap();
        this.f1939n = -1;
        this.f1940o = null;
        int i11 = d.f1852f;
        this.f1941p = i11;
        this.f1942q = null;
        this.f1943r = null;
        this.f1944s = i11;
        this.f1945t = i11;
        this.f1946u = null;
        this.f1947v = true;
        this.f1948w = true;
        this.f1949x = true;
        this.f1950y = Float.NaN;
        this.A = false;
        this.f1856d = 5;
        this.f1857e = new HashMap();
    }

    private void A(String str, View view) {
        boolean z10 = str.length() == 1;
        if (!z10) {
            str = str.substring(1).toLowerCase(Locale.ROOT);
        }
        for (String str2 : this.f1857e.keySet()) {
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            if (z10 || lowerCase.matches(str)) {
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f1857e.get(str2);
                if (constraintAttribute != null) {
                    constraintAttribute.a(view);
                }
            }
        }
    }

    private void B(RectF rectF, View view, boolean z10) {
        rectF.top = view.getTop();
        rectF.bottom = view.getBottom();
        rectF.left = view.getLeft();
        rectF.right = view.getRight();
        if (z10) {
            view.getMatrix().mapRect(rectF);
        }
    }

    private void z(String str, View view) {
        Method method;
        if (str == null) {
            return;
        }
        if (str.startsWith(".")) {
            A(str, view);
            return;
        }
        if (this.f1938m.containsKey(str)) {
            method = (Method) this.f1938m.get(str);
            if (method == null) {
                return;
            }
        } else {
            method = null;
        }
        if (method == null) {
            try {
                method = view.getClass().getMethod(str, null);
                this.f1938m.put(str, method);
            } catch (NoSuchMethodException unused) {
                this.f1938m.put(str, null);
                view.getClass();
                androidx.constraintlayout.motion.widget.a.d(view);
                return;
            }
        }
        try {
            method.invoke(view, null);
        } catch (Exception unused2) {
            view.getClass();
            androidx.constraintlayout.motion.widget.a.d(view);
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d clone() {
        return new k().c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public d c(d dVar) {
        super.c(dVar);
        k kVar = (k) dVar;
        this.f1939n = kVar.f1939n;
        this.f1940o = kVar.f1940o;
        this.f1941p = kVar.f1941p;
        this.f1942q = kVar.f1942q;
        this.f1943r = kVar.f1943r;
        this.f1944s = kVar.f1944s;
        this.f1945t = kVar.f1945t;
        this.f1946u = kVar.f1946u;
        this.f1932g = kVar.f1932g;
        this.f1947v = kVar.f1947v;
        this.f1948w = kVar.f1948w;
        this.f1949x = kVar.f1949x;
        this.f1950y = kVar.f1950y;
        this.f1951z = kVar.f1951z;
        this.A = kVar.A;
        this.f1936k = kVar.f1936k;
        this.f1937l = kVar.f1937l;
        this.f1938m = kVar.f1938m;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void e(Context context, AttributeSet attributeSet) {
        a.a(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.f2502l7), context);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x008d  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00af  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:59:0x00db  */
    public void y(float f10, View view) {
        boolean z10;
        boolean z11;
        boolean z12;
        float f11;
        float f12;
        float f13;
        float f14;
        boolean z13;
        boolean z14 = true;
        boolean z15 = false;
        if (this.f1945t != d.f1852f) {
            if (this.f1946u == null) {
                this.f1946u = ((ViewGroup) view.getParent()).findViewById(this.f1945t);
            }
            B(this.f1936k, this.f1946u, this.A);
            B(this.f1937l, view, this.A);
            if (this.f1936k.intersect(this.f1937l)) {
                if (this.f1947v) {
                    this.f1947v = false;
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (this.f1949x) {
                    this.f1949x = false;
                    z12 = true;
                } else {
                    z12 = false;
                }
                this.f1948w = true;
            } else {
                if (this.f1947v) {
                    z10 = false;
                } else {
                    this.f1947v = true;
                    z10 = true;
                }
                if (this.f1948w) {
                    this.f1948w = false;
                    z13 = true;
                } else {
                    z13 = false;
                }
                this.f1949x = true;
                z15 = z13;
                z12 = false;
            }
        } else {
            if (this.f1947v) {
                float f15 = this.f1950y;
                if ((f10 - f15) * (this.f1951z - f15) < 0.0f) {
                    this.f1947v = false;
                    z10 = true;
                }
                if (this.f1948w) {
                    f13 = this.f1950y;
                    f14 = f10 - f13;
                    if ((this.f1951z - f13) * f14 >= 0.0f && f14 < 0.0f) {
                        this.f1948w = false;
                        z11 = true;
                    }
                    if (this.f1949x) {
                        f11 = this.f1950y;
                        f12 = f10 - f11;
                        if ((this.f1951z - f11) * f12 < 0.0f || f12 <= 0.0f) {
                            z14 = false;
                        } else {
                            this.f1949x = false;
                        }
                        z12 = z14;
                    } else {
                        if (Math.abs(f10 - this.f1950y) > this.f1932g) {
                            this.f1949x = true;
                        }
                        z12 = false;
                    }
                    z15 = z11;
                } else if (Math.abs(f10 - this.f1950y) > this.f1932g) {
                    this.f1948w = true;
                }
                z11 = false;
                if (this.f1949x) {
                    f11 = this.f1950y;
                    f12 = f10 - f11;
                    if ((this.f1951z - f11) * f12 < 0.0f) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    z12 = z14;
                } else {
                    if (Math.abs(f10 - this.f1950y) > this.f1932g) {
                        this.f1949x = true;
                    }
                    z12 = false;
                }
                z15 = z11;
            } else if (Math.abs(f10 - this.f1950y) > this.f1932g) {
                this.f1947v = true;
            }
            z10 = false;
            if (this.f1948w) {
                f13 = this.f1950y;
                f14 = f10 - f13;
                if ((this.f1951z - f13) * f14 >= 0.0f) {
                }
                if (this.f1949x) {
                    f11 = this.f1950y;
                    f12 = f10 - f11;
                    if ((this.f1951z - f11) * f12 < 0.0f) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    z12 = z14;
                } else {
                    if (Math.abs(f10 - this.f1950y) > this.f1932g) {
                        this.f1949x = true;
                    }
                    z12 = false;
                }
                z15 = z11;
            } else if (Math.abs(f10 - this.f1950y) > this.f1932g) {
                this.f1948w = true;
            }
            z11 = false;
            if (this.f1949x) {
                f11 = this.f1950y;
                f12 = f10 - f11;
                if ((this.f1951z - f11) * f12 < 0.0f) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                z12 = z14;
            } else {
                if (Math.abs(f10 - this.f1950y) > this.f1932g) {
                    this.f1949x = true;
                }
                z12 = false;
            }
            z15 = z11;
        }
        this.f1951z = f10;
        if (z15 || z10 || z12) {
            ((MotionLayout) view.getParent()).fireTrigger(this.f1944s, z12, f10);
        }
        View viewFindViewById = this.f1941p == d.f1852f ? view : ((MotionLayout) view.getParent()).findViewById(this.f1941p);
        if (z15) {
            String str = this.f1942q;
            if (str != null) {
                z(str, viewFindViewById);
            }
            if (this.f1933h != d.f1852f) {
                ((MotionLayout) view.getParent()).viewTransition(this.f1933h, viewFindViewById);
            }
        }
        if (z12) {
            String str2 = this.f1943r;
            if (str2 != null) {
                z(str2, viewFindViewById);
            }
            if (this.f1934i != d.f1852f) {
                ((MotionLayout) view.getParent()).viewTransition(this.f1934i, viewFindViewById);
            }
        }
        if (z10) {
            String str3 = this.f1940o;
            if (str3 != null) {
                z(str3, viewFindViewById);
            }
            if (this.f1935j != d.f1852f) {
                ((MotionLayout) view.getParent()).viewTransition(this.f1935j, viewFindViewById);
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void a(HashMap map) {
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void d(HashSet hashSet) {
    }
}
