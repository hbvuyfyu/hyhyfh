package com.xiaomi.vlive.license;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.net.Uri;
import android.view.Surface;
import java.io.File;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class ImageToVideo {
    /* JADX WARN: Type inference failed for: r4v0, types: [boolean, int] */
    public static String convertIfImage(Context context, Uri uri) {
        try {
            String type = context.getContentResolver().getType(uri);
            if (type == null || !type.startsWith("image/")) {
                return null;
            }
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
            inputStreamOpenInputStream.close();
            if (bitmapDecodeStream == null) {
                return null;
            }
            String absolutePath = new File(context.getCacheDir(), "verifus_img.mp4").getAbsolutePath();
            ?? width = bitmapDecodeStream.getWidth();
            int i = width & (-2);
            int height = bitmapDecodeStream.getHeight() & (-2);
            if (i > 1280) {
                i = 1280;
            }
            if (height > 1280) {
                height = 1280;
            }
            if (encodeBitmapToMp4(Bitmap.createScaledBitmap(bitmapDecodeStream, i, height, width), absolutePath, i, height)) {
                return absolutePath;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.media.MediaCodec, boolean] */
    public static boolean encodeBitmapToMp4(Bitmap bitmap, String str, int i, int i2) {
        try {
            ?? CreateEncoderByType = MediaCodec.createEncoderByType("video/avc");
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", i, i2);
            mediaFormatCreateVideoFormat.setInteger("bitrate", 1048576);
            mediaFormatCreateVideoFormat.setInteger("frame-rate", 30);
            mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
            mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
            CreateEncoderByType.configure(mediaFormatCreateVideoFormat, null, null, 1);
            Surface surfaceCreateInputSurface = CreateEncoderByType.createInputSurface();
            MediaMuxer mediaMuxer = new MediaMuxer(str, 0);
            CreateEncoderByType.start();
            Canvas canvasLockCanvas = surfaceCreateInputSurface.lockCanvas(null);
            canvasLockCanvas.drawColor(-16777216);
            float f2 = 0;
            canvasLockCanvas.drawBitmap(bitmap, f2, f2, (Paint) null);
            surfaceCreateInputSurface.unlockCanvasAndPost(canvasLockCanvas);
            CreateEncoderByType.signalEndOfInputStream();
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            int iAddTrack = -1;
            boolean z2 = false;
            while (true) {
                int iDequeueOutputBuffer = CreateEncoderByType.dequeueOutputBuffer(bufferInfo, 10000L);
                if (iDequeueOutputBuffer == -1) {
                    break;
                }
                if (iDequeueOutputBuffer == -2) {
                    iAddTrack = mediaMuxer.addTrack(CreateEncoderByType.getOutputFormat());
                    mediaMuxer.start();
                    z2 = true;
                } else if (iDequeueOutputBuffer >= 0) {
                    ByteBuffer outputBuffer = CreateEncoderByType.getOutputBuffer(iDequeueOutputBuffer);
                    if (z2) {
                        mediaMuxer.writeSampleData(iAddTrack, outputBuffer, bufferInfo);
                    }
                    CreateEncoderByType.releaseOutputBuffer(iDequeueOutputBuffer, CreateEncoderByType);
                    if ((bufferInfo.flags & 4) != 0) {
                        break;
                    }
                } else {
                    continue;
                }
            }
            CreateEncoderByType.stop();
            CreateEncoderByType.release();
            surfaceCreateInputSurface.release();
            if (z2) {
                mediaMuxer.stop();
            }
            mediaMuxer.release();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
