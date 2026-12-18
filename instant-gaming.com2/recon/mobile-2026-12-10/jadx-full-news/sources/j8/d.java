package j8;

import com.google.android.gms.common.api.Api;
import java.io.File;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.io.AccessDeniedException;
import kotlin.io.FileWalkDirection;
import kotlin.jvm.internal.k;
import m8.l;
import m8.p;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements t8.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f14165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FileWalkDirection f14166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f14167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l f14168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p f14169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f14170f;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static abstract class a extends c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(File rootDir) {
            super(rootDir);
            k.f(rootDir, "rootDir");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private final class b extends a8.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ArrayDeque f14171e;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        private final class a extends a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f14173b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private File[] f14174c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f14175d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f14176e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ b f14177f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, File rootDir) {
                super(rootDir);
                k.f(rootDir, "rootDir");
                this.f14177f = bVar;
            }

            @Override // j8.d.c
            public File b() {
                if (!this.f14176e && this.f14174c == null) {
                    l lVar = d.this.f14167c;
                    if (lVar != null && !((Boolean) lVar.invoke(a())).booleanValue()) {
                        return null;
                    }
                    File[] fileArrListFiles = a().listFiles();
                    this.f14174c = fileArrListFiles;
                    if (fileArrListFiles == null) {
                        p pVar = d.this.f14169e;
                        if (pVar != null) {
                            pVar.invoke(a(), new AccessDeniedException(a(), null, "Cannot list files in a directory", 2, null));
                        }
                        this.f14176e = true;
                    }
                }
                File[] fileArr = this.f14174c;
                if (fileArr != null) {
                    int i10 = this.f14175d;
                    k.c(fileArr);
                    if (i10 < fileArr.length) {
                        File[] fileArr2 = this.f14174c;
                        k.c(fileArr2);
                        int i11 = this.f14175d;
                        this.f14175d = i11 + 1;
                        return fileArr2[i11];
                    }
                }
                if (!this.f14173b) {
                    this.f14173b = true;
                    return a();
                }
                l lVar2 = d.this.f14168d;
                if (lVar2 != null) {
                    lVar2.invoke(a());
                }
                return null;
            }
        }

        /* JADX INFO: renamed from: j8.d$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        private final class C0188b extends c {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f14178b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ b f14179c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0188b(b bVar, File rootFile) {
                super(rootFile);
                k.f(rootFile, "rootFile");
                this.f14179c = bVar;
            }

            @Override // j8.d.c
            public File b() {
                if (this.f14178b) {
                    return null;
                }
                this.f14178b = true;
                return a();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        private final class c extends a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f14180b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private File[] f14181c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f14182d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ b f14183e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(b bVar, File rootDir) {
                super(rootDir);
                k.f(rootDir, "rootDir");
                this.f14183e = bVar;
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
                    boolean r0 = r9.f14180b
                    r1 = 0
                    if (r0 != 0) goto L28
                    j8.d$b r0 = r9.f14183e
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
                    r9.f14180b = r0
                    java.io.File r0 = r9.a()
                    return r0
                L28:
                    java.io.File[] r0 = r9.f14181c
                    if (r0 == 0) goto L47
                    int r2 = r9.f14182d
                    kotlin.jvm.internal.k.c(r0)
                    int r0 = r0.length
                    if (r2 >= r0) goto L35
                    goto L47
                L35:
                    j8.d$b r0 = r9.f14183e
                    j8.d r0 = j8.d.this
                    m8.l r0 = j8.d.f(r0)
                    if (r0 == 0) goto L46
                    java.io.File r2 = r9.a()
                    r0.invoke(r2)
                L46:
                    return r1
                L47:
                    java.io.File[] r0 = r9.f14181c
                    if (r0 != 0) goto L92
                    java.io.File r0 = r9.a()
                    java.io.File[] r0 = r0.listFiles()
                    r9.f14181c = r0
                    if (r0 != 0) goto L76
                    j8.d$b r0 = r9.f14183e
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
                    java.io.File[] r0 = r9.f14181c
                    if (r0 == 0) goto L80
                    kotlin.jvm.internal.k.c(r0)
                    int r0 = r0.length
                    if (r0 != 0) goto L92
                L80:
                    j8.d$b r0 = r9.f14183e
                    j8.d r0 = j8.d.this
                    m8.l r0 = j8.d.f(r0)
                    if (r0 == 0) goto L91
                    java.io.File r2 = r9.a()
                    r0.invoke(r2)
                L91:
                    return r1
                L92:
                    java.io.File[] r0 = r9.f14181c
                    kotlin.jvm.internal.k.c(r0)
                    int r1 = r9.f14182d
                    int r2 = r1 + 1
                    r9.f14182d = r2
                    r0 = r0[r1]
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: j8.d.b.c.b():java.io.File");
            }
        }

        /* JADX INFO: renamed from: j8.d$b$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final /* synthetic */ class C0189d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f14184a;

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
                f14184a = iArr;
            }
        }

        public b() {
            ArrayDeque arrayDeque = new ArrayDeque();
            this.f14171e = arrayDeque;
            if (d.this.f14165a.isDirectory()) {
                arrayDeque.push(g(d.this.f14165a));
            } else if (d.this.f14165a.isFile()) {
                arrayDeque.push(new C0188b(this, d.this.f14165a));
            } else {
                c();
            }
        }

        private final a g(File file) {
            int i10 = C0189d.f14184a[d.this.f14166b.ordinal()];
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
                c cVar = (c) this.f14171e.peek();
                if (cVar == null) {
                    return null;
                }
                File fileB = cVar.b();
                if (fileB == null) {
                    this.f14171e.pop();
                } else {
                    if (k.a(fileB, cVar.a()) || !fileB.isDirectory() || this.f14171e.size() >= d.this.f14170f) {
                        return fileB;
                    }
                    this.f14171e.push(g(fileB));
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

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f14185a;

        public c(File root) {
            k.f(root, "root");
            this.f14185a = root;
        }

        public final File a() {
            return this.f14185a;
        }

        public abstract File b();
    }

    private d(File file, FileWalkDirection fileWalkDirection, l lVar, l lVar2, p pVar, int i10) {
        this.f14165a = file;
        this.f14166b = fileWalkDirection;
        this.f14167c = lVar;
        this.f14168d = lVar2;
        this.f14169e = pVar;
        this.f14170f = i10;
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
        k.f(start, "start");
        k.f(direction, "direction");
    }
}
