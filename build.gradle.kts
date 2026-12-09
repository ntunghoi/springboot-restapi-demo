plugins {
	java
	id("org.springframework.boot") version "4.2.0"
	id("io.spring.dependency-management") version "1.1.7"
}

group = "com.tunghoi"
version = "0.0.1-SNAPSHOT"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(25)
	}
}

repositories {
	mavenCentral()
}

dependencies {
	implementation("org.springframework.boot:spring-boot-starter-webmvc")
	implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:3.2.1")
	testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")

	//Cucumber for Java, Spring Boot & JUnit 5 Engine
	testImplementation(platform("io.cucumber:cucumber-bom:7.20.1"))
	testImplementation("io.cucumber:cucumber-java")
	testImplementation("io.cucumber:cucumber-spring")
	testImplementation("io.cucumber:cucumber-junit-platform-engine")

	// Junit Platform Suite to run Cucumber tests
	testImplementation("org.junit.platform:junit-platform-suite")
	testImplementation("org.junit.jupiter:junit-jupiter")
}

tasks.withType<Test> {
	useJUnitPlatform()
	systemProperty("cucumber.filter.tag", System.getProperty("cucumber.filter.tags"))
}
