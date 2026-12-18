package androidx.window.core;

import kotlin.jvm.internal.k;
import m8.l;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class f extends SpecificationComputer {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f5306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SpecificationComputer.VerificationMode f5308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f5309e;

    public f(Object value, String tag, SpecificationComputer.VerificationMode verificationMode, e logger) {
        k.f(value, "value");
        k.f(tag, "tag");
        k.f(verificationMode, "verificationMode");
        k.f(logger, "logger");
        this.f5306b = value;
        this.f5307c = tag;
        this.f5308d = verificationMode;
        this.f5309e = logger;
    }

    @Override // androidx.window.core.SpecificationComputer
    public Object a() {
        return this.f5306b;
    }

    @Override // androidx.window.core.SpecificationComputer
    public SpecificationComputer c(String message, l condition) {
        k.f(message, "message");
        k.f(condition, "condition");
        return ((Boolean) condition.invoke(this.f5306b)).booleanValue() ? this : new d(this.f5306b, this.f5307c, message, this.f5309e, this.f5308d);
    }
}
