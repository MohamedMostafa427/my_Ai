package androidx.datastore.core;

import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class FileStorageConnection implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f2971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t f2972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f2973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m8.a f2974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f2975e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b9.a f2976f;

    public FileStorageConnection(File file, t serializer, m coordinator, m8.a onClose) {
        kotlin.jvm.internal.k.f(file, "file");
        kotlin.jvm.internal.k.f(serializer, "serializer");
        kotlin.jvm.internal.k.f(coordinator, "coordinator");
        kotlin.jvm.internal.k.f(onClose, "onClose");
        this.f2971a = file;
        this.f2972b = serializer;
        this.f2973c = coordinator;
        this.f2974d = onClose;
        this.f2975e = new AtomicBoolean(false);
        this.f2976f = b9.d.b(false, 1, null);
    }

    private final void f() {
        if (this.f2975e.get()) {
            throw new IllegalStateException("StorageConnection has already been disposed.");
        }
    }

    private final void g(File file) throws IOException {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (parentFile.isDirectory()) {
                return;
            }
            throw new IOException("Unable to create parent directories of " + file);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0075  */
    /* JADX WARN: Code duplicated, block: B:31:0x007b A[Catch: all -> 0x007c, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x007c, blocks: (B:31:0x007b, B:40:0x008c, B:39:0x0089, B:36:0x0084), top: B:52:0x0022, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0094  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [androidx.datastore.core.FileStorageConnection] */
    /* JADX WARN: Type inference failed for: r0v14, types: [androidx.datastore.core.FileStorageConnection] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.datastore.core.FileStorageConnection$readScope$1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.datastore.core.FileStorageConnection] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r8v0, types: [m8.q] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // androidx.datastore.core.x
    public Object a(m8.q qVar, e8.c cVar) throws Throwable {
        ?? fileStorageConnection$readScope$1;
        Throwable th;
        c cVar2;
        ?? r10;
        ?? r11;
        if (cVar instanceof FileStorageConnection$readScope$1) {
            FileStorageConnection$readScope$1 fileStorageConnection$readScope$2 = (FileStorageConnection$readScope$1) cVar;
            int i10 = fileStorageConnection$readScope$2.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                fileStorageConnection$readScope$2.label = i10 - RecyclerView.UNDEFINED_DURATION;
                fileStorageConnection$readScope$1 = fileStorageConnection$readScope$2;
            } else {
                fileStorageConnection$readScope$1 = new FileStorageConnection$readScope$1(this, cVar);
            }
        } else {
            fileStorageConnection$readScope$1 = new FileStorageConnection$readScope$1(this, cVar);
        }
        Object obj = fileStorageConnection$readScope$1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = fileStorageConnection$readScope$1.label;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                qVar = fileStorageConnection$readScope$1.Z$0;
                cVar2 = (c) fileStorageConnection$readScope$1.L$1;
                fileStorageConnection$readScope$1 = (FileStorageConnection) fileStorageConnection$readScope$1.L$0;
                try {
                    kotlin.d.b(obj);
                    r11 = fileStorageConnection$readScope$1;
                    r10 = qVar;
                    try {
                        cVar2.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (th == null) {
                        throw th;
                    }
                    if (r10 != 0) {
                        b9.a.C0094a.b(r11.f2976f, null, 1, null);
                    }
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        cVar2.close();
                    } catch (Throwable th4) {
                        z7.a.a(th, th4);
                    }
                    throw th;
                }
            }
            kotlin.d.b(obj);
            f();
            boolean zA = b9.a.C0094a.a(this.f2976f, null, 1, null);
            try {
                FileReadScope fileReadScope = new FileReadScope(this.f2971a, this.f2972b);
                try {
                    Boolean boolA = kotlin.coroutines.jvm.internal.a.a(zA);
                    fileStorageConnection$readScope$1.L$0 = this;
                    fileStorageConnection$readScope$1.L$1 = fileReadScope;
                    fileStorageConnection$readScope$1.Z$0 = zA;
                    fileStorageConnection$readScope$1.label = 1;
                    Object objInvoke = qVar.invoke(fileReadScope, boolA, fileStorageConnection$readScope$1);
                    if (objInvoke == objF) {
                        return objF;
                    }
                    obj = objInvoke;
                    r10 = zA;
                    r11 = this;
                    cVar2 = fileReadScope;
                    cVar2.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (r10 != 0) {
                        b9.a.C0094a.b(r11.f2976f, null, 1, null);
                    }
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    qVar = zA;
                    fileStorageConnection$readScope$1 = this;
                    cVar2 = fileReadScope;
                    cVar2.close();
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                qVar = zA;
                fileStorageConnection$readScope$1 = this;
                if (qVar != 0) {
                    b9.a.C0094a.b(fileStorageConnection$readScope$1.f2976f, null, 1, null);
                }
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            if (qVar != 0) {
                b9.a.C0094a.b(fileStorageConnection$readScope$1.f2976f, null, 1, null);
            }
            throw th;
        }
    }

    @Override // androidx.datastore.core.x
    public m b() {
        return this.f2973c;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00bb A[Catch: all -> 0x00f0, IOException -> 0x00f2, TRY_ENTER, TryCatch #0 {all -> 0x00f0, blocks: (B:35:0x00bb, B:37:0x00c1, B:40:0x00ca, B:41:0x00ef, B:46:0x00f5, B:49:0x00fd, B:58:0x010c, B:60:0x0112, B:61:0x0115, B:56:0x010a, B:55:0x0107, B:24:0x007a, B:25:0x0096), top: B:64:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00fd A[Catch: all -> 0x00f0, IOException -> 0x00f2, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00f0, blocks: (B:35:0x00bb, B:37:0x00c1, B:40:0x00ca, B:41:0x00ef, B:46:0x00f5, B:49:0x00fd, B:58:0x010c, B:60:0x0112, B:61:0x0115, B:56:0x010a, B:55:0x0107, B:24:0x007a, B:25:0x0096), top: B:64:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [b9.a, int] */
    @Override // androidx.datastore.core.x
    public Object c(m8.p pVar, e8.c cVar) throws Throwable {
        FileStorageConnection$writeScope$1 fileStorageConnection$writeScope$1;
        File file;
        FileStorageConnection fileStorageConnection;
        b9.a aVar;
        FileWriteScope fileWriteScope;
        Throwable th;
        c cVar2;
        File file2;
        FileStorageConnection fileStorageConnection2;
        if (cVar instanceof FileStorageConnection$writeScope$1) {
            fileStorageConnection$writeScope$1 = (FileStorageConnection$writeScope$1) cVar;
            int i10 = fileStorageConnection$writeScope$1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                fileStorageConnection$writeScope$1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                fileStorageConnection$writeScope$1 = new FileStorageConnection$writeScope$1(this, cVar);
            }
        } else {
            fileStorageConnection$writeScope$1 = new FileStorageConnection$writeScope$1(this, cVar);
        }
        Object obj = fileStorageConnection$writeScope$1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        ?? r10 = fileStorageConnection$writeScope$1.label;
        try {
            try {
                try {
                    try {
                        if (r10 == 0) {
                            kotlin.d.b(obj);
                            f();
                            g(this.f2971a);
                            b9.a aVar2 = this.f2976f;
                            fileStorageConnection$writeScope$1.L$0 = this;
                            fileStorageConnection$writeScope$1.L$1 = pVar;
                            fileStorageConnection$writeScope$1.L$2 = aVar2;
                            fileStorageConnection$writeScope$1.label = 1;
                            if (aVar2.f(null, fileStorageConnection$writeScope$1) != objF) {
                                fileStorageConnection = this;
                                aVar = aVar2;
                            }
                            return objF;
                        }
                        if (r10 != 1) {
                            if (r10 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            cVar2 = (c) fileStorageConnection$writeScope$1.L$3;
                            File file3 = (File) fileStorageConnection$writeScope$1.L$2;
                            aVar = (b9.a) fileStorageConnection$writeScope$1.L$1;
                            fileStorageConnection2 = (FileStorageConnection) fileStorageConnection$writeScope$1.L$0;
                            try {
                                kotlin.d.b(obj);
                                file2 = file3;
                                z7.m mVar = z7.m.f18828a;
                                try {
                                    cVar2.close();
                                    th = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                                if (th == null) {
                                    throw th;
                                }
                                if (file2.exists() && !j.a(file2, fileStorageConnection2.f2971a)) {
                                    throw new IOException("Unable to rename " + file2 + " to " + fileStorageConnection2.f2971a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                }
                                z7.m mVar2 = z7.m.f18828a;
                                aVar.e(null);
                                return z7.m.f18828a;
                            } catch (Throwable th3) {
                                th = th3;
                                try {
                                    cVar2.close();
                                } catch (Throwable th4) {
                                    z7.a.a(th, th4);
                                }
                                throw th;
                            }
                        }
                        b9.a aVar3 = (b9.a) fileStorageConnection$writeScope$1.L$2;
                        m8.p pVar2 = (m8.p) fileStorageConnection$writeScope$1.L$1;
                        fileStorageConnection = (FileStorageConnection) fileStorageConnection$writeScope$1.L$0;
                        kotlin.d.b(obj);
                        aVar = aVar3;
                        pVar = pVar2;
                        fileStorageConnection$writeScope$1.L$0 = fileStorageConnection;
                        fileStorageConnection$writeScope$1.L$1 = aVar;
                        fileStorageConnection$writeScope$1.L$2 = file;
                        fileStorageConnection$writeScope$1.L$3 = fileWriteScope;
                        fileStorageConnection$writeScope$1.label = 2;
                        if (pVar.invoke(fileWriteScope, fileStorageConnection$writeScope$1) != objF) {
                            file2 = file;
                            fileStorageConnection2 = fileStorageConnection;
                            cVar2 = fileWriteScope;
                            z7.m mVar3 = z7.m.f18828a;
                            cVar2.close();
                            th = null;
                            if (th == null) {
                                throw th;
                            }
                            if (file2.exists()) {
                                throw new IOException("Unable to rename " + file2 + " to " + fileStorageConnection2.f2971a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                            }
                            z7.m mVar4 = z7.m.f18828a;
                            aVar.e(null);
                            return z7.m.f18828a;
                        }
                        return objF;
                    } catch (Throwable th5) {
                        th = th5;
                        cVar2 = fileWriteScope;
                        cVar2.close();
                        throw th;
                    }
                    fileWriteScope = new FileWriteScope(file, fileStorageConnection.f2972b);
                } catch (IOException e10) {
                    e = e10;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(fileStorageConnection.f2971a.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                r10.e(null);
                throw th6;
            }
        } catch (IOException e11) {
            e = e11;
            file = objF;
        }
    }

    @Override // androidx.datastore.core.c
    public void close() {
        this.f2975e.set(true);
        this.f2974d.invoke();
    }
}
