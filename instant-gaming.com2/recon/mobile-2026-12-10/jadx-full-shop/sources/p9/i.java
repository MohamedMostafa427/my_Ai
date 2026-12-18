package p9;

import java.net.Proxy;
import okhttp3.s;
import okhttp3.x;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f16675a = new i();

    private i() {
    }

    private final boolean b(x xVar, Proxy.Type type) {
        return !xVar.f() && type == Proxy.Type.HTTP;
    }

    public final String a(x request, Proxy.Type proxyType) {
        kotlin.jvm.internal.j.f(request, "request");
        kotlin.jvm.internal.j.f(proxyType, "proxyType");
        StringBuilder sb = new StringBuilder();
        sb.append(request.g());
        sb.append(' ');
        i iVar = f16675a;
        if (iVar.b(request, proxyType)) {
            sb.append(request.i());
        } else {
            sb.append(iVar.c(request.i()));
        }
        sb.append(" HTTP/1.1");
        String string = sb.toString();
        kotlin.jvm.internal.j.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final String c(s url) {
        kotlin.jvm.internal.j.f(url, "url");
        String strD = url.d();
        String strF = url.f();
        if (strF == null) {
            return strD;
        }
        return strD + '?' + strF;
    }
}
