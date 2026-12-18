package com.google.android.play.core.assetpacks;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class w1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final c6.f0 f11161k = new c6.f0("ExtractorLooper");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n2 f11162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l1 f11163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b4 f11164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c3 f11165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g3 f11166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p3 f11167f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final u3 f11168g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final q2 f11169h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f11170i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final c6.m f11171j;

    w1(n2 n2Var, c6.m mVar, l1 l1Var, b4 b4Var, c3 c3Var, g3 g3Var, p3 p3Var, u3 u3Var, q2 q2Var) {
        this.f11162a = n2Var;
        this.f11171j = mVar;
        this.f11163b = l1Var;
        this.f11164c = b4Var;
        this.f11165d = c3Var;
        this.f11166e = g3Var;
        this.f11167f = p3Var;
        this.f11168g = u3Var;
        this.f11169h = q2Var;
    }

    private final void b(int i10, Exception exc) {
        try {
            this.f11162a.k(i10, 5);
            this.f11162a.l(i10);
        } catch (cz unused) {
            f11161k.b("Error during error handling: %s", exc.getMessage());
        }
    }

    final void a() {
        p2 p2VarA;
        c6.f0 f0Var = f11161k;
        f0Var.a("Run extractor loop", new Object[0]);
        if (!this.f11170i.compareAndSet(false, true)) {
            f0Var.e("runLoop already looping; return", new Object[0]);
            return;
        }
        while (true) {
            try {
                p2VarA = this.f11169h.a();
            } catch (cz e10) {
                f11161k.b("Error while getting next extraction task: %s", e10.getMessage());
                if (e10.f10822a >= 0) {
                    ((t4) this.f11171j.a()).a(e10.f10822a);
                    b(e10.f10822a, e10);
                }
                p2VarA = null;
            }
            if (p2VarA == null) {
                this.f11170i.set(false);
                return;
            }
            try {
                if (p2VarA instanceof k1) {
                    this.f11163b.a((k1) p2VarA);
                } else if (p2VarA instanceof a4) {
                    this.f11164c.a((a4) p2VarA);
                } else if (p2VarA instanceof b3) {
                    this.f11165d.a((b3) p2VarA);
                } else if (p2VarA instanceof e3) {
                    this.f11166e.b((e3) p2VarA);
                } else if (p2VarA instanceof o3) {
                    this.f11167f.a((o3) p2VarA);
                } else if (p2VarA instanceof r3) {
                    this.f11168g.b((r3) p2VarA);
                } else {
                    f11161k.b("Unknown task type: %s", p2VarA.getClass().getName());
                }
            } catch (Exception e11) {
                f11161k.b("Error during extraction task: %s", e11.getMessage());
                ((t4) this.f11171j.a()).a(p2VarA.f11057a);
                b(p2VarA.f11057a, e11);
            }
        }
    }
}
