package w8;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.k;
import kotlinx.coroutines.a1;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.l;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.w1;
import kotlinx.coroutines.y0;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends g implements s0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f18019e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f18020h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f18021i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final f f18022j;

    private f(Handler handler, String str, boolean z10) {
        super(null);
        this.f18019e = handler;
        this.f18020h = str;
        this.f18021i = z10;
        this.f18022j = z10 ? this : new f(handler, str, true);
    }

    private final void O0(kotlin.coroutines.d dVar, Runnable runnable) {
        w1.c(dVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        y0.b().w0(dVar, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q0(f fVar, Runnable runnable) {
        fVar.f18019e.removeCallbacks(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R0(l lVar, f fVar) {
        lVar.m(fVar, m.f18828a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m S0(f fVar, Runnable runnable, Throwable th) {
        fVar.f18019e.removeCallbacks(runnable);
        return m.f18828a;
    }

    @Override // kotlinx.coroutines.s0
    public a1 J(long j10, final Runnable runnable, kotlin.coroutines.d dVar) {
        if (this.f18019e.postDelayed(runnable, r8.g.e(j10, 4611686018427387903L))) {
            return new a1() { // from class: w8.e
                @Override // kotlinx.coroutines.a1
                public final void d() {
                    f.Q0(this.f18017a, runnable);
                }
            };
        }
        O0(dVar, runnable);
        return f2.f15153a;
    }

    @Override // kotlinx.coroutines.c2
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public f J0() {
        return this.f18022j;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return fVar.f18019e == this.f18019e && fVar.f18021i == this.f18021i;
    }

    public int hashCode() {
        return System.identityHashCode(this.f18019e) ^ (this.f18021i ? 1231 : 1237);
    }

    @Override // kotlinx.coroutines.s0
    public void o(long j10, final l lVar) {
        final Runnable runnable = new Runnable() { // from class: w8.c
            @Override // java.lang.Runnable
            public final void run() {
                f.R0(lVar, this);
            }
        };
        if (this.f18019e.postDelayed(runnable, r8.g.e(j10, 4611686018427387903L))) {
            lVar.l(new m8.l() { // from class: w8.d
                @Override // m8.l
                public final Object invoke(Object obj) {
                    return f.S0(this.f18015a, runnable, (Throwable) obj);
                }
            });
        } else {
            O0(lVar.getContext(), runnable);
        }
    }

    @Override // kotlinx.coroutines.h0
    public String toString() {
        String strK0 = K0();
        if (strK0 != null) {
            return strK0;
        }
        String string = this.f18020h;
        if (string == null) {
            string = this.f18019e.toString();
        }
        if (!this.f18021i) {
            return string;
        }
        return string + ".immediate";
    }

    @Override // kotlinx.coroutines.h0
    public void w0(kotlin.coroutines.d dVar, Runnable runnable) {
        if (this.f18019e.post(runnable)) {
            return;
        }
        O0(dVar, runnable);
    }

    @Override // kotlinx.coroutines.h0
    public boolean z0(kotlin.coroutines.d dVar) {
        return (this.f18021i && k.a(Looper.myLooper(), this.f18019e.getLooper())) ? false : true;
    }

    public /* synthetic */ f(Handler handler, String str, int i10, kotlin.jvm.internal.f fVar) {
        this(handler, (i10 & 2) != 0 ? null : str);
    }

    public f(Handler handler, String str) {
        this(handler, str, false);
    }
}
