package kotlinx.coroutines.flow.internal;

import com.google.android.gms.common.api.Api;
import java.util.ArrayList;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.m0;
import kotlinx.coroutines.n0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ChannelFlow implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.coroutines.d f15221a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15222c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BufferOverflow f15223e;

    public ChannelFlow(kotlin.coroutines.d dVar, int i10, BufferOverflow bufferOverflow) {
        this.f15221a = dVar;
        this.f15222c = i10;
        this.f15223e = bufferOverflow;
    }

    static /* synthetic */ Object e(ChannelFlow channelFlow, kotlinx.coroutines.flow.c cVar, e8.c cVar2) {
        Object objE = m0.e(new ChannelFlow$collect$2(cVar, channelFlow, null), cVar2);
        return objE == kotlin.coroutines.intrinsics.a.f() ? objE : z7.m.f18844a;
    }

    @Override // kotlinx.coroutines.flow.b
    public Object a(kotlinx.coroutines.flow.c cVar, e8.c cVar2) {
        return e(this, cVar, cVar2);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    @Override // kotlinx.coroutines.flow.internal.j
    public kotlinx.coroutines.flow.b c(kotlin.coroutines.d dVar, int i10, BufferOverflow bufferOverflow) {
        kotlin.coroutines.d dVarF = dVar.f(this.f15221a);
        if (bufferOverflow == BufferOverflow.SUSPEND) {
            int i11 = this.f15222c;
            if (i11 != -3) {
                if (i10 == -3) {
                    i10 = i11;
                } else if (i11 != -2) {
                    if (i10 == -2) {
                        i10 = i11;
                    } else {
                        i10 += i11;
                        if (i10 < 0) {
                            i10 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
                        }
                    }
                }
            }
            bufferOverflow = this.f15223e;
        }
        return (kotlin.jvm.internal.j.a(dVarF, this.f15221a) && i10 == this.f15222c && bufferOverflow == this.f15223e) ? this : g(dVarF, i10, bufferOverflow);
    }

    protected String d() {
        return null;
    }

    protected abstract Object f(kotlinx.coroutines.channels.n nVar, e8.c cVar);

    protected abstract ChannelFlow g(kotlin.coroutines.d dVar, int i10, BufferOverflow bufferOverflow);

    public final m8.p h() {
        return new ChannelFlow$collectToFun$1(this, null);
    }

    public final int i() {
        int i10 = this.f15222c;
        if (i10 == -3) {
            return -2;
        }
        return i10;
    }

    public kotlinx.coroutines.channels.p j(l0 l0Var) {
        return ProduceKt.d(l0Var, this.f15221a, i(), this.f15223e, CoroutineStart.ATOMIC, null, h(), 16, null);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strD = d();
        if (strD != null) {
            arrayList.add(strD);
        }
        if (this.f15221a != EmptyCoroutineContext.f14994a) {
            arrayList.add("context=" + this.f15221a);
        }
        if (this.f15222c != -3) {
            arrayList.add("capacity=" + this.f15222c);
        }
        if (this.f15223e != BufferOverflow.SUSPEND) {
            arrayList.add("onBufferOverflow=" + this.f15223e);
        }
        return n0.a(this) + '[' + kotlin.collections.k.U(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
