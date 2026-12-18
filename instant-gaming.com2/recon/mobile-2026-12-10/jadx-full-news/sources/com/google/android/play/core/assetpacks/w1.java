package com.google.android.play.core.assetpacks;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class w1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final c6.f0 f11147k = new c6.f0("ExtractorLooper");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n2 f11148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l1 f11149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b4 f11150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c3 f11151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g3 f11152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p3 f11153f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final u3 f11154g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final q2 f11155h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f11156i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final c6.m f11157j;

    w1(n2 n2Var, c6.m mVar, l1 l1Var, b4 b4Var, c3 c3Var, g3 g3Var, p3 p3Var, u3 u3Var, q2 q2Var) {
        this.f11148a = n2Var;
        this.f11157j = mVar;
        this.f11149b = l1Var;
        this.f11150c = b4Var;
        this.f11151d = c3Var;
        this.f11152e = g3Var;
        this.f11153f = p3Var;
        this.f11154g = u3Var;
        this.f11155h = q2Var;
    }

    private final void b(int i10, Exception exc) {
        try {
            this.f11148a.k(i10, 5);
            this.f11148a.l(i10);
        } catch (cz unused) {
            f11147k.b("Error during error handling: %s", exc.getMessage());
        }
    }

    final void a() {
        p2 p2VarA;
        c6.f0 f0Var = f11147k;
        f0Var.a("Run extractor loop", new Object[0]);
        if (!this.f11156i.compareAndSet(false, true)) {
            f0Var.e("runLoop already looping; return", new Object[0]);
            return;
        }
        while (true) {
            try {
                p2VarA = this.f11155h.a();
            } catch (cz e10) {
                f11147k.b("Error while getting next extraction task: %s", e10.getMessage());
                if (e10.f10808a >= 0) {
                    ((t4) this.f11157j.a()).a(e10.f10808a);
                    b(e10.f10808a, e10);
                }
                p2VarA = null;
            }
            if (p2VarA == null) {
                this.f11156i.set(false);
                return;
            }
            try {
                if (p2VarA instanceof k1) {
                    this.f11149b.a((k1) p2VarA);
                } else if (p2VarA instanceof a4) {
                    this.f11150c.a((a4) p2VarA);
                } else if (p2VarA instanceof b3) {
                    this.f11151d.a((b3) p2VarA);
                } else if (p2VarA instanceof e3) {
                    this.f11152e.b((e3) p2VarA);
                } else if (p2VarA instanceof o3) {
                    this.f11153f.a((o3) p2VarA);
                } else if (p2VarA instanceof r3) {
                    this.f11154g.b((r3) p2VarA);
                } else {
                    f11147k.b("Unknown task type: %s", p2VarA.getClass().getName());
                }
            } catch (Exception e11) {
                f11147k.b("Error during extraction task: %s", e11.getMessage());
                ((t4) this.f11157j.a()).a(p2VarA.f11043a);
                b(p2VarA.f11043a, e11);
            }
        }
    }
}
