plugins {
    alias(libs.plugins.kotlinJvm)
}
dependencies {
}

tasks.test {
    useJUnitPlatform()
}
