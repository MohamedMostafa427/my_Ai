package androidx.credentials.playservices.controllers.identitycredentials.createpasswordcredential;

import android.os.Bundle;
import android.os.ResultReceiver;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.k;
import w0.a;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class CreatePasswordCredentialController$resultReceiver$1 extends ResultReceiver {
    @Override // android.os.ResultReceiver
    public void onReceiveResult(int i10, Bundle resultData) {
        Executor executor;
        k.f(resultData, "resultData");
        CreatePasswordCredentialController$resultReceiver$1$onReceiveResult$1 createPasswordCredentialController$resultReceiver$1$onReceiveResult$1 = new CreatePasswordCredentialController$resultReceiver$1$onReceiveResult$1(a.f17895a);
        Executor executorD = z0.a.d(null);
        if (executorD == null) {
            k.u("executor");
            executor = null;
        } else {
            executor = executorD;
        }
        z0.a.b(null);
        k.u("callback");
        if (z0.a.e(null, resultData, createPasswordCredentialController$resultReceiver$1$onReceiveResult$1, executor, null, z0.a.c(null))) {
            return;
        }
        resultData.getInt("ACTIVITY_REQUEST_CODE");
        throw null;
    }
}
