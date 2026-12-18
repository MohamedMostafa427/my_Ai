package androidx.window.core;

import kotlin.jvm.internal.j;
import m8.l;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class SpecificationComputer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f5272a = new a(null);

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public enum VerificationMode {
        STRICT,
        LOG,
        QUIET
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public static /* synthetic */ SpecificationComputer b(a aVar, Object obj, String str, VerificationMode verificationMode, e eVar, int i10, Object obj2) {
            if ((i10 & 2) != 0) {
                verificationMode = c.f5292a.a();
            }
            if ((i10 & 4) != 0) {
                eVar = androidx.window.core.a.f5287a;
            }
            return aVar.a(obj, str, verificationMode, eVar);
        }

        public final SpecificationComputer a(Object obj, String tag, VerificationMode verificationMode, e logger) {
            j.f(obj, "<this>");
            j.f(tag, "tag");
            j.f(verificationMode, "verificationMode");
            j.f(logger, "logger");
            return new f(obj, tag, verificationMode, logger);
        }

        private a() {
        }
    }

    public abstract Object a();

    protected final String b(Object value, String message) {
        j.f(value, "value");
        j.f(message, "message");
        return message + " value: " + value;
    }

    public abstract SpecificationComputer c(String str, l lVar);
}
