/// Assignment:
/// Modify AssignmentCar to implement the Comparator interface
/// It should sort cars by year, with older cars being listed first.
/// For example, if comparing a car from 1956 to 1967, the 1956 car should be "less than" the 1967 car.
/// Then add in code down below that will sort the arraylist, and then redisplay the list of cars.

public class AssignmentMain {

    public static void main(String[] args) {
        
        /// Prompt: Generate an array list of 10 classic cars using AssignmentCar
        /// As a demonstration of acceptable AI use, sometimes you need to quickly generate test data
        /// to use with a program to ensure things work correctly. I provided CoPilot with the above prompt
        /// to generate the code between lines 20 and 35.
        /// Notice how instead of adding the import statement, CoPilot chose to use the full library reference instead.
        /// It is also worth noting that I have no idea if the dates and models are actually correct. I personally would
        /// never post live code with AI generated data, as AI has a bad habbit of making stuff up.
        

        java.util.ArrayList<AssignmentCar> classicCars = new java.util.ArrayList<>();

        String[] models = {"Ford Model T", "Chevrolet Bel Air", "Volkswagen Beetle", "Porsche 911", "Jaguar E-Type", "Cadillac Eldorado", "Mercedes-Benz 300SL", "Pontiac GTO", "Shelby Cobra", "Dodge Charger"};
        int[] years = {1927, 1957, 1967, 1964, 1961, 1959, 1955, 1966, 1965, 1969};

        for (int i = 0; i < 10; i++) {
            AssignmentCar car = new AssignmentCar();
            car.year = years[i];
            car.model = models[i];
            classicCars.add(car);
        }

        // Print out the classic cars
        for (AssignmentCar car : classicCars) {
            System.out.println(car.ToString());
        }

        ///ASSIGNMENT CODE GOES HERE
        /// Use classicCars.sort() to sort the array by year
        /// Then redisplay the list of cars
    }

}
