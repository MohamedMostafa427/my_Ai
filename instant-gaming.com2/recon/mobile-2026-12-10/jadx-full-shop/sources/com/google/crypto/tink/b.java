package com.google.crypto.tink;

import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.h0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
class b implements p6.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w6.d f11509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f11510b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final w6.d.a f11511a;

        a(w6.d.a aVar) {
            this.f11511a = aVar;
        }

        private h0 b(h0 h0Var) {
            this.f11511a.e(h0Var);
            return this.f11511a.a(h0Var);
        }

        h0 a(ByteString byteString) {
            return b(this.f11511a.d(byteString));
        }
    }

    public b(w6.d dVar, Class cls) {
        if (!dVar.i().contains(cls) && !Void.class.equals(cls)) {
            throw new IllegalArgumentException(String.format("Given internalKeyMananger %s does not support primitive class %s", dVar.toString(), cls.getName()));
        }
        this.f11509a = dVar;
        this.f11510b = cls;
    }

    private a e() {
        return new a(this.f11509a.f());
    }

    private Object f(h0 h0Var) throws GeneralSecurityException {
        if (Void.class.equals(this.f11510b)) {
            throw new GeneralSecurityException("Cannot create a primitive for Void");
        }
        this.f11509a.j(h0Var);
        return this.f11509a.e(h0Var, this.f11510b);
    }

    @Override // p6.g
    public final h0 a(ByteString byteString) throws GeneralSecurityException {
        try {
            return e().a(byteString);
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Failures parsing proto of type " + this.f11509a.f().b().getName(), e10);
        }
    }

    @Override // p6.g
    public final KeyData b(ByteString byteString) throws GeneralSecurityException {
        try {
            return (KeyData) KeyData.Y().r(c()).s(e().a(byteString).e()).q(this.f11509a.g()).h();
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Unexpected proto", e10);
        }
    }

    @Override // p6.g
    public final String c() {
        return this.f11509a.d();
    }

    @Override // p6.g
    public final Object d(ByteString byteString) throws GeneralSecurityException {
        try {
            return f(this.f11509a.h(byteString));
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Failures parsing proto of type " + this.f11509a.c().getName(), e10);
        }
    }
}
