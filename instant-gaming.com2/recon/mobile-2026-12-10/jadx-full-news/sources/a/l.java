package a;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Base64;
import androidx.core.content.FileProvider;
import com.instantgaming.android.news.R;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f75a;

    public l(Context context) {
        this.f75a = context;
    }

    private Uri c(Context context) {
        try {
            File file = new File(String.valueOf(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES)));
            file.mkdirs();
            File file2 = new File(file, "JPEG_" + System.currentTimeMillis() + ".jpg");
            if (file2.exists()) {
                file2.delete();
            }
            file2.createNewFile();
            return FileProvider.h(context, "com.instantgaming.android.news" + context.getString(R.string.file_provider_name), file2);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Uri d(Context context) {
        return FileProvider.h(context, "com.instantgaming.android.news" + context.getString(R.string.file_provider_name), new File(context.getExternalCacheDir(), "JPEG_" + System.currentTimeMillis() + ".jpg"));
    }

    private Uri g(Bitmap bitmap) throws IOException {
        if (Build.VERSION.SDK_INT < 29) {
            File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).toString(), "JPEG_" + System.currentTimeMillis() + ".jpeg");
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.close();
            return FileProvider.h(this.f75a, "com.instantgaming.android.news" + this.f75a.getString(R.string.file_provider_name), file);
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", "JPEG_" + System.currentTimeMillis() + ".jpeg");
        contentValues.put("mime_type", "image/jpeg");
        contentValues.put("relative_path", Environment.DIRECTORY_PICTURES);
        Uri uriInsert = this.f75a.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        if (uriInsert != null) {
            OutputStream outputStreamOpenOutputStream = this.f75a.getContentResolver().openOutputStream(uriInsert);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStreamOpenOutputStream);
            if (outputStreamOpenOutputStream != null) {
                outputStreamOpenOutputStream.close();
            }
        }
        return uriInsert;
    }

    public File a(Context context) {
        Uri uriC = c(context);
        if (uriC == null || uriC.getPath() == null) {
            return null;
        }
        return new File(uriC.getPath());
    }

    public Bitmap b(String str) {
        byte[] bArrDecode = Base64.decode(str, 0);
        return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
    }

    public Uri[] e(Bitmap bitmap) {
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, new ByteArrayOutputStream());
        try {
            return new Uri[]{g(bitmap)};
        } catch (IOException unused) {
            return new Uri[0];
        }
    }

    public Uri[] f(Uri uri) {
        try {
            Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.f75a.getContentResolver(), uri);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, new ByteArrayOutputStream());
            return new Uri[]{g(bitmap)};
        } catch (IOException e10) {
            e10.printStackTrace();
            return new Uri[0];
        }
    }
}
