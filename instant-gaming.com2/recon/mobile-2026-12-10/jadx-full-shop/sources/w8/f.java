package w8;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.a1;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.l;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.w1;
import kotlinx.coroutines.y0;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends g implements s0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f18035e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f18036h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f18037i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final f f18038j;

    private f(Handler handler, String str, boolean z10) {
        super(null);
        this.f18035e = handler;
        this.f18036h = str;
        this.f18037i = z10;
        this.f18038j = z10 ? this : new f(handler, str, true);
    }

    private final void O0(kotlin.coroutines.d dVar, Runnable runnable) {
        w1.c(dVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        y0.b().w0(dVar, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q0(f fVar, Runnable runnable) {
        fVar.f18035e.removeCallbacks(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R0(l lVar, f fVar) {
        lVar.m(fVar, m.f18844a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m S0(f fVar, Runnable runnable, Throwable th) {
        fVar.f18035e.removeCallbacks(runnable);
        return m.f18844a;
    }

    @Override // kotlinx.coroutines.s0
    public a1 J(long j10, final Runnable runnable, kotlin.coroutines.d dVar) {
        if (this.f18035e.postDelayed(runnable, r8.g.e(j10, 4611686018427387903L))) {
            return new a1() { // from class: w8.e
                @Override // kotlinx.coroutines.a1
                public final void d() {
                    f.Q0(this.f18033a, runnable);
                }
            };
        }
        O0(dVar, runnable);
        return f2.f15169a;
    }

    @Override // kotlinx.coroutines.c2
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public f J0() {
        return this.f18038j;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return fVar.f18035e == this.f18035e && fVar.f18037i == this.f18037i;
    }

    public int hashCode() {
        return System.identityHashCode(this.f18035e) ^ (this.f18037i ? 1231 : 1237);
    }

    @Override // kotlinx.coroutines.s0
    public void o(long j10, final l lVar) {
        final Runnable runnable = new Runnable() { // from class: w8.c
            @Override // java.lang.Runnable
            public final void run() {
                f.R0(lVar, this);
            }
        };
        if (this.f18035e.postDelayed(runnable, r8.g.e(j10, 4611686018427387903L))) {
            lVar.l(new m8.l() { // from class: w8.d
                @Override // m8.l
                public final Object invoke(Object obj) {
                    return f.S0(this.f18031a, runnable, (Throwable) obj);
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
        String string = this.f18036h;
        if (string == null) {
            string = this.f18035e.toString();
        }
        if (!this.f18037i) {
            return string;
        }
        return string + ".immediate";
    }

    @Override // kotlinx.coroutines.h0
    public void w0(kotlin.coroutines.d dVar, Runnable runnable) {
        if (this.f18035e.post(runnable)) {
            return;
        }
        O0(dVar, runnable);
    }

    @Override // kotlinx.coroutines.h0
    public boolean z0(kotlin.coroutines.d dVar) {
        return (this.f18037i && j.a(Looper.myLooper(), this.f18035e.getLooper())) ? false : true;
    }

    public /* synthetic */ f(Handler handler, String str, int i10, kotlin.jvm.internal.f fVar) {
        this(handler, (i10 & 2) != 0 ? null : str);
    }

    public f(Handler handler, String str) {
        this(handler, str, false);
    }
}
