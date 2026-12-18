package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class JobCancellationException extends CancellationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient u1 f15080a;

    public JobCancellationException(String str, Throwable th, u1 u1Var) {
        super(str);
        this.f15080a = u1Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final u1 a() {
        u1 u1Var = this.f15080a;
        return u1Var == null ? e2.f15158c : u1Var;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof JobCancellationException)) {
            return false;
        }
        JobCancellationException jobCancellationException = (JobCancellationException) obj;
        return kotlin.jvm.internal.j.a(jobCancellationException.getMessage(), getMessage()) && kotlin.jvm.internal.j.a(jobCancellationException.a(), a()) && kotlin.jvm.internal.j.a(jobCancellationException.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String message = getMessage();
        kotlin.jvm.internal.j.c(message);
        int iHashCode = message.hashCode() * 31;
        u1 u1VarA = a();
        int iHashCode2 = (iHashCode + (u1VarA != null ? u1VarA.hashCode() : 0)) * 31;
        Throwable cause = getCause();
        return iHashCode2 + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + a();
    }
}
