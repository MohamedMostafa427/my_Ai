package com.google.gson;

import com.google.gson.stream.JsonToken;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private final class b extends k {
        private b() {
        }

        @Override // com.google.gson.k
        public Object b(j7.a aVar) throws IOException {
            if (aVar.w0() != JsonToken.NULL) {
                return k.this.b(aVar);
            }
            aVar.j0();
            return null;
        }

        @Override // com.google.gson.k
        public void d(j7.b bVar, Object obj) throws IOException {
            if (obj == null) {
                bVar.J();
            } else {
                k.this.d(bVar, obj);
            }
        }

        public String toString() {
            return "NullSafeTypeAdapter[" + k.this + "]";
        }
    }

    public final k a() {
        return !(this instanceof b) ? new b() : this;
    }

    public abstract Object b(j7.a aVar);

    public final f c(Object obj) {
        try {
            com.google.gson.internal.bind.i iVar = new com.google.gson.internal.bind.i();
            d(iVar, obj);
            return iVar.I0();
        } catch (IOException e10) {
            throw new JsonIOException(e10);
        }
    }

    public abstract void d(j7.b bVar, Object obj);
}
