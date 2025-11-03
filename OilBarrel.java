public class OilBarrel extends GameObject implements Destructable {

    public int health;
    public int damage;

    public OilBarrel(String name, int health, int damage)
    {
        super(name);
        this.health = health;
        this.damage = damage;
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

    

}
