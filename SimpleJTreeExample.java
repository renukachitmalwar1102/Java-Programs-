import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;

public class SimpleJTreeExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Simple JTree Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 400);

        // Creating the root node
        DefaultMutableTreeNode root = new DefaultMutableTreeNode("Continent");
		//DefaultMutableTreeNode root = new DefaultMutableTreeNode("Countries");

        // Creating child nodes
        DefaultMutableTreeNode Asia = new DefaultMutableTreeNode("Asia");
        DefaultMutableTreeNode Europe = new DefaultMutableTreeNode("Europe");

        // Adding cities to Asia
		DefaultMutableTreeNode India = new DefaultMutableTreeNode("India");
		
        Asia.add(India);
        Asia.add(new DefaultMutableTreeNode("Japan"));
		Asia.add(new DefaultMutableTreeNode("Bhutan"));

        // Adding cities to USA
        Europe.add(new DefaultMutableTreeNode("France"));
        Europe.add(new DefaultMutableTreeNode("Italy"));
		
		India.add(new DefaultMutableTreeNode("Pune"));
		India.add(new DefaultMutableTreeNode("Latur"));

        // Adding country nodes to the root
		
        root.add(Asia);
        root.add(Europe);

        // Creating the JTree
        JTree tree = new JTree(root);

        // Adding the tree to a JScrollPane
        JScrollPane treeScrollPane = new JScrollPane(tree);
        frame.add(treeScrollPane);

        frame.setVisible(true);
    }
}
