package com.google.firebase.sessions.settings;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.t;
import e8.c;
import i9.a;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.text.f;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class SessionConfigsSerializer implements t {
    public static final SessionConfigsSerializer INSTANCE = new SessionConfigsSerializer();
    private static final SessionConfigs defaultValue = new SessionConfigs(null, null, null, null, null);

    private SessionConfigsSerializer() {
    }

    @Override // androidx.datastore.core.t
    public Object readFrom(InputStream inputStream, c cVar) throws CorruptionException {
        try {
            a.C0183a c0183a = a.f13812d;
            String strW = f.w(j8.a.c(inputStream));
            c0183a.d();
            return (SessionConfigs) c0183a.a(SessionConfigs.Companion.serializer(), strW);
        } catch (Exception e10) {
            throw new CorruptionException("Cannot parse session configs", e10);
        }
    }

    @Override // androidx.datastore.core.t
    public SessionConfigs getDefaultValue() {
        return defaultValue;
    }

    @Override // androidx.datastore.core.t
    public Object writeTo(SessionConfigs sessionConfigs, OutputStream outputStream, c cVar) throws IOException {
        outputStream.write(f.x(a.f13812d.b(SessionConfigs.Companion.serializer(), sessionConfigs)));
        return m.f18844a;
    }
}
