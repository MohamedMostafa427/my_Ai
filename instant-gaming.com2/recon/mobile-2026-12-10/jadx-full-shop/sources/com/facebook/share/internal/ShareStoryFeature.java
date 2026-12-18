package com.facebook.share.internal;

import com.facebook.internal.f;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public enum ShareStoryFeature implements f {
    SHARE_STORY_ASSET(20170417);

    private final int minVersion;

    ShareStoryFeature(int i10) {
        this.minVersion = i10;
    }

    @Override // com.facebook.internal.f
    public int a() {
        return this.minVersion;
    }

    @Override // com.facebook.internal.f
    public String b() {
        return "com.facebook.platform.action.request.SHARE_STORY";
    }
}
