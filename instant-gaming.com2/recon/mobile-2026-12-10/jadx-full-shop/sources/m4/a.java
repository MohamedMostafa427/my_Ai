package m4;

import android.os.Handler;
import android.os.Looper;
import com.facebook.internal.instrument.InstrumentData;
import com.facebook.z;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f15611a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f15612b = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f15613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f15614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f15615e;

    /* JADX INFO: renamed from: m4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class RunnableC0198a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Throwable f15616a;

        RunnableC0198a(Throwable th) {
            this.f15616a = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.c(this)) {
                return;
            }
            try {
                throw new RuntimeException(this.f15616a);
            } catch (Throwable th) {
                a.b(th, this);
            }
        }
    }

    private a() {
    }

    public static final void a() {
        f15613c = true;
    }

    public static final void b(Throwable th, Object o10) {
        j.f(o10, "o");
        if (f15613c) {
            f15612b.add(o10);
            if (z.q()) {
                com.facebook.internal.instrument.a.c(th);
                InstrumentData.a.b(th, InstrumentData.Type.CrashShield).g();
            }
            d(th);
        }
    }

    public static final boolean c(Object o10) {
        j.f(o10, "o");
        return f15612b.contains(o10);
    }

    public static final void d(Throwable th) {
        if (!f15615e || f15614d) {
            return;
        }
        f15614d = true;
        new Handler(Looper.getMainLooper()).post(new RunnableC0198a(th));
    }
}
