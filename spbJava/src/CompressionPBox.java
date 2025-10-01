public class CompressionPBox {

    
    public static void main(String[] args) {
        int[] input = {5, 1, 2, 3, 4};
        int[] CompressionRule={1,3,5};
        int[] output = new int[CompressionRule.length];

        for (int i = 0; i < CompressionRule.length; i++) {
            output[i] = input[CompressionRule[i]-1];
        }
        System.err.println("Compression p-box output:");
        for (int val : output) {
            System.out.print(val + " ");
        }
    }
}

// so diri sa compression nato 1,3,5 diba kani sya mao ni ang mag sulti sa program na mao ni sundon na position para sa iyang output        
// mao japun sa compressionrule.length ung pila ang length sa compression mao rasad sundon sa output sa compression nato is 3 raman so ang compression length nato is 3 rasad
// A Compression P-Box takes only selected bits/elements from the input and throws away the rest.