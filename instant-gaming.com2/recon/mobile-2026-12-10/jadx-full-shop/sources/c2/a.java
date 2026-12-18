package c2;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C0096a f6373e = new C0096a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map f6374f = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f6375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f6376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lock f6377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FileChannel f6378d;

    /* JADX INFO: renamed from: c2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class C0096a {
        public /* synthetic */ C0096a(f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Lock b(String str) {
            Lock lock;
            synchronized (a.f6374f) {
                try {
                    Map map = a.f6374f;
                    Object reentrantLock = map.get(str);
                    if (reentrantLock == null) {
                        reentrantLock = new ReentrantLock();
                        map.put(str, reentrantLock);
                    }
                    lock = (Lock) reentrantLock;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return lock;
        }

        private C0096a() {
        }
    }

    public a(String name, File file, boolean z10) {
        File file2;
        j.f(name, "name");
        this.f6375a = z10;
        if (file != null) {
            file2 = new File(file, name + ".lck");
        } else {
            file2 = null;
        }
        this.f6376b = file2;
        this.f6377c = f6373e.b(name);
    }

    public static /* synthetic */ void c(a aVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = aVar.f6375a;
        }
        aVar.b(z10);
    }

    public final void b(boolean z10) {
        this.f6377c.lock();
        if (z10) {
            try {
                File file = this.f6376b;
                if (file == null) {
                    throw new IOException("No lock directory was provided.");
                }
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(this.f6376b).getChannel();
                channel.lock();
                this.f6378d = channel;
            } catch (IOException unused) {
                this.f6378d = null;
            }
        }
    }

    public final void d() {
        try {
            FileChannel fileChannel = this.f6378d;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f6377c.unlock();
    }
}
