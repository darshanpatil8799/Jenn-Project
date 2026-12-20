# Jenn-Project CI/CD Architecture

## Architecture Diagram

![Complete CI/CD Architecture](docs/Jenn_Project_CICD_Architecture_Simple.png)

## Animated Architecture

![Animated CI/CD Architecture](docs/Jenn_Project_CICD_Architecture_Animated.gif)

Animated diagram with Hindi voice explanation:
`docs/Jenn_Project_CICD_Architecture_Animated_With_Voice.mp4`

## Flow

Developer → GitHub → Jenkins → Maven → SonarQube → Docker → Docker Hub → Kubernetes → User Browser

1. Developer pushes code to GitHub.
2. Jenkins checks out the code and starts the CI/CD pipeline.
3. Maven compiles the Java code and creates the executable JAR.
4. SonarQube checks code quality.
5. Docker builds the container image.
6. Jenkins pushes the image to Docker Hub: `darshanpatil0507/demo:$BUILD_ID`.
7. Kubernetes deploys the application in 2 Pods.
8. User accesses the application through NodePort `30080`.

## Tools Used

Git, GitHub, Jenkins, Java, Maven, SonarQube, Docker, Docker Hub, Kubernetes, kubectl and AWS EC2.

## Connect

- GitHub: https://github.com/darshanpatil8799
- LinkedIn: https://www.linkedin.com/in/darshan-devops
