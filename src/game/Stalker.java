//package game;
//
//import city.cs.engine.*;
//import org.jbox2d.common.Vec2;
//
//public class Stalker extends Enemy implements StepListener {
//
//    private final int SPEED = 2;
//    private int frameCount, idleCount;
//
//    private static final Shape cyberBeetleShape = new PolygonShape(1.73f,1.3f, 1.11f,-1.28f, -0.78f,-1.39f, -0.8f,1.3f);
//
//    private static final BodyImage[] cyberBeetleIdle = {
//            new BodyImage("data/Ball and Chain Bot/ball_chain_bot_idle000.png", 4),
//            new BodyImage("data/Ball and Chain Bot/ball_chain_bot_idle001.png", 4),
//            new BodyImage("data/Ball and Chain Bot/ball_chain_bot_idle002.png", 4),
//            new BodyImage("data/Ball and Chain Bot/ball_chain_bot_idle003.png", 4),
//            new BodyImage("data/Ball and Chain Bot/ball_chain_bot_idle004.png", 4),
//    };
//
//    private enum State {
//        WALK_LEFT, WALK_RIGHT, STAND_STILL
//    }
//
//    public static final float RANGE = 5;
//    private GameWorld world;
//    private State state;
//
//    public Stalker(World w) {
//        super(w, cyberBeetleShape);
////        this.world = new GameWorld();
//        addImage(cyberBeetleIdle[0]);
//        w.addStepListener(this);
//        frameCount = 0;
//        idleCount = 0;
//        startWalking(SPEED);
//        state = State.STAND_STILL;
//    }
//
//    public boolean inRangeLeft() {
//        Body a = world.getFugitive();
//        float gap = getPosition().x - a.getPosition().x;
//        return gap < RANGE && gap > 0;    //gap in (0,RANGE)
//    }
//
//    public boolean inRangeRight() {
//        Body a = world.getFugitive();
//        float gap = getPosition().x - a.getPosition().x;
//        return gap > -RANGE && gap < 0;  //gap in (-RANGE, 0)
//    }

    // update state
//    public void preStep(StepEvent e) {
//        if (inRangeRight()) {
//            if (state != State.WALK_RIGHT) {
//                state = State.WALK_RIGHT;
//                setAngularVelocity(-2);
//            }
//        } else if (inRangeLeft()) {
//            if (state != State.WALK_LEFT) {
//                state = State.WALK_LEFT;
//                setAngularVelocity(2);
//            }
//        } else {
//            if (state != State.STAND_STILL) {
//                state = State.STAND_STILL;
//                setAngularVelocity(0);
//                setLinearVelocity(new Vec2(0, 0));
//            }
//        }
//        refreshRoll();
//    }

    // use this to prevent the balls from slowing
    // down and stopping due to friction when they
    // should be rolling
//    private void refreshRoll() {
//        switch (state) {
//            case WALK_LEFT:
//                setAngularVelocity(2);
//                break;
//            case WALK_RIGHT:
//                setAngularVelocity(-2);
//                break;
//            default: // nothing to do
//        }
//    }

//    public void postStep(StepEvent e) {
//    }
//
//}
