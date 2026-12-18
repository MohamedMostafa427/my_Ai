package w9;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f18078a = Logger.getLogger("okio.Okio");

    public static final boolean b(AssertionError assertionError) {
        kotlin.jvm.internal.j.f(assertionError, "<this>");
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? kotlin.text.f.R(message, "getsockname failed", false, 2, null) : false) {
                return true;
            }
        }
        return false;
    }

    public static final u c(Socket socket) throws IOException {
        kotlin.jvm.internal.j.f(socket, "<this>");
        v vVar = new v(socket);
        OutputStream outputStream = socket.getOutputStream();
        kotlin.jvm.internal.j.e(outputStream, "getOutputStream(...)");
        return vVar.z(new p(outputStream, vVar));
    }

    public static final w d(InputStream inputStream) {
        kotlin.jvm.internal.j.f(inputStream, "<this>");
        return new k(inputStream, new x());
    }

    public static final w e(Socket socket) throws IOException {
        kotlin.jvm.internal.j.f(socket, "<this>");
        v vVar = new v(socket);
        InputStream inputStream = socket.getInputStream();
        kotlin.jvm.internal.j.e(inputStream, "getInputStream(...)");
        return vVar.A(new k(inputStream, vVar));
    }
}
