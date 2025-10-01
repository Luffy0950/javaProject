public class StraightPBox {
    public static void main(String[] args) {
        int[] input = {5, 1, 2, 3, 4};
        int[] permutation = {2, 5, 1, 4, 3};
        int[] output = new int[input.length];

        for (int i = 0; i < input.length; i++) {
            output[i] = input[permutation[i]-1];
        }
        System.err.println("straught p-box output:");
        for (int val : output) {
            System.out.print(val + " ");
        }
    }

    
} 
// ang explaination ani kay ang spb kaay kung unsa imong g butang sa permutation kay mao ang ma sunod example
// ang basa input nato kay 5,1,2,3,4 so sa permutation kay himoon niyyaaaa ang 2 sa kina unhan ngana btaw basta 
// so sa output pud nato kay iput.length mao ni ag sundogon sa output na array length sukdon niya tung input na length mao rapud ag iuang kuanon an length if 5 ra ag kuan 5 rajud pud
//The -1 is only applied to the value inside permutation, not to i.
//Subtract 1 because Java arrays start at 0 (but the permutation table is written in 1-based form).
