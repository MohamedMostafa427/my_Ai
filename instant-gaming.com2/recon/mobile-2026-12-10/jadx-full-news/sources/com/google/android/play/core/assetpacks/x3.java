package com.google.android.play.core.assetpacks;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.Properties;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class x3 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final c6.f0 f11196h = new c6.f0("SliceMetadataManager");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k0 f11198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f11199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f11200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f11201e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f11202f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f11197a = new byte[UserMetadata.MAX_INTERNAL_KEY_SIZE];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f11203g = -1;

    x3(k0 k0Var, String str, int i10, long j10, String str2) {
        this.f11198b = k0Var;
        this.f11199c = str;
        this.f11200d = i10;
        this.f11201e = j10;
        this.f11202f = str2;
    }

    private final File n() {
        File fileA = this.f11198b.A(this.f11199c, this.f11200d, this.f11201e, this.f11202f);
        if (!fileA.exists()) {
            fileA.mkdirs();
        }
        return fileA;
    }

    private final File o() throws IOException {
        File fileZ = this.f11198b.z(this.f11199c, this.f11200d, this.f11201e, this.f11202f);
        fileZ.getParentFile().mkdirs();
        fileZ.createNewFile();
        return fileZ;
    }

    final int a() throws IOException {
        File fileZ = this.f11198b.z(this.f11199c, this.f11200d, this.f11201e, this.f11202f);
        if (!fileZ.exists()) {
            return 0;
        }
        FileInputStream fileInputStream = new FileInputStream(fileZ);
        try {
            Properties properties = new Properties();
            properties.load(fileInputStream);
            fileInputStream.close();
            if (Integer.parseInt(properties.getProperty("fileStatus", "-1")) == 4) {
                return -1;
            }
            if (properties.getProperty("previousChunk") != null) {
                return Integer.parseInt(properties.getProperty("previousChunk")) + 1;
            }
            throw new cz("Slice checkpoint file corrupt.");
        } catch (Throwable th) {
            try {
                fileInputStream.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    final w3 b() throws IOException {
        File fileZ = this.f11198b.z(this.f11199c, this.f11200d, this.f11201e, this.f11202f);
        if (!fileZ.exists()) {
            throw new cz("Slice checkpoint file does not exist.");
        }
        Properties properties = new Properties();
        FileInputStream fileInputStream = new FileInputStream(fileZ);
        try {
            properties.load(fileInputStream);
            fileInputStream.close();
            if (properties.getProperty("fileStatus") == null || properties.getProperty("previousChunk") == null) {
                throw new cz("Slice checkpoint file corrupt.");
            }
            try {
                int i10 = Integer.parseInt(properties.getProperty("fileStatus"));
                String property = properties.getProperty("fileName");
                long j10 = Long.parseLong(properties.getProperty("fileOffset", "-1"));
                long j11 = Long.parseLong(properties.getProperty("remainingBytes", "-1"));
                int i11 = Integer.parseInt(properties.getProperty("previousChunk"));
                this.f11203g = Integer.parseInt(properties.getProperty("metadataFileCounter", "0"));
                return new r0(i10, property, j10, j11, i11);
            } catch (NumberFormatException e10) {
                throw new cz("Slice checkpoint file corrupt.", e10);
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    final File c() {
        return new File(n(), String.format("%s-NAM.dat", Integer.valueOf(this.f11203g)));
    }

    final void d(InputStream inputStream, long j10) throws IOException {
        int i10;
        RandomAccessFile randomAccessFile = new RandomAccessFile(c(), "rw");
        try {
            randomAccessFile.seek(j10);
            do {
                i10 = inputStream.read(this.f11197a);
                if (i10 > 0) {
                    randomAccessFile.write(this.f11197a, 0, i10);
                }
            } while (i10 >= 0);
            randomAccessFile.close();
        } catch (Throwable th) {
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    final void e(long j10, byte[] bArr, int i10, int i11) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(c(), "rw");
        try {
            randomAccessFile.seek(j10);
            randomAccessFile.write(bArr, i10, i11);
            randomAccessFile.close();
        } catch (Throwable th) {
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    final void f(int i10) throws IOException {
        Properties properties = new Properties();
        properties.put("fileStatus", "3");
        properties.put("fileOffset", String.valueOf(c().length()));
        properties.put("previousChunk", String.valueOf(i10));
        properties.put("metadataFileCounter", String.valueOf(this.f11203g));
        FileOutputStream fileOutputStream = new FileOutputStream(o());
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

    final void g(String str, long j10, long j11, int i10) throws IOException {
        Properties properties = new Properties();
        properties.put("fileStatus", "1");
        properties.put("fileName", str);
        properties.put("fileOffset", String.valueOf(j10));
        properties.put("remainingBytes", String.valueOf(j11));
        properties.put("previousChunk", String.valueOf(i10));
        properties.put("metadataFileCounter", String.valueOf(this.f11203g));
        FileOutputStream fileOutputStream = new FileOutputStream(o());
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

    final void h(byte[] bArr, int i10) throws IOException {
        Properties properties = new Properties();
        properties.put("fileStatus", "2");
        properties.put("previousChunk", String.valueOf(i10));
        properties.put("metadataFileCounter", String.valueOf(this.f11203g));
        FileOutputStream fileOutputStream = new FileOutputStream(o());
        try {
            properties.store(fileOutputStream, (String) null);
            fileOutputStream.close();
            File fileY = this.f11198b.y(this.f11199c, this.f11200d, this.f11201e, this.f11202f);
            if (fileY.exists()) {
                fileY.delete();
            }
            FileOutputStream fileOutputStream2 = new FileOutputStream(fileY);
            try {
                fileOutputStream2.write(bArr);
                fileOutputStream2.close();
            } catch (Throwable th) {
                try {
                    fileOutputStream2.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (Throwable th3) {
            try {
                fileOutputStream.close();
                throw th3;
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
                throw th3;
            }
        }
    }

    final void i(int i10) throws IOException {
        Properties properties = new Properties();
        properties.put("fileStatus", "4");
        properties.put("previousChunk", String.valueOf(i10));
        properties.put("metadataFileCounter", String.valueOf(this.f11203g));
        FileOutputStream fileOutputStream = new FileOutputStream(o());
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

    final void j(byte[] bArr) {
        this.f11203g++;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(n(), String.format("%s-LFH.dat", Integer.valueOf(this.f11203g))));
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.close();
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e10) {
            throw new cz("Could not write metadata file.", e10);
        }
    }

    final void k(byte[] bArr, InputStream inputStream) throws IOException {
        this.f11203g++;
        FileOutputStream fileOutputStream = new FileOutputStream(c());
        try {
            fileOutputStream.write(bArr);
            int i10 = inputStream.read(this.f11197a);
            while (i10 > 0) {
                fileOutputStream.write(this.f11197a, 0, i10);
                i10 = inputStream.read(this.f11197a);
            }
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

    final void l(byte[] bArr, int i10, int i11) throws IOException {
        this.f11203g++;
        FileOutputStream fileOutputStream = new FileOutputStream(c());
        try {
            fileOutputStream.write(bArr, 0, i11);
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

    final boolean m() {
        File fileZ = this.f11198b.z(this.f11199c, this.f11200d, this.f11201e, this.f11202f);
        if (!fileZ.exists()) {
            return false;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(fileZ);
            try {
                Properties properties = new Properties();
                properties.load(fileInputStream);
                fileInputStream.close();
                if (properties.getProperty("fileStatus") != null) {
                    return Integer.parseInt(properties.getProperty("fileStatus")) == 4;
                }
                f11196h.b("Slice checkpoint file corrupt while checking if extraction finished.", new Object[0]);
                return false;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (IOException e10) {
            f11196h.b("Could not read checkpoint while checking if extraction finished. %s", e10);
            return false;
        }
    }
}
