package com.facebook;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class FacebookGraphResponseException extends FacebookException {
    private final f0 graphResponse;

    public FacebookGraphResponseException(f0 f0Var, String str) {
        super(str);
        this.graphResponse = f0Var;
    }

    @Override // com.facebook.FacebookException, java.lang.Throwable
    public String toString() {
        f0 f0Var = this.graphResponse;
        FacebookRequestError facebookRequestErrorB = f0Var != null ? f0Var.b() : null;
        StringBuilder sb = new StringBuilder();
        sb.append("{FacebookGraphResponseException: ");
        String message = getMessage();
        if (message != null) {
            sb.append(message);
            sb.append(" ");
        }
        if (facebookRequestErrorB != null) {
            sb.append("httpResponseCode: ");
            sb.append(facebookRequestErrorB.f());
            sb.append(", facebookErrorCode: ");
            sb.append(facebookRequestErrorB.b());
            sb.append(", facebookErrorType: ");
            sb.append(facebookRequestErrorB.d());
            sb.append(", message: ");
            sb.append(facebookRequestErrorB.c());
            sb.append("}");
        }
        String string = sb.toString();
        kotlin.jvm.internal.k.e(string, "errorStringBuilder.toString()");
        return string;
    }
}
