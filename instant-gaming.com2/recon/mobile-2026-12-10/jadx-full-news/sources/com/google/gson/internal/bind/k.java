package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.ToNumberPolicy;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonToken;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class k extends com.google.gson.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.gson.l f12312b = f(ToNumberPolicy.LAZILY_PARSED_NUMBER);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.gson.j f12313a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12315a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f12315a = iArr;
            try {
                iArr[JsonToken.NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12315a[JsonToken.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12315a[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private k(com.google.gson.j jVar) {
        this.f12313a = jVar;
    }

    public static com.google.gson.l e(com.google.gson.j jVar) {
        return jVar == ToNumberPolicy.LAZILY_PARSED_NUMBER ? f12312b : f(jVar);
    }

    private static com.google.gson.l f(com.google.gson.j jVar) {
        return new k(jVar).new a();
    }

    @Override // com.google.gson.k
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Number b(j7.a aVar) throws IOException {
        JsonToken jsonTokenW0 = aVar.w0();
        int i10 = b.f12315a[jsonTokenW0.ordinal()];
        if (i10 == 1) {
            aVar.j0();
            return null;
        }
        if (i10 == 2 || i10 == 3) {
            return this.f12313a.a(aVar);
        }
        throw new JsonSyntaxException("Expecting number, got: " + jsonTokenW0 + "; at path " + aVar.n0());
    }

    @Override // com.google.gson.k
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void d(j7.b bVar, Number number) throws IOException {
        bVar.y0(number);
    }
}
