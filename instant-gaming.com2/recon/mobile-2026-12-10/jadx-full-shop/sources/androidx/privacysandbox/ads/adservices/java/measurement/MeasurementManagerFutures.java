package androidx.privacysandbox.ads.adservices.java.measurement;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import androidx.privacysandbox.ads.adservices.java.internal.CoroutineAdapterKt;
import androidx.privacysandbox.ads.adservices.measurement.MeasurementManager;
import androidx.privacysandbox.ads.adservices.measurement.k;
import androidx.privacysandbox.ads.adservices.measurement.l;
import androidx.privacysandbox.ads.adservices.measurement.m;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.i;
import kotlinx.coroutines.m0;
import kotlinx.coroutines.y0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class MeasurementManagerFutures {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f4043a = new a(null);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class Api33Ext5JavaImpl extends MeasurementManagerFutures {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final MeasurementManager f4044b;

        public Api33Ext5JavaImpl(MeasurementManager mMeasurementManager) {
            j.f(mMeasurementManager, "mMeasurementManager");
            this.f4044b = mMeasurementManager;
        }

        @Override // androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures
        public ListenableFuture b() {
            return CoroutineAdapterKt.c(i.b(m0.a(y0.a()), null, null, new MeasurementManagerFutures$Api33Ext5JavaImpl$getMeasurementApiStatusAsync$1(this, null), 3, null), null, 1, null);
        }

        @Override // androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures
        public ListenableFuture c(Uri trigger) {
            j.f(trigger, "trigger");
            return CoroutineAdapterKt.c(i.b(m0.a(y0.a()), null, null, new MeasurementManagerFutures$Api33Ext5JavaImpl$registerTriggerAsync$1(this, trigger, null), 3, null), null, 1, null);
        }

        public ListenableFuture e(androidx.privacysandbox.ads.adservices.measurement.a deletionRequest) {
            j.f(deletionRequest, "deletionRequest");
            return CoroutineAdapterKt.c(i.b(m0.a(y0.a()), null, null, new MeasurementManagerFutures$Api33Ext5JavaImpl$deleteRegistrationsAsync$1(this, deletionRequest, null), 3, null), null, 1, null);
        }

        public ListenableFuture f(Uri attributionSource, InputEvent inputEvent) {
            j.f(attributionSource, "attributionSource");
            return CoroutineAdapterKt.c(i.b(m0.a(y0.a()), null, null, new MeasurementManagerFutures$Api33Ext5JavaImpl$registerSourceAsync$1(this, attributionSource, inputEvent, null), 3, null), null, 1, null);
        }

        public ListenableFuture g(k request) {
            j.f(request, "request");
            return CoroutineAdapterKt.c(i.b(m0.a(y0.a()), null, null, new MeasurementManagerFutures$Api33Ext5JavaImpl$registerSourceAsync$2(this, request, null), 3, null), null, 1, null);
        }

        public ListenableFuture h(l request) {
            j.f(request, "request");
            return CoroutineAdapterKt.c(i.b(m0.a(y0.a()), null, null, new MeasurementManagerFutures$Api33Ext5JavaImpl$registerWebSourceAsync$1(this, request, null), 3, null), null, 1, null);
        }

        public ListenableFuture i(m request) {
            j.f(request, "request");
            return CoroutineAdapterKt.c(i.b(m0.a(y0.a()), null, null, new MeasurementManagerFutures$Api33Ext5JavaImpl$registerWebTriggerAsync$1(this, request, null), 3, null), null, 1, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        public final MeasurementManagerFutures a(Context context) {
            j.f(context, "context");
            MeasurementManager measurementManagerA = MeasurementManager.f4045a.a(context);
            if (measurementManagerA != null) {
                return new Api33Ext5JavaImpl(measurementManagerA);
            }
            return null;
        }

        private a() {
        }
    }

    public static final MeasurementManagerFutures a(Context context) {
        return f4043a.a(context);
    }

    public abstract ListenableFuture b();

    public abstract ListenableFuture c(Uri uri);
}
