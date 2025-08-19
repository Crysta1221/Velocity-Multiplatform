plugins {
    alias(libs.plugins.kotlinJvm)
    alias(libs.plugins.shadow)
    alias(libs.plugins.runPaper)
}
group = rootProject.group
version = rootProject.version

dependencies {
    implementation(project(":common"))
    compileOnly(libs.paperApi)
}

tasks.shadowJar {
    archiveBaseName.set("velocity-multiplatform-spigot")
    archiveClassifier.set("")
    archiveVersion.set(project.version.toString())
    minimize()
}
