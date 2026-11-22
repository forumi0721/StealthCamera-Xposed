@file:Suppress("DEPRECATION")

package kr.stonecold.stealthcamera.hooks

import android.hardware.Camera
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedModuleInterface.PackageReadyParam
import kr.stonecold.stealthcamera.common.Util
import kr.stonecold.stealthcamera.common.XposedUtil

object HookNetSourceforgeOpencamera {
    private val tag = this::class.java.simpleName

    fun handlePackageReady(param: PackageReadyParam, xposed: XposedInterface) {
        if (param.packageName != "net.sourceforge.opencamera") return
        hookGetCameraInfo(param, xposed)
        hookCanDisableShutterSound(param, xposed)
        hookMustPlayShutterSound(param, xposed)
        logMethodIfExists(param, "net.sourceforge.opencamera.MyApplicationInterface", "getShutterSoundPref")
        logMethodIfExists(param, "net.sourceforge.opencamera.cameracontroller.CameraController1", "enableShutterSound", Boolean::class.javaPrimitiveType ?: Boolean::class.java)
        logMethodIfExists(param, "net.sourceforge.opencamera.cameracontroller.CameraController2", "enableShutterSound", Boolean::class.javaPrimitiveType ?: Boolean::class.java)
    }

    private fun hookGetCameraInfo(param: PackageReadyParam, xposed: XposedInterface) {
        val method = findMethod(param, "android.hardware.Camera", "getCameraInfo", Int::class.javaPrimitiveType!!, Camera.CameraInfo::class.java) ?: return
        xposed.hook(method).intercept { chain ->
            val result = chain.proceed()
            (chain.getArg(1) as? Camera.CameraInfo)?.canDisableShutterSound = true
            result
        }
        logHooked(method.declaringClass.name, method.name)
    }

    private fun hookCanDisableShutterSound(param: PackageReadyParam, xposed: XposedInterface) {
        val method = findMethod(param, "net.sourceforge.opencamera.preview.Preview", "canDisableShutterSound") ?: return
        xposed.hook(method).intercept { true }
        logHooked(method.declaringClass.name, method.name)
    }

    private fun hookMustPlayShutterSound(param: PackageReadyParam, xposed: XposedInterface) {
        val method = findMethod(param, "android.media.MediaActionSound", "mustPlayShutterSound") ?: return
        xposed.hook(method).intercept { false }
        logHooked(method.declaringClass.name, method.name)
    }

    private fun logMethodIfExists(param: PackageReadyParam, className: String, methodName: String, vararg parameterTypes: Class<*>) {
        val method = findMethod(param, className, methodName, *parameterTypes) ?: return
        XposedUtil.xposedInfo(tag, "Found $className.$methodName.")
    }

    private fun findMethod(param: PackageReadyParam, className: String, methodName: String, vararg parameterTypes: Class<*>): java.lang.reflect.Method? =
        Util.findDeclaredMethodIfExists(className, param.classLoader, methodName, *parameterTypes).also {
            if (it == null) XposedUtil.xposedInfo(tag, "Skipping $className.$methodName: method not found")
        }

    private fun logHooked(className: String, methodName: String) {
        XposedUtil.xposedInfo(tag, "Successfully registered $className.$methodName.")
    }
}
