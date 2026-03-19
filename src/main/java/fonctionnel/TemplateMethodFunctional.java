package fonctionnel;

import java.util.function.Consumer;

public class TemplateMethodFunctional {
    static void main(String[] args) {
        Resource.use(resource -> resource.write("Hello"));
    }

    public static class Resource {
        private Resource() {}
        public void open() {
            IO.println("Open resource");
        }
        public void close() {
            IO.println("Close resource");
        }
        public void write(String data) {
            IO.println("Write resource " + data);
        }
        public static void use(Consumer<Resource> consumer) {
            Resource resource = new Resource();
            resource.open();
            try {
                consumer.accept(resource);
            } finally {
                resource.close();
            }
        }
    }
}
