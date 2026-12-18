package com.google.firebase.sessions;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.t;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class SessionDataSerializer implements t {
    private final SessionGenerator sessionGenerator;

    public SessionDataSerializer(SessionGenerator sessionGenerator) {
        kotlin.jvm.internal.j.f(sessionGenerator, "sessionGenerator");
        this.sessionGenerator = sessionGenerator;
    }

    @Override // androidx.datastore.core.t
    public Object readFrom(InputStream inputStream, e8.c cVar) throws CorruptionException {
        try {
            i9.a.C0183a c0183a = i9.a.f13812d;
            String strW = kotlin.text.f.w(j8.a.c(inputStream));
            c0183a.d();
            return (SessionData) c0183a.a(SessionData.Companion.serializer(), strW);
        } catch (Exception e10) {
            throw new CorruptionException("Cannot parse session data", e10);
        }
    }

    @Override // androidx.datastore.core.t
    public SessionData getDefaultValue() {
        return new SessionData(this.sessionGenerator.generateNewSession(null), (Time) null, (Map) null, 6, (kotlin.jvm.internal.f) null);
    }

    @Override // androidx.datastore.core.t
    public Object writeTo(SessionData sessionData, OutputStream outputStream, e8.c cVar) throws IOException {
        outputStream.write(kotlin.text.f.x(i9.a.f13812d.b(SessionData.Companion.serializer(), sessionData)));
        return m.f18844a;
    }
}
