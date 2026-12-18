package j8;

import java.io.File;
import kotlin.io.FileWalkDirection;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract class h extends g {
    public static final d a(File file, FileWalkDirection direction) {
        k.f(file, "<this>");
        k.f(direction, "direction");
        return new d(file, direction);
    }

    public static final d b(File file) {
        k.f(file, "<this>");
        return a(file, FileWalkDirection.BOTTOM_UP);
    }
}
