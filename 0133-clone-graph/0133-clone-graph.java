
class Solution {

    Map<Node, Node> map = new HashMap<>();

    public Node cloneGraph(Node node) {

        // If graph is empty
        if (node == null)
            return null;

        // If node already cloned
        if (map.containsKey(node))
            return map.get(node);

        // Create cloned node
        Node clone = new Node(node.val);

        // Store original -> clone mapping
        map.put(node, clone);

        // Clone all neighbors
        for (Node neighbor : node.neighbors) {
            clone.neighbors.add(cloneGraph(neighbor));
        }

        return clone;
    }
}
