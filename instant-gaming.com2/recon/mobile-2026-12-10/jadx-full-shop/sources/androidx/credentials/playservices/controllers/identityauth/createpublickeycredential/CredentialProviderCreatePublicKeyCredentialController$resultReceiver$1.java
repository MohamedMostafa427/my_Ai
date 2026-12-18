package androidx.credentials.playservices.controllers.identityauth.createpublickeycredential;

import android.os.Bundle;
import android.os.ResultReceiver;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.j;
import w0.a;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class CredentialProviderCreatePublicKeyCredentialController$resultReceiver$1 extends ResultReceiver {
    @Override // android.os.ResultReceiver
    public void onReceiveResult(int i10, Bundle resultData) {
        Executor executor;
        j.f(resultData, "resultData");
        CredentialProviderCreatePublicKeyCredentialController$resultReceiver$1$onReceiveResult$1 credentialProviderCreatePublicKeyCredentialController$resultReceiver$1$onReceiveResult$1 = new CredentialProviderCreatePublicKeyCredentialController$resultReceiver$1$onReceiveResult$1(a.f17910a);
        Executor executorD = y0.a.d(null);
        if (executorD == null) {
            j.u("executor");
            executor = null;
        } else {
            executor = executorD;
        }
        y0.a.b(null);
        j.u("callback");
        if (y0.a.e(null, resultData, credentialProviderCreatePublicKeyCredentialController$resultReceiver$1$onReceiveResult$1, executor, null, y0.a.c(null))) {
            return;
        }
        resultData.getInt("ACTIVITY_REQUEST_CODE");
        throw null;
    }
}
