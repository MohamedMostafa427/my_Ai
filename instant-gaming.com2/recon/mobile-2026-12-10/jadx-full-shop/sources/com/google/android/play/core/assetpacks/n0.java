package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.SequenceInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class n0 extends c6.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f11010a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f11011c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final NavigableMap f11012e = new TreeMap();

    n0(File file, File file2) throws IOException {
        this.f11010a = file;
        this.f11011c = file2;
        List<File> listA = z3.a(file, file2);
        if (listA.isEmpty()) {
            throw new cz(String.format("Virtualized slice archive empty for %s, %s", file, file2));
        }
        long length = 0;
        for (File file3 : listA) {
            this.f11012e.put(Long.valueOf(length), file3);
            length += file3.length();
        }
    }

    private final InputStream e(long j10, Long l10) {
        FileInputStream fileInputStream = new FileInputStream((File) this.f11012e.get(l10));
        if (fileInputStream.skip(j10 - l10.longValue()) == j10 - l10.longValue()) {
            return fileInputStream;
        }
        throw new cz(String.format("Virtualized slice archive corrupt, could not skip in file with key %s", l10));
    }

    @Override // c6.j
    public final long a() {
        Map.Entry entryLastEntry = this.f11012e.lastEntry();
        return ((Long) entryLastEntry.getKey()).longValue() + ((File) entryLastEntry.getValue()).length();
    }

    @Override // c6.j
    protected final InputStream b(long j10, long j11) {
        if (j10 < 0 || j11 < 0) {
            throw new cz(String.format("Invalid input parameters %s, %s", Long.valueOf(j10), Long.valueOf(j11)));
        }
        long j12 = j10 + j11;
        if (j12 > a()) {
            throw new cz(String.format("Trying to access archive out of bounds. Archive ends at: %s. Tried accessing: %s", Long.valueOf(a()), Long.valueOf(j12)));
        }
        Long l10 = (Long) this.f11012e.floorKey(Long.valueOf(j10));
        Long l11 = (Long) this.f11012e.floorKey(Long.valueOf(j12));
        if (l10.equals(l11)) {
            return new m0(e(j10, l10), j11);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(e(j10, l10));
        Collection collectionValues = this.f11012e.subMap(l10, false, l11, false).values();
        if (!collectionValues.isEmpty()) {
            arrayList.add(new z2(Collections.enumeration(collectionValues)));
        }
        arrayList.add(new m0(new FileInputStream((File) this.f11012e.get(l11)), j11 - (l11.longValue() - j10)));
        return new SequenceInputStream(Collections.enumeration(arrayList));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
