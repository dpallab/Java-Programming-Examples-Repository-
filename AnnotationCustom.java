import java.lang.annotation.*;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Field;
@SuppressWarnings("unused")
class AnnotationCustom
{
    public static void main(String[] args)
    {
        User subOb= new User(3070,"Souvik","pallabdas1507@gmail.com");

        for(Field f1:subOb.getClass().getDeclaredFields())
        {
            FieldAnnotation ob=f1.getAnnotation(FieldAnnotation.class);
            System.out.println(ob.name());
            System.out.println(ob.primaryKey());
            System.out.println(ob.type());
            try
            {
                Object s1=f1.get(subOb);
                System.out.println(s1);
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }
    }
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface FieldAnnotation
{
    String name();
    Class<?> type();
    boolean primaryKey() default false;
}

class User
{
    @FieldAnnotation(name="It is id", type=Integer.class ,primaryKey=true)
    int id;
    @FieldAnnotation(name="It is name", type=String.class)
    String name;
    @FieldAnnotation(name="it is email", type=String1.class)
    String email;

    User(int id,String name,String email)
    {
        this.id=id;
        this.name=name;
        this.email=email;
    }
}


