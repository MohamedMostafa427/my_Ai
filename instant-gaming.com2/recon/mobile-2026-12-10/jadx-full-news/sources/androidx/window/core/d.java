package androidx.window.core;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.k;
import m8.l;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class d extends SpecificationComputer {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f5299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f5301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f5302e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SpecificationComputer.VerificationMode f5303f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final WindowStrictModeException f5304g;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5305a;

        static {
            int[] iArr = new int[SpecificationComputer.VerificationMode.values().length];
            iArr[SpecificationComputer.VerificationMode.STRICT.ordinal()] = 1;
            iArr[SpecificationComputer.VerificationMode.LOG.ordinal()] = 2;
            iArr[SpecificationComputer.VerificationMode.QUIET.ordinal()] = 3;
            f5305a = iArr;
        }
    }

    public d(Object value, String tag, String message, e logger, SpecificationComputer.VerificationMode verificationMode) {
        k.f(value, "value");
        k.f(tag, "tag");
        k.f(message, "message");
        k.f(logger, "logger");
        k.f(verificationMode, "verificationMode");
        this.f5299b = value;
        this.f5300c = tag;
        this.f5301d = message;
        this.f5302e = logger;
        this.f5303f = verificationMode;
        WindowStrictModeException windowStrictModeException = new WindowStrictModeException(b(value, message));
        StackTraceElement[] stackTrace = windowStrictModeException.getStackTrace();
        k.e(stackTrace, "stackTrace");
        Object[] array = kotlin.collections.e.B(stackTrace, 2).toArray(new StackTraceElement[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        windowStrictModeException.setStackTrace((StackTraceElement[]) array);
        this.f5304g = windowStrictModeException;
    }

    @Override // androidx.window.core.SpecificationComputer
    public Object a() throws WindowStrictModeException {
        int i10 = a.f5305a[this.f5303f.ordinal()];
        if (i10 == 1) {
            throw this.f5304g;
        }
        if (i10 == 2) {
            this.f5302e.a(this.f5300c, b(this.f5299b, this.f5301d));
            return null;
        }
        if (i10 == 3) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.window.core.SpecificationComputer
    public SpecificationComputer c(String message, l condition) {
        k.f(message, "message");
        k.f(condition, "condition");
        return this;
    }
}
