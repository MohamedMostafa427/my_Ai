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
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C0096a f6360e = new C0096a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map f6361f = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f6362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f6363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lock f6364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FileChannel f6365d;

    /* JADX INFO: renamed from: c2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class C0096a {
        public /* synthetic */ C0096a(f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Lock b(String str) {
            Lock lock;
            synchronized (a.f6361f) {
                try {
                    Map map = a.f6361f;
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
        k.f(name, "name");
        this.f6362a = z10;
        if (file != null) {
            file2 = new File(file, name + ".lck");
        } else {
            file2 = null;
        }
        this.f6363b = file2;
        this.f6364c = f6360e.b(name);
    }

    public static /* synthetic */ void c(a aVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = aVar.f6362a;
        }
        aVar.b(z10);
    }

    public final void b(boolean z10) {
        this.f6364c.lock();
        if (z10) {
            try {
                File file = this.f6363b;
                if (file == null) {
                    throw new IOException("No lock directory was provided.");
                }
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(this.f6363b).getChannel();
                channel.lock();
                this.f6365d = channel;
            } catch (IOException unused) {
                this.f6365d = null;
            }
        }
    }

    public final void d() {
        try {
            FileChannel fileChannel = this.f6365d;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f6364c.unlock();
    }
}
