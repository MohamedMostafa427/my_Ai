package com.google.common.base;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p {
    private static final p SYSTEM_TICKER = new a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
