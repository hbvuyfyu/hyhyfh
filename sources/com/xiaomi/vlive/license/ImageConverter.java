package com.xiaomi.vlive.license;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.FileInputStream;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class ImageConverter {
    public static boolean convertToJpeg(String str, String str2) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            int i = options.outWidth;
            int i2 = options.outHeight;
            int i3 = 1;
            while (true) {
                if (i <= 2048 && i2 <= 2048) {
                    break;
                }
                i >>= 1;
                i2 >>= 1;
                i3 *= 2;
            }
            options.inJustDecodeBounds = false;
            options.inSampleSize = i3;
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, options);
            if (bitmapDecodeFile == null) {
                return false;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(str2);
            bitmapDecodeFile.compress(Bitmap.CompressFormat.JPEG, 95, fileOutputStream);
            fileOutputStream.close();
            bitmapDecodeFile.recycle();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean needsConversion(String str) {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            byte[] bArr = new byte[16];
            fileInputStream.read(bArr);
            fileInputStream.close();
            if ((bArr[0] & 255) == 255 || (bArr[4] & 255) == 102) {
                return false;
            }
            int i = bArr[0] & 255;
            return (i == 137 || i == 82 || i != 66) ? true : true;
        } catch (Exception unused) {
            return false;
        }
    }
}
