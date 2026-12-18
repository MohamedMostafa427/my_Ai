package x4;

import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import com.google.firebase.encoders.proto.AtProtobuf;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Configurator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Configurator f18171a = new a();

    /* JADX INFO: renamed from: x4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class C0268a implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0268a f18172a = new C0268a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f18173b = FieldDescriptor.builder("window").withProperty(AtProtobuf.builder().tag(1).build()).build();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f18174c = FieldDescriptor.builder("logSourceMetrics").withProperty(AtProtobuf.builder().tag(2).build()).build();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f18175d = FieldDescriptor.builder("globalMetrics").withProperty(AtProtobuf.builder().tag(3).build()).build();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f18176e = FieldDescriptor.builder("appNamespace").withProperty(AtProtobuf.builder().tag(4).build()).build();

        private C0268a() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(a5.a aVar, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f18173b, aVar.d());
            objectEncoderContext.add(f18174c, aVar.c());
            objectEncoderContext.add(f18175d, aVar.b());
            objectEncoderContext.add(f18176e, aVar.a());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class b implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f18177a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f18178b = FieldDescriptor.builder("storageMetrics").withProperty(AtProtobuf.builder().tag(1).build()).build();

        private b() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(a5.b bVar, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f18178b, bVar.a());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class c implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f18179a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f18180b = FieldDescriptor.builder("eventsDroppedCount").withProperty(AtProtobuf.builder().tag(1).build()).build();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f18181c = FieldDescriptor.builder("reason").withProperty(AtProtobuf.builder().tag(3).build()).build();

        private c() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(LogEventDropped logEventDropped, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f18180b, logEventDropped.a());
            objectEncoderContext.add(f18181c, logEventDropped.b());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class d implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f18182a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f18183b = FieldDescriptor.builder("logSource").withProperty(AtProtobuf.builder().tag(1).build()).build();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f18184c = FieldDescriptor.builder("logEventDropped").withProperty(AtProtobuf.builder().tag(2).build()).build();

        private d() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(a5.c cVar, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f18183b, cVar.b());
            objectEncoderContext.add(f18184c, cVar.a());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class e implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f18185a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f18186b = FieldDescriptor.of("clientMetrics");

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

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class f implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f18187a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f18188b = FieldDescriptor.builder("currentCacheSizeBytes").withProperty(AtProtobuf.builder().tag(1).build()).build();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f18189c = FieldDescriptor.builder("maxCacheSizeBytes").withProperty(AtProtobuf.builder().tag(2).build()).build();

        private f() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(a5.d dVar, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f18188b, dVar.a());
            objectEncoderContext.add(f18189c, dVar.b());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class g implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final g f18190a = new g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f18191b = FieldDescriptor.builder("startMs").withProperty(AtProtobuf.builder().tag(1).build()).build();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f18192c = FieldDescriptor.builder("endMs").withProperty(AtProtobuf.builder().tag(2).build()).build();

        private g() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(a5.e eVar, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f18191b, eVar.b());
            objectEncoderContext.add(f18192c, eVar.a());
        }
    }

    private a() {
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig encoderConfig) {
        encoderConfig.registerEncoder(m.class, e.f18185a);
        encoderConfig.registerEncoder(a5.a.class, C0268a.f18172a);
        encoderConfig.registerEncoder(a5.e.class, g.f18190a);
        encoderConfig.registerEncoder(a5.c.class, d.f18182a);
        encoderConfig.registerEncoder(LogEventDropped.class, c.f18179a);
        encoderConfig.registerEncoder(a5.b.class, b.f18177a);
        encoderConfig.registerEncoder(a5.d.class, f.f18187a);
    }
}
