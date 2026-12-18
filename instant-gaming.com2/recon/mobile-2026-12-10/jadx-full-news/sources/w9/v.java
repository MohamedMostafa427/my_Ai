package w9;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class v extends b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Socket f18088o;

    public v(Socket socket) {
        kotlin.jvm.internal.k.f(socket, "socket");
        this.f18088o = socket;
    }

    @Override // w9.b
    protected void B() {
        try {
            this.f18088o.close();
        } catch (AssertionError e10) {
            if (!l.c(e10)) {
                throw e10;
            }
            m.f18062a.log(Level.WARNING, "Failed to close timed out socket " + this.f18088o, (Throwable) e10);
        } catch (Exception e11) {
            m.f18062a.log(Level.WARNING, "Failed to close timed out socket " + this.f18088o, (Throwable) e11);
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
