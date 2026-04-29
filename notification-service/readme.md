#Docker Commands
docker build -t notification-service/first-image:1.0 .
docker run -d -p 8383:8383 notification-service/first-image:1.0
docker inspect notification-service/first-image:1.0
docker stop notification-service/first-image:1.0
docker rm notification-service/first-image:1.0
docker system prune -a

kill all running containers with docker kill $(docker ps -q)
delete all stopped containers with docker rm $(docker ps -a -q)
delete all images with docker rmi $(docker images -q)
update and stop a container that is in a crash-loop with docker update --restart=no && docker stop
bash shell into container docker exec -i -t /bin/bash - if bash is not available use /bin/sh
bash shell with root if container is running in a different user context docker exec -i -t -u root /bin/bash

#URLs
http://localhost:8383/
http://localhost:8383/swagger-ui.html
http://localhost:8383/h2-console

#Docker
docker tag local-image:tagname new-repo:tagname
docker push new-repo:tagname
#Example
docker tag notification-service/first-image:1.0  laxmanrthagan/notification-service:1.0
docker push laxmanrthagan/notification-service:1.0

#BUILD STEPS
docker build -t notification-service/first-image:1.0 .
docker tag notification-service/first-image:1.0  laxmanrthagan/notification-service:1.0
docker push laxmanrthagan/notification-service:1.0