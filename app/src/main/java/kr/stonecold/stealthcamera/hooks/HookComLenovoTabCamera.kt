package kr.stonecold.stealthcamera.hooks

import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedModuleInterface.PackageReadyParam
import kr.stonecold.stealthcamera.common.Util
import kr.stonecold.stealthcamera.common.XposedUtil

object HookComLenovoTabCamera {
    private var tag: String = this::class.java.simpleName

    fun handlePackageReady(param: PackageReadyParam, xposed: XposedInterface) {
        if (param.packageName == "com.lenovotab.camera") {
            hookGetCountryCode(param, xposed)
        }
    }

    private fun hookGetCountryCode(param: PackageReadyParam, xposed: XposedInterface) {
        val className = "com.lenovotab.camera.common.utils.CameraUtil"
        val methodName = "getCountryCode"
        val parameterTypes = emptyArray<Class<*>>()

        val method = Util.findDeclaredMethodIfExists(className, param.classLoader, methodName, *parameterTypes)
        if (method == null) {
            XposedUtil.xposedInfo(tag, "Skipping $className.$methodName: method not found")
            return
        }
        xposed.hook(method).intercept { "US" }

        XposedUtil.xposedInfo(tag, "Successfully registered $className.$methodName.")
    }
}
