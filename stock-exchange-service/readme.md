#Docker Commands
docker build -t stock-exchange-service/first-image:1.0 .
docker run -d -p 8484:8484 stock-exchange-service/first-image:1.0
docker inspect stock-exchange-service/first-image:1.0
docker stop stock-exchange-service/first-image:1.0
docker rm stock-exchange-service/first-image:1.0
docker system prune -a

kill all running containers with docker kill $(docker ps -q)
delete all stopped containers with docker rm $(docker ps -a -q)
delete all images with docker rmi $(docker images -q)
update and stop a container that is in a crash-loop with docker update --restart=no && docker stop
bash shell into container docker exec -i -t /bin/bash - if bash is not available use /bin/sh
bash shell with root if container is running in a different user context docker exec -i -t -u root /bin/bash

#URLs
http://localhost:8484/
http://localhost:8484/swagger-ui.html
http://localhost:8484/h2-console

#Docker
docker tag local-image:tagname new-repo:tagname
docker push new-repo:tagname

#Example
docker tag stock-exchange-service/first-image:1.0  laxmanrthagan/stock-exchange-service:1.0
docker push laxmanrthagan/stock-exchange-service:1.0

#BUILD STEPS
docker build -t stock-exchange-service/first-image:1.0 .
docker tag stock-exchange-service/first-image:1.0  laxmanrthagan/stock-exchange-service:1.0
docker push laxmanrthagan/stock-exchange-service:1.0

#Steps to connect with H2 database
1-Access the db from http://localhost:8484/h2-console/
2-Specify jdbc:h2:mem:stock-exchange-nagp-db as JDBC URL –- default one will not work