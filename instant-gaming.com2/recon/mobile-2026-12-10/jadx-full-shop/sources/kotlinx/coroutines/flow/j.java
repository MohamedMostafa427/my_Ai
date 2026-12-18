package kotlinx.coroutines.flow;

import com.google.android.gms.common.api.Api;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;
import x8.b0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f15249a = b0.b("kotlinx.coroutines.flow.defaultConcurrency", 16, 1, Api.BaseClientBuilder.API_PRIORITY_OTHER);

    public static final b a(Iterable iterable) {
        return new ChannelLimitedFlowMerge(iterable, null, 0, null, 14, null);
    }

    public static final b b(b... bVarArr) {
        return d.r(kotlin.collections.e.y(bVarArr));
    }
}
