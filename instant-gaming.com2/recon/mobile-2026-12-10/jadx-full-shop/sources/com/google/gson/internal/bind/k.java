package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.ToNumberPolicy;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonToken;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class k extends com.google.gson.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.gson.l f12326b = f(ToNumberPolicy.LAZILY_PARSED_NUMBER);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.gson.j f12327a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements com.google.gson.l {
        a() {
        }

        @Override // com.google.gson.l
        public com.google.gson.k d(Gson gson, TypeToken typeToken) {
            if (typeToken.getRawType() == Number.class) {
                return k.this;
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12329a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f12329a = iArr;
            try {
                iArr[JsonToken.NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12329a[JsonToken.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12329a[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private k(com.google.gson.j jVar) {
        this.f12327a = jVar;
    }

    public static com.google.gson.l e(com.google.gson.j jVar) {
        return jVar == ToNumberPolicy.LAZILY_PARSED_NUMBER ? f12326b : f(jVar);
    }

    private static com.google.gson.l f(com.google.gson.j jVar) {
        return new k(jVar).new a();
    }

    @Override // com.google.gson.k
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Number b(j7.a aVar) throws IOException {
        JsonToken jsonTokenW0 = aVar.w0();
        int i10 = b.f12329a[jsonTokenW0.ordinal()];
        if (i10 == 1) {
            aVar.j0();
            return null;
        }
        if (i10 == 2 || i10 == 3) {
            return this.f12327a.a(aVar);
        }
        throw new JsonSyntaxException("Expecting number, got: " + jsonTokenW0 + "; at path " + aVar.n0());
    }

    @Override // com.google.gson.k
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void d(j7.b bVar, Number number) throws IOException {
        bVar.y0(number);
    }
}
