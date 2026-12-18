package androidx.multidex;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class MultiDexExtractor implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f4030a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f4031c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final File f4032e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final RandomAccessFile f4033h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final FileChannel f4034i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final FileLock f4035j;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class ExtractedDex extends File {
        public long crc;

        public ExtractedDex(File file, String str) {
            super(file, str);
            this.crc = -1L;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements FileFilter {
        a() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return !file.getName().equals("MultiDex.lock");
        }
    }

    MultiDexExtractor(File file, File file2) throws Throwable {
        file.getPath();
        file2.getPath();
        this.f4030a = file;
        this.f4032e = file2;
        this.f4031c = k(file);
        File file3 = new File(file2, "MultiDex.lock");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        this.f4033h = randomAccessFile;
        try {
            FileChannel channel = randomAccessFile.getChannel();
            this.f4034i = channel;
            try {
                file3.getPath();
                this.f4035j = channel.lock();
                file3.getPath();
            } catch (IOException e10) {
                e = e10;
                b(this.f4034i);
                throw e;
            } catch (Error e11) {
                e = e11;
                b(this.f4034i);
                throw e;
            } catch (RuntimeException e12) {
                e = e12;
                b(this.f4034i);
                throw e;
            }
        } catch (IOException e13) {
            e = e13;
            b(this.f4033h);
            throw e;
        } catch (Error e14) {
            e = e14;
            b(this.f4033h);
            throw e;
        } catch (RuntimeException e15) {
            e = e15;
            b(this.f4033h);
            throw e;
        }
    }

    private void a() {
        File[] fileArrListFiles = this.f4032e.listFiles(new a());
        if (fileArrListFiles == null) {
            this.f4032e.getPath();
            return;
        }
        for (File file : fileArrListFiles) {
            file.getPath();
            file.length();
            if (file.delete()) {
                file.getPath();
            } else {
                file.getPath();
            }
        }
    }

    private static void b(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    private static void d(ZipFile zipFile, ZipEntry zipEntry, File file, String str) throws IOException {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File fileCreateTempFile = File.createTempFile("tmp-" + str, ".zip", file.getParentFile());
        fileCreateTempFile.getPath();
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(fileCreateTempFile)));
            try {
                ZipEntry zipEntry2 = new ZipEntry("classes.dex");
                zipEntry2.setTime(zipEntry.getTime());
                zipOutputStream.putNextEntry(zipEntry2);
                byte[] bArr = new byte[16384];
                for (int i10 = inputStream.read(bArr); i10 != -1; i10 = inputStream.read(bArr)) {
                    zipOutputStream.write(bArr, 0, i10);
                }
                zipOutputStream.closeEntry();
                zipOutputStream.close();
                if (!fileCreateTempFile.setReadOnly()) {
                    throw new IOException("Failed to mark readonly \"" + fileCreateTempFile.getAbsolutePath() + "\" (tmp of \"" + file.getAbsolutePath() + "\")");
                }
                file.getPath();
                if (fileCreateTempFile.renameTo(file)) {
                    b(inputStream);
                    fileCreateTempFile.delete();
                    return;
                }
                throw new IOException("Failed to rename \"" + fileCreateTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"");
            } catch (Throwable th) {
                zipOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            b(inputStream);
            fileCreateTempFile.delete();
            throw th2;
        }
    }

    private static SharedPreferences e(Context context) {
        return context.getSharedPreferences("multidex.version", 4);
    }

    private static long f(File file) {
        long jLastModified = file.lastModified();
        return jLastModified == -1 ? jLastModified - 1 : jLastModified;
    }

    private static long k(File file) throws IOException {
        long jC = b.c(file);
        return jC == -1 ? jC - 1 : jC;
    }

    private static boolean n(Context context, File file, long j10, String str) {
        SharedPreferences sharedPreferencesE = e(context);
        if (sharedPreferencesE.getLong(str + "timestamp", -1L) != f(file)) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("crc");
        return sharedPreferencesE.getLong(sb.toString(), -1L) != j10;
    }

    private List p(Context context, String str) throws IOException {
        String str2 = this.f4030a.getName() + ".classes";
        SharedPreferences sharedPreferencesE = e(context);
        int i10 = sharedPreferencesE.getInt(str + "dex.number", 1);
        ArrayList arrayList = new ArrayList(i10 + (-1));
        int i11 = 2;
        while (i11 <= i10) {
            ExtractedDex extractedDex = new ExtractedDex(this.f4032e, str2 + i11 + ".zip");
            if (!extractedDex.isFile()) {
                throw new IOException("Missing extracted secondary dex file '" + extractedDex.getPath() + "'");
            }
            extractedDex.crc = k(extractedDex);
            long j10 = sharedPreferencesE.getLong(str + "dex.crc." + i11, -1L);
            long j11 = sharedPreferencesE.getLong(str + "dex.time." + i11, -1L);
            long jLastModified = extractedDex.lastModified();
            if (j11 == jLastModified) {
                String str3 = str2;
                SharedPreferences sharedPreferences = sharedPreferencesE;
                if (j10 == extractedDex.crc) {
                    arrayList.add(extractedDex);
                    i11++;
                    sharedPreferencesE = sharedPreferences;
                    str2 = str3;
                }
            }
            throw new IOException("Invalid extracted dex: " + extractedDex + " (key \"" + str + "\"), expected modification time: " + j11 + ", modification time: " + jLastModified + ", expected crc: " + j10 + ", file crc: " + extractedDex.crc);
        }
        return arrayList;
    }

    private List x() {
        String str = this.f4030a.getName() + ".classes";
        a();
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(this.f4030a);
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("classes");
            int i10 = 2;
            sb.append(2);
            sb.append(".dex");
            ZipEntry entry = zipFile.getEntry(sb.toString());
            while (entry != null) {
                ExtractedDex extractedDex = new ExtractedDex(this.f4032e, str + i10 + ".zip");
                arrayList.add(extractedDex);
                extractedDex.toString();
                int i11 = 0;
                boolean z10 = false;
                while (i11 < 3 && !z10) {
                    i11++;
                    d(zipFile, entry, extractedDex, str);
                    try {
                        extractedDex.crc = k(extractedDex);
                        z10 = true;
                    } catch (IOException unused) {
                        extractedDex.getAbsolutePath();
                        z10 = false;
                    }
                    extractedDex.getAbsolutePath();
                    extractedDex.length();
                    if (!z10) {
                        extractedDex.delete();
                        if (extractedDex.exists()) {
                            extractedDex.getPath();
                        }
                    }
                }
                if (!z10) {
                    throw new IOException("Could not create zip file " + extractedDex.getAbsolutePath() + " for secondary dex (" + i10 + ")");
                }
                i10++;
                entry = zipFile.getEntry("classes" + i10 + ".dex");
            }
            try {
                zipFile.close();
            } catch (IOException unused2) {
            }
            return arrayList;
        } catch (Throwable th) {
            try {
                zipFile.close();
            } catch (IOException unused3) {
            }
            throw th;
        }
    }

    private static void y(Context context, String str, long j10, long j11, List list) {
        SharedPreferences.Editor editorEdit = e(context).edit();
        editorEdit.putLong(str + "timestamp", j10);
        editorEdit.putLong(str + "crc", j11);
        editorEdit.putInt(str + "dex.number", list.size() + 1);
        Iterator it = list.iterator();
        int i10 = 2;
        while (it.hasNext()) {
            ExtractedDex extractedDex = (ExtractedDex) it.next();
            editorEdit.putLong(str + "dex.crc." + i10, extractedDex.crc);
            editorEdit.putLong(str + "dex.time." + i10, extractedDex.lastModified());
            i10++;
        }
        editorEdit.commit();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f4035j.release();
        this.f4034i.close();
        this.f4033h.close();
    }

    List o(Context context, String str, boolean z10) {
        List listX;
        List listP;
        this.f4030a.getPath();
        if (!this.f4035j.isValid()) {
            throw new IllegalStateException("MultiDexExtractor was closed");
        }
        if (!z10 && !n(context, this.f4030a, this.f4031c, str)) {
            try {
                listP = p(context, str);
            } catch (IOException unused) {
                listX = x();
                y(context, str, f(this.f4030a), this.f4031c, listX);
                listP = listX;
            }
            listP.size();
            return listP;
        }
        listX = x();
        y(context, str, f(this.f4030a), this.f4031c, listX);
        listP = listX;
        listP.size();
        return listP;
    }
}
