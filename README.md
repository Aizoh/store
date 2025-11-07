### ABOUT PROJECT ###

Learning about Spring Boot 
- linux environment
- set up
- basics 

1. ## Using Mutliple JDK

```bash
wget https://download.oracle.com/java/25/latest/jdk-25_linux-x64_bin.tar.gz

#then Extract and install:
tar -xvzf jdk-25_linux-x64_bin.tar.gz
sudo mv jdk-25.0.1 /usr/lib/jvm/

#Register and set it as default:
sudo update-alternatives --install /usr/bin/java java /usr/lib/jvm/jdk-25.0.1/bin/java 2501
sudo update-alternatives --install /usr/bin/javac javac /usr/lib/jvm/jdk-25.0.1/bin/javac 2501
sudo update-alternatives --config java

```
2. ## Create Project 

Head to [spring Initializr](https://start.spring.io/) to create the project boiler code download it and open it in your editor.