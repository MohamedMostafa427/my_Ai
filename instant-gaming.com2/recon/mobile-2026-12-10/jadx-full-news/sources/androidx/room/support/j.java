package androidx.room.support;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class j implements a2.d, androidx.room.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4778a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4779c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final File f4780e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Callable f4781h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f4782i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final a2.d f4783j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private androidx.room.d f4784k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f4785l;

    public j(Context context, String str, File file, Callable callable, int i10, a2.d delegate) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(delegate, "delegate");
        this.f4778a = context;
        this.f4779c = str;
        this.f4780e = file;
        this.f4781h = callable;
        this.f4782i = i10;
        this.f4783j = delegate;
    }

    private final void b(File file, boolean z10) throws IOException {
        ReadableByteChannel readableByteChannelNewChannel;
        if (this.f4779c != null) {
            readableByteChannelNewChannel = Channels.newChannel(this.f4778a.getAssets().open(this.f4779c));
        } else if (this.f4780e != null) {
            readableByteChannelNewChannel = new FileInputStream(this.f4780e).getChannel();
        } else {
            Callable callable = this.f4781h;
            if (callable == null) {
                throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
            }
            try {
                readableByteChannelNewChannel = Channels.newChannel((InputStream) callable.call());
            } catch (Exception e10) {
                throw new IOException("inputStreamCallable exception on call", e10);
            }
        }
        File fileCreateTempFile = File.createTempFile("room-copy-helper", ".tmp", this.f4778a.getCacheDir());
        fileCreateTempFile.deleteOnExit();
        FileChannel channel = new FileOutputStream(fileCreateTempFile).getChannel();
        kotlin.jvm.internal.k.c(channel);
        androidx.room.util.c.a(readableByteChannelNewChannel, channel);
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Failed to create directories for " + file.getAbsolutePath());
        }
        kotlin.jvm.internal.k.c(fileCreateTempFile);
        d(fileCreateTempFile, z10);
        if (fileCreateTempFile.renameTo(file)) {
            return;
        }
        throw new IOException("Failed to move intermediate file (" + fileCreateTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
    }

    private final void d(File file, boolean z10) {
        androidx.room.d dVar = this.f4784k;
        if (dVar == null) {
            kotlin.jvm.internal.k.u("databaseConfiguration");
            dVar = null;
        }
        dVar.getClass();
    }

    private final void f(boolean z10) {
        String databaseName = getDatabaseName();
        if (databaseName == null) {
            throw new IllegalStateException("Required value was null.");
        }
        File databasePath = this.f4778a.getDatabasePath(databaseName);
        androidx.room.d dVar = this.f4784k;
        androidx.room.d dVar2 = null;
        if (dVar == null) {
            kotlin.jvm.internal.k.u("databaseConfiguration");
            dVar = null;
        }
        c2.a aVar = new c2.a(databaseName, this.f4778a.getFilesDir(), dVar.f4673v);
        try {
            c2.a.c(aVar, false, 1, null);
            if (!databasePath.exists()) {
                try {
                    kotlin.jvm.internal.k.c(databasePath);
                    b(databasePath, z10);
                    aVar.d();
                    return;
                } catch (IOException e10) {
                    throw new RuntimeException("Unable to copy database file.", e10);
                }
            }
            try {
                kotlin.jvm.internal.k.c(databasePath);
                int iE = androidx.room.util.a.e(databasePath);
                if (iE == this.f4782i) {
                    aVar.d();
                    return;
                }
                androidx.room.d dVar3 = this.f4784k;
                if (dVar3 == null) {
                    kotlin.jvm.internal.k.u("databaseConfiguration");
                } else {
                    dVar2 = dVar3;
                }
                if (dVar2.e(iE, this.f4782i)) {
                    aVar.d();
                    return;
                }
                if (this.f4778a.deleteDatabase(databaseName)) {
                    try {
                        b(databasePath, z10);
                        m mVar = m.f18828a;
                    } catch (IOException unused) {
                    }
                }
                aVar.d();
            } catch (IOException unused2) {
                aVar.d();
            }
        } catch (Throwable th) {
            aVar.d();
            throw th;
        }
    }

    @Override // a2.d
    public a2.c T() {
        if (!this.f4785l) {
            f(true);
            this.f4785l = true;
        }
        return a().T();
    }

    @Override // androidx.room.e
    public a2.d a() {
        return this.f4783j;
    }

    @Override // a2.d, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        a().close();
        this.f4785l = false;
    }

    public final void e(androidx.room.d databaseConfiguration) {
        kotlin.jvm.internal.k.f(databaseConfiguration, "databaseConfiguration");
        this.f4784k = databaseConfiguration;
    }

    @Override // a2.d
    public String getDatabaseName() {
        return a().getDatabaseName();
    }

    @Override // a2.d
    public void setWriteAheadLoggingEnabled(boolean z10) {
        a().setWriteAheadLoggingEnabled(z10);
    }
}
