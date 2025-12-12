1  mkdir -p ~/opt
2  tar -xzvf apache-maven-4.0.0-rc-5-bin.tar.gz -C ~/opt
3  ln -s ~/opt/apache-maven-4.0.0-rc-5 ~/opt/maven
4  export M2_HOME="$HOME/opt/maven"\nexport PATH="$M2_HOME/bin:$PATH"\n
5  source ~/.zshrc

6 create a maven project
mvn archetype:generate \\n  -DgroupId=com.psy \\n  -DartifactId=my-app \\n  -DarchetypeArtifactId=maven-archetype-quickstart \\n  -DarchetypeVersion=1.4 \\n  -DinteractiveMode=false\n

7 mvn compile
mvn clean
mvn package
java -cp target/*.jar com.*