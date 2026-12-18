package com.facebook.appevents.cloudbridge;

import com.facebook.internal.y0;
import java.util.List;
import java.util.Map;
import kotlin.collections.k;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import m8.p;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class AppEventsConversionsAPITransformerWebRequests$transformGraphRequestAndSendToCAPIGEndPoint$1$1 extends Lambda implements p {
    final /* synthetic */ List<Map<String, Object>> $processedEvents;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppEventsConversionsAPITransformerWebRequests$transformGraphRequestAndSendToCAPIGEndPoint$1$1(List list) {
        super(2);
        this.$processedEvents = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(Integer num, List processedEvents) {
        j.f(processedEvents, "$processedEvents");
        if (k.F(AppEventsConversionsAPITransformerWebRequests.f7403b, num)) {
            return;
        }
        AppEventsConversionsAPITransformerWebRequests.f7402a.g(num, processedEvents, 5);
    }

    public final void b(String str, final Integer num) {
        final List<Map<String, Object>> list = this.$processedEvents;
        y0.E0(new Runnable() { // from class: com.facebook.appevents.cloudbridge.d
            @Override // java.lang.Runnable
            public final void run() {
                AppEventsConversionsAPITransformerWebRequests$transformGraphRequestAndSendToCAPIGEndPoint$1$1.c(num, list);
            }
        });
    }

    @Override // m8.p
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        b((String) obj, (Integer) obj2);
        return m.f18844a;
    }
}
