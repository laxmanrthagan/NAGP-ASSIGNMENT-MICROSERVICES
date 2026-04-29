#Docker Commands
docker build -t cloud-api-gateway/first-image:1.0 .
docker run -d -p 8080:8080 cloud-api-gateway/first-image:1.0
docker inspect cloud-api-gateway/first-image:1.0
docker stop cloud-api-gateway/first-image:1.0
docker rm cloud-api-gateway/first-image:1.0
docker system prune -a

kill all running containers with docker kill $(docker ps -q)
delete all stopped containers with docker rm $(docker ps -a -q)
delete all images with docker rmi $(docker images -q)
update and stop a container that is in a crash-loop with docker update --restart=no && docker stop
bash shell into container docker exec -i -t /bin/bash - if bash is not available use /bin/sh
bash shell with root if container is running in a different user context docker exec -i -t -u root /bin/bash

#URLs
http://localhost:8080/
http://localhost:8080/swagger-ui.html
http://localhost:8080/h2-console

#Docker
docker tag local-image:tagname new-repo:tagname
docker push new-repo:tagname
#Example
docker tag cloud-api-gateway/first-image:1.0  laxmanrthagan/cloud-api-gateway:1.0
docker push laxmanrthagan/cloud-api-gateway:1.0

#BUILD STEPS
docker build -t cloud-api-gateway/first-image:1.0 .
docker tag cloud-api-gateway/first-image:1.0  laxmanrthagan/cloud-api-gateway:1.0
docker push laxmanrthagan/cloud-api-gateway:1.0