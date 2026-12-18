package androidx.credentials.playservices.controllers.identitycredentials.createpasswordcredential;

import android.os.Bundle;
import android.os.ResultReceiver;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.j;
import w0.a;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class CreatePasswordCredentialController$resultReceiver$1 extends ResultReceiver {
    @Override // android.os.ResultReceiver
    public void onReceiveResult(int i10, Bundle resultData) {
        Executor executor;
        j.f(resultData, "resultData");
        CreatePasswordCredentialController$resultReceiver$1$onReceiveResult$1 createPasswordCredentialController$resultReceiver$1$onReceiveResult$1 = new CreatePasswordCredentialController$resultReceiver$1$onReceiveResult$1(a.f17910a);
        Executor executorD = z0.a.d(null);
        if (executorD == null) {
            j.u("executor");
            executor = null;
        } else {
            executor = executorD;
        }
        z0.a.b(null);
        j.u("callback");
        if (z0.a.e(null, resultData, createPasswordCredentialController$resultReceiver$1$onReceiveResult$1, executor, null, z0.a.c(null))) {
            return;
        }
        resultData.getInt("ACTIVITY_REQUEST_CODE");
        throw null;
    }
}
