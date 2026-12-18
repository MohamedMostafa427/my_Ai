package com.google.firebase.crashlytics;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class CustomKeysAndValues {
    final Map<String, String> keysAndValues;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class Builder {
        private Map<String, String> keysAndValues = new HashMap();

        public CustomKeysAndValues build() {
            return new CustomKeysAndValues(this);
        }

        public Builder putBoolean(String str, boolean z10) {
            this.keysAndValues.put(str, Boolean.toString(z10));
            return this;
        }

        public Builder putDouble(String str, double d10) {
            this.keysAndValues.put(str, Double.toString(d10));
            return this;
        }

        public Builder putFloat(String str, float f10) {
            this.keysAndValues.put(str, Float.toString(f10));
            return this;
        }

        public Builder putInt(String str, int i10) {
            this.keysAndValues.put(str, Integer.toString(i10));
            return this;
        }

        public Builder putLong(String str, long j10) {
            this.keysAndValues.put(str, Long.toString(j10));
            return this;
        }

        public Builder putString(String str, String str2) {
            this.keysAndValues.put(str, str2);
            return this;
        }
    }

    CustomKeysAndValues(Builder builder) {
        this.keysAndValues = builder.keysAndValues;
    }
}
