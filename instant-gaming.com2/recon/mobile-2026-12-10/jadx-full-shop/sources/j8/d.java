package j8;

import com.google.android.gms.common.api.Api;
import java.io.File;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.io.AccessDeniedException;
import kotlin.io.FileWalkDirection;
import m8.l;
import m8.p;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements t8.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f14182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FileWalkDirection f14183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f14184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l f14185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p f14186e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f14187f;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static abstract class a extends c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(File rootDir) {
            super(rootDir);
            kotlin.jvm.internal.j.f(rootDir, "rootDir");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class b extends a8.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ArrayDeque f14188e;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        private final class a extends a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f14190b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private File[] f14191c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f14192d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f14193e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ b f14194f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, File rootDir) {
                super(rootDir);
                kotlin.jvm.internal.j.f(rootDir, "rootDir");
                this.f14194f = bVar;
            }

            @Override // j8.d.c
            public File b() {
                if (!this.f14193e && this.f14191c == null) {
                    l lVar = d.this.f14184c;
                    if (lVar != null && !((Boolean) lVar.invoke(a())).booleanValue()) {
                        return null;
                    }
                    File[] fileArrListFiles = a().listFiles();
                    this.f14191c = fileArrListFiles;
                    if (fileArrListFiles == null) {
                        p pVar = d.this.f14186e;
                        if (pVar != null) {
                            pVar.invoke(a(), new AccessDeniedException(a(), null, "Cannot list files in a directory", 2, null));
                        }
                        this.f14193e = true;
                    }
                }
                File[] fileArr = this.f14191c;
                if (fileArr != null) {
                    int i10 = this.f14192d;
                    kotlin.jvm.internal.j.c(fileArr);
                    if (i10 < fileArr.length) {
                        File[] fileArr2 = this.f14191c;
                        kotlin.jvm.internal.j.c(fileArr2);
                        int i11 = this.f14192d;
                        this.f14192d = i11 + 1;
                        return fileArr2[i11];
                    }
                }
                if (!this.f14190b) {
                    this.f14190b = true;
                    return a();
                }
                l lVar2 = d.this.f14185d;
                if (lVar2 != null) {
                    lVar2.invoke(a());
                }
                return null;
            }
        }

        /* JADX INFO: renamed from: j8.d$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        private final class C0189b extends c {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f14195b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ b f14196c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0189b(b bVar, File rootFile) {
                super(rootFile);
                kotlin.jvm.internal.j.f(rootFile, "rootFile");
                this.f14196c = bVar;
            }

            @Override // j8.d.c
            public File b() {
                if (this.f14195b) {
                    return null;
                }
                this.f14195b = true;
                return a();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        private final class c extends a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f14197b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private File[] f14198c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f14199d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ b f14200e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(b bVar, File rootDir) {
                super(rootDir);
                kotlin.jvm.internal.j.f(rootDir, "rootDir");
                this.f14200e = bVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:30:0x007e, code lost:
            
                if (r0.length == 0) goto L31;
             */
            @Override // j8.d.c
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public java.io.File b() {
                /*
                    r9 = this;
                    boolean r0 = r9.f14197b
                    r1 = 0
                    if (r0 != 0) goto L28
                    j8.d$b r0 = r9.f14200e
                    j8.d r0 = j8.d.this
                    m8.l r0 = j8.d.d(r0)
                    if (r0 == 0) goto L20
                    java.io.File r2 = r9.a()
                    java.lang.Object r0 = r0.invoke(r2)
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 != 0) goto L20
                    return r1
                L20:
                    r0 = 1
                    r9.f14197b = r0
                    java.io.File r0 = r9.a()
                    return r0
                L28:
                    java.io.File[] r0 = r9.f14198c
                    if (r0 == 0) goto L47
                    int r2 = r9.f14199d
                    kotlin.jvm.internal.j.c(r0)
                    int r0 = r0.length
                    if (r2 >= r0) goto L35
                    goto L47
                L35:
                    j8.d$b r0 = r9.f14200e
                    j8.d r0 = j8.d.this
                    m8.l r0 = j8.d.f(r0)
                    if (r0 == 0) goto L46
                    java.io.File r2 = r9.a()
                    r0.invoke(r2)
                L46:
                    return r1
                L47:
                    java.io.File[] r0 = r9.f14198c
                    if (r0 != 0) goto L92
                    java.io.File r0 = r9.a()
                    java.io.File[] r0 = r0.listFiles()
                    r9.f14198c = r0
                    if (r0 != 0) goto L76
                    j8.d$b r0 = r9.f14200e
                    j8.d r0 = j8.d.this
                    m8.p r0 = j8.d.e(r0)
                    if (r0 == 0) goto L76
                    java.io.File r2 = r9.a()
                    kotlin.io.AccessDeniedException r3 = new kotlin.io.AccessDeniedException
                    java.io.File r4 = r9.a()
                    r7 = 2
                    r8 = 0
                    r5 = 0
                    java.lang.String r6 = "Cannot list files in a directory"
                    r3.<init>(r4, r5, r6, r7, r8)
                    r0.invoke(r2, r3)
                L76:
                    java.io.File[] r0 = r9.f14198c
                    if (r0 == 0) goto L80
                    kotlin.jvm.internal.j.c(r0)
                    int r0 = r0.length
                    if (r0 != 0) goto L92
                L80:
                    j8.d$b r0 = r9.f14200e
                    j8.d r0 = j8.d.this
                    m8.l r0 = j8.d.f(r0)
                    if (r0 == 0) goto L91
                    java.io.File r2 = r9.a()
                    r0.invoke(r2)
                L91:
                    return r1
                L92:
                    java.io.File[] r0 = r9.f14198c
                    kotlin.jvm.internal.j.c(r0)
                    int r1 = r9.f14199d
                    int r2 = r1 + 1
                    r9.f14199d = r2
                    r0 = r0[r1]
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: j8.d.b.c.b():java.io.File");
            }
        }

        /* JADX INFO: renamed from: j8.d$b$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final /* synthetic */ class C0190d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f14201a;

            static {
                int[] iArr = new int[FileWalkDirection.values().length];
                try {
                    iArr[FileWalkDirection.TOP_DOWN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[FileWalkDirection.BOTTOM_UP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f14201a = iArr;
            }
        }

        public b() {
            ArrayDeque arrayDeque = new ArrayDeque();
            this.f14188e = arrayDeque;
            if (d.this.f14182a.isDirectory()) {
                arrayDeque.push(g(d.this.f14182a));
            } else if (d.this.f14182a.isFile()) {
                arrayDeque.push(new C0189b(this, d.this.f14182a));
            } else {
                c();
            }
        }

        private final a g(File file) {
            int i10 = C0190d.f14201a[d.this.f14183b.ordinal()];
            if (i10 == 1) {
                return new c(this, file);
            }
            if (i10 == 2) {
                return new a(this, file);
            }
            throw new NoWhenBranchMatchedException();
        }

        private final File h() {
            while (true) {
                c cVar = (c) this.f14188e.peek();
                if (cVar == null) {
                    return null;
                }
                File fileB = cVar.b();
                if (fileB == null) {
                    this.f14188e.pop();
                } else {
                    if (kotlin.jvm.internal.j.a(fileB, cVar.a()) || !fileB.isDirectory() || this.f14188e.size() >= d.this.f14187f) {
                        return fileB;
                    }
                    this.f14188e.push(g(fileB));
                }
            }
        }

        @Override // a8.b
        protected void b() {
            File fileH = h();
            if (fileH != null) {
                d(fileH);
            } else {
                c();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f14202a;

        public c(File root) {
            kotlin.jvm.internal.j.f(root, "root");
            this.f14202a = root;
        }

        public final File a() {
            return this.f14202a;
        }

        public abstract File b();
    }

    private d(File file, FileWalkDirection fileWalkDirection, l lVar, l lVar2, p pVar, int i10) {
        this.f14182a = file;
        this.f14183b = fileWalkDirection;
        this.f14184c = lVar;
        this.f14185d = lVar2;
        this.f14186e = pVar;
        this.f14187f = i10;
    }

    @Override // t8.f
    public Iterator iterator() {
        return new b();
    }

    /* synthetic */ d(File file, FileWalkDirection fileWalkDirection, l lVar, l lVar2, p pVar, int i10, int i11, kotlin.jvm.internal.f fVar) {
        this(file, (i11 & 2) != 0 ? FileWalkDirection.TOP_DOWN : fileWalkDirection, lVar, lVar2, pVar, (i11 & 32) != 0 ? Api.BaseClientBuilder.API_PRIORITY_OTHER : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(File start, FileWalkDirection direction) {
        this(start, direction, null, null, null, 0, 32, null);
        kotlin.jvm.internal.j.f(start, "start");
        kotlin.jvm.internal.j.f(direction, "direction");
    }
}
