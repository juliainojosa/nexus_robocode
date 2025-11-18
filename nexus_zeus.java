package nexus;

import robocode.*;
import java.awt.*;

public class nexus_zeus extends AdvancedRobot {

    public void run() {
        setColors(Color.BLACK, Color.RED, Color.ORANGE);
        setAdjustRadarForGunTurn(true);
        setAdjustGunForRobotTurn(true);
        setAdjustRadarForRobotTurn(true);

        while (true) {
            setTurnRadarRight(360);
            execute();
        }
    }

    public void onScannedRobot(ScannedRobotEvent e) {
        double gunTurn = getHeading() - getGunHeading() + e.getBearing();
        setTurnGunRight(gunTurn);
        double power = e.getDistance() < 200 ? 3 : 2;
        fire(power);
        setAhead(100);
        setTurnRight(20);
    }

    public void onHitByBullet(HitByBulletEvent e) {
        setTurnRight(40 - e.getBearing());
        setAhead(120);
    }

    public void onHitWall(HitWallEvent e) {
        setBack(100);
        setTurnRight(120);
    }
}
