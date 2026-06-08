package kr.stonecold.stealthcamera.hooks

import android.hardware.Camera
import de.robv.android.xposed.XC_MethodHook
import de.robv.android.xposed.XC_MethodReplacement
import de.robv.android.xposed.XposedHelpers
import de.robv.android.xposed.callbacks.XC_LoadPackage
import kr.stonecold.stealthcamera.common.Util
import kr.stonecold.stealthcamera.common.XposedUtil

object HookNetSourceforgeOpencamera {
    private var tag: String = this::class.java.simpleName

    private val methodExistenceMap = mutableMapOf<String, Boolean?>()

    fun handleLoadPackage(lpparam: XC_LoadPackage.LoadPackageParam?) {
        if (lpparam == null) {
            return
        }

        if (lpparam.packageName == "net.sourceforge.opencamera") {
            hookGetCameraInfo(lpparam)
            hookCanDisableShutterSound(lpparam)
            hookGetShutterSoundPref(lpparam)
            hookEnableShutterSound(lpparam, "net.sourceforge.opencamera.cameracontroller.CameraController1")
            hookEnableShutterSound(lpparam, "net.sourceforge.opencamera.cameracontroller.CameraController2")
            hookMustPlayShutterSound(lpparam)
        }
    }

    private fun hookGetCameraInfo(lpparam: XC_LoadPackage.LoadPackageParam?) {
        if (lpparam == null) {
            return
        }

        val className = "android.hardware.Camera"
        val methodName = "getCameraInfo"
        val parameterTypes = arrayOf<Class<*>>(Int::class.java, Camera.CameraInfo::class.java)

        val methodKey = Util.buildMethodKey(className, methodName, *parameterTypes)
        if (methodExistenceMap[methodKey] == null) {
            Util.doesMethodExist(className, lpparam.classLoader, methodName, *parameterTypes).also {
                methodExistenceMap[methodKey] = it
                XposedUtil.xposedInfo(tag, "Method existence check for $className.$methodName: $it")
            }
        }
        if (methodExistenceMap[methodKey] != true) {
            return
        }

        XposedHelpers.findAndHookMethod(
            className,
            lpparam.classLoader,
            methodName,
            *parameterTypes,
            object : XC_MethodHook() {
                override fun afterHookedMethod(param: MethodHookParam) {
                    val cameraInfo = param.args[1] as? Camera.CameraInfo ?: return

                    cameraInfo.canDisableShutterSound = true
                    XposedUtil.xposedDebug(tag, "$className.$methodName patched canDisableShutterSound=true.")
                }
            }
        )

        XposedUtil.xposedDebug(tag, "Successfully registered $className.$methodName.")
    }

    private fun hookCanDisableShutterSound(lpparam: XC_LoadPackage.LoadPackageParam?) {
        if (lpparam == null) {
            return
        }

        val className = "net.sourceforge.opencamera.preview.Preview"
        val methodName = "canDisableShutterSound"
        val parameterTypes = emptyArray<Class<*>>()

        val methodKey = Util.buildMethodKey(className, methodName, *parameterTypes)
        if (methodExistenceMap[methodKey] == null) {
            Util.doesMethodExist(className, lpparam.classLoader, methodName, *parameterTypes).also {
                methodExistenceMap[methodKey] = it
                XposedUtil.xposedInfo(tag, "Method existence check for $className.$methodName: $it")
            }
        }
        if (methodExistenceMap[methodKey] != true) {
            return
        }

        XposedHelpers.findAndHookMethod(
            className,
            lpparam.classLoader,
            methodName,
            *parameterTypes,
            XC_MethodReplacement.returnConstant(true)
        )

        XposedUtil.xposedDebug(tag, "Successfully registered $className.$methodName.")
    }

    private fun hookGetShutterSoundPref(lpparam: XC_LoadPackage.LoadPackageParam?) {
        if (lpparam == null) {
            return
        }

        val className = "net.sourceforge.opencamera.MyApplicationInterface"
        val methodName = "getShutterSoundPref"
        val parameterTypes = emptyArray<Class<*>>()

        val methodKey = Util.buildMethodKey(className, methodName, *parameterTypes)
        if (methodExistenceMap[methodKey] == null) {
            Util.doesMethodExist(className, lpparam.classLoader, methodName, *parameterTypes).also {
                methodExistenceMap[methodKey] = it
                XposedUtil.xposedInfo(tag, "Method existence check for $className.$methodName: $it")
            }
        }
        if (methodExistenceMap[methodKey] != true) {
            return
        }

        XposedHelpers.findAndHookMethod(
            className,
            lpparam.classLoader,
            methodName,
            *parameterTypes,
            object : XC_MethodHook() {
                override fun afterHookedMethod(param: MethodHookParam) {
                    XposedUtil.xposedDebug(tag, "$className.$methodName returned ${param.result}.")
                }
            }
        )

        XposedUtil.xposedDebug(tag, "Successfully registered $className.$methodName.")
    }

    private fun hookEnableShutterSound(lpparam: XC_LoadPackage.LoadPackageParam?, className: String) {
        if (lpparam == null) {
            return
        }

        val methodName = "enableShutterSound"
        val parameterTypes = arrayOf<Class<*>>(Boolean::class.javaPrimitiveType ?: Boolean::class.java)

        val methodKey = Util.buildMethodKey(className, methodName, *parameterTypes)
        if (methodExistenceMap[methodKey] == null) {
            Util.doesMethodExist(className, lpparam.classLoader, methodName, *parameterTypes).also {
                methodExistenceMap[methodKey] = it
                XposedUtil.xposedInfo(tag, "Method existence check for $className.$methodName: $it")
            }
        }
        if (methodExistenceMap[methodKey] != true) {
            return
        }

        XposedHelpers.findAndHookMethod(
            className,
            lpparam.classLoader,
            methodName,
            *parameterTypes,
            object : XC_MethodHook() {
                override fun beforeHookedMethod(param: MethodHookParam) {
                    XposedUtil.xposedDebug(tag, "$className.$methodName called with enabled=${param.args[0]}.")
                }
            }
        )

        XposedUtil.xposedDebug(tag, "Successfully registered $className.$methodName.")
    }

    private fun hookMustPlayShutterSound(lpparam: XC_LoadPackage.LoadPackageParam?) {
        if (lpparam == null) {
            return
        }

        val className = "android.media.MediaActionSound"
        val methodName = "mustPlayShutterSound"
        val parameterTypes = emptyArray<Class<*>>()

        val methodKey = Util.buildMethodKey(className, methodName, *parameterTypes)
        if (methodExistenceMap[methodKey] == null) {
            Util.doesMethodExist(className, lpparam.classLoader, methodName, *parameterTypes).also {
                methodExistenceMap[methodKey] = it
                XposedUtil.xposedInfo(tag, "Method existence check for $className.$methodName: $it")
            }
        }
        if (methodExistenceMap[methodKey] != true) {
            return
        }

        XposedHelpers.findAndHookMethod(
            className,
            lpparam.classLoader,
            methodName,
            *parameterTypes,
            XC_MethodReplacement.returnConstant(false)
        )

        XposedUtil.xposedDebug(tag, "Successfully registered $className.$methodName.")
    }
}
