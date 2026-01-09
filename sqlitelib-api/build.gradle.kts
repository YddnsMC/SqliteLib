plugins {
    `maven-publish`
}

tasks {
    withType<Javadoc> {
        options.encoding = Charsets.UTF_8.name()
    }
}
