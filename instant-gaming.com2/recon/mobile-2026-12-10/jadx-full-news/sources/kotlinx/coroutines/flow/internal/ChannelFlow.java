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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ChannelFlow implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.coroutines.d f15205a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15206c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BufferOverflow f15207e;

    public ChannelFlow(kotlin.coroutines.d dVar, int i10, BufferOverflow bufferOverflow) {
        this.f15205a = dVar;
        this.f15206c = i10;
        this.f15207e = bufferOverflow;
    }

    static /* synthetic */ Object e(ChannelFlow channelFlow, kotlinx.coroutines.flow.c cVar, e8.c cVar2) {
        Object objE = m0.e(new ChannelFlow$collect$2(cVar, channelFlow, null), cVar2);
        return objE == kotlin.coroutines.intrinsics.a.f() ? objE : z7.m.f18828a;
    }

    @Override // kotlinx.coroutines.flow.b
    public Object a(kotlinx.coroutines.flow.c cVar, e8.c cVar2) {
        return e(this, cVar, cVar2);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    @Override // kotlinx.coroutines.flow.internal.j
    public kotlinx.coroutines.flow.b c(kotlin.coroutines.d dVar, int i10, BufferOverflow bufferOverflow) {
        kotlin.coroutines.d dVarF = dVar.f(this.f15205a);
        if (bufferOverflow == BufferOverflow.SUSPEND) {
            int i11 = this.f15206c;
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
            bufferOverflow = this.f15207e;
        }
        return (kotlin.jvm.internal.k.a(dVarF, this.f15205a) && i10 == this.f15206c && bufferOverflow == this.f15207e) ? this : g(dVarF, i10, bufferOverflow);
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
        int i10 = this.f15206c;
        if (i10 == -3) {
            return -2;
        }
        return i10;
    }

    public kotlinx.coroutines.channels.p j(l0 l0Var) {
        return ProduceKt.d(l0Var, this.f15205a, i(), this.f15207e, CoroutineStart.ATOMIC, null, h(), 16, null);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strD = d();
        if (strD != null) {
            arrayList.add(strD);
        }
        if (this.f15205a != EmptyCoroutineContext.f14977a) {
            arrayList.add("context=" + this.f15205a);
        }
        if (this.f15206c != -3) {
            arrayList.add("capacity=" + this.f15206c);
        }
        if (this.f15207e != BufferOverflow.SUSPEND) {
            arrayList.add("onBufferOverflow=" + this.f15207e);
        }
        return n0.a(this) + '[' + kotlin.collections.k.U(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
