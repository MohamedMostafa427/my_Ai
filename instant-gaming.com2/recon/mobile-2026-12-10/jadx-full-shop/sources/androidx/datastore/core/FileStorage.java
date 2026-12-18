package androidx.datastore.core;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class FileStorage implements w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f2959d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Set f2960e = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f2961f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f2962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m8.l f2963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m8.a f2964c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final Set a() {
            return FileStorage.f2960e;
        }

        public final Object b() {
            return FileStorage.f2961f;
        }

        private a() {
        }
    }

    public FileStorage(t serializer, m8.l coordinatorProducer, m8.a produceFile) {
        kotlin.jvm.internal.j.f(serializer, "serializer");
        kotlin.jvm.internal.j.f(coordinatorProducer, "coordinatorProducer");
        kotlin.jvm.internal.j.f(produceFile, "produceFile");
        this.f2962a = serializer;
        this.f2963b = coordinatorProducer;
        this.f2964c = produceFile;
    }

    @Override // androidx.datastore.core.w
    public x a() throws IOException {
        final File file = ((File) this.f2964c.invoke()).getCanonicalFile();
        synchronized (f2961f) {
            String path = file.getAbsolutePath();
            Set set = f2960e;
            if (set.contains(path)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + path + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
            kotlin.jvm.internal.j.e(path, "path");
            set.add(path);
        }
        kotlin.jvm.internal.j.e(file, "file");
        return new FileStorageConnection(file, this.f2962a, (m) this.f2963b.invoke(file), new m8.a() { // from class: androidx.datastore.core.FileStorage$createConnection$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final void a() {
                FileStorage.a aVar = FileStorage.f2959d;
                Object objB = aVar.b();
                File file2 = file;
                synchronized (objB) {
                    aVar.a().remove(file2.getAbsolutePath());
                    z7.m mVar = z7.m.f18844a;
                }
            }

            @Override // m8.a
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return z7.m.f18844a;
            }
        });
    }

    public /* synthetic */ FileStorage(t tVar, m8.l lVar, m8.a aVar, int i10, kotlin.jvm.internal.f fVar) {
        this(tVar, (i10 & 2) != 0 ? new m8.l() { // from class: androidx.datastore.core.FileStorage.1
            @Override // m8.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final m invoke(File it) {
                kotlin.jvm.internal.j.f(it, "it");
                return o.a(it);
            }
        } : lVar, aVar);
    }
}
