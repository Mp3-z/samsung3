package ru.samsung.gamestudio.objects;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;
import ru.samsung.gamestudio.GameSettings;

import java.util.Random;

public class TrashObject extends GameObject {

    private static final int paddingHorizontal = 30;

    public enum Variant {
        NORMAL(1, 1f, 12),
        FAST(1, 1.45f, 16),
        ARMORED(2, 0.78f, 38);

        final int lives;
        final float speedMul;
        final int points;

        Variant(int lives, float speedMul, int points) {
            this.lives = lives;
            this.speedMul = speedMul;
            this.points = points;
        }
    }

    private int livesLeft;
    private final int pointValue;
    private boolean finishedByShipRam;

    public TrashObject(int width, int height, String texturePath, World world) {
        this(width, height, texturePath, world, rollVariant());
    }

    public TrashObject(int width, int height, String texturePath, World world, Variant variant) {
        super(
                texturePath,
                width / 2 + paddingHorizontal + (new Random()).nextInt((GameSettings.SCREEN_WIDTH - 2 * paddingHorizontal - width)),
                GameSettings.SCREEN_HEIGHT + height / 2,
                width, height,
                GameSettings.TRASH_BIT,
                world
        );

        livesLeft = variant.lives;
        pointValue = variant.points;
        body.setLinearVelocity(new Vector2(0, -GameSettings.TRASH_VELOCITY * variant.speedMul));
    }

    private static Variant rollVariant() {
        float r = new Random().nextFloat();
        if (r < 0.11f) return Variant.ARMORED;
        if (r < 0.36f) return Variant.FAST;
        return Variant.NORMAL;
    }

    public int getPointValue() {
        return pointValue;
    }

    public boolean countsForScore() {
        return livesLeft <= 0 && !finishedByShipRam;
    }

    public void applyBulletHit() {
        livesLeft -= 1;
        if (livesLeft <= 0) {
            finishedByShipRam = false;
        }
    }

    public void applyShipHit() {
        livesLeft -= 1;
        if (livesLeft <= 0) {
            finishedByShipRam = true;
        }
    }

    public boolean isAlive() {
        return livesLeft > 0;
    }

    public boolean isInFrame() {
        return getY() + height / 2 > 0;
    }

    @Override
    public void hit() {
        livesLeft -= 1;
    }
}
