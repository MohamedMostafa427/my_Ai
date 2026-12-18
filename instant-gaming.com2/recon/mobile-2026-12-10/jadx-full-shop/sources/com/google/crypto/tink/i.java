package com.google.crypto.tink;

import b7.z;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.OutputPrefixType;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f11554a = Charset.forName("UTF-8");

    public static z.c a(com.google.crypto.tink.proto.a.c cVar) {
        return (z.c) z.c.W().t(cVar.V().W()).s(cVar.Y()).r(cVar.X()).q(cVar.W()).h();
    }

    public static z b(com.google.crypto.tink.proto.a aVar) {
        z.b bVarR = z.W().r(aVar.Y());
        Iterator it = aVar.X().iterator();
        while (it.hasNext()) {
            bVarR.q(a((com.google.crypto.tink.proto.a.c) it.next()));
        }
        return (z) bVarR.h();
    }

    public static void c(com.google.crypto.tink.proto.a.c cVar) throws GeneralSecurityException {
        if (!cVar.Z()) {
            throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(cVar.W())));
        }
        if (cVar.X() == OutputPrefixType.UNKNOWN_PREFIX) {
            throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(cVar.W())));
        }
        if (cVar.Y() == KeyStatusType.UNKNOWN_STATUS) {
            throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(cVar.W())));
        }
    }

    public static void d(com.google.crypto.tink.proto.a aVar) throws GeneralSecurityException {
        int iY = aVar.Y();
        int i10 = 0;
        boolean z10 = false;
        boolean z11 = true;
        for (com.google.crypto.tink.proto.a.c cVar : aVar.X()) {
            if (cVar.Y() == KeyStatusType.ENABLED) {
                c(cVar);
                if (cVar.W() == iY) {
                    if (z10) {
                        throw new GeneralSecurityException("keyset contains multiple primary keys");
                    }
                    z10 = true;
                }
                if (cVar.V().V() != KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC) {
                    z11 = false;
                }
                i10++;
            }
        }
        if (i10 == 0) {
            throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
        }
        if (!z10 && !z11) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
    }
}
