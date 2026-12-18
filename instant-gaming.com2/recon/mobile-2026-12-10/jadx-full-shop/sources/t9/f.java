package t9;

import java.util.logging.Handler;
import java.util.logging.LogRecord;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f17571a = new f();

    private f() {
    }

    @Override // java.util.logging.Handler
    public void publish(LogRecord record) {
        kotlin.jvm.internal.j.f(record, "record");
        e eVar = e.f17568a;
        String loggerName = record.getLoggerName();
        kotlin.jvm.internal.j.e(loggerName, "record.loggerName");
        int iB = g.b(record);
        String message = record.getMessage();
        kotlin.jvm.internal.j.e(message, "record.message");
        eVar.a(loggerName, iB, message, record.getThrown());
    }

    @Override // java.util.logging.Handler
    public void close() {
    }

    @Override // java.util.logging.Handler
    public void flush() {
    }
}
