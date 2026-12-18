package com.facebook.login;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public enum LoginBehavior {
    NATIVE_WITH_FALLBACK(true, true, true, false, true, true, true),
    NATIVE_ONLY(true, true, false, false, false, true, true),
    KATANA_ONLY(false, true, false, false, false, false, false),
    WEB_ONLY(false, false, true, false, true, false, false),
    DIALOG_ONLY(false, true, true, false, true, true, true),
    DEVICE_AUTH(false, false, false, true, false, false, false);

    private final boolean allowsCustomTabAuth;
    private final boolean allowsDeviceAuth;
    private final boolean allowsFacebookLiteAuth;
    private final boolean allowsGetTokenAuth;
    private final boolean allowsInstagramAppAuth;
    private final boolean allowsKatanaAuth;
    private final boolean allowsWebViewAuth;

    LoginBehavior(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        this.allowsGetTokenAuth = z10;
        this.allowsKatanaAuth = z11;
        this.allowsWebViewAuth = z12;
        this.allowsDeviceAuth = z13;
        this.allowsCustomTabAuth = z14;
        this.allowsFacebookLiteAuth = z15;
        this.allowsInstagramAppAuth = z16;
    }

    public final boolean b() {
        return this.allowsCustomTabAuth;
    }

    public final boolean c() {
        return this.allowsDeviceAuth;
    }

    public final boolean d() {
        return this.allowsGetTokenAuth;
    }

    public final boolean g() {
        return this.allowsInstagramAppAuth;
    }

    public final boolean h() {
        return this.allowsKatanaAuth;
    }

    public final boolean i() {
        return this.allowsWebViewAuth;
    }
}
