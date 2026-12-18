package x8;

import kotlin.Result;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final StackTraceElement f18587a = new d.a().a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f18588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f18589c;

    static {
        Object objB;
        Object objB2;
        try {
            Result.a aVar = Result.f14927a;
            objB = Result.b(BaseContinuationImpl.class.getCanonicalName());
        } catch (Throwable th) {
            Result.a aVar2 = Result.f14927a;
            objB = Result.b(kotlin.d.a(th));
        }
        if (Result.d(objB) != null) {
            objB = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        f18588b = (String) objB;
        try {
            objB2 = Result.b(z.class.getCanonicalName());
        } catch (Throwable th2) {
            Result.a aVar3 = Result.f14927a;
            objB2 = Result.b(kotlin.d.a(th2));
        }
        if (Result.d(objB2) != null) {
            objB2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        f18589c = (String) objB2;
    }

    public static final Throwable a(Throwable th) {
        return th;
    }
}
