# Compose optimizations
-keep class androidx.compose.runtime.** { *; }
-keep class androidx.compose.ui.** { *; }
-keep class androidx.compose.foundation.** { *; }
-keep class androidx.compose.material3.** { *; }

# Coroutines
-keep class kotlinx.coroutines.** { *; }

# Remove debug logging in release
-assumenosideeffects class android.util.Log {
    public static *** d(...);
    public static *** v(...);
    public static *** i(...);
}

# Optimize JSON parsing
-keepclasseswithmembers class * {
    public <init>(org.json.JSONObject);
}
