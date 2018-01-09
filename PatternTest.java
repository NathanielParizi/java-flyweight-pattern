public class PatternTest extends FlyweightExample {
    public static void main(String[] args) throws Exception {
        Font f = new Font();
        Placement a = new Placement(f.glyph('a'), 0), b = new Placement(f.glyph('a'), 10);
        assert a.glyph == b.glyph && a.x != b.x;
        assert a.glyph != f.glyph('b');
        System.out.println("Tests passed");
    }
}
