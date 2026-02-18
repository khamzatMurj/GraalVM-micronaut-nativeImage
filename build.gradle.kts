import org.gradle.internal.declarativedsl.parsing.main

plugins {
    id("io.micronaut.application") version "4.6.1"
    id("com.gradleup.shadow") version "8.3.9"
    id("io.micronaut.aot") version "4.6.1"
}

version = "0.1"
group = "com.example"

repositories {
    mavenCentral()
}

dependencies {
    annotationProcessor("io.micronaut:micronaut-graal")
    annotationProcessor("io.micronaut:micronaut-http-validation")
    annotationProcessor("io.micronaut.serde:micronaut-serde-processor")

    implementation("io.micronaut.serde:micronaut-serde-jackson")
    compileOnly("io.micronaut:micronaut-http-client")
    runtimeOnly("ch.qos.logback:logback-classic")
    testImplementation("io.micronaut:micronaut-http-client")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}


application {
    mainClass = "com.example.Application"
}
java {
    sourceCompatibility = JavaVersion.toVersion("21")
    targetCompatibility = JavaVersion.toVersion("21")
}


graalvmNative {
    toolchainDetection = true
    binaries {
        named("main") {
            buildArgs.addAll(
                listOf(
                    "--initialize-at-run-time=org.slf4j.LoggerFactory",
                    "--initialize-at-run-time=org.slf4j.LoggerFactory",
                    "--initialize-at-run-time=org.slf4j.helpers.Reporter",
                    "--initialize-at-run-time=ch.qos.logback",
                    "--initialize-at-run-time=org.slf4j",
                    "--initialize-at-run-time=io.netty.buffer.UnpooledHeapByteBuf",
                    "--initialize-at-run-time=io.micronaut.serde.support.deserializers.\$HealthResultDeserializer\$Definition",
                    "--initialize-at-run-time=io.micronaut.http.netty.channel.converters.\$EpollChannelOptionFactory\$Definition",
                    "--initialize-at-run-time=io.micronaut.http.netty.channel.converters.\$KQueueChannelOptionFactory\$Definition",
                    "--initialize-at-run-time=io.micronaut.http.netty.channel.\$KQueueEventLoopGroupFactory\$Definition",
                    "--initialize-at-run-time=io.micronaut.http.ssl.\$SelfSignedCertificateProvider\$Definition",
                    "--initialize-at-run-time=io.micronaut.http.netty.channel.\$EpollEventLoopGroupFactory\$Definition",
                    "--initialize-at-run-time=io.micronaut.http.netty.channel.\$IoUringEventLoopGroupFactory\$Definition",
                    "--initialize-at-run-time=io.micronaut.logging.impl.\$Log4jLoggingSystem\$Definition",
                    "--initialize-at-run-time=io.micronaut.http.server.\$CoroutineHelper\$Definition",
                    "--initialize-at-run-time=io.micronaut.test.support.sql.\$ConnectionFactoryHandler\$Definition",
                    "--initialize-at-run-time=io.micronaut.test.support.sql.\$DelegatingDataSourceSqlHandler\$Definition"
                )
            )
        }
    }
}



micronaut {
    runtime("netty")
    testRuntime("junit5")
    processing {
        incremental(true)
        annotations("com.example.*")
    }
    aot {
        // Please review carefully the optimizations enabled below
        // Check https://micronaut-projects.github.io/micronaut-aot/latest/guide/ for more details
        optimizeServiceLoading = false
        convertYamlToJava = false
        precomputeOperations = true
        cacheEnvironment = true
        optimizeClassLoading = true
        deduceEnvironment = true
        optimizeNetty = true
        replaceLogbackXml = true
    }
}


tasks.named<io.micronaut.gradle.docker.NativeImageDockerfile>("dockerfileNative") {
    jdkVersion = "21"
}


