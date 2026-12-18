package androidx.work.impl;

import android.content.Context;
import androidx.room.RoomDatabase;
import java.util.concurrent.Executor;
import n2.u1;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class WorkDatabase extends RoomDatabase {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f5552n = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final a2.d c(Context context, a2.d.b configuration) {
            kotlin.jvm.internal.k.f(configuration, "configuration");
            a2.d.b.a aVarA = a2.d.b.f110f.a(context);
            aVarA.d(configuration.f112b).c(configuration.f113c).e(true).a(true);
            return new b2.g().a(aVarA.b());
        }

        public final WorkDatabase b(final Context context, Executor queryExecutor, androidx.work.a clock, boolean z10) {
            kotlin.jvm.internal.k.f(context, "context");
            kotlin.jvm.internal.k.f(queryExecutor, "queryExecutor");
            kotlin.jvm.internal.k.f(clock, "clock");
            return (WorkDatabase) (z10 ? androidx.room.p.b(context, WorkDatabase.class).c() : androidx.room.p.a(context, WorkDatabase.class, "androidx.work.workdb").f(new a2.d.c() { // from class: androidx.work.impl.f0
                @Override // a2.d.c
                public final a2.d a(a2.d.b bVar) {
                    return WorkDatabase.a.c(context, bVar);
                }
            })).g(queryExecutor).a(new c(clock)).b(j.f5719c).b(new t(context, 2, 3)).b(k.f5720c).b(l.f5729c).b(new t(context, 5, 6)).b(m.f5730c).b(n.f5732c).b(o.f5737c).b(new f1(context)).b(new t(context, 10, 11)).b(f.f5685c).b(g.f5706c).b(h.f5708c).b(i.f5713c).b(new t(context, 21, 22)).e(true).d();
        }

        private a() {
        }
    }

    public abstract n2.b R();

    public abstract n2.i S();

    public abstract n2.m T();

    public abstract n2.s U();

    public abstract n2.b0 V();

    public abstract n2.g0 W();

    public abstract n2.n0 X();

    public abstract u1 Y();
}
