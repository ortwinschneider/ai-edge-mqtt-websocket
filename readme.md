# How to build and run a Camel application

This project was generated using [Camel Jbang](https://camel.apache.org/manual/camel-jbang.html). Please, refer the the online documentation for learning more about how to configure the export of your Camel application.

This is a brief guide explaining how to build, "containerize" and run your Camel application.

## Build the Maven project

```bash
./mvnw clean package
```

The application could now immediately run:

```bash
java -jar target/quarkus-app/quarkus-run.jar
```

## Create a Docker container

You can create a container image directly from the `src/main/docker` resources. Here you have a precompiled base configuration which can be enhanced with any further required configuration.

```bash
podman build --platform=linux/amd64 -f src/main/docker/Dockerfile.jvm -t quay.io/oschneid/mqtt2ws:1.0 .
```

Once the application is published, you can run it directly from the container:

```bash
podman run -it quay.io/oschneid/mqtt2ws:1.0
```

Push the container image:  

```bash
podman push quay.io/oschneid/mqtt2ws:1.0
```
