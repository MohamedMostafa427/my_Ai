package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class k3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c6.f0 f10973c = new c6.f0("PackMetadataManager");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k0 f10974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m3 f10975b;

    k3(k0 k0Var, m3 m3Var) {
        this.f10974a = k0Var;
        this.f10975b = m3Var;
    }

    final String a(String str) {
        if (!this.f10974a.f(str)) {
            return "";
        }
        m3 m3Var = this.f10975b;
        k0 k0Var = this.f10974a;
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
            f10973c.b("Failed to read pack version tag for pack %s", str);
            return "";
        }
    }

    final void b(String str, int i10, long j10, String str2) throws IOException {
        if (str2 == null || str2.isEmpty()) {
            str2 = String.valueOf(i10);
        }
        Properties properties = new Properties();
        properties.put("moduleVersionTag", str2);
        File fileW = this.f10974a.w(str, i10, j10);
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
