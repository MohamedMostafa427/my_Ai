package androidx.core.os;

import android.os.OutcomeReceiver;
import e8.c;
import l0.l;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final OutcomeReceiver a(c cVar) {
        return l.a(new ContinuationOutcomeReceiver(cVar));
    }
}
