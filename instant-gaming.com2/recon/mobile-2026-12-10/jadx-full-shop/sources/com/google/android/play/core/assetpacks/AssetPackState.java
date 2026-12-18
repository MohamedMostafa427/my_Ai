package com.google.android.play.core.assetpacks;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AssetPackState {
    public static AssetPackState a(String str, int i10, int i11, long j10, long j11, double d10, int i12, String str2, String str3) {
        return new p0(str, i10, i11, j10, j11, (int) Math.rint(100.0d * d10), i12, str2, str3);
    }

    static AssetPackState c(Bundle bundle, String str, z1 z1Var, k3 k3Var) {
        return e(bundle, str, z1Var, k3Var, new d0() { // from class: com.google.android.play.core.assetpacks.c0
            @Override // com.google.android.play.core.assetpacks.d0
            public final int a(int i10, String str2) {
                return i10;
            }
        });
    }

    static AssetPackState e(Bundle bundle, String str, z1 z1Var, k3 k3Var, d0 d0Var) {
        int iA = d0Var.a(bundle.getInt(d6.b.a("status", str)), str);
        int i10 = bundle.getInt(d6.b.a("error_code", str));
        long j10 = bundle.getLong(d6.b.a("bytes_downloaded", str));
        long j11 = bundle.getLong(d6.b.a("total_bytes_to_download", str));
        double dA = z1Var.a(str);
        long j12 = bundle.getLong(d6.b.a("pack_version", str));
        long j13 = bundle.getLong(d6.b.a("pack_base_version", str));
        int i11 = 1;
        if (iA == 4) {
            if (j13 != 0 && j13 != j12) {
                i11 = 2;
            }
            iA = 4;
        }
        return a(str, iA, i10, j10, j11, dA, i11, bundle.getString(d6.b.a("pack_version_tag", str), String.valueOf(bundle.getInt("app_version_code"))), k3Var.a(str));
    }

    public abstract String b();

    public abstract long d();

    public abstract int f();

    public abstract String g();

    public abstract String h();

    public abstract int i();

    public abstract long j();

    public abstract int k();

    public abstract int l();
}
