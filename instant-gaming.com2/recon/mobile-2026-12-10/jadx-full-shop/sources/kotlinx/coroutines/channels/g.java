package kotlinx.coroutines.channels;

import com.google.android.gms.common.api.Api;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g {
    public static final d a(int i10, BufferOverflow bufferOverflow, m8.l lVar) {
        if (i10 == -2) {
            return bufferOverflow == BufferOverflow.SUSPEND ? new BufferedChannel(d.f15135g.a(), lVar) : new l(1, bufferOverflow, lVar);
        }
        if (i10 == -1) {
            if (bufferOverflow == BufferOverflow.SUSPEND) {
                return new l(1, BufferOverflow.DROP_OLDEST, lVar);
            }
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i10 == 0) {
            return bufferOverflow == BufferOverflow.SUSPEND ? new BufferedChannel(0, lVar) : new l(1, bufferOverflow, lVar);
        }
        if (i10 != Integer.MAX_VALUE) {
            return bufferOverflow == BufferOverflow.SUSPEND ? new BufferedChannel(i10, lVar) : new l(i10, bufferOverflow, lVar);
        }
        return new BufferedChannel(Api.BaseClientBuilder.API_PRIORITY_OTHER, lVar);
    }

    public static /* synthetic */ d b(int i10, BufferOverflow bufferOverflow, m8.l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        if ((i11 & 4) != 0) {
            lVar = null;
        }
        return a(i10, bufferOverflow, lVar);
    }
}
