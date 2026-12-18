package com.facebook.login;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.p0;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class KatanaProxyLoginMethodHandler extends NativeAppLoginMethodHandler {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f8391i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f8390j = new b(null);
    public static final Parcelable.Creator<KatanaProxyLoginMethodHandler> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public KatanaProxyLoginMethodHandler createFromParcel(Parcel source) {
            kotlin.jvm.internal.k.f(source, "source");
            return new KatanaProxyLoginMethodHandler(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public KatanaProxyLoginMethodHandler[] newArray(int i10) {
            return new KatanaProxyLoginMethodHandler[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KatanaProxyLoginMethodHandler(LoginClient loginClient) {
        super(loginClient);
        kotlin.jvm.internal.k.f(loginClient, "loginClient");
        this.f8391i = "katana_proxy_auth";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public String f() {
        return this.f8391i;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public boolean n() {
        return true;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public int o(LoginClient.Request request) {
        kotlin.jvm.internal.k.f(request, "request");
        boolean z10 = com.facebook.z.f8878t && com.facebook.internal.e.a() != null && request.m().b();
        String strA = LoginClient.f8399q.a();
        androidx.fragment.app.p pVarJ = d().j();
        String strB = request.b();
        Set setQ = request.q();
        boolean zW = request.w();
        boolean zT = request.t();
        DefaultAudience defaultAudienceH = request.h();
        if (defaultAudienceH == null) {
            defaultAudienceH = DefaultAudience.NONE;
        }
        DefaultAudience defaultAudience = defaultAudienceH;
        String strC = c(request.c());
        String strD = request.d();
        String strO = request.o();
        boolean zS = request.s();
        boolean zU = request.u();
        boolean zH = request.H();
        String strP = request.p();
        String strE = request.e();
        CodeChallengeMethod codeChallengeMethodF = request.f();
        List listQ = p0.q(pVarJ, strB, setQ, strA, zW, zT, defaultAudience, strC, strD, z10, strO, zS, zU, zH, strP, strE, codeChallengeMethodF != null ? codeChallengeMethodF.name() : null, request.r(), request.l(), request.k(), request.a());
        a("e2e", strA);
        Iterator it = listQ.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            i10++;
            if (C((Intent) it.next(), LoginClient.f8399q.b())) {
                return i10;
            }
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KatanaProxyLoginMethodHandler(Parcel source) {
        super(source);
        kotlin.jvm.internal.k.f(source, "source");
        this.f8391i = "katana_proxy_auth";
    }
}
