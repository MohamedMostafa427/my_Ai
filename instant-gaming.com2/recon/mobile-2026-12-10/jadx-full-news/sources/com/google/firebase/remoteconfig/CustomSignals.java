package com.google.firebase.remoteconfig;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class CustomSignals {
    final Map<String, String> customSignals;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class Builder {
        private Map<String, String> customSignals = new HashMap();

        public CustomSignals build() {
            return new CustomSignals(this);
        }

        public Builder put(String str, String str2) {
            this.customSignals.put(str, str2);
            return this;
        }

        public Builder put(String str, long j10) {
            this.customSignals.put(str, Long.toString(j10));
            return this;
        }

        public Builder put(String str, double d10) {
            this.customSignals.put(str, Double.toString(d10));
            return this;
        }
    }

    CustomSignals(Builder builder) {
        this.customSignals = builder.customSignals;
    }
}
