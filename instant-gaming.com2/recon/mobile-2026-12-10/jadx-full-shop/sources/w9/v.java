package w9;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class v extends b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Socket f18104o;

    public v(Socket socket) {
        kotlin.jvm.internal.j.f(socket, "socket");
        this.f18104o = socket;
    }

    @Override // w9.b
    protected void B() {
        try {
            this.f18104o.close();
        } catch (AssertionError e10) {
            if (!l.c(e10)) {
                throw e10;
            }
            m.f18078a.log(Level.WARNING, "Failed to close timed out socket " + this.f18104o, (Throwable) e10);
        } catch (Exception e11) {
            m.f18078a.log(Level.WARNING, "Failed to close timed out socket " + this.f18104o, (Throwable) e11);
        }
    }

    @Override // w9.b
    protected IOException x(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
