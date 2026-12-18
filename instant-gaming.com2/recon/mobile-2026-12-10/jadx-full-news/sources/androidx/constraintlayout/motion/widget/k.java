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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class k extends d {
    private boolean A;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f1937g = 0.1f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f1938h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f1939i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f1940j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    RectF f1941k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    RectF f1942l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    HashMap f1943m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f1944n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f1945o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f1946p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f1947q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f1948r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f1949s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f1950t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private View f1951u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f1952v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f1953w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f1954x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f1955y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f1956z;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f1957a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1957a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.e.f2518m7, 8);
            f1957a.append(androidx.constraintlayout.widget.e.f2562q7, 4);
            f1957a.append(androidx.constraintlayout.widget.e.f2573r7, 1);
            f1957a.append(androidx.constraintlayout.widget.e.f2584s7, 2);
            f1957a.append(androidx.constraintlayout.widget.e.f2529n7, 7);
            f1957a.append(androidx.constraintlayout.widget.e.f2595t7, 6);
            f1957a.append(androidx.constraintlayout.widget.e.f2617v7, 5);
            f1957a.append(androidx.constraintlayout.widget.e.f2551p7, 9);
            f1957a.append(androidx.constraintlayout.widget.e.f2540o7, 10);
            f1957a.append(androidx.constraintlayout.widget.e.f2606u7, 11);
            f1957a.append(androidx.constraintlayout.widget.e.f2628w7, 12);
            f1957a.append(androidx.constraintlayout.widget.e.f2639x7, 13);
            f1957a.append(androidx.constraintlayout.widget.e.f2650y7, 14);
        }

        public static void a(k kVar, TypedArray typedArray, Context context) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f1957a.get(index)) {
                    case 1:
                        kVar.f1947q = typedArray.getString(index);
                        break;
                    case 2:
                        kVar.f1948r = typedArray.getString(index);
                        break;
                    case 3:
                    default:
                        Integer.toHexString(index);
                        f1957a.get(index);
                        break;
                    case 4:
                        kVar.f1945o = typedArray.getString(index);
                        break;
                    case 5:
                        kVar.f1937g = typedArray.getFloat(index, kVar.f1937g);
                        break;
                    case 6:
                        kVar.f1949s = typedArray.getResourceId(index, kVar.f1949s);
                        break;
                    case 7:
                        if (MotionLayout.IS_IN_EDIT_MODE) {
                            int resourceId = typedArray.getResourceId(index, kVar.f1859b);
                            kVar.f1859b = resourceId;
                            if (resourceId == -1) {
                                kVar.f1860c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            kVar.f1860c = typedArray.getString(index);
                        } else {
                            kVar.f1859b = typedArray.getResourceId(index, kVar.f1859b);
                        }
                        break;
                    case 8:
                        int integer = typedArray.getInteger(index, kVar.f1858a);
                        kVar.f1858a = integer;
                        kVar.f1955y = (integer + 0.5f) / 100.0f;
                        break;
                    case 9:
                        kVar.f1950t = typedArray.getResourceId(index, kVar.f1950t);
                        break;
                    case 10:
                        kVar.A = typedArray.getBoolean(index, kVar.A);
                        break;
                    case 11:
                        kVar.f1946p = typedArray.getResourceId(index, kVar.f1946p);
                        break;
                    case 12:
                        kVar.f1940j = typedArray.getResourceId(index, kVar.f1940j);
                        break;
                    case 13:
                        kVar.f1938h = typedArray.getResourceId(index, kVar.f1938h);
                        break;
                    case 14:
                        kVar.f1939i = typedArray.getResourceId(index, kVar.f1939i);
                        break;
                }
            }
        }
    }

    public k() {
        int i10 = d.f1857f;
        this.f1938h = i10;
        this.f1939i = i10;
        this.f1940j = i10;
        this.f1941k = new RectF();
        this.f1942l = new RectF();
        this.f1943m = new HashMap();
        this.f1944n = -1;
        this.f1945o = null;
        int i11 = d.f1857f;
        this.f1946p = i11;
        this.f1947q = null;
        this.f1948r = null;
        this.f1949s = i11;
        this.f1950t = i11;
        this.f1951u = null;
        this.f1952v = true;
        this.f1953w = true;
        this.f1954x = true;
        this.f1955y = Float.NaN;
        this.A = false;
        this.f1861d = 5;
        this.f1862e = new HashMap();
    }

    private void A(String str, View view) {
        boolean z10 = str.length() == 1;
        if (!z10) {
            str = str.substring(1).toLowerCase(Locale.ROOT);
        }
        for (String str2 : this.f1862e.keySet()) {
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            if (z10 || lowerCase.matches(str)) {
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f1862e.get(str2);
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
        if (this.f1943m.containsKey(str)) {
            method = (Method) this.f1943m.get(str);
            if (method == null) {
                return;
            }
        } else {
            method = null;
        }
        if (method == null) {
            try {
                method = view.getClass().getMethod(str, null);
                this.f1943m.put(str, method);
            } catch (NoSuchMethodException unused) {
                this.f1943m.put(str, null);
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
        this.f1944n = kVar.f1944n;
        this.f1945o = kVar.f1945o;
        this.f1946p = kVar.f1946p;
        this.f1947q = kVar.f1947q;
        this.f1948r = kVar.f1948r;
        this.f1949s = kVar.f1949s;
        this.f1950t = kVar.f1950t;
        this.f1951u = kVar.f1951u;
        this.f1937g = kVar.f1937g;
        this.f1952v = kVar.f1952v;
        this.f1953w = kVar.f1953w;
        this.f1954x = kVar.f1954x;
        this.f1955y = kVar.f1955y;
        this.f1956z = kVar.f1956z;
        this.A = kVar.A;
        this.f1941k = kVar.f1941k;
        this.f1942l = kVar.f1942l;
        this.f1943m = kVar.f1943m;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void e(Context context, AttributeSet attributeSet) {
        a.a(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.f2507l7), context);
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
        if (this.f1950t != d.f1857f) {
            if (this.f1951u == null) {
                this.f1951u = ((ViewGroup) view.getParent()).findViewById(this.f1950t);
            }
            B(this.f1941k, this.f1951u, this.A);
            B(this.f1942l, view, this.A);
            if (this.f1941k.intersect(this.f1942l)) {
                if (this.f1952v) {
                    this.f1952v = false;
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (this.f1954x) {
                    this.f1954x = false;
                    z12 = true;
                } else {
                    z12 = false;
                }
                this.f1953w = true;
            } else {
                if (this.f1952v) {
                    z10 = false;
                } else {
                    this.f1952v = true;
                    z10 = true;
                }
                if (this.f1953w) {
                    this.f1953w = false;
                    z13 = true;
                } else {
                    z13 = false;
                }
                this.f1954x = true;
                z15 = z13;
                z12 = false;
            }
        } else {
            if (this.f1952v) {
                float f15 = this.f1955y;
                if ((f10 - f15) * (this.f1956z - f15) < 0.0f) {
                    this.f1952v = false;
                    z10 = true;
                }
                if (this.f1953w) {
                    f13 = this.f1955y;
                    f14 = f10 - f13;
                    if ((this.f1956z - f13) * f14 >= 0.0f && f14 < 0.0f) {
                        this.f1953w = false;
                        z11 = true;
                    }
                    if (this.f1954x) {
                        f11 = this.f1955y;
                        f12 = f10 - f11;
                        if ((this.f1956z - f11) * f12 < 0.0f || f12 <= 0.0f) {
                            z14 = false;
                        } else {
                            this.f1954x = false;
                        }
                        z12 = z14;
                    } else {
                        if (Math.abs(f10 - this.f1955y) > this.f1937g) {
                            this.f1954x = true;
                        }
                        z12 = false;
                    }
                    z15 = z11;
                } else if (Math.abs(f10 - this.f1955y) > this.f1937g) {
                    this.f1953w = true;
                }
                z11 = false;
                if (this.f1954x) {
                    f11 = this.f1955y;
                    f12 = f10 - f11;
                    if ((this.f1956z - f11) * f12 < 0.0f) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    z12 = z14;
                } else {
                    if (Math.abs(f10 - this.f1955y) > this.f1937g) {
                        this.f1954x = true;
                    }
                    z12 = false;
                }
                z15 = z11;
            } else if (Math.abs(f10 - this.f1955y) > this.f1937g) {
                this.f1952v = true;
            }
            z10 = false;
            if (this.f1953w) {
                f13 = this.f1955y;
                f14 = f10 - f13;
                if ((this.f1956z - f13) * f14 >= 0.0f) {
                }
                if (this.f1954x) {
                    f11 = this.f1955y;
                    f12 = f10 - f11;
                    if ((this.f1956z - f11) * f12 < 0.0f) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    z12 = z14;
                } else {
                    if (Math.abs(f10 - this.f1955y) > this.f1937g) {
                        this.f1954x = true;
                    }
                    z12 = false;
                }
                z15 = z11;
            } else if (Math.abs(f10 - this.f1955y) > this.f1937g) {
                this.f1953w = true;
            }
            z11 = false;
            if (this.f1954x) {
                f11 = this.f1955y;
                f12 = f10 - f11;
                if ((this.f1956z - f11) * f12 < 0.0f) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                z12 = z14;
            } else {
                if (Math.abs(f10 - this.f1955y) > this.f1937g) {
                    this.f1954x = true;
                }
                z12 = false;
            }
            z15 = z11;
        }
        this.f1956z = f10;
        if (z15 || z10 || z12) {
            ((MotionLayout) view.getParent()).fireTrigger(this.f1949s, z12, f10);
        }
        View viewFindViewById = this.f1946p == d.f1857f ? view : ((MotionLayout) view.getParent()).findViewById(this.f1946p);
        if (z15) {
            String str = this.f1947q;
            if (str != null) {
                z(str, viewFindViewById);
            }
            if (this.f1938h != d.f1857f) {
                ((MotionLayout) view.getParent()).viewTransition(this.f1938h, viewFindViewById);
            }
        }
        if (z12) {
            String str2 = this.f1948r;
            if (str2 != null) {
                z(str2, viewFindViewById);
            }
            if (this.f1939i != d.f1857f) {
                ((MotionLayout) view.getParent()).viewTransition(this.f1939i, viewFindViewById);
            }
        }
        if (z10) {
            String str3 = this.f1945o;
            if (str3 != null) {
                z(str3, viewFindViewById);
            }
            if (this.f1940j != d.f1857f) {
                ((MotionLayout) view.getParent()).viewTransition(this.f1940j, viewFindViewById);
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
