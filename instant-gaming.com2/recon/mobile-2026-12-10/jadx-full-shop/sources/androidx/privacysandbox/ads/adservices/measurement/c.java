package androidx.privacysandbox.ads.adservices.measurement;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends MeasurementManagerImplCommon {
    /* JADX WARN: Illegal instructions before constructor call */
    public c(Context context) {
        kotlin.jvm.internal.j.f(context, "context");
        android.adservices.measurement.MeasurementManager measurementManager = android.adservices.measurement.MeasurementManager.get(context);
        kotlin.jvm.internal.j.e(measurementManager, "get(context)");
        super(measurementManager);
    }
}
