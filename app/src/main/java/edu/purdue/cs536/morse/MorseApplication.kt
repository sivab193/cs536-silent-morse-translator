package edu.purdue.cs536.morse

import android.app.Application
import androidx.camera.camera2.Camera2Config
import androidx.camera.core.CameraSelector
import androidx.camera.core.CameraXConfig

/**
 * Restricts CameraX discovery to the rear camera used by the application.
 *
 * The INMO Air2 firmware advertises a front-camera feature even though its
 * Camera2 IDs are both reported as rear-facing. Without this limiter CameraX
 * repeatedly validates a nonexistent front camera during cold startup.
 */
class MorseApplication : Application(), CameraXConfig.Provider {
    override fun getCameraXConfig(): CameraXConfig =
        CameraXConfig.Builder.fromConfig(Camera2Config.defaultConfig())
            .setAvailableCamerasLimiter(CameraSelector.DEFAULT_BACK_CAMERA)
            .build()
}
