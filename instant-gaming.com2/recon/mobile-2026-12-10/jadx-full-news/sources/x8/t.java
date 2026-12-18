package x8;

import kotlinx.coroutines.a1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.s0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class t extends kotlinx.coroutines.h0 implements s0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final /* synthetic */ s0 f18581e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final kotlinx.coroutines.h0 f18582h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f18583i;

    /* JADX WARN: Multi-variable type inference failed */
    public t(kotlinx.coroutines.h0 h0Var, String str) {
        s0 s0Var = h0Var instanceof s0 ? (s0) h0Var : null;
        this.f18581e = s0Var == null ? p0.a() : s0Var;
        this.f18582h = h0Var;
        this.f18583i = str;
    }

    @Override // kotlinx.coroutines.s0
    public a1 J(long j10, Runnable runnable, kotlin.coroutines.d dVar) {
        return this.f18581e.J(j10, runnable, dVar);
    }

    @Override // kotlinx.coroutines.s0
    public void o(long j10, kotlinx.coroutines.l lVar) {
        this.f18581e.o(j10, lVar);
    }

    @Override // kotlinx.coroutines.h0
    public String toString() {
        return this.f18583i;
    }

    @Override // kotlinx.coroutines.h0
    public void w0(kotlin.coroutines.d dVar, Runnable runnable) {
        this.f18582h.w0(dVar, runnable);
    }

    @Override // kotlinx.coroutines.h0
    public void y0(kotlin.coroutines.d dVar, Runnable runnable) {
        this.f18582h.y0(dVar, runnable);
    }

    @Override // kotlinx.coroutines.h0
    public boolean z0(kotlin.coroutines.d dVar) {
        return this.f18582h.z0(dVar);
    }
}
