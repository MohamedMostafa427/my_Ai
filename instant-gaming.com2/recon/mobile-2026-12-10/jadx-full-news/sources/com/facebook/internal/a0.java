package com.facebook.internal;

import com.facebook.LoggingBehavior;
import com.google.android.gms.common.api.Api;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.perf.util.Constants;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Date;
import java.util.PriorityQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f8022i = new c(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f8023j = a0.class.getSimpleName();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final AtomicLong f8024k = new AtomicLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f8026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f8027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f8028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f8029e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ReentrantLock f8030f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Condition f8031g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicLong f8032h;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f8033a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FilenameFilter f8034b = new FilenameFilter() { // from class: com.facebook.internal.y
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return a0.a.f(file, str);
            }
        };

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FilenameFilter f8035c = new FilenameFilter() { // from class: com.facebook.internal.z
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return a0.a.g(file, str);
            }
        };

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean f(File file, String filename) {
            kotlin.jvm.internal.k.e(filename, "filename");
            return !kotlin.text.f.L(filename, "buffer", false, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean g(File file, String filename) {
            kotlin.jvm.internal.k.e(filename, "filename");
            return kotlin.text.f.L(filename, "buffer", false, 2, null);
        }

        public final void c(File root) {
            kotlin.jvm.internal.k.f(root, "root");
            File[] fileArrListFiles = root.listFiles(e());
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    file.delete();
                }
            }
        }

        public final FilenameFilter d() {
            return f8034b;
        }

        public final FilenameFilter e() {
            return f8035c;
        }

        public final File h(File file) {
            return new File(file, "buffer" + a0.f8024k.incrementAndGet());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class b extends OutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final OutputStream f8036a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final g f8037c;

        public b(OutputStream innerStream, g callback) {
            kotlin.jvm.internal.k.f(innerStream, "innerStream");
            kotlin.jvm.internal.k.f(callback, "callback");
            this.f8036a = innerStream;
            this.f8037c = callback;
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            try {
                this.f8036a.close();
            } finally {
                this.f8037c.a();
            }
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.f8036a.flush();
        }

        @Override // java.io.OutputStream
        public void write(byte[] buffer, int i10, int i11) throws IOException {
            kotlin.jvm.internal.k.f(buffer, "buffer");
            this.f8036a.write(buffer, i10, i11);
        }

        @Override // java.io.OutputStream
        public void write(byte[] buffer) throws IOException {
            kotlin.jvm.internal.k.f(buffer, "buffer");
            this.f8036a.write(buffer);
        }

        @Override // java.io.OutputStream
        public void write(int i10) throws IOException {
            this.f8036a.write(i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return a0.f8023j;
        }

        private c() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f8040a = 1048576;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f8041b = 1024;

        public final int a() {
            return this.f8040a;
        }

        public final int b() {
            return this.f8041b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class f implements Comparable {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f8042e = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f8043a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f8044c;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
                this();
            }

            private a() {
            }
        }

        public f(File file) {
            kotlin.jvm.internal.k.f(file, "file");
            this.f8043a = file;
            this.f8044c = file.lastModified();
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(f another) {
            kotlin.jvm.internal.k.f(another, "another");
            long j10 = this.f8044c;
            long j11 = another.f8044c;
            if (j10 < j11) {
                return -1;
            }
            if (j10 > j11) {
                return 1;
            }
            return this.f8043a.compareTo(another.f8043a);
        }

        public final File b() {
            return this.f8043a;
        }

        public final long c() {
            return this.f8044c;
        }

        public boolean equals(Object obj) {
            return (obj instanceof f) && compareTo((f) obj) == 0;
        }

        public int hashCode() {
            return ((1073 + this.f8043a.hashCode()) * 37) + ((int) (this.f8044c % ((long) Api.BaseClientBuilder.API_PRIORITY_OTHER)));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private interface g {
        void a();
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f8045a = new h();

        private h() {
        }

        public final JSONObject a(InputStream stream) throws IOException {
            kotlin.jvm.internal.k.f(stream, "stream");
            if (stream.read() != 0) {
                return null;
            }
            int i10 = 0;
            int i11 = 0;
            for (int i12 = 0; i12 < 3; i12++) {
                int i13 = stream.read();
                if (i13 == -1) {
                    m0.a aVar = m0.f8180e;
                    LoggingBehavior loggingBehavior = LoggingBehavior.CACHE;
                    String TAG = a0.f8022i.a();
                    kotlin.jvm.internal.k.e(TAG, "TAG");
                    aVar.b(loggingBehavior, TAG, "readHeader: stream.read returned -1 while reading header size");
                    return null;
                }
                i11 = (i11 << 8) + (i13 & Constants.MAX_HOST_LENGTH);
            }
            byte[] bArr = new byte[i11];
            while (i10 < i11) {
                int i14 = stream.read(bArr, i10, i11 - i10);
                if (i14 < 1) {
                    m0.a aVar2 = m0.f8180e;
                    LoggingBehavior loggingBehavior2 = LoggingBehavior.CACHE;
                    String TAG2 = a0.f8022i.a();
                    kotlin.jvm.internal.k.e(TAG2, "TAG");
                    aVar2.b(loggingBehavior2, TAG2, "readHeader: stream.read stopped at " + Integer.valueOf(i10) + " when expected " + i11);
                    return null;
                }
                i10 += i14;
            }
            try {
                Object objNextValue = new JSONTokener(new String(bArr, u8.a.f17662b)).nextValue();
                if (objNextValue instanceof JSONObject) {
                    return (JSONObject) objNextValue;
                }
                m0.a aVar3 = m0.f8180e;
                LoggingBehavior loggingBehavior3 = LoggingBehavior.CACHE;
                String TAG3 = a0.f8022i.a();
                kotlin.jvm.internal.k.e(TAG3, "TAG");
                aVar3.b(loggingBehavior3, TAG3, "readHeader: expected JSONObject, got " + objNextValue.getClass().getCanonicalName());
                return null;
            } catch (JSONException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        public final void b(OutputStream stream, JSONObject header) throws IOException {
            kotlin.jvm.internal.k.f(stream, "stream");
            kotlin.jvm.internal.k.f(header, "header");
            String string = header.toString();
            kotlin.jvm.internal.k.e(string, "header.toString()");
            byte[] bytes = string.getBytes(u8.a.f17662b);
            kotlin.jvm.internal.k.e(bytes, "this as java.lang.String).getBytes(charset)");
            stream.write(0);
            stream.write((bytes.length >> 16) & Constants.MAX_HOST_LENGTH);
            stream.write((bytes.length >> 8) & Constants.MAX_HOST_LENGTH);
            stream.write(bytes.length & Constants.MAX_HOST_LENGTH);
            stream.write(bytes);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class i implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f8046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a0 f8047b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ File f8048c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f8049d;

        i(long j10, a0 a0Var, File file, String str) {
            this.f8046a = j10;
            this.f8047b = a0Var;
            this.f8048c = file;
            this.f8049d = str;
        }

        @Override // com.facebook.internal.a0.g
        public void a() {
            if (this.f8046a < this.f8047b.f8032h.get()) {
                this.f8048c.delete();
            } else {
                this.f8047b.m(this.f8049d, this.f8048c);
            }
        }
    }

    public a0(String tag, e limits) {
        kotlin.jvm.internal.k.f(tag, "tag");
        kotlin.jvm.internal.k.f(limits, "limits");
        this.f8025a = tag;
        this.f8026b = limits;
        File file = new File(com.facebook.z.s(), tag);
        this.f8027c = file;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f8030f = reentrantLock;
        this.f8031g = reentrantLock.newCondition();
        this.f8032h = new AtomicLong(0L);
        if (file.mkdirs() || file.isDirectory()) {
            a.f8033a.c(file);
        }
    }

    public static /* synthetic */ InputStream g(a0 a0Var, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return a0Var.f(str, str2);
    }

    public static /* synthetic */ OutputStream j(a0 a0Var, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return a0Var.i(str, str2);
    }

    private final void k() {
        ReentrantLock reentrantLock = this.f8030f;
        reentrantLock.lock();
        try {
            if (!this.f8028d) {
                this.f8028d = true;
                com.facebook.z.w().execute(new Runnable() { // from class: com.facebook.internal.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        a0.l(this.f8290a);
                    }
                });
            }
            z7.m mVar = z7.m.f18828a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(a0 this$0) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
        this$0.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(String str, File file) {
        if (!file.renameTo(new File(this.f8027c, w0.o0(str)))) {
            file.delete();
        }
        k();
    }

    private final void n() {
        PriorityQueue priorityQueue;
        long j10;
        ReentrantLock reentrantLock = this.f8030f;
        reentrantLock.lock();
        try {
            this.f8028d = false;
            this.f8029e = true;
            z7.m mVar = z7.m.f18828a;
            reentrantLock.unlock();
            try {
                m0.a aVar = m0.f8180e;
                LoggingBehavior loggingBehavior = LoggingBehavior.CACHE;
                String TAG = f8023j;
                kotlin.jvm.internal.k.e(TAG, "TAG");
                aVar.b(loggingBehavior, TAG, "trim started");
                PriorityQueue priorityQueue2 = new PriorityQueue();
                File[] fileArrListFiles = this.f8027c.listFiles(a.f8033a.d());
                long length = 0;
                if (fileArrListFiles != null) {
                    int length2 = fileArrListFiles.length;
                    int i10 = 0;
                    j10 = 0;
                    while (i10 < length2) {
                        File file = fileArrListFiles[i10];
                        kotlin.jvm.internal.k.e(file, "file");
                        f fVar = new f(file);
                        priorityQueue2.add(fVar);
                        m0.a aVar2 = m0.f8180e;
                        LoggingBehavior loggingBehavior2 = LoggingBehavior.CACHE;
                        String TAG2 = f8023j;
                        kotlin.jvm.internal.k.e(TAG2, "TAG");
                        aVar2.b(loggingBehavior2, TAG2, "  trim considering time=" + Long.valueOf(fVar.c()) + " name=" + fVar.b().getName());
                        length += file.length();
                        j10++;
                        i10++;
                        priorityQueue2 = priorityQueue2;
                    }
                    priorityQueue = priorityQueue2;
                } else {
                    priorityQueue = priorityQueue2;
                    j10 = 0;
                }
                while (true) {
                    if (length <= this.f8026b.a() && j10 <= this.f8026b.b()) {
                        ReentrantLock reentrantLock2 = this.f8030f;
                        reentrantLock2.lock();
                        try {
                            this.f8029e = false;
                            this.f8031g.signalAll();
                            z7.m mVar2 = z7.m.f18828a;
                            return;
                        } finally {
                            reentrantLock2.unlock();
                        }
                    }
                    File fileB = ((f) priorityQueue.remove()).b();
                    m0.a aVar3 = m0.f8180e;
                    LoggingBehavior loggingBehavior3 = LoggingBehavior.CACHE;
                    String TAG3 = f8023j;
                    kotlin.jvm.internal.k.e(TAG3, "TAG");
                    aVar3.b(loggingBehavior3, TAG3, "  trim removing " + fileB.getName());
                    length -= fileB.length();
                    j10 += -1;
                    fileB.delete();
                }
            } catch (Throwable th) {
                ReentrantLock reentrantLock3 = this.f8030f;
                reentrantLock3.lock();
                try {
                    this.f8029e = false;
                    this.f8031g.signalAll();
                    z7.m mVar3 = z7.m.f18828a;
                    throw th;
                } finally {
                    reentrantLock3.unlock();
                }
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final InputStream f(String key, String str) throws IOException {
        kotlin.jvm.internal.k.f(key, "key");
        File file = new File(this.f8027c, w0.o0(key));
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file), UserMetadata.MAX_INTERNAL_KEY_SIZE);
            try {
                JSONObject jSONObjectA = h.f8045a.a(bufferedInputStream);
                if (jSONObjectA == null) {
                    bufferedInputStream.close();
                    return null;
                }
                if (!kotlin.jvm.internal.k.a(jSONObjectA.optString("key"), key)) {
                    bufferedInputStream.close();
                    return null;
                }
                String strOptString = jSONObjectA.optString("tag", null);
                if (str != null && !kotlin.jvm.internal.k.a(str, strOptString)) {
                    bufferedInputStream.close();
                    return null;
                }
                long time = new Date().getTime();
                m0.a aVar = m0.f8180e;
                LoggingBehavior loggingBehavior = LoggingBehavior.CACHE;
                String TAG = f8023j;
                kotlin.jvm.internal.k.e(TAG, "TAG");
                aVar.b(loggingBehavior, TAG, "Setting lastModified to " + Long.valueOf(time) + " for " + file.getName());
                file.setLastModified(time);
                return bufferedInputStream;
            } catch (Throwable th) {
                bufferedInputStream.close();
                throw th;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public final InputStream h(String key, InputStream input) {
        kotlin.jvm.internal.k.f(key, "key");
        kotlin.jvm.internal.k.f(input, "input");
        return new d(input, j(this, key, null, 2, null));
    }

    public final OutputStream i(String key, String str) throws IOException {
        kotlin.jvm.internal.k.f(key, "key");
        File fileH = a.f8033a.h(this.f8027c);
        fileH.delete();
        if (!fileH.createNewFile()) {
            throw new IOException("Could not create file at " + fileH.getAbsolutePath());
        }
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new b(new FileOutputStream(fileH), new i(System.currentTimeMillis(), this, fileH, key)), UserMetadata.MAX_INTERNAL_KEY_SIZE);
            try {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", key);
                    if (!w0.e0(str)) {
                        jSONObject.put("tag", str);
                    }
                    h.f8045a.b(bufferedOutputStream, jSONObject);
                    return bufferedOutputStream;
                } catch (JSONException e10) {
                    m0.a aVar = m0.f8180e;
                    LoggingBehavior loggingBehavior = LoggingBehavior.CACHE;
                    String TAG = f8023j;
                    kotlin.jvm.internal.k.e(TAG, "TAG");
                    aVar.a(loggingBehavior, 5, TAG, "Error creating JSON header for cache file: " + e10);
                    throw new IOException(e10.getMessage());
                }
            } catch (Throwable th) {
                bufferedOutputStream.close();
                throw th;
            }
        } catch (FileNotFoundException e11) {
            m0.a aVar2 = m0.f8180e;
            LoggingBehavior loggingBehavior2 = LoggingBehavior.CACHE;
            String TAG2 = f8023j;
            kotlin.jvm.internal.k.e(TAG2, "TAG");
            aVar2.a(loggingBehavior2, 5, TAG2, "Error creating buffer output stream: " + e11);
            throw new IOException(e11.getMessage());
        }
    }

    public String toString() {
        return "{FileLruCache: tag:" + this.f8025a + " file:" + this.f8027c.getName() + '}';
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class d extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InputStream f8038a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final OutputStream f8039c;

        public d(InputStream input, OutputStream output) {
            kotlin.jvm.internal.k.f(input, "input");
            kotlin.jvm.internal.k.f(output, "output");
            this.f8038a = input;
            this.f8039c = output;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f8038a.available();
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            try {
                this.f8038a.close();
            } finally {
                this.f8039c.close();
            }
        }

        @Override // java.io.InputStream
        public void mark(int i10) {
            throw new UnsupportedOperationException();
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return false;
        }

        @Override // java.io.InputStream
        public int read(byte[] buffer) throws IOException {
            kotlin.jvm.internal.k.f(buffer, "buffer");
            int i10 = this.f8038a.read(buffer);
            if (i10 > 0) {
                this.f8039c.write(buffer, 0, i10);
            }
            return i10;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            throw new UnsupportedOperationException();
        }

        @Override // java.io.InputStream
        public long skip(long j10) {
            int i10;
            byte[] bArr = new byte[1024];
            long j11 = 0;
            while (j11 < j10 && (i10 = read(bArr, 0, (int) Math.min(j10 - j11, 1024))) >= 0) {
                j11 += (long) i10;
            }
            return j11;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            int i10 = this.f8038a.read();
            if (i10 >= 0) {
                this.f8039c.write(i10);
            }
            return i10;
        }

        @Override // java.io.InputStream
        public int read(byte[] buffer, int i10, int i11) throws IOException {
            kotlin.jvm.internal.k.f(buffer, "buffer");
            int i12 = this.f8038a.read(buffer, i10, i11);
            if (i12 > 0) {
                this.f8039c.write(buffer, i10, i12);
            }
            return i12;
        }
    }
}
