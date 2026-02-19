package SamplePrograms.Java17Features.textBlocks;

public class TextBlocksDemo {
    public static void main(String[] args) {
        String html= """
                <form oninput="x.value=parseInt(a.value)+parseInt(b.value)">
                  <input type="range" id="a" value="50">
                  +<input type="number" id="b" value="25">
                  =<output name="x" for="a b"></output>
                </form>
                """;
        System.out.println(html);
    }
}
