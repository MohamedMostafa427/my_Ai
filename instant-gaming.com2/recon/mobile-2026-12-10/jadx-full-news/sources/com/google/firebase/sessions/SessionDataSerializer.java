package com.google.firebase.sessions;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.t;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class SessionDataSerializer implements t {
    private final SessionGenerator sessionGenerator;

    public SessionDataSerializer(SessionGenerator sessionGenerator) {
        kotlin.jvm.internal.k.f(sessionGenerator, "sessionGenerator");
        this.sessionGenerator = sessionGenerator;
    }

    @Override // androidx.datastore.core.t
    public Object readFrom(InputStream inputStream, e8.c cVar) throws CorruptionException {
        try {
            i9.a.C0182a c0182a = i9.a.f13795d;
            String strW = kotlin.text.f.w(j8.a.c(inputStream));
            c0182a.d();
            return (SessionData) c0182a.a(SessionData.Companion.serializer(), strW);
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
        outputStream.write(kotlin.text.f.x(i9.a.f13795d.b(SessionData.Companion.serializer(), sessionData)));
        return m.f18828a;
    }
}
