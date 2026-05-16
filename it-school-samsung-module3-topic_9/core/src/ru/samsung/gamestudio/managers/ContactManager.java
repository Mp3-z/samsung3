package ru.samsung.gamestudio.managers;

import com.badlogic.gdx.physics.box2d.*;
import ru.samsung.gamestudio.GameSettings;
import ru.samsung.gamestudio.objects.BulletObject;
import ru.samsung.gamestudio.objects.ShipObject;
import ru.samsung.gamestudio.objects.TrashObject;

public class ContactManager {

    World world;

    public ContactManager(World world) {
        this.world = world;

        world.setContactListener(new ContactListener() {
            @Override
            public void beginContact(Contact contact) {

                Fixture fixA = contact.getFixtureA();
                Fixture fixB = contact.getFixtureB();

                short bitsA = fixA.getFilterData().categoryBits;
                short bitsB = fixB.getFilterData().categoryBits;

                if (bitsA == GameSettings.TRASH_BIT && bitsB == GameSettings.BULLET_BIT) {
                    ((TrashObject) fixA.getUserData()).applyBulletHit();
                    ((BulletObject) fixB.getUserData()).hit();
                } else if (bitsB == GameSettings.TRASH_BIT && bitsA == GameSettings.BULLET_BIT) {
                    ((TrashObject) fixB.getUserData()).applyBulletHit();
                    ((BulletObject) fixA.getUserData()).hit();
                } else if (bitsA == GameSettings.TRASH_BIT && bitsB == GameSettings.SHIP_BIT) {
                    ((TrashObject) fixA.getUserData()).applyShipHit();
                    ((ShipObject) fixB.getUserData()).hit();
                } else if (bitsB == GameSettings.TRASH_BIT && bitsA == GameSettings.SHIP_BIT) {
                    ((TrashObject) fixB.getUserData()).applyShipHit();
                    ((ShipObject) fixA.getUserData()).hit();
                }
            }

            @Override
            public void endContact(Contact contact) {
            }

            @Override
            public void preSolve(Contact contact, Manifold oldManifold) {
            }

            @Override
            public void postSolve(Contact contact, ContactImpulse impulse) {
            }
        });

    }

}
