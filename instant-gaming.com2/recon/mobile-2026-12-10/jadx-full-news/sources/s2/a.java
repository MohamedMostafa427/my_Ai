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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f17238a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f17239c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final File f17240e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final File f17241h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f17242i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f17243j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f17244k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Writer f17246m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f17248o;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f17245l = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final LinkedHashMap f17247n = new LinkedHashMap(0, 0.75f, true);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f17249p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final ThreadPoolExecutor f17250q = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Callable f17251r = new CallableC0242a();

    /* JADX INFO: renamed from: s2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class CallableC0242a implements Callable {
        CallableC0242a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (a.this) {
                try {
                    if (a.this.f17246m == null) {
                        return null;
                    }
                    a.this.u0();
                    if (a.this.Z()) {
                        a.this.j0();
                        a.this.f17248o = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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

        /* synthetic */ b(CallableC0242a callableC0242a) {
            this();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f17253a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean[] f17254b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f17255c;

        /* synthetic */ c(a aVar, d dVar, CallableC0242a callableC0242a) {
            this(dVar);
        }

        public void a() {
            a.this.y(this, false);
        }

        public void b() {
            if (this.f17255c) {
                return;
            }
            try {
                a();
            } catch (IOException unused) {
            }
        }

        public void e() {
            a.this.y(this, true);
            this.f17255c = true;
        }

        public File f(int i10) {
            File fileK;
            synchronized (a.this) {
                try {
                    if (this.f17253a.f17262f != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f17253a.f17261e) {
                        this.f17254b[i10] = true;
                    }
                    fileK = this.f17253a.k(i10);
                    a.this.f17238a.mkdirs();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return fileK;
        }

        private c(d dVar) {
            this.f17253a = dVar;
            this.f17254b = dVar.f17261e ? null : new boolean[a.this.f17244k];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f17257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f17258b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        File[] f17259c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        File[] f17260d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f17261e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private c f17262f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f17263g;

        /* synthetic */ d(a aVar, String str, CallableC0242a callableC0242a) {
            this(str);
        }

        private IOException m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(String[] strArr) throws IOException {
            if (strArr.length != a.this.f17244k) {
                throw m(strArr);
            }
            for (int i10 = 0; i10 < strArr.length; i10++) {
                try {
                    this.f17258b[i10] = Long.parseLong(strArr[i10]);
                } catch (NumberFormatException unused) {
                    throw m(strArr);
                }
            }
        }

        public File j(int i10) {
            return this.f17259c[i10];
        }

        public File k(int i10) {
            return this.f17260d[i10];
        }

        public String l() {
            StringBuilder sb = new StringBuilder();
            for (long j10 : this.f17258b) {
                sb.append(' ');
                sb.append(j10);
            }
            return sb.toString();
        }

        private d(String str) {
            this.f17257a = str;
            this.f17258b = new long[a.this.f17244k];
            this.f17259c = new File[a.this.f17244k];
            this.f17260d = new File[a.this.f17244k];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i10 = 0; i10 < a.this.f17244k; i10++) {
                sb.append(i10);
                this.f17259c[i10] = new File(a.this.f17238a, sb.toString());
                sb.append(".tmp");
                this.f17260d[i10] = new File(a.this.f17238a, sb.toString());
                sb.setLength(length);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f17265a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f17266b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long[] f17267c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final File[] f17268d;

        /* synthetic */ e(a aVar, String str, long j10, File[] fileArr, long[] jArr, CallableC0242a callableC0242a) {
            this(str, j10, fileArr, jArr);
        }

        public File a(int i10) {
            return this.f17268d[i10];
        }

        private e(String str, long j10, File[] fileArr, long[] jArr) {
            this.f17265a = str;
            this.f17266b = j10;
            this.f17268d = fileArr;
            this.f17267c = jArr;
        }
    }

    private a(File file, int i10, int i11, long j10) {
        this.f17238a = file;
        this.f17242i = i10;
        this.f17239c = new File(file, "journal");
        this.f17240e = new File(file, "journal.tmp");
        this.f17241h = new File(file, "journal.bkp");
        this.f17244k = i11;
        this.f17243j = j10;
    }

    private static void E(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private synchronized c J(String str, long j10) {
        p();
        d dVar = (d) this.f17247n.get(str);
        CallableC0242a callableC0242a = null;
        if (j10 != -1 && (dVar == null || dVar.f17263g != j10)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, callableC0242a);
            this.f17247n.put(str, dVar);
        } else if (dVar.f17262f != null) {
            return null;
        }
        c cVar = new c(this, dVar, callableC0242a);
        dVar.f17262f = cVar;
        this.f17246m.append((CharSequence) "DIRTY");
        this.f17246m.append(' ');
        this.f17246m.append((CharSequence) str);
        this.f17246m.append('\n');
        U(this.f17246m);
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
        int i10 = this.f17248o;
        return i10 >= 2000 && i10 >= this.f17247n.size();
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
        if (aVar.f17239c.exists()) {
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
        E(this.f17240e);
        Iterator it = this.f17247n.values().iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            int i10 = 0;
            if (dVar.f17262f == null) {
                while (i10 < this.f17244k) {
                    this.f17245l += dVar.f17258b[i10];
                    i10++;
                }
            } else {
                dVar.f17262f = null;
                while (i10 < this.f17244k) {
                    E(dVar.j(i10));
                    E(dVar.k(i10));
                    i10++;
                }
                it.remove();
            }
        }
    }

    private void f0() {
        s2.b bVar = new s2.b(new FileInputStream(this.f17239c), s2.c.f17276a);
        try {
            String strE = bVar.e();
            String strE2 = bVar.e();
            String strE3 = bVar.e();
            String strE4 = bVar.e();
            String strE5 = bVar.e();
            if (!"libcore.io.DiskLruCache".equals(strE) || !"1".equals(strE2) || !Integer.toString(this.f17242i).equals(strE3) || !Integer.toString(this.f17244k).equals(strE4) || !"".equals(strE5)) {
                throw new IOException("unexpected journal header: [" + strE + ", " + strE2 + ", " + strE4 + ", " + strE5 + "]");
            }
            int i10 = 0;
            while (true) {
                try {
                    i0(bVar.e());
                    i10++;
                } catch (EOFException unused) {
                    this.f17248o = i10 - this.f17247n.size();
                    if (bVar.d()) {
                        j0();
                    } else {
                        this.f17246m = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f17239c, true), s2.c.f17276a));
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
                this.f17247n.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iIndexOf2);
        }
        d dVar = (d) this.f17247n.get(strSubstring);
        CallableC0242a callableC0242a = null;
        if (dVar == null) {
            dVar = new d(this, strSubstring, callableC0242a);
            this.f17247n.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            dVar.f17261e = true;
            dVar.f17262f = null;
            dVar.n(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            dVar.f17262f = new c(this, dVar, callableC0242a);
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
            Writer writer = this.f17246m;
            if (writer != null) {
                x(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f17240e), s2.c.f17276a));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f17242i));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f17244k));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (d dVar : this.f17247n.values()) {
                    if (dVar.f17262f != null) {
                        bufferedWriter.write("DIRTY " + dVar.f17257a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + dVar.f17257a + dVar.l() + '\n');
                    }
                }
                x(bufferedWriter);
                if (this.f17239c.exists()) {
                    s0(this.f17239c, this.f17241h, true);
                }
                s0(this.f17240e, this.f17239c, false);
                this.f17241h.delete();
                this.f17246m = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f17239c, true), s2.c.f17276a));
            } catch (Throwable th) {
                x(bufferedWriter);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private void p() {
        if (this.f17246m == null) {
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
        while (this.f17245l > this.f17243j) {
            q0((String) ((Map.Entry) this.f17247n.entrySet().iterator().next()).getKey());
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
        d dVar = cVar.f17253a;
        if (dVar.f17262f != cVar) {
            throw new IllegalStateException();
        }
        if (z10 && !dVar.f17261e) {
            for (int i10 = 0; i10 < this.f17244k; i10++) {
                if (!cVar.f17254b[i10]) {
                    cVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i10);
                }
                if (!dVar.k(i10).exists()) {
                    cVar.a();
                    return;
                }
            }
        }
        for (int i11 = 0; i11 < this.f17244k; i11++) {
            File fileK = dVar.k(i11);
            if (!z10) {
                E(fileK);
            } else if (fileK.exists()) {
                File fileJ = dVar.j(i11);
                fileK.renameTo(fileJ);
                long j10 = dVar.f17258b[i11];
                long length = fileJ.length();
                dVar.f17258b[i11] = length;
                this.f17245l = (this.f17245l - j10) + length;
            }
        }
        this.f17248o++;
        dVar.f17262f = null;
        if (dVar.f17261e || z10) {
            dVar.f17261e = true;
            this.f17246m.append((CharSequence) "CLEAN");
            this.f17246m.append(' ');
            this.f17246m.append((CharSequence) dVar.f17257a);
            this.f17246m.append((CharSequence) dVar.l());
            this.f17246m.append('\n');
            if (z10) {
                long j11 = this.f17249p;
                this.f17249p = 1 + j11;
                dVar.f17263g = j11;
            }
        } else {
            this.f17247n.remove(dVar.f17257a);
            this.f17246m.append((CharSequence) "REMOVE");
            this.f17246m.append(' ');
            this.f17246m.append((CharSequence) dVar.f17257a);
            this.f17246m.append('\n');
        }
        U(this.f17246m);
        if (this.f17245l > this.f17243j || Z()) {
            this.f17250q.submit(this.f17251r);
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
                d dVar = (d) this.f17247n.get(str);
                if (dVar == null) {
                    return null;
                }
                if (!dVar.f17261e) {
                    return null;
                }
                for (File file : dVar.f17259c) {
                    try {
                        if (!file.exists()) {
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                this.f17248o++;
                this.f17246m.append((CharSequence) "READ");
                this.f17246m.append(' ');
                this.f17246m.append((CharSequence) str);
                this.f17246m.append('\n');
                if (Z()) {
                    this.f17250q.submit(this.f17251r);
                }
                return new e(this, str, dVar.f17263g, dVar.f17259c, dVar.f17258b, null);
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
            if (this.f17246m == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.f17247n.values());
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                d dVar = (d) obj;
                if (dVar.f17262f != null) {
                    dVar.f17262f.a();
                }
            }
            u0();
            x(this.f17246m);
            this.f17246m = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean q0(String str) {
        try {
            p();
            d dVar = (d) this.f17247n.get(str);
            if (dVar != null && dVar.f17262f == null) {
                for (int i10 = 0; i10 < this.f17244k; i10++) {
                    File fileJ = dVar.j(i10);
                    if (fileJ.exists() && !fileJ.delete()) {
                        throw new IOException("failed to delete " + fileJ);
                    }
                    this.f17245l -= dVar.f17258b[i10];
                    dVar.f17258b[i10] = 0;
                }
                this.f17248o++;
                this.f17246m.append((CharSequence) "REMOVE");
                this.f17246m.append(' ');
                this.f17246m.append((CharSequence) str);
                this.f17246m.append('\n');
                this.f17247n.remove(str);
                if (Z()) {
                    this.f17250q.submit(this.f17251r);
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
        s2.c.b(this.f17238a);
    }
}
