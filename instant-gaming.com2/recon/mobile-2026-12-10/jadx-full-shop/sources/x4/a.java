package x4;

import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import com.google.firebase.encoders.proto.AtProtobuf;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Configurator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Configurator f18187a = new a();

    /* JADX INFO: renamed from: x4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class C0269a implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0269a f18188a = new C0269a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f18189b = FieldDescriptor.builder("window").withProperty(AtProtobuf.builder().tag(1).build()).build();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f18190c = FieldDescriptor.builder("logSourceMetrics").withProperty(AtProtobuf.builder().tag(2).build()).build();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f18191d = FieldDescriptor.builder("globalMetrics").withProperty(AtProtobuf.builder().tag(3).build()).build();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f18192e = FieldDescriptor.builder("appNamespace").withProperty(AtProtobuf.builder().tag(4).build()).build();

        private C0269a() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(a5.a aVar, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f18189b, aVar.d());
            objectEncoderContext.add(f18190c, aVar.c());
            objectEncoderContext.add(f18191d, aVar.b());
            objectEncoderContext.add(f18192e, aVar.a());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class b implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f18193a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f18194b = FieldDescriptor.builder("storageMetrics").withProperty(AtProtobuf.builder().tag(1).build()).build();

        private b() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(a5.b bVar, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f18194b, bVar.a());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class c implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f18195a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f18196b = FieldDescriptor.builder("eventsDroppedCount").withProperty(AtProtobuf.builder().tag(1).build()).build();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f18197c = FieldDescriptor.builder("reason").withProperty(AtProtobuf.builder().tag(3).build()).build();

        private c() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(LogEventDropped logEventDropped, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f18196b, logEventDropped.a());
            objectEncoderContext.add(f18197c, logEventDropped.b());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class d implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f18198a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f18199b = FieldDescriptor.builder("logSource").withProperty(AtProtobuf.builder().tag(1).build()).build();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f18200c = FieldDescriptor.builder("logEventDropped").withProperty(AtProtobuf.builder().tag(2).build()).build();

        private d() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(a5.c cVar, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f18199b, cVar.b());
            objectEncoderContext.add(f18200c, cVar.a());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class e implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f18201a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f18202b = FieldDescriptor.of("clientMetrics");

        private e() {
        }

        public void a(m mVar, ObjectEncoderContext objectEncoderContext) {
            throw null;
        }

        @Override // com.google.firebase.encoders.Encoder
        public /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
            android.support.v4.media.a.a(obj);
            a(null, objectEncoderContext);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class f implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f18203a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f18204b = FieldDescriptor.builder("currentCacheSizeBytes").withProperty(AtProtobuf.builder().tag(1).build()).build();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f18205c = FieldDescriptor.builder("maxCacheSizeBytes").withProperty(AtProtobuf.builder().tag(2).build()).build();

        private f() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(a5.d dVar, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f18204b, dVar.a());
            objectEncoderContext.add(f18205c, dVar.b());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class g implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final g f18206a = new g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f18207b = FieldDescriptor.builder("startMs").withProperty(AtProtobuf.builder().tag(1).build()).build();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f18208c = FieldDescriptor.builder("endMs").withProperty(AtProtobuf.builder().tag(2).build()).build();

        private g() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(a5.e eVar, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f18207b, eVar.b());
            objectEncoderContext.add(f18208c, eVar.a());
        }
    }

    private a() {
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig encoderConfig) {
        encoderConfig.registerEncoder(m.class, e.f18201a);
        encoderConfig.registerEncoder(a5.a.class, C0269a.f18188a);
        encoderConfig.registerEncoder(a5.e.class, g.f18206a);
        encoderConfig.registerEncoder(a5.c.class, d.f18198a);
        encoderConfig.registerEncoder(LogEventDropped.class, c.f18195a);
        encoderConfig.registerEncoder(a5.b.class, b.f18193a);
        encoderConfig.registerEncoder(a5.d.class, f.f18203a);
    }
}
