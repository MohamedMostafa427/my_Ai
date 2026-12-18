package com.google.gson.internal.bind;

import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class g extends com.google.gson.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f12292a = new g();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12293a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f12293a = iArr;
            try {
                iArr[JsonToken.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12293a[JsonToken.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12293a[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12293a[JsonToken.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12293a[JsonToken.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12293a[JsonToken.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private g() {
    }

    private com.google.gson.f f(j7.a aVar, JsonToken jsonToken) throws IOException {
        int i10 = a.f12293a[jsonToken.ordinal()];
        if (i10 == 3) {
            return new com.google.gson.i(aVar.s0());
        }
        if (i10 == 4) {
            return new com.google.gson.i(new LazilyParsedNumber(aVar.s0()));
        }
        if (i10 == 5) {
            return new com.google.gson.i(Boolean.valueOf(aVar.V()));
        }
        if (i10 == 6) {
            aVar.j0();
            return com.google.gson.g.f12233a;
        }
        throw new IllegalStateException("Unexpected token: " + jsonToken);
    }

    private com.google.gson.f g(j7.a aVar, JsonToken jsonToken) throws IOException {
        int i10 = a.f12293a[jsonToken.ordinal()];
        if (i10 == 1) {
            aVar.b();
            return new com.google.gson.e();
        }
        if (i10 != 2) {
            return null;
        }
        aVar.d();
        return new com.google.gson.h();
    }

    @Override // com.google.gson.k
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public com.google.gson.f b(j7.a aVar) throws IOException {
        if (aVar instanceof h) {
            return ((h) aVar).S0();
        }
        JsonToken jsonTokenW0 = aVar.w0();
        com.google.gson.f fVarG = g(aVar, jsonTokenW0);
        if (fVarG == null) {
            return f(aVar, jsonTokenW0);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (aVar.E()) {
                String strF0 = fVarG instanceof com.google.gson.h ? aVar.f0() : null;
                JsonToken jsonTokenW1 = aVar.w0();
                com.google.gson.f fVarG2 = g(aVar, jsonTokenW1);
                boolean z10 = fVarG2 != null;
                if (fVarG2 == null) {
                    fVarG2 = f(aVar, jsonTokenW1);
                }
                if (fVarG instanceof com.google.gson.e) {
                    ((com.google.gson.e) fVarG).l(fVarG2);
                } else {
                    ((com.google.gson.h) fVarG).l(strF0, fVarG2);
                }
                if (z10) {
                    arrayDeque.addLast(fVarG);
                    fVarG = fVarG2;
                }
            } else {
                if (fVarG instanceof com.google.gson.e) {
                    aVar.n();
                } else {
                    aVar.o();
                }
                if (arrayDeque.isEmpty()) {
                    return fVarG;
                }
                fVarG = (com.google.gson.f) arrayDeque.removeLast();
            }
        }
    }

    @Override // com.google.gson.k
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void d(j7.b bVar, com.google.gson.f fVar) throws IOException {
        if (fVar == null || fVar.h()) {
            bVar.J();
            return;
        }
        if (fVar.j()) {
            com.google.gson.i iVarF = fVar.f();
            if (iVarF.x()) {
                bVar.y0(iVarF.t());
                return;
            } else if (iVarF.v()) {
                bVar.G0(iVarF.p());
                return;
            } else {
                bVar.z0(iVarF.u());
                return;
            }
        }
        if (fVar.g()) {
            bVar.e();
            Iterator it = fVar.c().iterator();
            while (it.hasNext()) {
                d(bVar, (com.google.gson.f) it.next());
            }
            bVar.n();
            return;
        }
        if (!fVar.i()) {
            throw new IllegalArgumentException("Couldn't write " + fVar.getClass());
        }
        bVar.f();
        for (Map.Entry entry : fVar.e().m()) {
            bVar.E((String) entry.getKey());
            d(bVar, (com.google.gson.f) entry.getValue());
        }
        bVar.o();
    }
}
