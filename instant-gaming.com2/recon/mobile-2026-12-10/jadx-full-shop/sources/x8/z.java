package x8;

import kotlin.Result;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final StackTraceElement f18603a = new d.a().a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f18604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f18605c;

    static {
        Object objB;
        Object objB2;
        try {
            Result.a aVar = Result.f14944a;
            objB = Result.b(BaseContinuationImpl.class.getCanonicalName());
        } catch (Throwable th) {
            Result.a aVar2 = Result.f14944a;
            objB = Result.b(kotlin.d.a(th));
        }
        if (Result.d(objB) != null) {
            objB = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        f18604b = (String) objB;
        try {
            objB2 = Result.b(z.class.getCanonicalName());
        } catch (Throwable th2) {
            Result.a aVar3 = Result.f14944a;
            objB2 = Result.b(kotlin.d.a(th2));
        }
        if (Result.d(objB2) != null) {
            objB2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        f18605c = (String) objB2;
    }

    public static final Throwable a(Throwable th) {
        return th;
    }
}
