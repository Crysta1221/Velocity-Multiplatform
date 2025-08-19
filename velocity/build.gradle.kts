plugins {
    alias(libs.plugins.kotlinJvm)
    alias(libs.plugins.shadow)
}
group = rootProject.group
version = rootProject.version

dependencies {
    implementation(project(":common"))
    compileOnly(libs.velocityApi)
    annotationProcessor(libs.velocityApi)
}

tasks.shadowJar {
    archiveBaseName.set("velocity-multiplatform-velocity")
    archiveClassifier.set("")
    archiveVersion.set(project.version.toString())
    minimize()
}


