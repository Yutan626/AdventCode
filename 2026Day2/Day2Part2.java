public class Day2Part2 {
    public static void main(String[] args) {
        //the input of the robot to go
        String input = "ygrvvrygryygggroogvyvygyryvvrygyvorooovggrovvyggyooggyvygrygyryoyygryryrygogrorygyrgygogvrggrogyyvgorggoggrryrrgrgyyrrogyrygryyvyyrygvoroyyrrygryyooyrygyyryoyvgyyrvgvrygggvyoggvgyogrvgyyvvgoygyggvrgvvrryyyggyryvyvovyggroyryyyogrryygygyrgyyvgvggggrvyorrrvyyygoryrgogyyyrryyoyoyvryoyooyrgyoorrggyggyyoggyoggogvyggrgoovyygyrygoygygyvvrgrrvrgrgrvgvyoyygrogovryygoygygvyggggrvyrgrgggyyryryyyyryvygrgrrorgoyyrorvgygggoryyoyrryrggyvoggrrgyyoyggoyyyyorrgoygoogyryrvryvggygrgrrggyyrrgorygrgyyyyvyvrryrogyvgrvvryggvgyogryyvoggvyyryrgorrorryrgrrgvygorrrvyrgyyoyyogyyoggvyvgrgoovrryrrrroyoygyygvvgrvyorrgvgyvyvgyrrrryrgyogyogyoyryvyoyvyryyggorryrrvygyvyyygroygrvggyrrgyvyyrrrgvrrggyyvggvgrorrryorvrgrgyvryoorygoygoyyrvvgryyyryyryggvvvrrvgogyryorogrgrrrrryoygyyyrrgrryyyvvgvrorgyvgyvyogryryyrvgyyrgyovygyvrgryggggyggyyrgggggoyyyygrrgryryyyvryorygyvvgrgrgvgogyygyvyryryyogggryyrrygygyygvgrryvorryoygyooryorrrgoyyyvoyyvgvryygrygvoygvyryyvyygggyvoorgogygyrorvvrrrryryggyyogrvvr";

        //the repeating pattern
        String pattern = "roygbv";

        //put input in a stringbuilder so we can remove letters after we use them
        StringBuilder remaining = new StringBuilder(input);

        //tracks current position and total steps
        int position = 0;
        int totalDistance = 0;

        //since part 2 wanna find the furthest distance it can travel
        //we bascially just gotta look for a letter for 6, or 5, and so on
        int totalMoves = input.length();
        for (int i = 0; i < totalMoves; i++) {

            //step backwards from 6 down to 1 to find the furthest jump first
            for (int step = 6; step >= 1; step--) {

                //find the target letter at this step distance
                char target = pattern.charAt((position + step) % 6);

                //check if that target letter is still left in our remaining input
                int foundIndex = remaining.indexOf(String.valueOf(target));

                if (foundIndex != -1) {

                    //remove that char in the remaining input since we are not going in order
                    remaining.deleteCharAt(foundIndex);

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
