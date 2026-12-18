package androidx.window.core;

import kotlin.jvm.internal.j;
import m8.l;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class f extends SpecificationComputer {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f5301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SpecificationComputer.VerificationMode f5303d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f5304e;

    public f(Object value, String tag, SpecificationComputer.VerificationMode verificationMode, e logger) {
        j.f(value, "value");
        j.f(tag, "tag");
        j.f(verificationMode, "verificationMode");
        j.f(logger, "logger");
        this.f5301b = value;
        this.f5302c = tag;
        this.f5303d = verificationMode;
        this.f5304e = logger;
    }

    @Override // androidx.window.core.SpecificationComputer
    public Object a() {
        return this.f5301b;
    }

    @Override // androidx.window.core.SpecificationComputer
    public SpecificationComputer c(String message, l condition) {
        j.f(message, "message");
        j.f(condition, "condition");
        return ((Boolean) condition.invoke(this.f5301b)).booleanValue() ? this : new d(this.f5301b, this.f5302c, message, this.f5304e, this.f5303d);
    }
}
