// The code that the patches add to the app. Built to extensions/extension.mpe.

extension {
    name = "extensions/extension.mpe"
}

dependencies {
    compileOnly(libs.annotation)

    // Already added to the app by the shared extension.
    compileOnly(libs.morphe.extensions.library)
}

android {
    namespace = "app.lowmist.extension"
}
