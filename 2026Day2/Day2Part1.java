public class Day2Part1 {
    public static void main(String[] args) {
        //the input of the robot to go
        String input = "ygrvvrygryygggroogvyvygyryvvrygyvorooovggrovvyggyooggyvygrygyryoyygryryrygogrorygyrgygogvrggrogyyvgorggoggrryrrgrgyyrrogyrygryyvyyrygvoroyyrrygryyooyrygyyryoyvgyyrvgvrygggvyoggvgyogrvgyyvvgoygyggvrgvvrryyyggyryvyvovyggroyryyyogrryygygyrgyyvgvggggrvyorrrvyyygoryrgogyyyrryyoyoyvryoyooyrgyoorrggyggyyoggyoggogvyggrgoovyygyrygoygygyvvrgrrvrgrgrvgvyoyygrogovryygoygygvyggggrvyrgrgggyyryryyyyryvygrgrrorgoyyrorvgygggoryyoyrryrggyvoggrrgyyoyggoyyyyorrgoygoogyryrvryvggygrgrrggyyrrgorygrgyyyyvyvrryrogyvgrvvryggvgyogryyvoggvyyryrgorrorryrgrrgvygorrrvyrgyyoyyogyyoggvyvgrgoovrryrrrroyoygyygvvgrvyorrgvgyvyvgyrrrryrgyogyogyoyryvyoyvyryyggorryrrvygyvyyygroygrvggyrrgyvyyrrrgvrrggyyvggvgrorrryorvrgrgyvryoorygoygoyyrvvgryyyryyryggvvvrrvgogyryorogrgrrrrryoygyyyrrgrryyyvvgvrorgyvgyvyogryryyrvgyyrgyovygyvrgryggggyggyyrgggggoyyyygrrgryryyyvryorygyvvgrgrgvgogyygyvyryryyogggryyrrygygyygvgrryvorryoygyooryorrrgoyyyvoyyvgvryygrygvoygvyryyvyygggyvoorgogygyrorvvrrrryryggyyogrvvr";

        //the repeating pattern
        String pattern = "roygbv";

        //tracks current position and total steps
        int position = 0;
        int totalDistance = 0;

        //loop through every character in the input
        for (int i = 0; i < input.length(); i++) {
            //find the char that we have to find
            char target = input.charAt(i);

            //step forward at least once, then keep going until we hit the target
            for (int step = 1; step <= 6; step++) {

                if (pattern.charAt((position + step) % 6) == target) {

                    //add up total distance from the amount of steps it took to reach it this time
                    totalDistance = totalDistance + step;

                    //track the current positin on the pattern so the robot isn't lost
                    position = (position + step) % 6;

                    //stop when the answer is found
                    break;
                }
            }
        }

        System.out.println("Total distance: " + totalDistance);
    }
}
