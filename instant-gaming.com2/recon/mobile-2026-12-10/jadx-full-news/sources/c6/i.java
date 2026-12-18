package c6;

import com.google.android.gms.auth.blockstore.BlockstoreClient;
import com.google.android.play.core.assetpacks.internal.al;
import com.google.firebase.perf.util.Constants;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public static long a(j jVar, InputStream inputStream, OutputStream outputStream, long j10) throws Throwable {
        OutputStream outputStream2;
        DataInputStream dataInputStream;
        j jVar2;
        int unsignedShort;
        byte[] bArr = new byte[16384];
        DataInputStream dataInputStream2 = new DataInputStream(new BufferedInputStream(inputStream, BlockstoreClient.MAX_SIZE));
        int i10 = dataInputStream2.readInt();
        if (i10 != -771763713) {
            throw new al("Unexpected magic=".concat(String.format("%x", Integer.valueOf(i10))));
        }
        int i11 = dataInputStream2.read();
        if (i11 != 4) {
            throw new al("Unexpected version=" + i11);
        }
        long j11 = 0;
        while (true) {
            long j12 = j10 - j11;
            try {
                int unsignedShort2 = dataInputStream2.read();
                if (unsignedShort2 == -1) {
                    throw new IOException("Patch file overrun");
                }
                if (unsignedShort2 == 0) {
                    outputStream.flush();
                    return j11;
                }
                switch (unsignedShort2) {
                    case 247:
                        outputStream2 = outputStream;
                        unsignedShort2 = dataInputStream2.readUnsignedShort();
                        c(bArr, dataInputStream2, outputStream2, unsignedShort2, j12);
                        j11 += (long) unsignedShort2;
                        outputStream = outputStream2;
                        break;
                    case 248:
                        outputStream2 = outputStream;
                        unsignedShort2 = dataInputStream2.readInt();
                        c(bArr, dataInputStream2, outputStream2, unsignedShort2, j12);
                        j11 += (long) unsignedShort2;
                        outputStream = outputStream2;
                        break;
                    case 249:
                        outputStream2 = outputStream;
                        DataInputStream dataInputStream3 = dataInputStream2;
                        j jVar3 = jVar;
                        long unsignedShort3 = dataInputStream3.readUnsignedShort();
                        int i12 = dataInputStream3.read();
                        if (i12 == -1) {
                            throw new IOException("Unexpected end of patch");
                        }
                        b(bArr, jVar3, outputStream2, unsignedShort3, i12, j12);
                        jVar = jVar3;
                        dataInputStream2 = dataInputStream3;
                        unsignedShort2 = i12;
                        j11 += (long) unsignedShort2;
                        outputStream = outputStream2;
                        break;
                        break;
                    case 250:
                        outputStream2 = outputStream;
                        dataInputStream = dataInputStream2;
                        jVar2 = jVar;
                        long unsignedShort4 = dataInputStream.readUnsignedShort();
                        unsignedShort = dataInputStream.readUnsignedShort();
                        b(bArr, jVar2, outputStream2, unsignedShort4, unsignedShort, j12);
                        jVar = jVar2;
                        unsignedShort2 = unsignedShort;
                        dataInputStream2 = dataInputStream;
                        j11 += (long) unsignedShort2;
                        outputStream = outputStream2;
                        break;
                    case 251:
                        outputStream2 = outputStream;
                        dataInputStream = dataInputStream2;
                        jVar2 = jVar;
                        long unsignedShort5 = dataInputStream.readUnsignedShort();
                        unsignedShort = dataInputStream.readInt();
                        b(bArr, jVar2, outputStream2, unsignedShort5, unsignedShort, j12);
                        jVar = jVar2;
                        unsignedShort2 = unsignedShort;
                        dataInputStream2 = dataInputStream;
                        j11 += (long) unsignedShort2;
                        outputStream = outputStream2;
                        break;
                    case 252:
                        outputStream2 = outputStream;
                        dataInputStream = dataInputStream2;
                        jVar2 = jVar;
                        long j13 = dataInputStream.readInt();
                        unsignedShort = dataInputStream.read();
                        if (unsignedShort == -1) {
                            throw new IOException("Unexpected end of patch");
                        }
                        b(bArr, jVar2, outputStream2, j13, unsignedShort, j12);
                        jVar = jVar2;
                        unsignedShort2 = unsignedShort;
                        dataInputStream2 = dataInputStream;
                        j11 += (long) unsignedShort2;
                        outputStream = outputStream2;
                        break;
                        break;
                    case 253:
                        outputStream2 = outputStream;
                        dataInputStream = dataInputStream2;
                        jVar2 = jVar;
                        long j14 = dataInputStream.readInt();
                        unsignedShort = dataInputStream.readUnsignedShort();
                        b(bArr, jVar2, outputStream2, j14, unsignedShort, j12);
                        jVar = jVar2;
                        unsignedShort2 = unsignedShort;
                        dataInputStream2 = dataInputStream;
                        j11 += (long) unsignedShort2;
                        outputStream = outputStream2;
                        break;
                    case 254:
                        outputStream2 = outputStream;
                        dataInputStream = dataInputStream2;
                        jVar2 = jVar;
                        long j15 = dataInputStream.readInt();
                        unsignedShort = dataInputStream.readInt();
                        b(bArr, jVar2, outputStream2, j15, unsignedShort, j12);
                        jVar = jVar2;
                        unsignedShort2 = unsignedShort;
                        dataInputStream2 = dataInputStream;
                        j11 += (long) unsignedShort2;
                        outputStream = outputStream2;
                        break;
                    case Constants.MAX_HOST_LENGTH /* 255 */:
                        outputStream2 = outputStream;
                        dataInputStream = dataInputStream2;
                        long j16 = dataInputStream.readLong();
                        unsignedShort = dataInputStream.readInt();
                        jVar2 = jVar;
                        b(bArr, jVar2, outputStream2, j16, unsignedShort, j12);
                        jVar = jVar2;
                        unsignedShort2 = unsignedShort;
                        dataInputStream2 = dataInputStream;
                        j11 += (long) unsignedShort2;
                        outputStream = outputStream2;
                        break;
                    default:
                        outputStream2 = outputStream;
                        try {
                            c(bArr, dataInputStream2, outputStream2, unsignedShort2, j12);
                            dataInputStream = dataInputStream2;
                            dataInputStream2 = dataInputStream;
                            j11 += (long) unsignedShort2;
                            outputStream = outputStream2;
                        } catch (Throwable th) {
                            th = th;
                            Throwable th2 = th;
                            outputStream2.flush();
                            throw th2;
                        }
                        break;
                }
            } catch (Throwable th3) {
                th = th3;
                outputStream2 = outputStream;
            }
        }
    }

    private static void b(byte[] bArr, j jVar, OutputStream outputStream, long j10, int i10, long j11) throws IOException {
        if (i10 < 0) {
            throw new IOException("copyLength negative");
        }
        if (j10 < 0) {
            throw new IOException("inputOffset negative");
        }
        long j12 = i10;
        if (j12 > j11) {
            throw new IOException("Output length overrun");
        }
        try {
            InputStream inputStreamD = new k(jVar, j10, j12).d();
            while (i10 > 0) {
                try {
                    int iMin = Math.min(i10, 16384);
                    int i11 = 0;
                    while (i11 < iMin) {
                        int i12 = inputStreamD.read(bArr, i11, iMin - i11);
                        if (i12 == -1) {
                            throw new IOException("truncated input stream");
                        }
                        i11 += i12;
                        throw new IOException("patch underrun", e);
                    }
                    outputStream.write(bArr, 0, iMin);
                    i10 -= iMin;
                } catch (Throwable th) {
                    try {
                        inputStreamD.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            inputStreamD.close();
        } catch (EOFException e10) {
            throw new IOException("patch underrun", e10);
        }
    }

    private static void c(byte[] bArr, DataInputStream dataInputStream, OutputStream outputStream, int i10, long j10) throws IOException {
        if (i10 < 0) {
            throw new IOException("copyLength negative");
        }
        if (i10 > j10) {
            throw new IOException("Output length overrun");
        }
        while (i10 > 0) {
            try {
                int iMin = Math.min(i10, 16384);
                dataInputStream.readFully(bArr, 0, iMin);
                outputStream.write(bArr, 0, iMin);
                i10 -= iMin;
            } catch (EOFException unused) {
                throw new IOException("patch underrun");
            }
        }
    }
}
