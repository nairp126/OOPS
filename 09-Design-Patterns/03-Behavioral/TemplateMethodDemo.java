// TemplateMethodDemo.java — 09-Design-Patterns/03-Behavioral
// Concept: Template Method — define the skeleton of an algorithm in a base class
// Module: 09-Design-Patterns
//
// The Template Method pattern defines the steps of an algorithm in a base class,
// deferring some steps to subclasses.  Subclasses can override specific steps
// without changing the overall algorithm structure.
//
// "Don't call us, we'll call you" — the base class calls the subclass methods.

public class TemplateMethodDemo {

    // Abstract class defines the template method (the algorithm skeleton)
    abstract static class DataProcessor {

        // Template method — final so subclasses cannot change the order of steps
        public final void process(String source) {
            System.out.println("--- Processing: " + source + " ---");
            String raw  = readData(source);    // step 1: read
            String data = parseData(raw);      // step 2: parse
            String result = processData(data); // step 3: process (abstract)
            writeResult(result);               // step 4: write
            System.out.println();
        }

        // Concrete steps — shared by all subclasses
        protected String readData(String source) {
            System.out.println("  Reading from: " + source);
            return "raw:" + source;
        }

        protected String parseData(String raw) {
            System.out.println("  Parsing data");
            return raw.replace("raw:", "parsed:");
        }

        protected void writeResult(String result) {
            System.out.println("  Writing result: " + result);
        }

        // Abstract step — subclasses MUST implement this
        protected abstract String processData(String data);
    }

    // Subclass 1: uppercase transformation
    static class UpperCaseProcessor extends DataProcessor {
        @Override
        protected String processData(String data) {
            System.out.println("  Transforming to uppercase");
            return data.toUpperCase();
        }
    }

    // Subclass 2: word count
    static class WordCountProcessor extends DataProcessor {
        @Override
        protected String processData(String data) {
            int words = data.split("\\s+").length;
            System.out.println("  Counting words");
            return data + " [" + words + " words]";
        }

        // Hook method — optionally override to customize a step
        @Override
        protected void writeResult(String result) {
            System.out.println("  [WordCount] " + result);
        }
    }

    public static void main(String[] args) {
        DataProcessor upper = new UpperCaseProcessor();
        upper.process("hello world");

        DataProcessor counter = new WordCountProcessor();
        counter.process("the quick brown fox");
    }
}
