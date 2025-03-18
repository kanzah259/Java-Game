//package game;
//
//import city.cs.engine.*;
//import city.cs.engine.Shape;
//import org.jbox2d.common.Vec2;
//import game.Fugitive;
//
//import java.awt.*;
//
//public class Shooting implements CollisionListener {
//
//
//    private static final Shape projectileShape = new CircleShape(0.5f);
//
//    DynamicBody projectile;
//
//    public Shooting(World world) {
//
//
//        projectile = new DynamicBody(world, projectileShape);
//        projectile.setFillColor(Color.pink);
//
//        //projectile.setPosition(new Vec2(this.projectile.getPosition()).x+3, this.projectile.getPosition().y+3));
//        //projectile.setPosition(projectile.getPosition());
//        projectile.setPosition(Fugitive);
//
//        projectile.setLinearVelocity(new Vec2(10, 0));
//    }
//
//    @Override
//    public void collide(CollisionEvent collisionEvent) {
//        boolean projectileImpact = true;
//        if (projectileImpact) {
//            projectile.destroy();
//        } projectile.destroy();
//    }
//
//    public DynamicBody getProjectile() {
//        return projectile;
//    }
//
//
//    }







//package game;
//
//import city.cs.engine.*;
//import city.cs.engine.Shape;
//import org.jbox2d.common.Vec2;
//
//import java.awt.*;
//
//public class Shooting implements CollisionListener{
//
//    Shape circleShape = new CircleShape(0.5f);
//    DynamicBody projectile;
//    //DynamicBody projectile = new DynamicBody(w, circleShape); // getWorld(), circleShape
//
//    public void shoot(World w) {
//
//        projectile = new DynamicBody(w, circleShape);
//
//        boolean projectileImpact = true;
//
////        Shape circleShape = new CircleShape(0.5f);
////        DynamicBody projectile = new DynamicBody(w, circleShape); // getWorld(), circleShape
//        projectile.setFillColor(Color.pink);
//
//        projectile.addCollisionListener(new CollisionListener() {
//
//            @Override
//            public void collide(CollisionEvent collisionEvent) {
//                if (projectileImpact) {
//                    projectile.destroy();
//                } projectile.destroy(); //destroy projectile even if no contact
//            }
//        });
//        projectile.setPosition(new Vec2(this.getPosition().x+3, this.getPosition().y+3));
//
//        projectile.setLinearVelocity(new Vec2(10, 0));
//
//    }
//
//    @Override
//    public void collide(CollisionEvent collisionEvent) {
//        boolean projectileImpact = true;
//        if (projectileImpact) {
//            projectile.destroy();
//        } projectile.destroy(); //destroy projectile even if no contact
//    }
//
//}
