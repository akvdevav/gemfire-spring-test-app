# gemfire-spring-test-app


#### Setup the required creds

```
export BROADCOM_USER="YOUR-BROADCOM-SUPPORT-EMAIL"
export BROADCOM_TOKEN="YOUR-ENTEPRIESE-SPRING-TOKEN"
```

#### Run a mvn clean package reference the correct settings.xml file

```
mvn clean package -s settings.xml -U  
```


#### clean up 

```
rm -rf ~/.m2/repository/com/vmware/gemfire
```


#### mvn dependency tree

```
mvn dependency:tree -s settings.xml -U
```
