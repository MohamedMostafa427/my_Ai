package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.FileInputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f11233a = Pattern.compile("[0-9]+-(NAM|LFH)\\.dat");

    static List a(File file, File file2) throws IOException {
        File[] fileArr;
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = file2.listFiles(new FilenameFilter() { // from class: com.google.android.play.core.assetpacks.y3
            @Override // java.io.FilenameFilter
            public final boolean accept(File file3, String str) {
                return z3.f11233a.matcher(str).matches();
            }
        });
        if (fileArrListFiles != null) {
            File[] fileArr2 = new File[fileArrListFiles.length];
            int i10 = 0;
            while (true) {
                int length = fileArrListFiles.length;
                if (i10 >= length) {
                    fileArr = fileArr2;
                    break;
                }
                File file3 = fileArrListFiles[i10];
                int i11 = Integer.parseInt(file3.getName().split("-")[0]);
                if (i11 > length || fileArr2[i11] != null) {
                    throw new cz("Metadata folder ordering corrupt.");
                }
                fileArr2[i11] = file3;
                i10++;
            }
        } else {
            fileArr = new File[0];
        }
        for (File file4 : fileArr) {
            arrayList.add(file4);
            if (file4.getName().contains("LFH")) {
                FileInputStream fileInputStream = new FileInputStream(file4);
                try {
                    d4 d4VarB = new d1(fileInputStream).b();
                    if (d4VarB.c() == null) {
                        throw new cz("Metadata files corrupt. Could not read local file header.");
                    }
                    File file5 = new File(file, d4VarB.c());
                    if (!file5.exists()) {
                        throw new cz(String.format("Missing asset file %s during slice reconstruction.", file5.getCanonicalPath()));
                    }
                    arrayList.add(file5);
                    fileInputStream.close();
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        }
        return arrayList;
    }
}
