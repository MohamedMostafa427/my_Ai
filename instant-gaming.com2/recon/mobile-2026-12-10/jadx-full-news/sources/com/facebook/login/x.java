package com.facebook.login;

import android.os.Bundle;
import android.util.Base64;
import com.facebook.FacebookException;
import com.facebook.GraphRequest;
import com.facebook.HttpMethod;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f8648a = new x();

    private x() {
    }

    public static final GraphRequest a(String authorizationCode, String redirectUri, String codeVerifier) {
        kotlin.jvm.internal.k.f(authorizationCode, "authorizationCode");
        kotlin.jvm.internal.k.f(redirectUri, "redirectUri");
        kotlin.jvm.internal.k.f(codeVerifier, "codeVerifier");
        Bundle bundle = new Bundle();
        bundle.putString("code", authorizationCode);
        bundle.putString("client_id", com.facebook.z.n());
        bundle.putString("redirect_uri", redirectUri);
        bundle.putString("code_verifier", codeVerifier);
        GraphRequest graphRequestX = GraphRequest.f7247n.x(null, "oauth/access_token", null);
        graphRequestX.F(HttpMethod.GET);
        graphRequestX.G(bundle);
        return graphRequestX;
    }

    public static final String b(String codeVerifier, CodeChallengeMethod codeChallengeMethod) {
        kotlin.jvm.internal.k.f(codeVerifier, "codeVerifier");
        kotlin.jvm.internal.k.f(codeChallengeMethod, "codeChallengeMethod");
        if (!d(codeVerifier)) {
            throw new FacebookException("Invalid Code Verifier.");
        }
        if (codeChallengeMethod == CodeChallengeMethod.PLAIN) {
            return codeVerifier;
        }
        try {
            byte[] bytes = codeVerifier.getBytes(u8.a.f17666f);
            kotlin.jvm.internal.k.e(bytes, "this as java.lang.String).getBytes(charset)");
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bytes, 0, bytes.length);
            String strEncodeToString = Base64.encodeToString(messageDigest.digest(), 11);
            kotlin.jvm.internal.k.e(strEncodeToString, "{\n      // try to genera… or Base64.NO_WRAP)\n    }");
            return strEncodeToString;
        } catch (Exception e10) {
            throw new FacebookException(e10);
        }
    }

    public static final String c() {
        SecureRandom secureRandom = new SecureRandom();
        int iNextInt = secureRandom.nextInt(86) + 43;
        List listA0 = kotlin.collections.k.a0(kotlin.collections.k.a0(kotlin.collections.k.a0(kotlin.collections.k.a0(kotlin.collections.k.Z(kotlin.collections.k.Y(new r8.c('a', 'z'), new r8.c('A', 'Z')), new r8.c('0', '9')), '-'), '.'), '_'), '~');
        ArrayList arrayList = new ArrayList(iNextInt);
        for (int i10 = 0; i10 < iNextInt; i10++) {
            Character ch = (Character) listA0.get(secureRandom.nextInt(listA0.size()));
            ch.charValue();
            arrayList.add(ch);
        }
        return kotlin.collections.k.U(arrayList, "", null, null, 0, null, null, 62, null);
    }

    public static final boolean d(String str) {
        if (str == null || str.length() == 0 || str.length() < 43 || str.length() > 128) {
            return false;
        }
        return new Regex("^[-._~A-Za-z0-9]+$").c(str);
    }
}
