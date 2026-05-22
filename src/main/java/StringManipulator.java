import java.util.HashMap;
import java.util.Map;

/* *
Input String
Rules :
h -> move t left
l -> move to right
r<character> - does not move replace the current cursor character with the next character
goal :
ll
Rules : string - > char [] - O(R) - R -length of the rules
0 -> 2 ->
if we find a 'r' - dont move and r+1 -replace the string character with this position
while iterating we have to increment with 2
 */
public class StringManipulator {

    public static void main(String args[]){
        StringManipulator stringManipulator = new StringManipulator();
        String rule = "ll";
        String inputString = "Hello World";
        /*
        System.out.println("R1 curser ---"+stringManipulator.applyRules(rule,inputString));
        System.out.println("R1 updated string "+inputString);

        String rule2 = "hhlhllhlhhll";
        System.out.println("R2 curser ---"+stringManipulator.applyRules(rule2,inputString));
        System.out.println("R2 updated string "+inputString);

        String rule3 = "rhllllllrw";
        System.out.println("R2 curser ---"+stringManipulator.applyRules(rule3,inputString));
        System.out.println("R3 updated string "+inputString);

         */


        String rule4 = "rh6l9l4hrw";
        System.out.println("R4 curser ---"+stringManipulator.applyRules(rule4,inputString));


    }

    public Map applyRules(String rule, String input){
        String inputString = input;
        Map<String,Object> result = new HashMap<>();
        Integer curser = new Integer(0);
        int i =0;
        char[] ruleCharArray = rule.toCharArray();
        int SIZE = rule.length();
        int inputSize = input.length();
        while(i < SIZE){
            if(!(curser <= 0) && curser < inputSize && ruleCharArray[i] == 'h'){
                curser -= 1;
                i++;
            }else if(curser < inputSize && ruleCharArray[i] == 'l'){
                curser += 1;
                i++;
            }else if(curser < inputSize && ruleCharArray[i] == 'r'){
                char[] chars = inputString.toCharArray();
                chars[curser] = ruleCharArray[i+1];
                inputString = new String(chars);
                i += 2;
            }
            else if(!(curser <= 0) && curser < inputSize  && i < SIZE-1 && Character.isDigit(ruleCharArray[i]) && ruleCharArray[i+1] == 'h'){
                if(curser <= rule.length()) {
                    int currentValue = Character.getNumericValue(ruleCharArray[i]);
                    curser -= currentValue;
                }
                i += 2;
            }
            else if(!(curser <= 0) && curser < inputSize && i < SIZE-1 && Character.isDigit(ruleCharArray[i]) && ruleCharArray[i+1] == 'l'){
                if(curser <= rule.length()) {
                    int currentValue = Character.getNumericValue(ruleCharArray[i]);
                    curser += currentValue;
                }
                i += 2;
            }
            else{
                i++;
            }
        }
        result.put("CURSER",curser);
        result.put("MPDIFIEDSTRING",inputString);
        return result;
    }

}
