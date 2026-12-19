# R8 (uses ProGuard rule format) — release shrinking & obfuscation

# Readable crash reports when deobfuscating with mapping.txt
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# kotlinx.serialization ships META-INF/proguard rules with the dependency; no extra keeps needed
# unless you use @Serializable classes with named companion objects (see library README).

# Glance widget tap actions instantiate this by class name from a PendingIntent.
-keep class com.saarlabs.tminus.android.widget.WidgetRefreshActionCallback { <init>(); }

# Glance keys receiver registrations by the concrete widget class name. R8 otherwise merges
# all four implementations, so updateAll() can send the Next trip layout to a Station board.
-keep class com.saarlabs.tminus.android.widget.* extends androidx.glance.appwidget.GlanceAppWidget
