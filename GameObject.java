public class GameObject {
    public static int nextID = 0;

    public int myID;
    public String name;

    public GameObject(String name)
    {
        this.name = name;
        this.myID = nextID;
        nextID += 1;
        System.out.println("Created object with ID of " + this.myID);
    }

}
