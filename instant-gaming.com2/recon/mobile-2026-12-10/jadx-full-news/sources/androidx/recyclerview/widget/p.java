package androidx.recyclerview.widget;

import androidx.collection.t;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final t f4466a = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final androidx.collection.l f4467b = new androidx.collection.l();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static p0.d f4468d = new p0.e(20);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f4469a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        RecyclerView.l.b f4470b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        RecyclerView.l.b f4471c;

        private a() {
        }

        static void a() {
            while (f4468d.b() != null) {
            }
        }

        static a b() {
            a aVar = (a) f4468d.b();
            return aVar == null ? new a() : aVar;
        }

        static void c(a aVar) {
            aVar.f4469a = 0;
            aVar.f4470b = null;
            aVar.f4471c = null;
            f4468d.a(aVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    interface b {
        void a(RecyclerView.c0 c0Var);

        void b(RecyclerView.c0 c0Var, RecyclerView.l.b bVar, RecyclerView.l.b bVar2);

        void c(RecyclerView.c0 c0Var, RecyclerView.l.b bVar, RecyclerView.l.b bVar2);

        void d(RecyclerView.c0 c0Var, RecyclerView.l.b bVar, RecyclerView.l.b bVar2);
    }

    p() {
    }

    private RecyclerView.l.b l(RecyclerView.c0 c0Var, int i10) {
        a aVar;
        RecyclerView.l.b bVar;
        int iD = this.f4466a.d(c0Var);
        if (iD >= 0 && (aVar = (a) this.f4466a.k(iD)) != null) {
            int i11 = aVar.f4469a;
            if ((i11 & i10) != 0) {
                int i12 = (~i10) & i11;
                aVar.f4469a = i12;
                if (i10 == 4) {
                    bVar = aVar.f4470b;
                } else {
                    if (i10 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    bVar = aVar.f4471c;
                }
                if ((i12 & 12) == 0) {
                    this.f4466a.i(iD);
                    a.c(aVar);
                }
                return bVar;
            }
        }
        return null;
    }

    void a(RecyclerView.c0 c0Var, RecyclerView.l.b bVar) {
        a aVarB = (a) this.f4466a.get(c0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f4466a.put(c0Var, aVarB);
        }
        aVarB.f4469a |= 2;
        aVarB.f4470b = bVar;
    }

    void b(RecyclerView.c0 c0Var) {
        a aVarB = (a) this.f4466a.get(c0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f4466a.put(c0Var, aVarB);
        }
        aVarB.f4469a |= 1;
    }

    void c(long j10, RecyclerView.c0 c0Var) {
        this.f4467b.i(j10, c0Var);
    }

    void d(RecyclerView.c0 c0Var, RecyclerView.l.b bVar) {
        a aVarB = (a) this.f4466a.get(c0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f4466a.put(c0Var, aVarB);
        }
        aVarB.f4471c = bVar;
        aVarB.f4469a |= 8;
    }

    void e(RecyclerView.c0 c0Var, RecyclerView.l.b bVar) {
        a aVarB = (a) this.f4466a.get(c0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f4466a.put(c0Var, aVarB);
        }
        aVarB.f4470b = bVar;
        aVarB.f4469a |= 4;
    }

    void f() {
        this.f4466a.clear();
        this.f4467b.d();
    }

    RecyclerView.c0 g(long j10) {
        return (RecyclerView.c0) this.f4467b.f(j10);
    }

    boolean h(RecyclerView.c0 c0Var) {
        a aVar = (a) this.f4466a.get(c0Var);
        return (aVar == null || (aVar.f4469a & 1) == 0) ? false : true;
    }

    boolean i(RecyclerView.c0 c0Var) {
        a aVar = (a) this.f4466a.get(c0Var);
        return (aVar == null || (aVar.f4469a & 4) == 0) ? false : true;
    }

    void j() {
        a.a();
    }

    public void k(RecyclerView.c0 c0Var) {
        p(c0Var);
    }

    RecyclerView.l.b m(RecyclerView.c0 c0Var) {
        return l(c0Var, 8);
    }

    RecyclerView.l.b n(RecyclerView.c0 c0Var) {
        return l(c0Var, 4);
    }

    void o(b bVar) {
        for (int size = this.f4466a.size() - 1; size >= 0; size--) {
            RecyclerView.c0 c0Var = (RecyclerView.c0) this.f4466a.g(size);
            a aVar = (a) this.f4466a.i(size);
            int i10 = aVar.f4469a;
            if ((i10 & 3) == 3) {
                bVar.a(c0Var);
            } else if ((i10 & 1) != 0) {
                RecyclerView.l.b bVar2 = aVar.f4470b;
                if (bVar2 == null) {
                    bVar.a(c0Var);
                } else {
                    bVar.c(c0Var, bVar2, aVar.f4471c);
                }
            } else if ((i10 & 14) == 14) {
                bVar.b(c0Var, aVar.f4470b, aVar.f4471c);
            } else if ((i10 & 12) == 12) {
                bVar.d(c0Var, aVar.f4470b, aVar.f4471c);
            } else if ((i10 & 4) != 0) {
                bVar.c(c0Var, aVar.f4470b, null);
            } else if ((i10 & 8) != 0) {
                bVar.b(c0Var, aVar.f4470b, aVar.f4471c);
            }
            a.c(aVar);
        }
    }

    void p(RecyclerView.c0 c0Var) {
        a aVar = (a) this.f4466a.get(c0Var);
        if (aVar == null) {
            return;
        }
        aVar.f4469a &= -2;
    }

    void q(RecyclerView.c0 c0Var) {
        for (int iL = this.f4467b.l() - 1; iL >= 0; iL--) {
            if (c0Var == this.f4467b.m(iL)) {
                this.f4467b.k(iL);
                break;
            }
        }
        a aVar = (a) this.f4466a.remove(c0Var);
        if (aVar != null) {
            a.c(aVar);
        }
    }
}
