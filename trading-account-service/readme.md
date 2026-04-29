#Docker Commands
docker build -t trading-account-service/first-image:1.0 .
docker run -d -p 8282:8282 trading-account-service/first-image:1.0
docker inspect trading-account-service/first-image:1.0
docker stop trading-account-service/first-image:1.0
docker rm trading-account-service/first-image:1.0
docker system prune -a

kill all running containers with docker kill $(docker ps -q)
delete all stopped containers with docker rm $(docker ps -a -q)
delete all images with docker rmi $(docker images -q)
update and stop a container that is in a crash-loop with docker update --restart=no && docker stop
bash shell into container docker exec -i -t /bin/bash - if bash is not available use /bin/sh
bash shell with root if container is running in a different user context docker exec -i -t -u root /bin/bash

#URLs
http://localhost:8282/
http://localhost:8282/swagger-ui.html
http://localhost:8282/h2-console/

#Docker
docker tag local-image:tagname new-repo:tagname
docker push new-repo:tagname

#Example
docker tag trading-account-service/first-image:1.0  laxmanrthagan/trading-account-service:1.0
docker push laxmanrthagan/trading-account-service:1.0

#BUILD STEPS
docker build -t trading-account-service/first-image:1.0 .
docker tag trading-account-service/first-image:1.0  laxmanrthagan/trading-account-service:1.0
docker push laxmanrthagan/trading-account-service:1.0

#Steps to connect with H2 database
1-Access the db from http://localhost:8282/h2-console/
2-Specify jdbc:h2:mem:trading-nagp-db as JDBC URL –- default one will not work
