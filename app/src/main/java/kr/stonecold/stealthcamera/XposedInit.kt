package kr.stonecold.stealthcamera

import io.github.libxposed.api.XposedModule
import io.github.libxposed.api.XposedModuleInterface.ModuleLoadedParam
import io.github.libxposed.api.XposedModuleInterface.PackageReadyParam
import kr.stonecold.stealthcamera.common.XposedUtil
import kr.stonecold.stealthcamera.hooks.*

@Suppress("unused")
class XposedInit : XposedModule() {
    override fun onModuleLoaded(param: ModuleLoadedParam) {
        XposedUtil.attach(this)
        XposedUtil.xposedInfo(TAG, "Module loaded in process: ${param.processName}")
    }

    override fun onPackageReady(param: PackageReadyParam) {
        XposedUtil.attach(this)
        AppUpdater.installXposedHook(this, param)
        XposedUtil.xposedInfo(TAG, "Package ready: ${param.packageName}")

        // Xiaomi/Poco Leica Camera (com.android.camera)
        if (param.packageName == "com.android.camera") {
            HookComAndroidCamera.handlePackageReady(param, this)
        }

        // Lenovo Tab Camera (com.lenovotab.camera)
        if (param.packageName == "com.lenovotab.camera") {
            HookComLenovoTabCamera.handlePackageReady(param, this)
        }

        // Lenovo Zui Camera (com.zui.camera)
        if (param.packageName == "com.zui.camera") {
            HookComZuiCamera.handlePackageReady(param, this)
        }

        // Lineageos Aperture (org.lineageos.aperture)
        if (param.packageName == "org.lineageos.aperture") {
            HookOrgLineageosAperture.handlePackageReady(param, this)
        }

        // OpenCamera (net.sourceforge.opencamera)
        if (param.packageName == "net.sourceforge.opencamera") {
            HookNetSourceforgeOpencamera.handlePackageReady(param, this)
        }
    }

    private companion object {
        const val TAG = "XposedInit"
    }
}
