package com.google.android.datatransport.cct.internal;

import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.json.JsonDataEncoderBuilder;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    public static m a(List list) {
        return new d(list);
    }

    public static DataEncoder b() {
        return new JsonDataEncoderBuilder().configureWith(b.f8983a).ignoreNullValues(true).build();
    }

    public abstract List c();
}
