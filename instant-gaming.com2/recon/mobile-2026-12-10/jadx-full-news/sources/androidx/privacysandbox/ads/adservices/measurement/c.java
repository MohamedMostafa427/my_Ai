package androidx.privacysandbox.ads.adservices.measurement;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends MeasurementManagerImplCommon {
    /* JADX WARN: Illegal instructions before constructor call */
    public c(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        android.adservices.measurement.MeasurementManager measurementManager = android.adservices.measurement.MeasurementManager.get(context);
        kotlin.jvm.internal.k.e(measurementManager, "get(context)");
        super(measurementManager);
    }
}
