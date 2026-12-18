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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements a2.d, androidx.room.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4773a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4774c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final File f4775e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Callable f4776h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f4777i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final a2.d f4778j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private androidx.room.d f4779k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f4780l;

    public j(Context context, String str, File file, Callable callable, int i10, a2.d delegate) {
        kotlin.jvm.internal.j.f(context, "context");
        kotlin.jvm.internal.j.f(delegate, "delegate");
        this.f4773a = context;
        this.f4774c = str;
        this.f4775e = file;
        this.f4776h = callable;
        this.f4777i = i10;
        this.f4778j = delegate;
    }

    private final void b(File file, boolean z10) throws IOException {
        ReadableByteChannel readableByteChannelNewChannel;
        if (this.f4774c != null) {
            readableByteChannelNewChannel = Channels.newChannel(this.f4773a.getAssets().open(this.f4774c));
        } else if (this.f4775e != null) {
            readableByteChannelNewChannel = new FileInputStream(this.f4775e).getChannel();
        } else {
            Callable callable = this.f4776h;
            if (callable == null) {
                throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
            }
            try {
                readableByteChannelNewChannel = Channels.newChannel((InputStream) callable.call());
            } catch (Exception e10) {
                throw new IOException("inputStreamCallable exception on call", e10);
            }
        }
        File fileCreateTempFile = File.createTempFile("room-copy-helper", ".tmp", this.f4773a.getCacheDir());
        fileCreateTempFile.deleteOnExit();
        FileChannel channel = new FileOutputStream(fileCreateTempFile).getChannel();
        kotlin.jvm.internal.j.c(channel);
        androidx.room.util.c.a(readableByteChannelNewChannel, channel);
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Failed to create directories for " + file.getAbsolutePath());
        }
        kotlin.jvm.internal.j.c(fileCreateTempFile);
        d(fileCreateTempFile, z10);
        if (fileCreateTempFile.renameTo(file)) {
            return;
        }
        throw new IOException("Failed to move intermediate file (" + fileCreateTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
    }

    private final void d(File file, boolean z10) {
        androidx.room.d dVar = this.f4779k;
        if (dVar == null) {
            kotlin.jvm.internal.j.u("databaseConfiguration");
            dVar = null;
        }
        dVar.getClass();
    }

    private final void f(boolean z10) {
        String databaseName = getDatabaseName();
        if (databaseName == null) {
            throw new IllegalStateException("Required value was null.");
        }
        File databasePath = this.f4773a.getDatabasePath(databaseName);
        androidx.room.d dVar = this.f4779k;
        androidx.room.d dVar2 = null;
        if (dVar == null) {
            kotlin.jvm.internal.j.u("databaseConfiguration");
            dVar = null;
        }
        c2.a aVar = new c2.a(databaseName, this.f4773a.getFilesDir(), dVar.f4668v);
        try {
            c2.a.c(aVar, false, 1, null);
            if (!databasePath.exists()) {
                try {
                    kotlin.jvm.internal.j.c(databasePath);
                    b(databasePath, z10);
                    aVar.d();
                    return;
                } catch (IOException e10) {
                    throw new RuntimeException("Unable to copy database file.", e10);
                }
            }
            try {
                kotlin.jvm.internal.j.c(databasePath);
                int iE = androidx.room.util.a.e(databasePath);
                if (iE == this.f4777i) {
                    aVar.d();
                    return;
                }
                androidx.room.d dVar3 = this.f4779k;
                if (dVar3 == null) {
                    kotlin.jvm.internal.j.u("databaseConfiguration");
                } else {
                    dVar2 = dVar3;
                }
                if (dVar2.e(iE, this.f4777i)) {
                    aVar.d();
                    return;
                }
                if (this.f4773a.deleteDatabase(databaseName)) {
                    try {
                        b(databasePath, z10);
                        m mVar = m.f18844a;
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
        if (!this.f4780l) {
            f(true);
            this.f4780l = true;
        }
        return a().T();
    }

    @Override // androidx.room.e
    public a2.d a() {
        return this.f4778j;
    }

    @Override // a2.d, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        a().close();
        this.f4780l = false;
    }

    public final void e(androidx.room.d databaseConfiguration) {
        kotlin.jvm.internal.j.f(databaseConfiguration, "databaseConfiguration");
        this.f4779k = databaseConfiguration;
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
