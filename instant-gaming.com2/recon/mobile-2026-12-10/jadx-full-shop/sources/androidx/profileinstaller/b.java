package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AssetManager f4054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f4055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e.c f4056c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final File f4058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f4059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f4060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f4061h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c[] f4063j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private byte[] f4064k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f4062i = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f4057d = d();

    public b(AssetManager assetManager, Executor executor, e.c cVar, String str, String str2, String str3, File file) {
        this.f4054a = assetManager;
        this.f4055b = executor;
        this.f4056c = cVar;
        this.f4059f = str;
        this.f4060g = str2;
        this.f4061h = str3;
        this.f4058e = file;
    }

    private b b(c[] cVarArr, byte[] bArr) {
        try {
            InputStream inputStreamG = g(this.f4054a, this.f4061h);
            if (inputStreamG == null) {
                if (inputStreamG != null) {
                    inputStreamG.close();
                }
                return null;
            }
            try {
                this.f4063j = f.r(inputStreamG, f.p(inputStreamG, f.f4077b), bArr, cVarArr);
                inputStreamG.close();
                return this;
            } catch (Throwable th) {
                try {
                    inputStreamG.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (FileNotFoundException e10) {
            this.f4056c.b(9, e10);
        } catch (IOException e11) {
            this.f4056c.b(7, e11);
        } catch (IllegalStateException e12) {
            this.f4063j = null;
            this.f4056c.b(8, e12);
        }
    }

    private void c() {
        if (!this.f4062i) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    private static byte[] d() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            return h.f4089a;
        }
        switch (i10) {
            case 27:
                return h.f4091c;
            case 28:
            case 29:
            case 30:
                return h.f4090b;
            default:
                return null;
        }
    }

    private InputStream f(AssetManager assetManager) {
        try {
            return g(assetManager, this.f4060g);
        } catch (FileNotFoundException e10) {
            this.f4056c.b(6, e10);
            return null;
        } catch (IOException e11) {
            this.f4056c.b(7, e11);
            return null;
        }
    }

    private InputStream g(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e10) {
            String message = e10.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f4056c.a(5, null);
            }
            return null;
        }
    }

    private c[] i(InputStream inputStream) {
        try {
            try {
                try {
                    c[] cVarArrX = f.x(inputStream, f.p(inputStream, f.f4076a), this.f4059f);
                    try {
                        inputStream.close();
                        return cVarArrX;
                    } catch (IOException e10) {
                        this.f4056c.b(7, e10);
                        return cVarArrX;
                    }
                } catch (IllegalStateException e11) {
                    this.f4056c.b(8, e11);
                    try {
                        inputStream.close();
                    } catch (IOException e12) {
                        this.f4056c.b(7, e12);
                    }
                    return null;
                }
            } catch (IOException e13) {
                this.f4056c.b(7, e13);
                inputStream.close();
                return null;
            }
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (IOException e14) {
                this.f4056c.b(7, e14);
            }
            throw th;
        }
    }

    private static boolean j() {
        return Build.VERSION.SDK_INT >= 31;
    }

    private void k(final int i10, final Object obj) {
        this.f4055b.execute(new Runnable() { // from class: s1.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f17244a.f4056c.b(i10, obj);
            }
        });
    }

    public boolean e() {
        if (this.f4057d == null) {
            k(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!this.f4058e.exists()) {
            try {
                if (!this.f4058e.createNewFile()) {
                    k(4, null);
                    return false;
                }
            } catch (IOException unused) {
                k(4, null);
                return false;
            }
        } else if (!this.f4058e.canWrite()) {
            k(4, null);
            return false;
        }
        this.f4062i = true;
        return true;
    }

    public b h() {
        b bVarB;
        c();
        if (this.f4057d != null) {
            InputStream inputStreamF = f(this.f4054a);
            if (inputStreamF != null) {
                this.f4063j = i(inputStreamF);
            }
            c[] cVarArr = this.f4063j;
            if (cVarArr != null && j() && (bVarB = b(cVarArr, this.f4057d)) != null) {
                return bVarB;
            }
        }
        return this;
    }

    public b l() {
        c[] cVarArr = this.f4063j;
        byte[] bArr = this.f4057d;
        if (cVarArr != null && bArr != null) {
            c();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    f.F(byteArrayOutputStream, bArr);
                    if (!f.C(byteArrayOutputStream, bArr, cVarArr)) {
                        this.f4056c.b(5, null);
                        this.f4063j = null;
                        byteArrayOutputStream.close();
                        return this;
                    }
                    this.f4064k = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    this.f4063j = null;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e10) {
                this.f4056c.b(7, e10);
            } catch (IllegalStateException e11) {
                this.f4056c.b(8, e11);
            }
        }
        return this;
    }

    public boolean m() {
        byte[] bArr = this.f4064k;
        if (bArr == null) {
            return false;
        }
        c();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.f4058e);
                    try {
                        FileChannel channel = fileOutputStream.getChannel();
                        try {
                            FileLock fileLockTryLock = channel.tryLock();
                            try {
                                d.l(byteArrayInputStream, fileOutputStream, fileLockTryLock);
                                k(1, null);
                                if (fileLockTryLock != null) {
                                    fileLockTryLock.close();
                                }
                                channel.close();
                                fileOutputStream.close();
                                byteArrayInputStream.close();
                                this.f4064k = null;
                                this.f4063j = null;
                                return true;
                            } catch (Throwable th) {
                                if (fileLockTryLock != null) {
                                    try {
                                        fileLockTryLock.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            if (channel != null) {
                                try {
                                    channel.close();
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                }
                            }
                            throw th3;
                        }
                    } catch (Throwable th5) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                        throw th5;
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                    }
                    throw th7;
                }
            } catch (FileNotFoundException e10) {
                k(6, e10);
                this.f4064k = null;
                this.f4063j = null;
                return false;
            } catch (IOException e11) {
                k(7, e11);
                this.f4064k = null;
                this.f4063j = null;
                return false;
            }
        } catch (Throwable th9) {
            this.f4064k = null;
            this.f4063j = null;
            throw th9;
        }
    }
}
