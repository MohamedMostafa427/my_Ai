package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class k3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c6.f0 f10959c = new c6.f0("PackMetadataManager");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k0 f10960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m3 f10961b;

    k3(k0 k0Var, m3 m3Var) {
        this.f10960a = k0Var;
        this.f10961b = m3Var;
    }

    final String a(String str) {
        if (!this.f10960a.f(str)) {
            return "";
        }
        m3 m3Var = this.f10961b;
        k0 k0Var = this.f10960a;
        int iA = m3Var.a();
        File fileW = k0Var.w(str, iA, k0Var.q(str));
        try {
            if (!fileW.exists()) {
                return String.valueOf(iA);
            }
            FileInputStream fileInputStream = new FileInputStream(fileW);
            try {
                Properties properties = new Properties();
                properties.load(fileInputStream);
                fileInputStream.close();
                String property = properties.getProperty("moduleVersionTag");
                return property == null ? String.valueOf(iA) : property;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
            f10959c.b("Failed to read pack version tag for pack %s", str);
            return "";
        }
    }

    final void b(String str, int i10, long j10, String str2) throws IOException {
        if (str2 == null || str2.isEmpty()) {
            str2 = String.valueOf(i10);
        }
        Properties properties = new Properties();
        properties.put("moduleVersionTag", str2);
        File fileW = this.f10960a.w(str, i10, j10);
        fileW.getParentFile().mkdirs();
        fileW.createNewFile();
        FileOutputStream fileOutputStream = new FileOutputStream(fileW);
        try {
            properties.store(fileOutputStream, (String) null);
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
