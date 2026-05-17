import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {

    // размеры пруда
    private static final int H = 12;
    private static final int W = 24;

    private static final int CYCLES = 30;
    private static final Random RND = new Random(42);

    public static void main(String[] args) {
        System.out.println("=== Task 13: Challenge 13 (2D arrays pond) ===");
        System.out.println();

        CellObject[][] pond = new CellObject[H][W];
        initPond(pond);

        for (int cycle = 1; cycle <= CYCLES; cycle++) {
            System.out.println("Cycle #" + cycle);
            printPond(pond);
            runCycle(pond);
            System.out.println("Stats: " + stats(pond));
            System.out.println();
        }

        System.out.println("=== End ===");
    }

    private static void initPond(CellObject[][] pond) {
        // Границы камнями
        for (int r = 0; r < H; r++) {
            pond[r][0] = new Stone();
            pond[r][W - 1] = new Stone();
        }
        for (int c = 0; c < W; c++) {
            pond[0][c] = new Stone();
            pond[H - 1][c] = new Stone();
        }

        // немного случайных водорослей
        for (int i = 0; i < 35; i++) {
            placeRandom(pond, new Weed());
        }

        // немного рыб
        for (int i = 0; i < 10; i++) {
            placeRandom(pond, new Fish());
        }
    }

    private static void placeRandom(CellObject[][] pond, CellObject obj) {
        for (int tries = 0; tries < 1000; tries++) {
            int r = 1 + RND.nextInt(H - 2);
            int c = 1 + RND.nextInt(W - 2);
            if (pond[r][c] == null) {
                pond[r][c] = obj;
                return;
            }
        }
    }

    private static void runCycle(CellObject[][] pond) {
        // сначала готовим пустую "следующую" карту и копируем камни
        CellObject[][] next = new CellObject[H][W];
        for (int r = 0; r < H; r++) {
            for (int c = 0; c < W; c++) {
                if (pond[r][c] instanceof Stone) {
                    next[r][c] = pond[r][c];
                }
            }
        }

        // 1) ход рыб (едят/двигаются/умирают)
        for (int r = 1; r < H - 1; r++) {
            for (int c = 1; c < W - 1; c++) {
                if (pond[r][c] instanceof Fish) {
                    Fish fish = (Fish) pond[r][c];
                    processFish(pond, next, r, c, fish);
                }
            }
        }

        // 2) водоросли (рост/размножение/смерть), если клетка в next ещё не занята рыбой
        for (int r = 1; r < H - 1; r++) {
            for (int c = 1; c < W - 1; c++) {
                if (pond[r][c] instanceof Weed) {
                    if (pond[r][c] instanceof Fish) {
                        continue; // fish already processed
                    }
                    Weed weed = (Weed) pond[r][c];
                    processWeed(pond, next, r, c, weed);
                }
            }
        }

        // 3) применяем next -> pond
        for (int r = 0; r < H; r++) {
            for (int c = 0; c < W; c++) {
                pond[r][c] = next[r][c];
            }
        }
    }

    private static void processFish(CellObject[][] oldMap, CellObject[][] next, int r, int c, Fish fish) {
        // рыба может умереть от случайных причин (маленький шанс)
        if (RND.nextDouble() < 0.02) {
            System.out.println("Debug fish died randomly at (" + r + "," + c + ")");
            return;
        }

        // сначала пытаемся съесть соседнюю водоросль
        int[][] neighbors = neighbors4(r, c);
        List<int[]> weedsAround = new ArrayList<>();
        List<int[]> emptyAround = new ArrayList<>();

        for (int[] n : neighbors) {
            int nr = n[0], nc = n[1];
            if (!inside(nr, nc)) continue;

            CellObject o = oldMap[nr][nc];
            if (o instanceof Weed && !(o instanceof Fish)) {
                weedsAround.add(n);
            } else if (o == null && next[nr][nc] == null) {
                emptyAround.add(n);
            }
        }

        Fish newFish = fish.copy();

        if (!weedsAround.isEmpty()) {
            int[] eatCell = weedsAround.get(RND.nextInt(weedsAround.size()));
            int tr = eatCell[0], tc = eatCell[1];
            newFish.resetHunger();
            placeFishIfPossible(next, tr, tc, newFish, r, c);
            // weed "eaten" -> просто не переносим её в next
            return;
        }

        // если не поела, растёт голод
        newFish.increaseHunger();
        if (newFish.isStarved()) {
            System.out.println("Debug fish starved at (" + r + "," + c + ")");
            return; // умирает
        }

        // двигаемся в случайную пустую клетку, иначе остаёмся
        if (!emptyAround.isEmpty()) {
            int[] move = emptyAround.get(RND.nextInt(emptyAround.size()));
            placeFishIfPossible(next, move[0], move[1], newFish, r, c);
        } else {
            placeFishIfPossible(next, r, c, newFish, r, c);
        }

        // размножение рыбы (редко)
        if (RND.nextDouble() < 0.05) {
            spawnNear(next, r, c, new Fish());
        }
    }

    private static void placeFishIfPossible(CellObject[][] next, int nr, int nc, Fish fish, int fallbackR, int fallbackC) {
        if (next[nr][nc] == null) {
            next[nr][nc] = fish;
        } else if (next[fallbackR][fallbackC] == null) {
            next[fallbackR][fallbackC] = fish;
        }
    }

    private static void processWeed(CellObject[][] oldMap, CellObject[][] next, int r, int c, Weed weed) {
        // если на этой клетке в next уже рыба (съела/заняла), водоросль не живёт
        if (next[r][c] instanceof Fish) {
            return;
        }

        // случайная смерть
        if (RND.nextDouble() < 0.06) {
            return;
        }

        // остаётся жить
        if (next[r][c] == null) {
            next[r][c] = weed.copy();
        }

        // растёт (для красоты, числом)
        if (next[r][c] instanceof Weed) {
            ((Weed) next[r][c]).grow();
        }

        // размножение в соседнюю пустую клетку
        if (RND.nextDouble() < 0.18) {
            spawnNear(next, r, c, new Weed());
        }
    }

    private static void spawnNear(CellObject[][] map, int r, int c, CellObject newborn) {
        int[][] neighbors = neighbors8(r, c);
        List<int[]> free = new ArrayList<>();
        for (int[] n : neighbors) {
            int nr = n[0], nc = n[1];
            if (!inside(nr, nc)) continue;
            if (map[nr][nc] == null) free.add(n);
        }
        if (!free.isEmpty()) {
            int[] cell = free.get(RND.nextInt(free.size()));
            map[cell[0]][cell[1]] = newborn;
        }
    }

    private static int[][] neighbors4(int r, int c) {
        return new int[][]{
                {r - 1, c}, {r + 1, c}, {r, c - 1}, {r, c + 1}
        };
    }

    private static int[][] neighbors8(int r, int c) {
        return new int[][]{
                {r - 1, c - 1}, {r - 1, c}, {r - 1, c + 1},
                {r, c - 1},                 {r, c + 1},
                {r + 1, c - 1}, {r + 1, c}, {r + 1, c + 1}
        };
    }

    private static boolean inside(int r, int c) {
        return r >= 0 && r < H && c >= 0 && c < W;
    }

    private static void printPond(CellObject[][] pond) {
        for (int r = 0; r < H; r++) {
            StringBuilder sb = new StringBuilder();
            for (int c = 0; c < W; c++) {
                CellObject o = pond[r][c];
                char ch = '.';
                if (o instanceof Stone) ch = '#';
                else if (o instanceof Fish) ch = 'F';
                else if (o instanceof Weed) ch = 'w';
                sb.append(ch);
            }
            System.out.println(sb.toString());
        }
    }

    private static String stats(CellObject[][] pond) {
        int stones = 0, weeds = 0, fish = 0, empty = 0;
        for (int r = 0; r < H; r++) {
            for (int c = 0; c < W; c++) {
                CellObject o = pond[r][c];
                if (o == null) empty++;
                else if (o instanceof Stone) stones++;
                else if (o instanceof Fish) fish++;
                else if (o instanceof Weed) weeds++;
            }
        }
        return "stones=" + stones + ", weeds=" + weeds + ", fish=" + fish + ", empty=" + empty;
    }
}
