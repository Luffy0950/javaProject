public class ExpansionPBox {
    public static void main(String[] args) {
        int[] input = {5, 1, 2, 3, 4};
        int[] ExpansionRule={1,2,3,4,5,4,3,2};
        int[] output = new int[ExpansionRule.length];

        for (int i = 0; i < ExpansionRule.length; i++) {
            output[i] = input[ExpansionRule[i]-1];
        }
        System.err.println("Expansion p-box output:");
        for (int val : output) {
            System.out.print(val + " ");
        }
    }
    
}
