package codebreak.ui;

public class LevelProgress {

    public static int unlockedLevel = 1;

    public static int[] stars = {0, 0, 0, 0, 0};

    public static void completeLevel(int level, int score) {

        if (level >= 1 && level <= 5) {

            stars[level - 1] = Math.max(
                stars[level - 1],
                Math.min(score, 5)
            );

            if (level < 5 && unlockedLevel < level + 1) {
                unlockedLevel = level + 1;
            }
        }
    }
}