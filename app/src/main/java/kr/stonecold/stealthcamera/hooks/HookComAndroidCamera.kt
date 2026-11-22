package kr.stonecold.stealthcamera.hooks

import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedModuleInterface.PackageReadyParam
import kr.stonecold.stealthcamera.common.Util
import kr.stonecold.stealthcamera.common.XposedUtil

object HookComAndroidCamera {
    private var tag: String = this::class.java.simpleName

    fun handlePackageReady(param: PackageReadyParam, xposed: XposedInterface) {
        if (param.packageName == "com.android.camera") {
            hookGetCountry(param, xposed)
            hookGet1(param, xposed)
            hookGet2(param, xposed)
            hookGet3(param, xposed)
        }
    }

    // 국가 코드로 판단하는 케이스
    private fun hookGetCountry(param: PackageReadyParam, xposed: XposedInterface) {
        val className = "java.util.Locale"
        val methodName = "getCountry"
        val parameterTypes = emptyArray<Class<*>>()

        val method = Util.findDeclaredMethodIfExists(className, param.classLoader, methodName, *parameterTypes)
        if (method == null) {
            XposedUtil.xposedInfo(tag, "Skipping $className.$methodName: method not found")
            return
        }
        xposed.hook(method).intercept { "US" }

        XposedUtil.xposedInfo(tag, "Successfully registered $className.$methodName.")
    }

    // ro.miui.region 으로 판단하는 경우 (case1)
    private fun hookGet1(param: PackageReadyParam, xposed: XposedInterface) {
        val className = "android.os.SystemProperties"
        val methodName = "get"
        val parameterTypes = arrayOf<Class<*>>(String::class.java)

        val method = Util.findDeclaredMethodIfExists(className, param.classLoader, methodName, *parameterTypes)
        if (method == null) {
            XposedUtil.xposedInfo(tag, "Skipping $className.$methodName(String): method not found")
            return
        }
        xposed.hook(method).intercept { chain ->
            if (chain.getArg(0) == "ro.miui.region") "US" else chain.proceed()
        }

        XposedUtil.xposedInfo(tag, "Successfully registered $className.$methodName.")
    }

    // ro.miui.region 으로 판단하는 경우 (case2)
    private fun hookGet2(param: PackageReadyParam, xposed: XposedInterface) {
        val className = "android.os.SystemProperties"
        val methodName = "get"
        val parameterTypes = arrayOf<Class<*>>(String::class.java, String::class.java)

        val method = Util.findDeclaredMethodIfExists(className, param.classLoader, methodName, *parameterTypes)
        if (method == null) {
            XposedUtil.xposedInfo(tag, "Skipping $className.$methodName(String, String): method not found")
            return
        }
        xposed.hook(method).intercept { chain ->
            if (chain.getArg(0) == "ro.miui.region") "US" else chain.proceed()
        }

        XposedUtil.xposedInfo(tag, "Successfully registered $className.$methodName.")
    }

    // ro.miui.region 으로 판단하는 경우 (구버전에서 쓰임)
    private fun hookGet3(param: PackageReadyParam, xposed: XposedInterface) {
        val className = "com.xiaomi.camera.util.SystemProperties"
        val methodName = "get"
        val parameterTypes = arrayOf<Class<*>>(String::class.java)

        val method = Util.findDeclaredMethodIfExists(className, param.classLoader, methodName, *parameterTypes)
        if (method == null) {
            XposedUtil.xposedInfo(tag, "Skipping $className.$methodName: method not found")
            return
        }
        xposed.hook(method).intercept { chain ->
            if (chain.getArg(0) == "ro.miui.region") "US" else chain.proceed()
        }

        XposedUtil.xposedInfo(tag, "Successfully registered $className.$methodName.")
    }
}
