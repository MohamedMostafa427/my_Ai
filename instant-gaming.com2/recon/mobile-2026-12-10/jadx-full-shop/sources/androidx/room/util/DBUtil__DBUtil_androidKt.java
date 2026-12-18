package androidx.room.util;

import androidx.recyclerview.widget.RecyclerView;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.RunBlockingUninterruptible_androidKt;
import androidx.room.e0;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract /* synthetic */ class DBUtil__DBUtil_androidKt {
    public static final Object a(RoomDatabase roomDatabase, boolean z10, e8.c cVar) {
        if (!roomDatabase.E()) {
            return roomDatabase.t().q();
        }
        android.support.v4.media.a.a(cVar.getContext().a(e0.f4701a));
        return z10 ? roomDatabase.C() : roomDatabase.w();
    }

    public static final Object b(RoomDatabase db, boolean z10, boolean z11, m8.l block) {
        kotlin.jvm.internal.j.f(db, "db");
        kotlin.jvm.internal.j.f(block, "block");
        db.f();
        db.g();
        return RunBlockingUninterruptible_androidKt.a(new DBUtil__DBUtil_androidKt$performBlocking$1(db, z10, z11, block, null));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final Object c(RoomDatabase roomDatabase, boolean z10, boolean z11, m8.l lVar, e8.c cVar) throws Throwable {
        DBUtil__DBUtil_androidKt$performSuspending$1 dBUtil__DBUtil_androidKt$performSuspending$1;
        RoomDatabase roomDatabase2;
        boolean z12;
        m8.l lVar2;
        if (cVar instanceof DBUtil__DBUtil_androidKt$performSuspending$1) {
            dBUtil__DBUtil_androidKt$performSuspending$1 = (DBUtil__DBUtil_androidKt$performSuspending$1) cVar;
            int i10 = dBUtil__DBUtil_androidKt$performSuspending$1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                dBUtil__DBUtil_androidKt$performSuspending$1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                dBUtil__DBUtil_androidKt$performSuspending$1 = new DBUtil__DBUtil_androidKt$performSuspending$1(cVar);
            }
        } else {
            dBUtil__DBUtil_androidKt$performSuspending$1 = new DBUtil__DBUtil_androidKt$performSuspending$1(cVar);
        }
        DBUtil__DBUtil_androidKt$performSuspending$1 dBUtil__DBUtil_androidKt$performSuspending$2 = dBUtil__DBUtil_androidKt$performSuspending$1;
        Object obj = dBUtil__DBUtil_androidKt$performSuspending$2.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = dBUtil__DBUtil_androidKt$performSuspending$2.label;
        if (i11 == 0) {
            kotlin.d.b(obj);
            if (roomDatabase.E() && roomDatabase.L() && roomDatabase.F()) {
                DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1 dBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1 = new DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1(z11, z10, roomDatabase, null, lVar);
                dBUtil__DBUtil_androidKt$performSuspending$2.label = 1;
                Object objQ = roomDatabase.Q(z10, dBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1, dBUtil__DBUtil_androidKt$performSuspending$2);
                if (objQ != objF) {
                    return objQ;
                }
            } else {
                dBUtil__DBUtil_androidKt$performSuspending$2.L$0 = roomDatabase;
                dBUtil__DBUtil_androidKt$performSuspending$2.L$1 = lVar;
                dBUtil__DBUtil_androidKt$performSuspending$2.Z$0 = z10;
                dBUtil__DBUtil_androidKt$performSuspending$2.Z$1 = z11;
                dBUtil__DBUtil_androidKt$performSuspending$2.label = 2;
                Object objB = a.b(roomDatabase, z11, dBUtil__DBUtil_androidKt$performSuspending$2);
                if (objB != objF) {
                    roomDatabase2 = roomDatabase;
                    obj = objB;
                    z12 = z11;
                    lVar2 = lVar;
                }
            }
        }
        if (i11 == 1) {
            kotlin.d.b(obj);
            return obj;
        }
        if (i11 != 2) {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(obj);
            return obj;
        }
        boolean z13 = dBUtil__DBUtil_androidKt$performSuspending$2.Z$1;
        z10 = dBUtil__DBUtil_androidKt$performSuspending$2.Z$0;
        m8.l lVar3 = (m8.l) dBUtil__DBUtil_androidKt$performSuspending$2.L$1;
        RoomDatabase roomDatabase3 = (RoomDatabase) dBUtil__DBUtil_androidKt$performSuspending$2.L$0;
        kotlin.d.b(obj);
        z12 = z13;
        lVar2 = lVar3;
        roomDatabase2 = roomDatabase3;
        DBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1 dBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1 = new DBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1(null, roomDatabase2, z10, z12, lVar2);
        dBUtil__DBUtil_androidKt$performSuspending$2.L$0 = null;
        dBUtil__DBUtil_androidKt$performSuspending$2.L$1 = null;
        dBUtil__DBUtil_androidKt$performSuspending$2.label = 3;
        Object objG = kotlinx.coroutines.g.g((kotlin.coroutines.d) obj, dBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1, dBUtil__DBUtil_androidKt$performSuspending$2);
        return objG == objF ? objF : objG;
    }

    public static final int d(File databaseFile) {
        kotlin.jvm.internal.j.f(databaseFile, "databaseFile");
        FileChannel channel = new FileInputStream(databaseFile).getChannel();
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            channel.tryLock(60L, 4L, true);
            channel.position(60L);
            if (channel.read(byteBufferAllocate) != 4) {
                throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
            }
            byteBufferAllocate.rewind();
            int i10 = byteBufferAllocate.getInt();
            j8.b.a(channel, null);
            return i10;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                j8.b.a(channel, th);
                throw th2;
            }
        }
    }
}
