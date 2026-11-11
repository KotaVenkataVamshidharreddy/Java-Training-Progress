public class InterfaceInheritance {
    interface Readable {
        String read();
    }

    interface Writable extends Readable {
        void write(String text);
    }

    static class Document implements Writable {
        public String read() {
            return "Document contents";
        }

        public void write(String text) {
            System.out.println("Saved: " + text);
        }
    }

    public static void main(String[] args) {
        Writable document = new Document();
        document.write("Java practice");
        System.out.println(document.read());
    }
}
