package m4;

import android.os.Handler;
import android.os.Looper;
import com.facebook.internal.instrument.InstrumentData;
import com.facebook.z;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f15595a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f15596b = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f15597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f15598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f15599e;

    /* JADX INFO: renamed from: m4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class RunnableC0197a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Throwable f15600a;

        RunnableC0197a(Throwable th) {
            this.f15600a = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.c(this)) {
                return;
            }
            try {
                throw new RuntimeException(this.f15600a);
            } catch (Throwable th) {
                a.b(th, this);
            }
        }
    }

    private a() {
    }

    public static final void a() {
        f15597c = true;
    }

    public static final void b(Throwable th, Object o10) {
        k.f(o10, "o");
        if (f15597c) {
            f15596b.add(o10);
            if (z.q()) {
                com.facebook.internal.instrument.a.c(th);
                InstrumentData.a.b(th, InstrumentData.Type.CrashShield).g();
            }
            d(th);
        }
    }

    public static final boolean c(Object o10) {
        k.f(o10, "o");
        return f15596b.contains(o10);
    }

    public static final void d(Throwable th) {
        if (!f15599e || f15598d) {
            return;
        }
        f15598d = true;
        new Handler(Looper.getMainLooper()).post(new RunnableC0197a(th));
    }
}
