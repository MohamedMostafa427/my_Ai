package kotlinx.coroutines.flow.internal;

import java.util.Arrays;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c[] f15217a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15218c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f15219e;

    protected final c f() {
        c cVarG;
        synchronized (this) {
            try {
                c[] cVarArrH = this.f15217a;
                if (cVarArrH == null) {
                    cVarArrH = h(2);
                    this.f15217a = cVarArrH;
                } else if (this.f15218c >= cVarArrH.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(cVarArrH, cVarArrH.length * 2);
                    kotlin.jvm.internal.k.e(objArrCopyOf, "copyOf(...)");
                    this.f15217a = (c[]) objArrCopyOf;
                    cVarArrH = (c[]) objArrCopyOf;
                }
                int i10 = this.f15219e;
                do {
                    cVarG = cVarArrH[i10];
                    if (cVarG == null) {
                        cVarG = g();
                        cVarArrH[i10] = cVarG;
                    }
                    i10++;
                    if (i10 >= cVarArrH.length) {
                        i10 = 0;
                    }
                    kotlin.jvm.internal.k.d(cVarG, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!cVarG.a(this));
                this.f15219e = i10;
                this.f15218c++;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVarG;
    }

    protected abstract c g();

    protected abstract c[] h(int i10);

    protected final void i(c cVar) {
        int i10;
        e8.c[] cVarArrB;
        synchronized (this) {
            try {
                int i11 = this.f15218c - 1;
                this.f15218c = i11;
                if (i11 == 0) {
                    this.f15219e = 0;
                }
                kotlin.jvm.internal.k.d(cVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                cVarArrB = cVar.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (e8.c cVar2 : cVarArrB) {
            if (cVar2 != null) {
                Result.a aVar = Result.f14927a;
                cVar2.resumeWith(Result.b(z7.m.f18828a));
            }
        }
    }

    protected final int j() {
        return this.f15218c;
    }

    protected final c[] k() {
        return this.f15217a;
    }
}
