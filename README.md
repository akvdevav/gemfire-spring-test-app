# gemfire-spring-test-app

Sample:[https://gemfire.dev/quickstart/spring](https://gemfire.dev/quickstart/spring) 

Spring Enterprise: [https://techdocs.broadcom.com/us/en/truesource-software/platform/truesource-spring-enterprise/commercial/tse/spring-enterprise-subscription.html](https://techdocs.broadcom.com/us/en/truesource-software/platform/truesource-spring-enterprise/commercial/tse/spring-enterprise-subscription.html)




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



```
mvn dependency:resolve -s settings.xml -Dmaven.repo.local=./test-repo

mvn dependency:tree -s settings.xml -Dmaven.repo.local=./test-repo
```

```
for lib in \                                                         
  gemfire-logging \
  gemfire-tcp-server \
  gemfire-serialization \
  commons-validator \
  gemfire-membership \
  gemfire-tcp-messenger \
  fastutil \
  gemfire-management \
  gemfire-common \
  gemfire-deployment-chained-classloader \
  gemfire-version; do
  match=$(find ./test-repo -name "${lib}-*.jar" | head -n 1)
  if [ -n "$match" ]; then
    echo "FOUND:   $match"
  else
    echo "MISSING: $lib"
  fi
done

```


```
rm -rf /tmp/test-m2 && mvn clean package -s settings.xml -Dmaven.repo.local=/tmp/test-m2
```

```
 rm -rf /tmp/test-m2 && mvn clean package -s settings-local.xml -Dmaven.repo.local=/tmp/test-m2
```