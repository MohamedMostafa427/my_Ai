package j8;

import java.io.File;
import kotlin.io.FileWalkDirection;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract class h extends g {
    public static final d a(File file, FileWalkDirection direction) {
        kotlin.jvm.internal.j.f(file, "<this>");
        kotlin.jvm.internal.j.f(direction, "direction");
        return new d(file, direction);
    }

    public static final d b(File file) {
        kotlin.jvm.internal.j.f(file, "<this>");
        return a(file, FileWalkDirection.BOTTOM_UP);
    }
}
