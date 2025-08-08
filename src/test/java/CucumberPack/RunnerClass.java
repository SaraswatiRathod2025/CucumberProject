package CucumberPack;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
//Give connectivity to between feature file to step definition file
 
@CucumberOptions(features= "C:\\Users\\sushm\\eclipse-workspace\\00000Cucumber\\src\\test\\java\\CucumberPack\\Scenarios.feature"
,glue="CucumberPack",tags="@Regression",
plugin = {"pretty","html:target/loginreports.html"})

 
  

  

public class RunnerClass {
	

}
