import java.io.*;

class LowerCaseReader extends FilterReader {
    protected LowerCaseReader(Reader in) {
        super(in);
    }

    @Override
    public int read() throws IOException {
        int c = super.read();
        if (c == -1) return c;
        return Character.toLowerCase((char) c);
    }

    @Override
    public int read(char[] cbuf, int off, int len) throws IOException {
        int result = super.read(cbuf, off, len);
        if (result == -1) return result;
        for (int i = off; i < off + result; i++) {
            cbuf[i] = Character.toLowerCase(cbuf[i]);
        }
        return result;
    }
}

public class s20q1 {
    public static void main(String[] args) {
        String text = "HELLO WORLD! WELCOME To JAVA I/O DECORATOR PATTERN.";

        try {
            Reader input = new StringReader(text);
            Reader lowerCaseReader = new LowerCaseReader(input);

            int c;
            System.out.println("Converted text:\n");
            while ((c = lowerCaseReader.read()) != -1) {
                System.out.print((char) c);
            }
            lowerCaseReader.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

