plugins {
  kotlin("jvm") version "2.4.21"
  id("io.quarkus")
}

group = "ovh.fedox"
version = "1.0-SNAPSHOT"

repositories {
  mavenCentral()
}

dependencies {
  implementation(enforcedPlatform("io.quarkus.platform:quarkus-bom:4.0.2"))
  implementation("io.quarkus:quarkus-rest")
  implementation("io.quarkus:quarkus-rest-jackson")
  implementation("io.quarkus:quarkus-mongodb-panache-kotlin")
  implementation("io.quarkus:quarkus-kotlin")
  implementation("io.quarkus:quarkus-smallrye-openapi")
  implementation("io.quarkus:quarkus-swagger-ui")
  implementation("io.quarkus:quarkus-arc")
  implementation("io.quarkus:quarkus-scheduler")
  implementation("io.quarkus:quarkus-mailer")
}

kotlin {
  jvmToolchain(25)
}

tasks.test {
  useJUnitPlatform()
}
