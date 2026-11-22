package kr.stonecold.stealthcamera.hooks

import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedModuleInterface.PackageReadyParam
import kr.stonecold.stealthcamera.common.Util
import kr.stonecold.stealthcamera.common.XposedUtil

object HookComZuiCamera {
    private var tag: String = this::class.java.simpleName

    fun handlePackageReady(param: PackageReadyParam, xposed: XposedInterface) {
        if (param.packageName == "com.zui.camera") {
            hookIsForceCameraSound(param, xposed)
        }
    }

    private fun hookIsForceCameraSound(param: PackageReadyParam, xposed: XposedInterface) {
        val className = "com.zui.camera.developer.common.ApiHelper"
        val methodName = "isForceCameraSound"
        val parameterTypes = emptyArray<Class<*>>()

        val method = Util.findDeclaredMethodIfExists(className, param.classLoader, methodName, *parameterTypes)
        if (method == null) {
            XposedUtil.xposedInfo(tag, "Skipping $className.$methodName: method not found")
            return
        }
        xposed.hook(method).intercept { false }

        XposedUtil.xposedInfo(tag, "Successfully registered $className.$methodName.")
    }
}
