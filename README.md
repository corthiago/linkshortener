# README

## project github
https://github.com/buildrun-tech/buildrun-encurtador-link-fbr

## Spring cloud functions reference
- makes spring startup a little bit faster for dealing with serverless apps
https://docs.spring.io/spring-cloud-function/reference/adapters/aws-intro.html#getting-started
https://docs.aws.amazon.com/serverless-application-model/latest/developerguide/install-sam-cli.html#install-sam-cli-instructions

## quick start maven archetype for spring cloud function project
https://github.com/aws/serverless-java-container
https://github.com/aws/serverless-java-container/wiki/Quick-start---Spring-Boot3

```bash
mvn archetype:generate -DgroupId=my.service -DartifactId=my-service -Dversion=1.0-SNAPSHOT \
-DarchetypeGroupId=com.amazonaws.serverless.archetypes \
-DarchetypeArtifactId=aws-serverless-springboot3-archetype \
-DarchetypeVersion=2.0.1
```

- depois de gerar o projeto, clicar com o botao direito no pom.xml e Add as maven project

## Dynamo DB


## Localstack

https://docs.localstack.cloud/aws/getting-started/installation/
- copiar docker compose
- criar script dde iniicializacao do projeto -> app/local/start-local.sh

- https://app.localstack.cloud/

## spring security
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-oauth2-resource-server</artifactId>
</dependency>
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-security</artifactId>
</dependency>





