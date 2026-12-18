package com.google.gson;

import com.google.gson.stream.JsonToken;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
