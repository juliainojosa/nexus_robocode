package nexus;

import robocode.*;
import java.awt.*;
import java.util.Random;

public class nexus_aton extends AdvancedRobot {
    private Random rand = new Random();

    public void run() {
        setColors(Color.CYAN, Color.BLUE, Color.WHITE);
        setAdjustRadarForGunTurn(true);
        setAdjustGunForRobotTurn(true);
        setAdjustRadarForRobotTurn(true);

        while (true) {
            setTurnRadarRight(360);
            double move = 100 + rand.nextInt(100);
            if (rand.nextBoolean()) {
                setAhead(move);
            } else {
                setBack(move);
            }
            setTurnRight(rand.nextInt(60) - 30);
            execute();
        }
    }

    public void onScannedRobot(ScannedRobotEvent e) {
        double distance = e.getDistance();
        double power = distance < 150 ? 2 : 1;
        double gunTurn = getHeading() - getGunHeading() + e.getBearing();
        setTurnGunRight(gunTurn);
        fire(power);
        setTurnRight(30);
        setAhead(50);
    }

    public void onHitByBullet(HitByBulletEvent e) {
        turnRight(45 - e.getBearing());
        setAhead(100);
        fire(1.5);
    }

    public void onHitWall(HitWallEvent e) {
        setBack(80);
        setTurnRight(90);
    }
}
