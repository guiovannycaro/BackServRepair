FROM
EXPOSE 8080
COPY --chmod=755 /target/app.jar /app/
WORKDIR /app
ENTRYPOINT ["/app/app.jar"]