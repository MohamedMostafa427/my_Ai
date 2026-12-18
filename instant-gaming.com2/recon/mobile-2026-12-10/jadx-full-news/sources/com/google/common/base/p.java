package com.google.common.base;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class p {
    private static final p SYSTEM_TICKER = new a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends p {
        a() {
        }

        @Override // com.google.common.base.p
        public long read() {
            return i.f();
        }
    }

    protected p() {
    }

    public static p systemTicker() {
        return SYSTEM_TICKER;
    }

    public abstract long read();
}
