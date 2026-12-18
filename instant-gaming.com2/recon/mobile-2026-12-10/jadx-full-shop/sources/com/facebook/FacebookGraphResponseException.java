package com.facebook;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        kotlin.jvm.internal.j.e(string, "errorStringBuilder.toString()");
        return string;
    }
}
