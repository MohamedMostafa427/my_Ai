package x9;

import kotlin.jvm.internal.j;
import okio.SegmentedByteString;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static final int a(int[] iArr, int i10, int i11, int i12) {
        j.f(iArr, "<this>");
        int i13 = i12 - 1;
        while (i11 <= i13) {
            int i14 = (i11 + i13) >>> 1;
            int i15 = iArr[i14];
            if (i15 < i10) {
                i11 = i14 + 1;
            } else {
                if (i15 <= i10) {
                    return i14;
                }
                i13 = i14 - 1;
            }
        }
        return (-i11) - 1;
    }

    public static final int b(SegmentedByteString segmentedByteString, int i10) {
        j.f(segmentedByteString, "<this>");
        int iA = a(segmentedByteString.y(), i10 + 1, 0, segmentedByteString.z().length);
        return iA >= 0 ? iA : ~iA;
    }
}
