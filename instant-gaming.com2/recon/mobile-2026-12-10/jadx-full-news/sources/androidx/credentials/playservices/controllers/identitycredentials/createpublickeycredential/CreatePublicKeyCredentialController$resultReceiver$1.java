package androidx.credentials.playservices.controllers.identitycredentials.createpublickeycredential;

import android.os.Bundle;
import android.os.ResultReceiver;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.k;
import w0.a;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class CreatePublicKeyCredentialController$resultReceiver$1 extends ResultReceiver {
    @Override // android.os.ResultReceiver
    public void onReceiveResult(int i10, Bundle resultData) {
        Executor executor;
        k.f(resultData, "resultData");
        CreatePublicKeyCredentialController$resultReceiver$1$onReceiveResult$1 createPublicKeyCredentialController$resultReceiver$1$onReceiveResult$1 = new CreatePublicKeyCredentialController$resultReceiver$1$onReceiveResult$1(a.f17895a);
        Executor executorD = a1.a.d(null);
        if (executorD == null) {
            k.u("executor");
            executor = null;
        } else {
            executor = executorD;
        }
        a1.a.b(null);
        k.u("callback");
        if (a1.a.e(null, resultData, createPublicKeyCredentialController$resultReceiver$1$onReceiveResult$1, executor, null, a1.a.c(null))) {
            return;
        }
        resultData.getInt("ACTIVITY_REQUEST_CODE");
        throw null;
    }
}
