package androidx.datastore.core;

import com.google.android.gms.common.api.Api;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.u1;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class SimpleActor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l0 f2993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m8.p f2994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlinx.coroutines.channels.d f2995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f2996d;

    public SimpleActor(l0 scope, final m8.l onComplete, final m8.p onUndeliveredElement, m8.p consumeMessage) {
        kotlin.jvm.internal.j.f(scope, "scope");
        kotlin.jvm.internal.j.f(onComplete, "onComplete");
        kotlin.jvm.internal.j.f(onUndeliveredElement, "onUndeliveredElement");
        kotlin.jvm.internal.j.f(consumeMessage, "consumeMessage");
        this.f2993a = scope;
        this.f2994b = consumeMessage;
        this.f2995c = kotlinx.coroutines.channels.g.b(Api.BaseClientBuilder.API_PRIORITY_OTHER, null, null, 6, null);
        this.f2996d = new b(0);
        u1 u1Var = (u1) scope.q().a(u1.f15361f);
        if (u1Var != null) {
            u1Var.n(new m8.l() { // from class: androidx.datastore.core.SimpleActor.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final void a(Throwable th) {
                    z7.m mVar;
                    onComplete.invoke(th);
                    this.f2995c.o(th);
                    do {
                        Object objF = kotlinx.coroutines.channels.h.f(this.f2995c.h());
                        if (objF != null) {
                            onUndeliveredElement.invoke(objF, th);
                            mVar = z7.m.f18844a;
                        } else {
                            mVar = null;
                        }
                    } while (mVar != null);
                }

                @Override // m8.l
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((Throwable) obj);
                    return z7.m.f18844a;
                }
            });
        }
    }

    public final void e(Object obj) throws Throwable {
        Object objT = this.f2995c.t(obj);
        if (objT instanceof kotlinx.coroutines.channels.h.a) {
            Throwable thE = kotlinx.coroutines.channels.h.e(objT);
            if (thE != null) {
                throw thE;
            }
            throw new ClosedSendChannelException("Channel was closed normally");
        }
        if (!kotlinx.coroutines.channels.h.i(objT)) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f2996d.c() == 0) {
            kotlinx.coroutines.i.d(this.f2993a, null, null, new SimpleActor$offer$2(this, null), 3, null);
        }
    }
}
