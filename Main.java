public class Main {
    
    public static void main(String[] args) {
        
        GameObject[] goArray = new GameObject[4];

        goArray[0] = new GameObject("Test 1");
        goArray[1] = new GameObject("Test 2");
        goArray[2] = new ExplodingBall("Ball", 5, 5, 1);
        goArray[3] = new OilBarrel("Barrel", 3, 15);

        //goArray[1].DoDamage(5);
        //goArray[2].DoDamage(5);

        if(goArray[2] instanceof Mover)
        {
            Mover temp = (Mover)goArray[2];
            temp.Jump(15);
        }
        if(goArray[0] instanceof Mover)
        {
            Mover temp = (Mover)goArray[0];
            temp.Jump(15);
        }

        // Mover demo = (Mover)goArray[0];
        // demo.Jump(10);

        ((Destructable)goArray[3]).DoDamage(25);

    }

}
