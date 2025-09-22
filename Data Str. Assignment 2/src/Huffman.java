import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

public class Huffman {
    BinaryTrie codeTrie;
    Map<Character, String> codeTable;

    public Huffman(String s) {
        // Calculate the frequency of each character in the input string
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        // Create a list of BinaryTrie leaves for each character
        Collection<BinaryTrie> L = new LinkedList<>();
        freq.forEach((c, f) -> L.add(new BinaryTrie(c, f)));

        // Build a min-heap of BinaryTries
        HeapOfBinaryTries H = new HeapOfBinaryTries(L.toArray(new BinaryTrie[0]));

        // Build the Huffman tree from the heap
        codeTrie = findOptimalCode(H);

        // Generate the code table from the Huffman tree
        codeTable = codeTrie.createCodeTable();
    }

    private static BinaryTrie findOptimalCode(HeapOfBinaryTries H) {
        // Continue combining the two smallest nodes until only one node remains
        while (H.size() > 1) {
            BinaryTrie left = H.extractMin();  // Smallest node
            BinaryTrie right = H.extractMin(); // Second smallest node
            BinaryTrie combined = new BinaryTrie(left, right); // Combine them into a new node
            H.insert(combined);               // Insert the new node back into the heap
        }
        return H.extractMin(); // The last remaining node is the root of the Huffman tree
    }

    public void printCodeTable() {
        codeTable.forEach((c, b) -> {
            System.out.println("'" + c + "' -> " + b);
        });
    }

    public String encode(String s) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            sb.append(codeTable.get(c)); // Append the binary code for each character
        }
        return sb.toString(); // Return the encoded string
    }

    public String decode(String s) {
        BinaryTrie n = codeTrie;  // Start at the root of the tree
        StringBuilder sb = new StringBuilder();

        for (char c : s.toCharArray()) {
            // Traverse the tree based on the binary input
            n = (c == '0') ? n.getLeft() : n.getRight();

            // If a leaf node is reached, append the character and restart at the root
            if (n.getCharacter() != null) {
                sb.append(n.getCharacter());
                n = codeTrie;
            }
        }
        return sb.toString(); // Return the decoded string
    }

    public static void main(String[] args) {
        String s = "this is a small sentence to find the optimal binary code for";
        System.out.println(s);
        Huffman code = new Huffman(s);
        code.printCodeTable();
        String encoded = code.encode(s);
        System.out.println(encoded);
        String decoded = code.decode(encoded);
        System.out.println(decoded);
    }
}
