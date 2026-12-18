package com.google.firebase.perf.network;

import androidx.annotation.Keep;
import com.google.firebase.perf.metrics.NetworkRequestMetricBuilder;
import com.google.firebase.perf.transport.TransportManager;
import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import okhttp3.a0;
import okhttp3.e;
import okhttp3.f;
import okhttp3.s;
import okhttp3.u;
import okhttp3.x;
import okhttp3.z;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class FirebasePerfOkHttpClient {
    private FirebasePerfOkHttpClient() {
    }

    @Keep
    public static void enqueue(e eVar, f fVar) {
        Timer timer = new Timer();
        eVar.b(new InstrumentOkHttpEnqueueCallback(fVar, TransportManager.getInstance(), timer, timer.getMicros()));
    }

    @Keep
    public static z execute(e eVar) throws IOException {
        NetworkRequestMetricBuilder networkRequestMetricBuilderBuilder = NetworkRequestMetricBuilder.builder(TransportManager.getInstance());
        Timer timer = new Timer();
        long micros = timer.getMicros();
        try {
            z zVarC = eVar.c();
            sendNetworkMetric(zVarC, networkRequestMetricBuilderBuilder, micros, timer.getDurationMicros());
            return zVarC;
        } catch (IOException e10) {
            x xVarA = eVar.a();
            if (xVarA != null) {
                s sVarI = xVarA.i();
                if (sVarI != null) {
                    networkRequestMetricBuilderBuilder.setUrl(sVarI.t().toString());
                }
                if (xVarA.g() != null) {
                    networkRequestMetricBuilderBuilder.setHttpMethod(xVarA.g());
                }
            }
            networkRequestMetricBuilderBuilder.setRequestStartTimeMicros(micros);
            networkRequestMetricBuilderBuilder.setTimeToResponseCompletedMicros(timer.getDurationMicros());
            NetworkRequestMetricBuilderUtil.logError(networkRequestMetricBuilderBuilder);
            throw e10;
        }
    }

    static void sendNetworkMetric(z zVar, NetworkRequestMetricBuilder networkRequestMetricBuilder, long j10, long j11) {
        x xVarZ = zVar.Z();
        if (xVarZ == null) {
            return;
        }
        networkRequestMetricBuilder.setUrl(xVarZ.i().t().toString());
        networkRequestMetricBuilder.setHttpMethod(xVarZ.g());
        if (xVarZ.a() != null) {
            long jA = xVarZ.a().a();
            if (jA != -1) {
                networkRequestMetricBuilder.setRequestPayloadBytes(jA);
            }
        }
        a0 a0VarA = zVar.a();
        if (a0VarA != null) {
            long jD = a0VarA.d();
            if (jD != -1) {
                networkRequestMetricBuilder.setResponsePayloadBytes(jD);
            }
            u uVarE = a0VarA.e();
            if (uVarE != null) {
                networkRequestMetricBuilder.setResponseContentType(uVarE.toString());
            }
        }
        networkRequestMetricBuilder.setHttpResponseCode(zVar.f());
        networkRequestMetricBuilder.setRequestStartTimeMicros(j10);
        networkRequestMetricBuilder.setTimeToResponseCompletedMicros(j11);
        networkRequestMetricBuilder.build();
    }
}
