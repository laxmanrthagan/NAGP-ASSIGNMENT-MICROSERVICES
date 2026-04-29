#Docker Commands
docker build -t eureka-service-discovery/first-image:1.0 .
docker run -d -p 6060:6060 eureka-service-discovery/first-image:1.0
docker inspect eureka-service-discovery/first-image:1.0
docker stop eureka-service-discovery/first-image:1.0
docker rm eureka-service-discovery/first-image:1.0
docker system prune -a

kill all running containers with docker kill $(docker ps -q)
delete all stopped containers with docker rm $(docker ps -a -q)
delete all images with docker rmi $(docker images -q)
update and stop a container that is in a crash-loop with docker update --restart=no && docker stop
bash shell into container docker exec -i -t /bin/bash - if bash is not available use /bin/sh
bash shell with root if container is running in a different user context docker exec -i -t -u root /bin/bash

#URLs
http://localhost:6060/
http://localhost:6060/swagger-ui.html

#Docker
docker tag local-image:tagname new-repo:tagname
docker push new-repo:tagname

#Example
docker tag eureka-service-discovery/first-image:1.0 laxmanrthagan/eureka-service-discovery:1.0
docker push laxmanrthagan/eureka-service-discovery:1.0

#BUILD STEPS
docker build -t eureka-service-discovery/first-image:1.0 .
docker tag eureka-service-discovery/first-image:1.0 laxmanrthagan/eureka-service-discovery:1.0
docker push laxmanrthagan/eureka-service-discovery:1.0