package kotlinx.coroutines.flow.internal;

import java.util.Arrays;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c[] f15233a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15234c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f15235e;

    protected final c f() {
        c cVarG;
        synchronized (this) {
            try {
                c[] cVarArrH = this.f15233a;
                if (cVarArrH == null) {
                    cVarArrH = h(2);
                    this.f15233a = cVarArrH;
                } else if (this.f15234c >= cVarArrH.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(cVarArrH, cVarArrH.length * 2);
                    kotlin.jvm.internal.j.e(objArrCopyOf, "copyOf(...)");
                    this.f15233a = (c[]) objArrCopyOf;
                    cVarArrH = (c[]) objArrCopyOf;
                }
                int i10 = this.f15235e;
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
                    kotlin.jvm.internal.j.d(cVarG, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!cVarG.a(this));
                this.f15235e = i10;
                this.f15234c++;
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
                int i11 = this.f15234c - 1;
                this.f15234c = i11;
                if (i11 == 0) {
                    this.f15235e = 0;
                }
                kotlin.jvm.internal.j.d(cVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                cVarArrB = cVar.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (e8.c cVar2 : cVarArrB) {
            if (cVar2 != null) {
                Result.a aVar = Result.f14944a;
                cVar2.resumeWith(Result.b(z7.m.f18844a));
            }
        }
    }

    protected final int j() {
        return this.f15234c;
    }

    protected final c[] k() {
        return this.f15233a;
    }
}
