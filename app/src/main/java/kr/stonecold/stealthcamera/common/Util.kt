package kr.stonecold.stealthcamera.common

@Suppress("unused")
object Util {
    fun findDeclaredMethodIfExists(
        className: String,
        classLoader: ClassLoader,
        methodName: String,
        vararg parameterTypes: Class<*>
    ) = runCatching {
        Class.forName(className, false, classLoader)
            .getDeclaredMethod(methodName, *parameterTypes)
            .apply { isAccessible = true }
    }.getOrNull()

    fun buildMethodKey(className: String, methodName: String, vararg parameterTypes: Class<*>): String {
        val parameters = parameterTypes.joinToString(",") { it.name }
        return "$className.$methodName($parameters)"
    }

    fun doesClassExist(className: String, classLoader: ClassLoader): Boolean {
        return try {
            Class.forName(className, false, classLoader)
            true
        } catch (e: ClassNotFoundException) {
            false
        }
    }

    fun doesMethodExist(className: String, classLoader: ClassLoader, methodName: String, vararg parameterTypes: Class<*>): Boolean {
        return try {
            val clazz = Class.forName(className, false, classLoader)
            clazz.getDeclaredMethod(methodName, *parameterTypes)
            true
        } catch (e: ClassNotFoundException) {
            false
        } catch (e: NoSuchMethodException) {
            false
        }
    }
}
