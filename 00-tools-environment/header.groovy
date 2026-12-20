// Stage 00 - Pipeline header: tools + environment
// Prerequisite: Manage Jenkins > Tools me JDK 'jdk1947', Maven 'maven1947', Scanner 'sonar-scanner'.
// Naam alag hai to yahan badlo, warna tool install error aayega.
pipeline {
    agent any
    tools {
        jdk 'jdk1947'
        maven 'maven1947'
    }
    environment {
        SCANNER_HOME = tool 'sonar-scanner'
    }
    stages {
        // 01 se 06 stage blocks yahan order me
    }
    // 07 post block yahan (stages ke baad, pipeline ke andar)
}
