package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class a implements h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p0.d f4311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList f4312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList f4313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final InterfaceC0051a f4314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Runnable f4315e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f4316f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final h f4317g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f4318h;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    interface InterfaceC0051a {
        void a(int i10, int i11);

        void b(b bVar);

        void c(int i10, int i11, Object obj);

        void d(b bVar);

        RecyclerView.c0 e(int i10);

        void f(int i10, int i11);

        void g(int i10, int i11);

        void h(int i10, int i11);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f4319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f4320b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f4321c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f4322d;

        b(int i10, int i11, int i12, Object obj) {
            this.f4319a = i10;
            this.f4320b = i11;
            this.f4322d = i12;
            this.f4321c = obj;
        }

        String a() {
            int i10 = this.f4319a;
            if (i10 == 1) {
                return "add";
            }
            if (i10 == 2) {
                return "rm";
            }
            if (i10 != 4) {
                return i10 != 8 ? "??" : "mv";
            }
            return "up";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            int i10 = this.f4319a;
            if (i10 != bVar.f4319a) {
                return false;
            }
            if (i10 == 8 && Math.abs(this.f4322d - this.f4320b) == 1 && this.f4322d == bVar.f4320b && this.f4320b == bVar.f4322d) {
                return true;
            }
            if (this.f4322d != bVar.f4322d || this.f4320b != bVar.f4320b) {
                return false;
            }
            Object obj2 = this.f4321c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f4321c)) {
                    return false;
                }
            } else if (bVar.f4321c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f4319a * 31) + this.f4320b) * 31) + this.f4322d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + a() + ",s:" + this.f4320b + "c:" + this.f4322d + ",p:" + this.f4321c + "]";
        }
    }

    a(InterfaceC0051a interfaceC0051a) {
        this(interfaceC0051a, false);
    }

    private void c(b bVar) {
        s(bVar);
    }

    private void d(b bVar) {
        s(bVar);
    }

    private void f(b bVar) {
        boolean z10;
        byte b10;
        int i10 = bVar.f4320b;
        int i11 = bVar.f4322d + i10;
        byte b11 = -1;
        int i12 = i10;
        int i13 = 0;
        while (i12 < i11) {
            if (this.f4314d.e(i12) != null || h(i12)) {
                if (b11 == 0) {
                    k(b(2, i10, i13, null));
                    z10 = true;
                } else {
                    z10 = false;
                }
                b10 = 1;
            } else {
                if (b11 == 1) {
                    s(b(2, i10, i13, null));
                    z10 = true;
                } else {
                    z10 = false;
                }
                b10 = 0;
            }
            if (z10) {
                i12 -= i13;
                i11 -= i13;
                i13 = 1;
            } else {
                i13++;
            }
            i12++;
            b11 = b10;
        }
        if (i13 != bVar.f4322d) {
            a(bVar);
            bVar = b(2, i10, i13, null);
        }
        if (b11 == 0) {
            k(bVar);
        } else {
            s(bVar);
        }
    }

    private void g(b bVar) {
        int i10 = bVar.f4320b;
        int i11 = bVar.f4322d + i10;
        int i12 = 0;
        byte b10 = -1;
        int i13 = i10;
        while (i10 < i11) {
            if (this.f4314d.e(i10) != null || h(i10)) {
                if (b10 == 0) {
                    k(b(4, i13, i12, bVar.f4321c));
                    i13 = i10;
                    i12 = 0;
                }
                b10 = 1;
            } else {
                if (b10 == 1) {
                    s(b(4, i13, i12, bVar.f4321c));
                    i13 = i10;
                    i12 = 0;
                }
                b10 = 0;
            }
            i12++;
            i10++;
        }
        if (i12 != bVar.f4322d) {
            Object obj = bVar.f4321c;
            a(bVar);
            bVar = b(4, i13, i12, obj);
        }
        if (b10 == 0) {
            k(bVar);
        } else {
            s(bVar);
        }
    }

    private boolean h(int i10) {
        int size = this.f4313c.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = (b) this.f4313c.get(i11);
            int i12 = bVar.f4319a;
            if (i12 == 8) {
                if (n(bVar.f4322d, i11 + 1) == i10) {
                    return true;
                }
            } else if (i12 == 1) {
                int i13 = bVar.f4320b;
                int i14 = bVar.f4322d + i13;
                while (i13 < i14) {
                    if (n(i13, i11 + 1) == i10) {
                        return true;
                    }
                    i13++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    private void k(b bVar) {
        int i10;
        int i11 = bVar.f4319a;
        if (i11 == 1 || i11 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iW = w(bVar.f4320b, i11);
        int i12 = bVar.f4320b;
        int i13 = bVar.f4319a;
        if (i13 == 2) {
            i10 = 0;
        } else {
            if (i13 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i10 = 1;
        }
        int i14 = 1;
        for (int i15 = 1; i15 < bVar.f4322d; i15++) {
            int iW2 = w(bVar.f4320b + (i10 * i15), bVar.f4319a);
            int i16 = bVar.f4319a;
            if (i16 == 2 ? iW2 != iW : !(i16 == 4 && iW2 == iW + 1)) {
                b bVarB = b(i16, iW, i14, bVar.f4321c);
                l(bVarB, i12);
                a(bVarB);
                if (bVar.f4319a == 4) {
                    i12 += i14;
                }
                i14 = 1;
                iW = iW2;
            } else {
                i14++;
            }
        }
        Object obj = bVar.f4321c;
        a(bVar);
        if (i14 > 0) {
            b bVarB2 = b(bVar.f4319a, iW, i14, obj);
            l(bVarB2, i12);
            a(bVarB2);
        }
    }

    private void s(b bVar) {
        this.f4313c.add(bVar);
        int i10 = bVar.f4319a;
        if (i10 == 1) {
            this.f4314d.g(bVar.f4320b, bVar.f4322d);
            return;
        }
        if (i10 == 2) {
            this.f4314d.f(bVar.f4320b, bVar.f4322d);
            return;
        }
        if (i10 == 4) {
            this.f4314d.c(bVar.f4320b, bVar.f4322d, bVar.f4321c);
        } else {
            if (i10 == 8) {
                this.f4314d.a(bVar.f4320b, bVar.f4322d);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    private int w(int i10, int i11) {
        int i12;
        int i13;
        for (int size = this.f4313c.size() - 1; size >= 0; size--) {
            b bVar = (b) this.f4313c.get(size);
            int i14 = bVar.f4319a;
            if (i14 == 8) {
                int i15 = bVar.f4320b;
                int i16 = bVar.f4322d;
                if (i15 < i16) {
                    i13 = i15;
                    i12 = i16;
                } else {
                    i12 = i15;
                    i13 = i16;
                }
                if (i10 < i13 || i10 > i12) {
                    if (i10 < i15) {
                        if (i11 == 1) {
                            bVar.f4320b = i15 + 1;
                            bVar.f4322d = i16 + 1;
                        } else if (i11 == 2) {
                            bVar.f4320b = i15 - 1;
                            bVar.f4322d = i16 - 1;
                        }
                    }
                } else if (i13 == i15) {
                    if (i11 == 1) {
                        bVar.f4322d = i16 + 1;
                    } else if (i11 == 2) {
                        bVar.f4322d = i16 - 1;
                    }
                    i10++;
                } else {
                    if (i11 == 1) {
                        bVar.f4320b = i15 + 1;
                    } else if (i11 == 2) {
                        bVar.f4320b = i15 - 1;
                    }
                    i10--;
                }
            } else {
                int i17 = bVar.f4320b;
                if (i17 <= i10) {
                    if (i14 == 1) {
                        i10 -= bVar.f4322d;
                    } else if (i14 == 2) {
                        i10 += bVar.f4322d;
                    }
                } else if (i11 == 1) {
                    bVar.f4320b = i17 + 1;
                } else if (i11 == 2) {
                    bVar.f4320b = i17 - 1;
                }
            }
        }
        for (int size2 = this.f4313c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = (b) this.f4313c.get(size2);
            if (bVar2.f4319a == 8) {
                int i18 = bVar2.f4322d;
                if (i18 == bVar2.f4320b || i18 < 0) {
                    this.f4313c.remove(size2);
                    a(bVar2);
                }
            } else if (bVar2.f4322d <= 0) {
                this.f4313c.remove(size2);
                a(bVar2);
            }
        }
        return i10;
    }

    @Override // androidx.recyclerview.widget.h.a
    public void a(b bVar) {
        if (this.f4316f) {
            return;
        }
        bVar.f4321c = null;
        this.f4311a.a(bVar);
    }

    @Override // androidx.recyclerview.widget.h.a
    public b b(int i10, int i11, int i12, Object obj) {
        b bVar = (b) this.f4311a.b();
        if (bVar == null) {
            return new b(i10, i11, i12, obj);
        }
        bVar.f4319a = i10;
        bVar.f4320b = i11;
        bVar.f4322d = i12;
        bVar.f4321c = obj;
        return bVar;
    }

    public int e(int i10) {
        int size = this.f4312b.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = (b) this.f4312b.get(i11);
            int i12 = bVar.f4319a;
            if (i12 != 1) {
                if (i12 == 2) {
                    int i13 = bVar.f4320b;
                    if (i13 <= i10) {
                        int i14 = bVar.f4322d;
                        if (i13 + i14 > i10) {
                            return -1;
                        }
                        i10 -= i14;
                    } else {
                        continue;
                    }
                } else if (i12 == 8) {
                    int i15 = bVar.f4320b;
                    if (i15 == i10) {
                        i10 = bVar.f4322d;
                    } else {
                        if (i15 < i10) {
                            i10--;
                        }
                        if (bVar.f4322d <= i10) {
                            i10++;
                        }
                    }
                }
            } else if (bVar.f4320b <= i10) {
                i10 += bVar.f4322d;
            }
        }
        return i10;
    }

    void i() {
        int size = this.f4313c.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f4314d.d((b) this.f4313c.get(i10));
        }
        u(this.f4313c);
        this.f4318h = 0;
    }

    void j() {
        i();
        int size = this.f4312b.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = (b) this.f4312b.get(i10);
            int i11 = bVar.f4319a;
            if (i11 == 1) {
                this.f4314d.d(bVar);
                this.f4314d.g(bVar.f4320b, bVar.f4322d);
            } else if (i11 == 2) {
                this.f4314d.d(bVar);
                this.f4314d.h(bVar.f4320b, bVar.f4322d);
            } else if (i11 == 4) {
                this.f4314d.d(bVar);
                this.f4314d.c(bVar.f4320b, bVar.f4322d, bVar.f4321c);
            } else if (i11 == 8) {
                this.f4314d.d(bVar);
                this.f4314d.a(bVar.f4320b, bVar.f4322d);
            }
            Runnable runnable = this.f4315e;
            if (runnable != null) {
                runnable.run();
            }
        }
        u(this.f4312b);
        this.f4318h = 0;
    }

    void l(b bVar, int i10) {
        this.f4314d.b(bVar);
        int i11 = bVar.f4319a;
        if (i11 == 2) {
            this.f4314d.h(i10, bVar.f4322d);
        } else {
            if (i11 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.f4314d.c(i10, bVar.f4322d, bVar.f4321c);
        }
    }

    int m(int i10) {
        return n(i10, 0);
    }

    int n(int i10, int i11) {
        int size = this.f4313c.size();
        while (i11 < size) {
            b bVar = (b) this.f4313c.get(i11);
            int i12 = bVar.f4319a;
            if (i12 == 8) {
                int i13 = bVar.f4320b;
                if (i13 == i10) {
                    i10 = bVar.f4322d;
                } else {
                    if (i13 < i10) {
                        i10--;
                    }
                    if (bVar.f4322d <= i10) {
                        i10++;
                    }
                }
            } else {
                int i14 = bVar.f4320b;
                if (i14 > i10) {
                    continue;
                } else if (i12 == 2) {
                    int i15 = bVar.f4322d;
                    if (i10 < i14 + i15) {
                        return -1;
                    }
                    i10 -= i15;
                } else if (i12 == 1) {
                    i10 += bVar.f4322d;
                }
            }
            i11++;
        }
        return i10;
    }

    boolean o(int i10) {
        return (i10 & this.f4318h) != 0;
    }

    boolean p() {
        return this.f4312b.size() > 0;
    }

    boolean q() {
        return (this.f4313c.isEmpty() || this.f4312b.isEmpty()) ? false : true;
    }

    boolean r(int i10, int i11, Object obj) {
        if (i11 < 1) {
            return false;
        }
        this.f4312b.add(b(4, i10, i11, obj));
        this.f4318h |= 4;
        return this.f4312b.size() == 1;
    }

    void t() {
        this.f4317g.b(this.f4312b);
        int size = this.f4312b.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = (b) this.f4312b.get(i10);
            int i11 = bVar.f4319a;
            if (i11 == 1) {
                c(bVar);
            } else if (i11 == 2) {
                f(bVar);
            } else if (i11 == 4) {
                g(bVar);
            } else if (i11 == 8) {
                d(bVar);
            }
            Runnable runnable = this.f4315e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f4312b.clear();
    }

    void u(List list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            a((b) list.get(i10));
        }
        list.clear();
    }

    void v() {
        u(this.f4312b);
        u(this.f4313c);
        this.f4318h = 0;
    }

    a(InterfaceC0051a interfaceC0051a, boolean z10) {
        this.f4311a = new p0.e(30);
        this.f4312b = new ArrayList();
        this.f4313c = new ArrayList();
        this.f4318h = 0;
        this.f4314d = interfaceC0051a;
        this.f4316f = z10;
        this.f4317g = new h(this);
    }
}
