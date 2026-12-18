package androidx.datastore.core;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class o {
    public static final m a(File file) {
        kotlin.jvm.internal.k.f(file, "file");
        String absolutePath = file.getCanonicalFile().getAbsolutePath();
        kotlin.jvm.internal.k.e(absolutePath, "file.canonicalFile.absolutePath");
        return n.a(absolutePath);
    }
}
