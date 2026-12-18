package androidx.datastore.core;

import com.google.android.gms.common.api.Api;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.u1;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class SimpleActor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l0 f2998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m8.p f2999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlinx.coroutines.channels.d f3000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f3001d;

    public SimpleActor(l0 scope, final m8.l onComplete, final m8.p onUndeliveredElement, m8.p consumeMessage) {
        kotlin.jvm.internal.k.f(scope, "scope");
        kotlin.jvm.internal.k.f(onComplete, "onComplete");
        kotlin.jvm.internal.k.f(onUndeliveredElement, "onUndeliveredElement");
        kotlin.jvm.internal.k.f(consumeMessage, "consumeMessage");
        this.f2998a = scope;
        this.f2999b = consumeMessage;
        this.f3000c = kotlinx.coroutines.channels.g.b(Api.BaseClientBuilder.API_PRIORITY_OTHER, null, null, 6, null);
        this.f3001d = new b(0);
        u1 u1Var = (u1) scope.q().a(u1.f15345f);
        if (u1Var != null) {
            u1Var.n(new m8.l() { // from class: androidx.datastore.core.SimpleActor.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final void a(Throwable th) {
                    z7.m mVar;
                    onComplete.invoke(th);
                    this.f3000c.o(th);
                    do {
                        Object objF = kotlinx.coroutines.channels.h.f(this.f3000c.h());
                        if (objF != null) {
                            onUndeliveredElement.invoke(objF, th);
                            mVar = z7.m.f18828a;
                        } else {
                            mVar = null;
                        }
                    } while (mVar != null);
                }

                @Override // m8.l
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((Throwable) obj);
                    return z7.m.f18828a;
                }
            });
        }
    }

    public final void e(Object obj) throws Throwable {
        Object objT = this.f3000c.t(obj);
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
        if (this.f3001d.c() == 0) {
            kotlinx.coroutines.i.d(this.f2998a, null, null, new SimpleActor$offer$2(this, null), 3, null);
        }
    }
}
