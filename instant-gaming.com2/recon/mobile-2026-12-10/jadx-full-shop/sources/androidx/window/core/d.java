package androidx.window.core;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.j;
import m8.l;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class d extends SpecificationComputer {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f5294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f5296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f5297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SpecificationComputer.VerificationMode f5298f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final WindowStrictModeException f5299g;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5300a;

        static {
            int[] iArr = new int[SpecificationComputer.VerificationMode.values().length];
            iArr[SpecificationComputer.VerificationMode.STRICT.ordinal()] = 1;
            iArr[SpecificationComputer.VerificationMode.LOG.ordinal()] = 2;
            iArr[SpecificationComputer.VerificationMode.QUIET.ordinal()] = 3;
            f5300a = iArr;
        }
    }

    public d(Object value, String tag, String message, e logger, SpecificationComputer.VerificationMode verificationMode) {
        j.f(value, "value");
        j.f(tag, "tag");
        j.f(message, "message");
        j.f(logger, "logger");
        j.f(verificationMode, "verificationMode");
        this.f5294b = value;
        this.f5295c = tag;
        this.f5296d = message;
        this.f5297e = logger;
        this.f5298f = verificationMode;
        WindowStrictModeException windowStrictModeException = new WindowStrictModeException(b(value, message));
        StackTraceElement[] stackTrace = windowStrictModeException.getStackTrace();
        j.e(stackTrace, "stackTrace");
        Object[] array = kotlin.collections.e.B(stackTrace, 2).toArray(new StackTraceElement[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        windowStrictModeException.setStackTrace((StackTraceElement[]) array);
        this.f5299g = windowStrictModeException;
    }

    @Override // androidx.window.core.SpecificationComputer
    public Object a() throws WindowStrictModeException {
        int i10 = a.f5300a[this.f5298f.ordinal()];
        if (i10 == 1) {
            throw this.f5299g;
        }
        if (i10 == 2) {
            this.f5297e.a(this.f5295c, b(this.f5294b, this.f5296d));
            return null;
        }
        if (i10 == 3) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.window.core.SpecificationComputer
    public SpecificationComputer c(String message, l condition) {
        j.f(message, "message");
        j.f(condition, "condition");
        return this;
    }
}
