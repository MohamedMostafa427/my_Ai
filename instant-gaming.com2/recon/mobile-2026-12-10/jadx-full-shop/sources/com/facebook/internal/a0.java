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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f8035i = new c(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f8036j = a0.class.getSimpleName();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final AtomicLong f8037k = new AtomicLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f8039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f8040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f8041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f8042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ReentrantLock f8043f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Condition f8044g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicLong f8045h;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f8046a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FilenameFilter f8047b = new FilenameFilter() { // from class: com.facebook.internal.y
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return a0.a.f(file, str);
            }
        };

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FilenameFilter f8048c = new FilenameFilter() { // from class: com.facebook.internal.z
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return a0.a.g(file, str);
            }
        };

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean f(File file, String filename) {
            kotlin.jvm.internal.j.e(filename, "filename");
            return !kotlin.text.f.L(filename, "buffer", false, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean g(File file, String filename) {
            kotlin.jvm.internal.j.e(filename, "filename");
            return kotlin.text.f.L(filename, "buffer", false, 2, null);
        }

        public final void c(File root) {
            kotlin.jvm.internal.j.f(root, "root");
            File[] fileArrListFiles = root.listFiles(e());
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    file.delete();
                }
            }
        }

        public final FilenameFilter d() {
            return f8047b;
        }

        public final FilenameFilter e() {
            return f8048c;
        }

        public final File h(File file) {
            return new File(file, "buffer" + a0.f8037k.incrementAndGet());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class b extends OutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final OutputStream f8049a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final g f8050c;

        public b(OutputStream innerStream, g callback) {
            kotlin.jvm.internal.j.f(innerStream, "innerStream");
            kotlin.jvm.internal.j.f(callback, "callback");
            this.f8049a = innerStream;
            this.f8050c = callback;
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            try {
                this.f8049a.close();
            } finally {
                this.f8050c.a();
            }
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.f8049a.flush();
        }

        @Override // java.io.OutputStream
        public void write(byte[] buffer, int i10, int i11) throws IOException {
            kotlin.jvm.internal.j.f(buffer, "buffer");
            this.f8049a.write(buffer, i10, i11);
        }

        @Override // java.io.OutputStream
        public void write(byte[] buffer) throws IOException {
            kotlin.jvm.internal.j.f(buffer, "buffer");
            this.f8049a.write(buffer);
        }

        @Override // java.io.OutputStream
        public void write(int i10) throws IOException {
            this.f8049a.write(i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return a0.f8036j;
        }

        private c() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f8053a = 1048576;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f8054b = 1024;

        public final int a() {
            return this.f8053a;
        }

        public final int b() {
            return this.f8054b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class f implements Comparable {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f8055e = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f8056a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f8057c;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
                this();
            }

            private a() {
            }
        }

        public f(File file) {
            kotlin.jvm.internal.j.f(file, "file");
            this.f8056a = file;
            this.f8057c = file.lastModified();
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(f other) {
            kotlin.jvm.internal.j.f(other, "other");
            long j10 = this.f8057c;
            long j11 = other.f8057c;
            if (j10 < j11) {
                return -1;
            }
            if (j10 > j11) {
                return 1;
            }
            return this.f8056a.compareTo(other.f8056a);
        }

        public final File b() {
            return this.f8056a;
        }

        public final long c() {
            return this.f8057c;
        }

        public boolean equals(Object obj) {
            return (obj instanceof f) && compareTo((f) obj) == 0;
        }

        public int hashCode() {
            return ((1073 + this.f8056a.hashCode()) * 37) + ((int) (this.f8057c % ((long) Api.BaseClientBuilder.API_PRIORITY_OTHER)));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private interface g {
        void a();
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f8058a = new h();

        private h() {
        }

        public final JSONObject a(InputStream stream) throws IOException {
            kotlin.jvm.internal.j.f(stream, "stream");
            if (stream.read() != 0) {
                return null;
            }
            int i10 = 0;
            int i11 = 0;
            for (int i12 = 0; i12 < 3; i12++) {
                int i13 = stream.read();
                if (i13 == -1) {
                    n0.a aVar = n0.f8195e;
                    LoggingBehavior loggingBehavior = LoggingBehavior.CACHE;
                    String TAG = a0.f8035i.a();
                    kotlin.jvm.internal.j.e(TAG, "TAG");
                    aVar.b(loggingBehavior, TAG, "readHeader: stream.read returned -1 while reading header size");
                    return null;
                }
                i11 = (i11 << 8) + (i13 & Constants.MAX_HOST_LENGTH);
            }
            byte[] bArr = new byte[i11];
            while (i10 < i11) {
                int i14 = stream.read(bArr, i10, i11 - i10);
                if (i14 < 1) {
                    n0.a aVar2 = n0.f8195e;
                    LoggingBehavior loggingBehavior2 = LoggingBehavior.CACHE;
                    String TAG2 = a0.f8035i.a();
                    kotlin.jvm.internal.j.e(TAG2, "TAG");
                    aVar2.b(loggingBehavior2, TAG2, "readHeader: stream.read stopped at " + Integer.valueOf(i10) + " when expected " + i11);
                    return null;
                }
                i10 += i14;
            }
            try {
                Object objNextValue = new JSONTokener(new String(bArr, u8.a.f17677b)).nextValue();
                if (objNextValue instanceof JSONObject) {
                    return (JSONObject) objNextValue;
                }
                n0.a aVar3 = n0.f8195e;
                LoggingBehavior loggingBehavior3 = LoggingBehavior.CACHE;
                String TAG3 = a0.f8035i.a();
                kotlin.jvm.internal.j.e(TAG3, "TAG");
                aVar3.b(loggingBehavior3, TAG3, "readHeader: expected JSONObject, got " + objNextValue.getClass().getCanonicalName());
                return null;
            } catch (JSONException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        public final void b(OutputStream stream, JSONObject header) throws IOException {
            kotlin.jvm.internal.j.f(stream, "stream");
            kotlin.jvm.internal.j.f(header, "header");
            String string = header.toString();
            kotlin.jvm.internal.j.e(string, "header.toString()");
            byte[] bytes = string.getBytes(u8.a.f17677b);
            kotlin.jvm.internal.j.e(bytes, "this as java.lang.String).getBytes(charset)");
            stream.write(0);
            stream.write((bytes.length >> 16) & Constants.MAX_HOST_LENGTH);
            stream.write((bytes.length >> 8) & Constants.MAX_HOST_LENGTH);
            stream.write(bytes.length & Constants.MAX_HOST_LENGTH);
            stream.write(bytes);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class i implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f8059a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a0 f8060b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ File f8061c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f8062d;

        i(long j10, a0 a0Var, File file, String str) {
            this.f8059a = j10;
            this.f8060b = a0Var;
            this.f8061c = file;
            this.f8062d = str;
        }

        @Override // com.facebook.internal.a0.g
        public void a() {
            if (this.f8059a < this.f8060b.f8045h.get()) {
                this.f8061c.delete();
            } else {
                this.f8060b.m(this.f8062d, this.f8061c);
            }
        }
    }

    public a0(String tag, e limits) {
        kotlin.jvm.internal.j.f(tag, "tag");
        kotlin.jvm.internal.j.f(limits, "limits");
        this.f8038a = tag;
        this.f8039b = limits;
        File file = new File(com.facebook.z.s(), tag);
        this.f8040c = file;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f8043f = reentrantLock;
        this.f8044g = reentrantLock.newCondition();
        this.f8045h = new AtomicLong(0L);
        if (file.mkdirs() || file.isDirectory()) {
            a.f8046a.c(file);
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
        ReentrantLock reentrantLock = this.f8043f;
        reentrantLock.lock();
        try {
            if (!this.f8041d) {
                this.f8041d = true;
                com.facebook.z.w().execute(new Runnable() { // from class: com.facebook.internal.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        a0.l(this.f8295a);
                    }
                });
            }
            z7.m mVar = z7.m.f18844a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(a0 this$0) {
        kotlin.jvm.internal.j.f(this$0, "this$0");
        this$0.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(String str, File file) {
        File file2 = this.f8040c;
        String strO0 = y0.o0(str);
        kotlin.jvm.internal.j.c(strO0);
        if (!file.renameTo(new File(file2, strO0))) {
            file.delete();
        }
        k();
    }

    private final void n() {
        PriorityQueue priorityQueue;
        long j10;
        ReentrantLock reentrantLock = this.f8043f;
        reentrantLock.lock();
        try {
            this.f8041d = false;
            this.f8042e = true;
            z7.m mVar = z7.m.f18844a;
            reentrantLock.unlock();
            try {
                n0.a aVar = n0.f8195e;
                LoggingBehavior loggingBehavior = LoggingBehavior.CACHE;
                String TAG = f8036j;
                kotlin.jvm.internal.j.e(TAG, "TAG");
                aVar.b(loggingBehavior, TAG, "trim started");
                PriorityQueue priorityQueue2 = new PriorityQueue();
                File[] fileArrListFiles = this.f8040c.listFiles(a.f8046a.d());
                long length = 0;
                if (fileArrListFiles != null) {
                    int length2 = fileArrListFiles.length;
                    int i10 = 0;
                    j10 = 0;
                    while (i10 < length2) {
                        File file = fileArrListFiles[i10];
                        kotlin.jvm.internal.j.e(file, "file");
                        f fVar = new f(file);
                        priorityQueue2.add(fVar);
                        n0.a aVar2 = n0.f8195e;
                        LoggingBehavior loggingBehavior2 = LoggingBehavior.CACHE;
                        String TAG2 = f8036j;
                        kotlin.jvm.internal.j.e(TAG2, "TAG");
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
                    if (length <= this.f8039b.a() && j10 <= this.f8039b.b()) {
                        ReentrantLock reentrantLock2 = this.f8043f;
                        reentrantLock2.lock();
                        try {
                            this.f8042e = false;
                            this.f8044g.signalAll();
                            z7.m mVar2 = z7.m.f18844a;
                            return;
                        } finally {
                            reentrantLock2.unlock();
                        }
                    }
                    File fileB = ((f) priorityQueue.remove()).b();
                    n0.a aVar3 = n0.f8195e;
                    LoggingBehavior loggingBehavior3 = LoggingBehavior.CACHE;
                    String TAG3 = f8036j;
                    kotlin.jvm.internal.j.e(TAG3, "TAG");
                    aVar3.b(loggingBehavior3, TAG3, "  trim removing " + fileB.getName());
                    length -= fileB.length();
                    j10 += -1;
                    fileB.delete();
                }
            } catch (Throwable th) {
                ReentrantLock reentrantLock3 = this.f8043f;
                reentrantLock3.lock();
                try {
                    this.f8042e = false;
                    this.f8044g.signalAll();
                    z7.m mVar3 = z7.m.f18844a;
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
        kotlin.jvm.internal.j.f(key, "key");
        File file = this.f8040c;
        String strO0 = y0.o0(key);
        kotlin.jvm.internal.j.c(strO0);
        File file2 = new File(file, strO0);
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file2), UserMetadata.MAX_INTERNAL_KEY_SIZE);
            try {
                JSONObject jSONObjectA = h.f8058a.a(bufferedInputStream);
                if (jSONObjectA == null) {
                    bufferedInputStream.close();
                    return null;
                }
                if (!kotlin.jvm.internal.j.a(jSONObjectA.optString("key"), key)) {
                    bufferedInputStream.close();
                    return null;
                }
                String strA = k0.a(jSONObjectA, "tag");
                if (str != null && !kotlin.jvm.internal.j.a(str, strA)) {
                    bufferedInputStream.close();
                    return null;
                }
                long time = new Date().getTime();
                n0.a aVar = n0.f8195e;
                LoggingBehavior loggingBehavior = LoggingBehavior.CACHE;
                String TAG = f8036j;
                kotlin.jvm.internal.j.e(TAG, "TAG");
                aVar.b(loggingBehavior, TAG, "Setting lastModified to " + Long.valueOf(time) + " for " + file2.getName());
                file2.setLastModified(time);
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
        kotlin.jvm.internal.j.f(key, "key");
        kotlin.jvm.internal.j.f(input, "input");
        return new d(input, j(this, key, null, 2, null));
    }

    public final OutputStream i(String key, String str) throws IOException {
        kotlin.jvm.internal.j.f(key, "key");
        File fileH = a.f8046a.h(this.f8040c);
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
                    if (!y0.e0(str)) {
                        jSONObject.put("tag", str);
                    }
                    h.f8058a.b(bufferedOutputStream, jSONObject);
                    return bufferedOutputStream;
                } catch (JSONException e10) {
                    n0.a aVar = n0.f8195e;
                    LoggingBehavior loggingBehavior = LoggingBehavior.CACHE;
                    String TAG = f8036j;
                    kotlin.jvm.internal.j.e(TAG, "TAG");
                    aVar.a(loggingBehavior, 5, TAG, "Error creating JSON header for cache file: " + e10);
                    throw new IOException(e10.getMessage());
                }
            } catch (Throwable th) {
                bufferedOutputStream.close();
                throw th;
            }
        } catch (FileNotFoundException e11) {
            n0.a aVar2 = n0.f8195e;
            LoggingBehavior loggingBehavior2 = LoggingBehavior.CACHE;
            String TAG2 = f8036j;
            kotlin.jvm.internal.j.e(TAG2, "TAG");
            aVar2.a(loggingBehavior2, 5, TAG2, "Error creating buffer output stream: " + e11);
            throw new IOException(e11.getMessage());
        }
    }

    public String toString() {
        return "{FileLruCache: tag:" + this.f8038a + " file:" + this.f8040c.getName() + '}';
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class d extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InputStream f8051a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final OutputStream f8052c;

        public d(InputStream input, OutputStream output) {
            kotlin.jvm.internal.j.f(input, "input");
            kotlin.jvm.internal.j.f(output, "output");
            this.f8051a = input;
            this.f8052c = output;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f8051a.available();
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            try {
                this.f8051a.close();
            } finally {
                this.f8052c.close();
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
            kotlin.jvm.internal.j.f(buffer, "buffer");
            int i10 = this.f8051a.read(buffer);
            if (i10 > 0) {
                this.f8052c.write(buffer, 0, i10);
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
            int i10 = this.f8051a.read();
            if (i10 >= 0) {
                this.f8052c.write(i10);
            }
            return i10;
        }

        @Override // java.io.InputStream
        public int read(byte[] buffer, int i10, int i11) throws IOException {
            kotlin.jvm.internal.j.f(buffer, "buffer");
            int i12 = this.f8051a.read(buffer, i10, i11);
            if (i12 > 0) {
                this.f8052c.write(buffer, i10, i12);
            }
            return i12;
        }
    }
}
