package tests;

import org.testng.annotations.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selectors.shadowCss;
import static com.codeborne.selenide.Selenide.*;

public class ProjectTest extends BaseTest{

    @Test
    public void checkCreateProject() {
        String projectName = "ITM5";
        String projectCode = "7777";
        String projectDescription = "Test Description";
        //Auth
        open("/login");
        $(shadowCss("#accept", "#usercentrics-cmp-ui")).click();
        //$(".buttons #accept").click();
        $("[name=email]").setValue(USERNAME);
        $("[name=password]").setValue(PASSWORD);
        $("[name=password]").setValue(PASSWORD);
        $(byText("Sign in")).click();
        //Create project
        $(byText("Create new project")).click();
        $("#project-name").setValue(projectName);
        $("#project-code").setValue(projectCode);
        $("[name=description-area]").setValue(projectDescription);
        $(byText("Create project")).click();
        //Check project repository
        $("#application-content h1").shouldHave(text(projectCode + " repository"));
        //Delete project
        open("/projects");
        deleteProject(projectName);
    }

    public void deleteProject(String projectName) {
        $(byText(projectName))
                .ancestor("tr")
                .find("button[aria-label='Open action menu']")
                .click();
        $("[data-testid=remove]").click();
        $x("//span[text()='Delete project']").click();
    }
}
