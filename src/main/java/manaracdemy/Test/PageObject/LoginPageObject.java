package manaracdemy.Test.PageObject;
import manaracdemy.Test.AbstractComponents.AbstractComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import manaracdemy.Test.PageObject.ProductObject;
//هذا السطر يعني أنك أنشأت كلاس LoginPageObject يمثل صفحة تسجيل الدخول، وهو يرث من كلاس AbstractComponent
public class LoginPageObject extends AbstractComponent {

     WebDriver driver;//هنا بنعرف WebDriver عشان نستخدمه في التفاعل مع الصفحة

    //هنا بنعمل كونستركتور بياخد WebDriver كوسيط
    public LoginPageObject(WebDriver driver) {
        //super: تستخدم لاستدعاء الكونستركتور الخاص بالكلاس الأب (AbstractComponent) وتمرير المعاملات اللازمة له.
        super(driver);//يمرر الـ WebDriver إلى الكلاس الأب AbstractComponent ليستفيد من دوال عامة مثل الانتظار أو التحقق من العناصر

        //initialization
        //يخزن الـ WebDriver في الكلاس الحالي لاستخدامه في التفاعل مع عناصر الصفحة// هنا بنعمل كونستركتور بياخد WebDriver كوسيط
        this.driver = driver;

        //what is PageFactory in Selenium?is a class in Selenium that helps initialize web elements defined in a Page Object Model (POM) class using annotations like @FindBy.
        PageFactory.initElements(driver, this);//يربط عناصر الصفحة المعرفة بـ @FindBy مع المتغيرات داخل الكلاس تلقائيًا
    }

      /*
     WebElement userEmail = driver.findElement(By.xpath("//input[@id='userEmail']"));
    -PageFactory--->
    // هو كلاس في Selenium يقوم بتهيئة العناصر (WebElements) الموجودة في صفحات الويب تلقائيًا باستخدام تعليقات توضيحية مثل . هذا يُغنيك عن كتابة driver.findElement  في كل مرة، ويجعل الكود أكثر وضوحًا وتنظيمًا
    //يهدف الكود إلى تحديد عنصر إدخال البريد الإلكتروني في صفحة الويب وربطه بمتغير userEmail لتسهيل التفاعل معه باستخدام Selenium داخل نموذج Page Object.
    // هنا عملنا اختصار بدل ما اكتب كل   driver.findElement(By.xpath("//input[@id='userEmail']"))عملت @FindByاديتة ايلمت وعرفت  WebElement هوuserEmail وبعد كده عملت PageFactory.initElements(driver عشان يعرف driver لكل Elements اللى هتكون فى الصفحة
     */


//هذا السطر يربط عنصر إدخال البريد الإلكتروني في صفحة الويب بالمتغير userEmail باستخدام XPath، لتسهيل التفاعل معه لاحقًا داخل كود Selenium بأسلوب Page Object Model.
    @FindBy(xpath = "//input[@id='userEmail']")
    WebElement userEmail;

    //هذا السطر يربط عنصر إدخال كلمة المرور في صفحة الويب بالمتغير password باستخدام XPath، لتسهيل التفاعل معه لاحقًا داخل كود Selenium بأسلوب Page Object Model.
    @FindBy(xpath = "//input[@id='userPassword']")
    WebElement passwordEl;

    //هذا السطر يحدد زر تسجيل الدخول في الصفحة باستخدام محدد CSS #login، ويربطه بالمتغير submit لتسهيل الضغط عليه لاحقًا ضمن كود Selenium بأسلوب Page Object Model.
    @FindBy(css = "#login")
    WebElement submit;

    @FindBy(css = "[class*='flyInOut']")//  داه ال css selector بتاع رسالة الخطأ لما ادخل بيانات غلط فى ال login
    WebElement errorMessage;// الجزء داه هنكلمه فى صفحة ErrorValidation

//هذا الميثود loginApplication يقوم بمحاكاة عملية تسجيل الدخول في صفحة ويب، حيث يُدخل البريد الإلكتروني وكلمة المرور في الحقول المخصصة لهما، ثم يضغط على زر الدخول. بعد ذلك، يعيد توجيه المستخدم إلى صفحة الكتالوج (Product Object) من خلال إنشاء كائن جديد من نوع ProductObject وتمرير WebDriver إليه.
    //    public ProductObject loginApplication(String email, String password)
    public ProductObject loginApplication(String email, String password)
    {
        userEmail.sendKeys(email);//- يدخل البريد الإلكتروني في الحقل userEmail

        passwordEl.sendKeys(password);//- يُدخل كلمة المرور في الحقل password

        //submit.isEnabled();//- يتحقق مما إذا كان زر الدخول submit ممكنًا للنقر
        submit.click();//- يضغط على زر الدخول submit

        // ليه كتبتها هنا لان بعد ما بيدخل البيانات ويدوس على زر الدخول بيودينى على صفحة ال ProductObject بيقى لما يكون الزر اللى بظغط عليه هيفتح معايا صفحة تانية يبقى نكتبها هنا
        ProductObject productObject = new ProductObject (driver);
        return productObject;

    }


     public String getErrorMessage()// الجزء داه هنكلمه فى صفحة ErrorValidation
     {
         waitForElementToAppear(errorMessage);// هنا بستخدم الميثود اللى فى ال AbstractComponent عشان تستنى لحد ما رسالة الخطا تظهر
         return errorMessage.getText();// هنا بجيب النص اللى جوا رسالة الخطا

     }


    //هذا الميثود GoTo() يقوم بفتح صفحة تسجيل الدخول في المتصفح باستخدام WebDriver، ويُستخدم عادةً في بداية اختبار لتوجيه المستخدم إلى الصفحة المطلوبة قبل تنفيذ أي خطوات أخرى.
    //تهيئة بيئة الاختبار بفتح رابط صفحة تسجيل الدخول تلقائيًا

    //GoTo: تعني "اذهب إلى" أو "انتقل إلى"، وتُستخدم هنا كاسم ميثود يشير إلى وظيفة الميثود في توجيه المتصفح إلى صفحة معينة.
    public void goTo()
    {
        driver.get("https://rahulshettyacademy.com/client/#/auth/login");

    }
}

