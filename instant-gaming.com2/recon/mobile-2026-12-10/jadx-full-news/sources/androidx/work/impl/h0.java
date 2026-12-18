package androidx.work.impl;

import android.content.Context;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h0 f5709a = new h0();

    private h0() {
    }

    public static final void c(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        h0 h0Var = f5709a;
        if (h0Var.b(context).exists()) {
            androidx.work.t.e().a(i0.f5714a, "Migrating WorkDatabase to the no-backup directory");
            for (Map.Entry entry : h0Var.d(context).entrySet()) {
                File file = (File) entry.getKey();
                File file2 = (File) entry.getValue();
                if (file.exists()) {
                    if (file2.exists()) {
                        androidx.work.t.e().k(i0.f5714a, "Over-writing contents of " + file2);
                    }
                    androidx.work.t.e().a(i0.f5714a, file.renameTo(file2) ? "Migrated " + file + "to " + file2 : "Renaming " + file + " to " + file2 + " failed");
                }
            }
        }
    }

    public final File a(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        File noBackupFilesDir = context.getNoBackupFilesDir();
        kotlin.jvm.internal.k.e(noBackupFilesDir, "getNoBackupFilesDir(...)");
        return noBackupFilesDir;
    }

    public final File b(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        kotlin.jvm.internal.k.e(databasePath, "getDatabasePath(...)");
        return databasePath;
    }

    public final Map d(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        File fileB = b(context);
        File fileA = a(context);
        String[] strArr = i0.f5715b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(r8.g.b(kotlin.collections.w.e(strArr.length), 16));
        for (String str : strArr) {
            Pair pairA = z7.g.a(new File(fileB.getPath() + str), new File(fileA.getPath() + str));
            linkedHashMap.put(pairA.c(), pairA.d());
        }
        return kotlin.collections.w.m(linkedHashMap, z7.g.a(fileB, fileA));
    }
}
