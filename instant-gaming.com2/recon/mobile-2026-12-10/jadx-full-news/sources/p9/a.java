package p9;

import java.util.List;
import okhttp3.a0;
import okhttp3.l;
import okhttp3.m;
import okhttp3.t;
import okhttp3.u;
import okhttp3.x;
import okhttp3.y;
import okhttp3.z;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f16639a;

    public a(m cookieJar) {
        kotlin.jvm.internal.k.f(cookieJar, "cookieJar");
        this.f16639a = cookieJar;
    }

    private final String b(List list) {
        StringBuilder sb = new StringBuilder();
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                kotlin.collections.k.v();
            }
            l lVar = (l) obj;
            if (i10 > 0) {
                sb.append("; ");
            }
            sb.append(lVar.e());
            sb.append('=');
            sb.append(lVar.g());
            i10 = i11;
        }
        String string = sb.toString();
        kotlin.jvm.internal.k.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @Override // okhttp3.t
    public z a(t.a chain) {
        a0 a0VarA;
        kotlin.jvm.internal.k.f(chain, "chain");
        x xVarA = chain.a();
        x.a aVarH = xVarA.h();
        y yVarA = xVarA.a();
        if (yVarA != null) {
            u uVarB = yVarA.b();
            if (uVarB != null) {
                aVarH.c("Content-Type", uVarB.toString());
            }
            long jA = yVarA.a();
            if (jA != -1) {
                aVarH.c("Content-Length", String.valueOf(jA));
                aVarH.g("Transfer-Encoding");
            } else {
                aVarH.c("Transfer-Encoding", "chunked");
                aVarH.g("Content-Length");
            }
        }
        boolean z10 = false;
        if (xVarA.d("Host") == null) {
            aVarH.c("Host", l9.d.R(xVarA.i(), false, 1, null));
        }
        if (xVarA.d("Connection") == null) {
            aVarH.c("Connection", "Keep-Alive");
        }
        if (xVarA.d("Accept-Encoding") == null && xVarA.d("Range") == null) {
            aVarH.c("Accept-Encoding", "gzip");
            z10 = true;
        }
        List listB = this.f16639a.b(xVarA.i());
        if (!listB.isEmpty()) {
            aVarH.c("Cookie", b(listB));
        }
        if (xVarA.d("User-Agent") == null) {
            aVarH.c("User-Agent", "okhttp/4.12.0");
        }
        z zVarB = chain.b(aVarH.b());
        e.f(this.f16639a, xVarA.i(), zVarB.x());
        z.a aVarR = zVarB.F().r(xVarA);
        if (z10 && kotlin.text.f.A("gzip", z.p(zVarB, "Content-Encoding", null, 2, null), true) && e.b(zVarB) && (a0VarA = zVarB.a()) != null) {
            w9.i iVar = new w9.i(a0VarA.f());
            aVarR.k(zVarB.x().g().g("Content-Encoding").g("Content-Length").e());
            aVarR.b(new h(z.p(zVarB, "Content-Type", null, 2, null), -1L, w9.l.b(iVar)));
        }
        return aVarR.c();
    }
}
