public class ExplodingBall extends GameObject implements  Mover, Destructable{

    public int health;
    public int damage;
    public int speed;

    public ExplodingBall(String name, int health, int damage, int speed)
    {
        super(name);
        this.health = health;
        this.damage = damage;
        this.speed = speed;
    }


        @Override
    public void DoDamage(int amount) {
        //throw new UnsupportedOperationException("Not supported yet.");
        this.health -= amount;
        if(this.health <= 0)
        {
            Explode();
        }
    }

    public void Explode() {
        //throw new UnsupportedOperationException("Not supported yet.");
        System.err.println("The " + this.name + " explodes for " + this.damage + " damage.");
    }

    @Override
    public void MoveDir(int dir) {
        //throw new UnsupportedOperationException("Not supported yet.");
        System.err.println("Object moved!");
    }

    @Override
    public void Jump(int height) {
        //throw new UnsupportedOperationException("Not supported yet.");
        System.err.println("Object jumped!");
    }

}
