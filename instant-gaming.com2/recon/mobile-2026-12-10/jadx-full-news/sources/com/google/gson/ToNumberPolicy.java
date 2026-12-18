package com.google.gson;

import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.internal.s;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.math.BigDecimal;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public enum ToNumberPolicy implements j {
    DOUBLE { // from class: com.google.gson.ToNumberPolicy.1
        @Override // com.google.gson.j
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Double a(j7.a aVar) {
            return Double.valueOf(aVar.Z());
        }
    },
    LAZILY_PARSED_NUMBER { // from class: com.google.gson.ToNumberPolicy.2
        @Override // com.google.gson.j
        public Number a(j7.a aVar) {
            return new LazilyParsedNumber(aVar.s0());
        }
    },
    LONG_OR_DOUBLE { // from class: com.google.gson.ToNumberPolicy.3
        private Number c(String str, j7.a aVar) throws MalformedJsonException {
            try {
                Double dValueOf = Double.valueOf(str);
                if (dValueOf.isInfinite() || dValueOf.isNaN()) {
                    if (!aVar.F()) {
                        throw new MalformedJsonException("JSON forbids NaN and infinities: " + dValueOf + "; at path " + aVar.y());
                    }
                }
                return dValueOf;
            } catch (NumberFormatException e10) {
                throw new JsonParseException("Cannot parse " + str + "; at path " + aVar.y(), e10);
            }
        }

        @Override // com.google.gson.j
        public Number a(j7.a aVar) throws IOException {
            String strS0 = aVar.s0();
            if (strS0.indexOf(46) >= 0) {
                return c(strS0, aVar);
            }
            try {
                return Long.valueOf(Long.parseLong(strS0));
            } catch (NumberFormatException unused) {
                return c(strS0, aVar);
            }
        }
    },
    BIG_DECIMAL { // from class: com.google.gson.ToNumberPolicy.4
        @Override // com.google.gson.j
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public BigDecimal a(j7.a aVar) throws IOException {
            String strS0 = aVar.s0();
            try {
                return s.b(strS0);
            } catch (NumberFormatException e10) {
                throw new JsonParseException("Cannot parse " + strS0 + "; at path " + aVar.y(), e10);
            }
        }
    }
}
