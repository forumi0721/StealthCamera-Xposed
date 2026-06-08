package kr.stonecold.stealthcamera

import de.robv.android.xposed.IXposedHookLoadPackage
import de.robv.android.xposed.XposedBridge
import de.robv.android.xposed.callbacks.XC_LoadPackage
import kr.stonecold.stealthcamera.hooks.*

@Suppress("unused")
class XposedInit : IXposedHookLoadPackage {
    private var tag: String = this::class.java.simpleName

    override fun handleLoadPackage(lpparam: XC_LoadPackage.LoadPackageParam?) {
        if (lpparam == null) {
            return
        }

        XposedBridge.log("Loaded App: " + lpparam.packageName)

        // Xiaomi/Poco Leica Camera (com.android.camera)
        if (lpparam.packageName == "com.android.camera") {
            HookComAndroidCamera.handleLoadPackage(lpparam)
        }

        // Lenovo Tab Camera (com.lenovotab.camera)
        if (lpparam.packageName == "com.lenovotab.camera") {
            HookComLenovoTabCamera.handleLoadPackage(lpparam)
        }

        // Lenovo Zui Camera (com.zui.camera)
        if (lpparam.packageName == "com.zui.camera") {
            HookComZuiCamera.handleLoadPackage(lpparam)
        }

        // Lineageos Aperture (org.lineageos.aperture)
        if (lpparam.packageName == "org.lineageos.aperture") {
            HookOrgLineageosAperture.handleLoadPackage(lpparam)
        }

        // OpenCamera (net.sourceforge.opencamera)
        if (lpparam.packageName == "net.sourceforge.opencamera") {
            HookNetSourceforgeOpencamera.handleLoadPackage(lpparam)
        }
    }
}
