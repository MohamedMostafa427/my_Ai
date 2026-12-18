package s2;

import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f17254a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f17255c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final File f17256e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final File f17257h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f17258i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f17259j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f17260k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Writer f17262m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f17264o;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f17261l = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final LinkedHashMap f17263n = new LinkedHashMap(0, 0.75f, true);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f17265p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final ThreadPoolExecutor f17266q = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Callable f17267r = new CallableC0243a();

    /* JADX INFO: renamed from: s2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class CallableC0243a implements Callable {
        CallableC0243a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (a.this) {
                try {
                    if (a.this.f17262m == null) {
                        return null;
                    }
                    a.this.u0();
                    if (a.this.Z()) {
                        a.this.j0();
                        a.this.f17264o = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class b implements ThreadFactory {
        private b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }

        /* synthetic */ b(CallableC0243a callableC0243a) {
            this();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f17269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean[] f17270b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f17271c;

        /* synthetic */ c(a aVar, d dVar, CallableC0243a callableC0243a) {
            this(dVar);
        }

        public void a() {
            a.this.y(this, false);
        }

        public void b() {
            if (this.f17271c) {
                return;
            }
            try {
                a();
            } catch (IOException unused) {
            }
        }

        public void e() {
            a.this.y(this, true);
            this.f17271c = true;
        }

        public File f(int i10) {
            File fileK;
            synchronized (a.this) {
                try {
                    if (this.f17269a.f17278f != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f17269a.f17277e) {
                        this.f17270b[i10] = true;
                    }
                    fileK = this.f17269a.k(i10);
                    a.this.f17254a.mkdirs();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return fileK;
        }

        private c(d dVar) {
            this.f17269a = dVar;
            this.f17270b = dVar.f17277e ? null : new boolean[a.this.f17260k];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f17273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f17274b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        File[] f17275c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        File[] f17276d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f17277e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private c f17278f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f17279g;

        /* synthetic */ d(a aVar, String str, CallableC0243a callableC0243a) {
            this(str);
        }

        private IOException m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(String[] strArr) throws IOException {
            if (strArr.length != a.this.f17260k) {
                throw m(strArr);
            }
            for (int i10 = 0; i10 < strArr.length; i10++) {
                try {
                    this.f17274b[i10] = Long.parseLong(strArr[i10]);
                } catch (NumberFormatException unused) {
                    throw m(strArr);
                }
            }
        }

        public File j(int i10) {
            return this.f17275c[i10];
        }

        public File k(int i10) {
            return this.f17276d[i10];
        }

        public String l() {
            StringBuilder sb = new StringBuilder();
            for (long j10 : this.f17274b) {
                sb.append(' ');
                sb.append(j10);
            }
            return sb.toString();
        }

        private d(String str) {
            this.f17273a = str;
            this.f17274b = new long[a.this.f17260k];
            this.f17275c = new File[a.this.f17260k];
            this.f17276d = new File[a.this.f17260k];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i10 = 0; i10 < a.this.f17260k; i10++) {
                sb.append(i10);
                this.f17275c[i10] = new File(a.this.f17254a, sb.toString());
                sb.append(".tmp");
                this.f17276d[i10] = new File(a.this.f17254a, sb.toString());
                sb.setLength(length);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f17281a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f17282b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long[] f17283c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final File[] f17284d;

        /* synthetic */ e(a aVar, String str, long j10, File[] fileArr, long[] jArr, CallableC0243a callableC0243a) {
            this(str, j10, fileArr, jArr);
        }

        public File a(int i10) {
            return this.f17284d[i10];
        }

        private e(String str, long j10, File[] fileArr, long[] jArr) {
            this.f17281a = str;
            this.f17282b = j10;
            this.f17284d = fileArr;
            this.f17283c = jArr;
        }
    }

    private a(File file, int i10, int i11, long j10) {
        this.f17254a = file;
        this.f17258i = i10;
        this.f17255c = new File(file, "journal");
        this.f17256e = new File(file, "journal.tmp");
        this.f17257h = new File(file, "journal.bkp");
        this.f17260k = i11;
        this.f17259j = j10;
    }

    private static void E(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private synchronized c J(String str, long j10) {
        p();
        d dVar = (d) this.f17263n.get(str);
        CallableC0243a callableC0243a = null;
        if (j10 != -1 && (dVar == null || dVar.f17279g != j10)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, callableC0243a);
            this.f17263n.put(str, dVar);
        } else if (dVar.f17278f != null) {
            return null;
        }
        c cVar = new c(this, dVar, callableC0243a);
        dVar.f17278f = cVar;
        this.f17262m.append((CharSequence) "DIRTY");
        this.f17262m.append(' ');
        this.f17262m.append((CharSequence) str);
        this.f17262m.append('\n');
        U(this.f17262m);
        return cVar;
    }

    private static void U(Writer writer) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Z() {
        int i10 = this.f17264o;
        return i10 >= 2000 && i10 >= this.f17263n.size();
    }

    public static a c0(File file, int i10, int i11, long j10) throws IOException {
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                s0(file2, file3, false);
            }
        }
        a aVar = new a(file, i10, i11, j10);
        if (aVar.f17255c.exists()) {
            try {
                aVar.f0();
                aVar.d0();
                return aVar;
            } catch (IOException e10) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e10.getMessage() + ", removing");
                aVar.z();
            }
        }
        file.mkdirs();
        a aVar2 = new a(file, i10, i11, j10);
        aVar2.j0();
        return aVar2;
    }

    private void d0() throws IOException {
        E(this.f17256e);
        Iterator it = this.f17263n.values().iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            int i10 = 0;
            if (dVar.f17278f == null) {
                while (i10 < this.f17260k) {
                    this.f17261l += dVar.f17274b[i10];
                    i10++;
                }
            } else {
                dVar.f17278f = null;
                while (i10 < this.f17260k) {
                    E(dVar.j(i10));
                    E(dVar.k(i10));
                    i10++;
                }
                it.remove();
            }
        }
    }

    private void f0() {
        s2.b bVar = new s2.b(new FileInputStream(this.f17255c), s2.c.f17292a);
        try {
            String strE = bVar.e();
            String strE2 = bVar.e();
            String strE3 = bVar.e();
            String strE4 = bVar.e();
            String strE5 = bVar.e();
            if (!"libcore.io.DiskLruCache".equals(strE) || !"1".equals(strE2) || !Integer.toString(this.f17258i).equals(strE3) || !Integer.toString(this.f17260k).equals(strE4) || !"".equals(strE5)) {
                throw new IOException("unexpected journal header: [" + strE + ", " + strE2 + ", " + strE4 + ", " + strE5 + "]");
            }
            int i10 = 0;
            while (true) {
                try {
                    i0(bVar.e());
                    i10++;
                } catch (EOFException unused) {
                    this.f17264o = i10 - this.f17263n.size();
                    if (bVar.d()) {
                        j0();
                    } else {
                        this.f17262m = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f17255c, true), s2.c.f17292a));
                    }
                    s2.c.a(bVar);
                    return;
                }
            }
        } catch (Throwable th) {
            s2.c.a(bVar);
            throw th;
        }
    }

    private void i0(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i10 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i10);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i10);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.f17263n.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iIndexOf2);
        }
        d dVar = (d) this.f17263n.get(strSubstring);
        CallableC0243a callableC0243a = null;
        if (dVar == null) {
            dVar = new d(this, strSubstring, callableC0243a);
            this.f17263n.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            dVar.f17277e = true;
            dVar.f17278f = null;
            dVar.n(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            dVar.f17278f = new c(this, dVar, callableC0243a);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void j0() {
        try {
            Writer writer = this.f17262m;
            if (writer != null) {
                x(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f17256e), s2.c.f17292a));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f17258i));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f17260k));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (d dVar : this.f17263n.values()) {
                    if (dVar.f17278f != null) {
                        bufferedWriter.write("DIRTY " + dVar.f17273a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + dVar.f17273a + dVar.l() + '\n');
                    }
                }
                x(bufferedWriter);
                if (this.f17255c.exists()) {
                    s0(this.f17255c, this.f17257h, true);
                }
                s0(this.f17256e, this.f17255c, false);
                this.f17257h.delete();
                this.f17262m = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f17255c, true), s2.c.f17292a));
            } catch (Throwable th) {
                x(bufferedWriter);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private void p() {
        if (this.f17262m == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    private static void s0(File file, File file2, boolean z10) throws IOException {
        if (z10) {
            E(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u0() {
        while (this.f17261l > this.f17259j) {
            q0((String) ((Map.Entry) this.f17263n.entrySet().iterator().next()).getKey());
        }
    }

    private static void x(Writer writer) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void y(c cVar, boolean z10) {
        d dVar = cVar.f17269a;
        if (dVar.f17278f != cVar) {
            throw new IllegalStateException();
        }
        if (z10 && !dVar.f17277e) {
            for (int i10 = 0; i10 < this.f17260k; i10++) {
                if (!cVar.f17270b[i10]) {
                    cVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i10);
                }
                if (!dVar.k(i10).exists()) {
                    cVar.a();
                    return;
                }
            }
        }
        for (int i11 = 0; i11 < this.f17260k; i11++) {
            File fileK = dVar.k(i11);
            if (!z10) {
                E(fileK);
            } else if (fileK.exists()) {
                File fileJ = dVar.j(i11);
                fileK.renameTo(fileJ);
                long j10 = dVar.f17274b[i11];
                long length = fileJ.length();
                dVar.f17274b[i11] = length;
                this.f17261l = (this.f17261l - j10) + length;
            }
        }
        this.f17264o++;
        dVar.f17278f = null;
        if (dVar.f17277e || z10) {
            dVar.f17277e = true;
            this.f17262m.append((CharSequence) "CLEAN");
            this.f17262m.append(' ');
            this.f17262m.append((CharSequence) dVar.f17273a);
            this.f17262m.append((CharSequence) dVar.l());
            this.f17262m.append('\n');
            if (z10) {
                long j11 = this.f17265p;
                this.f17265p = 1 + j11;
                dVar.f17279g = j11;
            }
        } else {
            this.f17263n.remove(dVar.f17273a);
            this.f17262m.append((CharSequence) "REMOVE");
            this.f17262m.append(' ');
            this.f17262m.append((CharSequence) dVar.f17273a);
            this.f17262m.append('\n');
        }
        U(this.f17262m);
        if (this.f17261l > this.f17259j || Z()) {
            this.f17266q.submit(this.f17267r);
        }
    }

    public c F(String str) {
        return J(str, -1L);
    }

    public synchronized e V(String str) throws Throwable {
        Throwable th;
        try {
            try {
                p();
                d dVar = (d) this.f17263n.get(str);
                if (dVar == null) {
                    return null;
                }
                if (!dVar.f17277e) {
                    return null;
                }
                for (File file : dVar.f17275c) {
                    try {
                        if (!file.exists()) {
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                this.f17264o++;
                this.f17262m.append((CharSequence) "READ");
                this.f17262m.append(' ');
                this.f17262m.append((CharSequence) str);
                this.f17262m.append('\n');
                if (Z()) {
                    this.f17266q.submit(this.f17267r);
                }
                return new e(this, str, dVar.f17279g, dVar.f17275c, dVar.f17274b, null);
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
        }
        throw th;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.f17262m == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.f17263n.values());
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                d dVar = (d) obj;
                if (dVar.f17278f != null) {
                    dVar.f17278f.a();
                }
            }
            u0();
            x(this.f17262m);
            this.f17262m = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean q0(String str) {
        try {
            p();
            d dVar = (d) this.f17263n.get(str);
            if (dVar != null && dVar.f17278f == null) {
                for (int i10 = 0; i10 < this.f17260k; i10++) {
                    File fileJ = dVar.j(i10);
                    if (fileJ.exists() && !fileJ.delete()) {
                        throw new IOException("failed to delete " + fileJ);
                    }
                    this.f17261l -= dVar.f17274b[i10];
                    dVar.f17274b[i10] = 0;
                }
                this.f17264o++;
                this.f17262m.append((CharSequence) "REMOVE");
                this.f17262m.append(' ');
                this.f17262m.append((CharSequence) str);
                this.f17262m.append('\n');
                this.f17263n.remove(str);
                if (Z()) {
                    this.f17266q.submit(this.f17267r);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void z() throws IOException {
        close();
        s2.c.b(this.f17254a);
    }
}
