import java.util.*;

public class FlyweightExample {
    static final class Glyph {
        final char symbol;
        Glyph(char symbol) { this.symbol = symbol; }
    }
    static class Font {
        private final Map<Character,Glyph> cache = new HashMap<>();
        Glyph glyph(char symbol) { return cache.computeIfAbsent(symbol, Glyph::new); }
    }
    static class Placement {
        final Glyph glyph;
        final int x;
        Placement(Glyph glyph, int x) { this.glyph = glyph; this.x = x; }
    }

    public static void main(String[] args) throws Exception {
        Font font = new Font();
        Placement first = new Placement(font.glyph('A'), 0);
        Placement second = new Placement(font.glyph('A'), 8);
        System.out.println(first.glyph == second.glyph);
    }
}
