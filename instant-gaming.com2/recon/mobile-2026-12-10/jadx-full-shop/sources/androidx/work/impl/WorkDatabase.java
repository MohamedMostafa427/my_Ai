package androidx.work.impl;

import android.content.Context;
import androidx.room.RoomDatabase;
import java.util.concurrent.Executor;
import n2.u1;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class WorkDatabase extends RoomDatabase {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f5547n = new a(null);

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final a2.d c(Context context, a2.d.b configuration) {
            kotlin.jvm.internal.j.f(configuration, "configuration");
            a2.d.b.a aVarA = a2.d.b.f106f.a(context);
            aVarA.d(configuration.f108b).c(configuration.f109c).e(true).a(true);
            return new b2.g().a(aVarA.b());
        }

        public final WorkDatabase b(final Context context, Executor queryExecutor, androidx.work.a clock, boolean z10) {
            kotlin.jvm.internal.j.f(context, "context");
            kotlin.jvm.internal.j.f(queryExecutor, "queryExecutor");
            kotlin.jvm.internal.j.f(clock, "clock");
            return (WorkDatabase) (z10 ? androidx.room.p.b(context, WorkDatabase.class).c() : androidx.room.p.a(context, WorkDatabase.class, "androidx.work.workdb").f(new a2.d.c() { // from class: androidx.work.impl.f0
                @Override // a2.d.c
                public final a2.d a(a2.d.b bVar) {
                    return WorkDatabase.a.c(context, bVar);
                }
            })).g(queryExecutor).a(new c(clock)).b(j.f5714c).b(new t(context, 2, 3)).b(k.f5715c).b(l.f5724c).b(new t(context, 5, 6)).b(m.f5725c).b(n.f5727c).b(o.f5732c).b(new f1(context)).b(new t(context, 10, 11)).b(f.f5680c).b(g.f5701c).b(h.f5703c).b(i.f5708c).b(new t(context, 21, 22)).e(true).d();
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
