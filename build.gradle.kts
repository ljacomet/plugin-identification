plugins {
    `java-library`
    id("org.sonarqube") version "5.1.0.4882"
}

tasks.register("printBuildClasspath") {
    doLast {
        // This is for demo purpose only and should not be use as-is in a real project
        println(buildscript.configurations["classpath"].incoming.resolutionResult.allDependencies)
    }
}
