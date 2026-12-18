package androidx.credentials.playservices.controllers.identityauth.createpassword;

import android.os.Bundle;
import android.os.ResultReceiver;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.j;
import w0.a;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class CredentialProviderCreatePasswordController$resultReceiver$1 extends ResultReceiver {
    @Override // android.os.ResultReceiver
    public void onReceiveResult(int i10, Bundle resultData) {
        Executor executor;
        j.f(resultData, "resultData");
        CredentialProviderCreatePasswordController$resultReceiver$1$onReceiveResult$1 credentialProviderCreatePasswordController$resultReceiver$1$onReceiveResult$1 = new CredentialProviderCreatePasswordController$resultReceiver$1$onReceiveResult$1(a.f17910a);
        Executor executorD = x0.a.d(null);
        if (executorD == null) {
            j.u("executor");
            executor = null;
        } else {
            executor = executorD;
        }
        x0.a.b(null);
        j.u("callback");
        if (x0.a.e(null, resultData, credentialProviderCreatePasswordController$resultReceiver$1$onReceiveResult$1, executor, null, x0.a.c(null))) {
            return;
        }
        resultData.getInt("ACTIVITY_REQUEST_CODE");
        throw null;
    }
}
