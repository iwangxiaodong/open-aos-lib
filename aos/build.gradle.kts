plugins {
    alias(libs.plugins.android.library)
    id("maven-publish")
}

android {
    namespace = "com.openle.our.aos"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    lint {
        targetSdk = 29
    }

    defaultConfig {
        minSdk = 28

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    publishing {
        singleVariant("release") {
            withSourcesJar()
            withJavadocJar()
        }
        singleVariant("debug") {
            withSourcesJar()
            withJavadocJar()
        }
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}

//  gradle publishMainReleasePublicationToMavenRepository       publishDebugPublicationToGitHubPackagesRepository
//  plugins { id("maven-publish") }
afterEvaluate { //  不包裹则报找不到 components.release
    publishing {
        publications {
            create<MavenPublication>("mainRelease") {
                from(components["release"]) // 必须定义 android.publishing.singleVariant("release")
                groupId = "com.openle.module"
                artifactId = "aos"
                version = "1.0.0-SNAPSHOT"
            }
        }
        repositories {
            maven {
                url =
                    uri("https://asia-northeast1-maven.pkg.dev/project-161922/maven-private-snapshot/")
                credentials { // 若配了credentials.username则可去掉artifactregistry插件，将协议改为“https://...”即可。
                    //  编码key.json内容为base64后username改用_json_key_base64
                    username = "_json_key"
                    password =
                        file("../../../../docs/cloud/project-161922-8ad030ce3d3e.json").readText()
                }
                authentication { create<BasicAuthentication>("basic") }
            }
        }
    }
}