import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.lang.reflect.Modifier;

@Retention(RetentionPolicy.RUNTIME)
@interface RunCount {
    int value();
}

class DemonstrationClass {

    public String publicMethod1() {
        return "publicMethod1 вызван";
    }

    public String publicMethod2() {
        return "publicMethod2 вызван";
    }

    @RunCount(1)
    public String publicMethod3() {
        return "publicMethod3 вызван";
    }

    @RunCount(2)
    protected String protectedMethod1() {
        return "protectedMethod1 вызван";
    }

    protected String protectedMethod2() {
        return "protectedMethod2 вызван";
    }

    protected String protectedMethod3() {
        return "protectedMethod3 вызван";
    }

    private String privateMethod1() {
        return "privateMethod1 вызван";
    }

    @RunCount(3)
    private String privateMethod2() {
        return "privateMethod2 вызван";
    }

    @RunCount(4)
    private String privateMethod3(int x){
        return "privateMethod3 вызван";
    }
}

public class Lab2Annotation {

    private static Object getDefaultValue(Class<?> type) {
        if (type.isPrimitive()) {
            if (type == boolean.class) return false;
            if (type == char.class) return '\u0000';
            if (type == byte.class) return (byte) 0;
            if (type == short.class) return (short) 0;
            if (type == int.class) return 0;
            if (type == long.class) return 0L;
            if (type == float.class) return 0.0f;
            if (type == double.class) return 0.0;
        }
        return null;
    }

    public static String execute() {
        StringBuilder output = new StringBuilder();
        DemonstrationClass myClass = new DemonstrationClass();

        Method[] methods = DemonstrationClass.class.getDeclaredMethods();

        for (Method method : methods) {
            if (method.isAnnotationPresent(RunCount.class)) {
                RunCount annotation = method.getAnnotation(RunCount.class);
                int count = annotation.value();

                method.setAccessible(true);

                Parameter[] parameters = method.getParameters();
                Object[] parameterValues = new Object[parameters.length];

                for (int i = 0; i < parameters.length; i++) {
                    parameterValues[i] = getDefaultValue(parameters[i].getType());
                }

                if (Modifier.isPrivate(method.getModifiers()) || Modifier.isProtected(method.getModifiers())){
                    for (int i = 0; i < count; i++) {
                        try {
                            // Вызываем метод и получаем результат как строку
                            Object result = method.invoke(myClass, parameterValues);
                            if (result != null) {
                                output.append(result).append("\n");
                            }
                        } catch (IllegalAccessException | InvocationTargetException e) {
                            output.append("Ошибка при вызове ").append(method.getName())
                                    .append(": ").append(e.getMessage()).append("\n");
                        }
                    }
                }
            }
        }

        return output.toString();
    }
}