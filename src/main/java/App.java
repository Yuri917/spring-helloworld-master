import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext(AppConfig.class);

        HelloWorld beanHelloWorld1 =
                applicationContext.getBean("helloworld", HelloWorld.class);
        HelloWorld beanHelloWorld2 =
                applicationContext.getBean("helloworld", HelloWorld.class);

        System.out.println(beanHelloWorld1.getMessage());
        System.out.println(beanHelloWorld2.getMessage());

        System.out.println(beanHelloWorld1 == beanHelloWorld2);
        System.out.println(beanHelloWorld1.equals(beanHelloWorld2));

        System.out.println("-------------");

        Cat beanCat1 =
                applicationContext.getBean("cat", Cat.class);
        beanCat1.setName("Мурзик");
        beanCat1.setAge(7);

        Cat beanCat2 =
                applicationContext.getBean("cat", Cat.class);
        beanCat2.setName("Барсик");
        beanCat2.setAge(6);

        System.out.println(beanCat1);
        System.out.println(beanCat2);

        System.out.println(beanCat1 == beanCat2);
        System.out.println(beanCat1.equals(beanCat2));
    }
}